/*
 * This file is a part of X-Core
 * Copyright © Vyacheslav Krylov 2014
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * File created on 05/11/2016
 */

package me.vkryl.core.collection

import me.vkryl.core.EMPTY_INTS
import me.vkryl.core.EMPTY_LONGS

class SparseLongArray @JvmOverloads constructor (initialCapacity: Int = 10) : Cloneable {
  private var mKeys: IntArray
  private var mValues: LongArray
  private var mSize: Int = 0

  init {
    if (initialCapacity == 0) {
      mKeys = EMPTY_INTS
      mValues = EMPTY_LONGS
    } else {
      val capacity = ContainerHelpers.idealLongArraySize(initialCapacity)
      mKeys = IntArray(capacity)
      mValues = LongArray(capacity)
    }
  }

  public override fun clone (): SparseLongArray {
    val clone = super.clone() as SparseLongArray
    clone.mKeys = mKeys.clone()
    clone.mValues = mValues.clone()
    return clone
  }

  fun get (key: Int): Long = get(key, 0L)

  fun get (key: Int, valueIfKeyNotFound: Long): Long {
    val i = ContainerHelpers.binarySearch(mKeys, mSize, key)
    return if (i < 0) valueIfKeyNotFound else mValues[i]
  }

  fun delete (key: Int) {
    val i = ContainerHelpers.binarySearch(mKeys, mSize, key)
    if (i >= 0) {
      removeAt(i)
    }
  }

  fun removeAt (index: Int) {
    System.arraycopy(mKeys, index + 1, mKeys, index, mSize - (index + 1))
    System.arraycopy(mValues, index + 1, mValues, index, mSize - (index + 1))
    mSize--
  }

  fun put (key: Int, value: Long) {
    var i = ContainerHelpers.binarySearch(mKeys, mSize, key)
    if (i >= 0) {
      mValues[i] = value
    } else {
      i = i.inv()
      if (mSize >= mKeys.size) {
        growKeyAndValueArrays(mSize + 1)
      }
      if (mSize - i != 0) {
        System.arraycopy(mKeys, i, mKeys, i + 1, mSize - i)
        System.arraycopy(mValues, i, mValues, i + 1, mSize - i)
      }
      mKeys[i] = key
      mValues[i] = value
      mSize++
    }
  }

  fun size (): Int = mSize

  fun keyAt (index: Int): Int = mKeys[index]

  fun setValueAt (index: Int, value: Long) {
    mValues[index] = value
  }

  fun valueAt (index: Int): Long = mValues[index]

  fun indexOfKey (key: Int): Int = ContainerHelpers.binarySearch(mKeys, mSize, key)

  fun indexOfValue (value: Long): Int {
    for (i in 0 until mSize)
      if (mValues[i] == value)
        return i
    return -1
  }

  fun clear () {
    mSize = 0
  }

  fun append (key: Int, value: Long) {
    if (mSize != 0 && key <= mKeys[mSize - 1]) {
      put(key, value)
      return
    }
    val pos = mSize
    if (pos >= mKeys.size) {
      growKeyAndValueArrays(pos + 1)
    }
    mKeys[pos] = key
    mValues[pos] = value
    mSize = pos + 1
  }

  private fun growKeyAndValueArrays (minNeededSize: Int) {
    val n = ContainerHelpers.idealLongArraySize(minNeededSize)
    val nkeys = IntArray(n)
    val nvalues = LongArray(n)
    System.arraycopy(mKeys, 0, nkeys, 0, mKeys.size)
    System.arraycopy(mValues, 0, nvalues, 0, mValues.size)
    mKeys = nkeys
    mValues = nvalues
  }

  override fun toString (): String {
    if (size() <= 0) {
      return "{}"
    }
    val buffer = StringBuilder(mSize * 28)
    buffer.append('{')
    for (i in 0 until mSize) {
      if (i > 0) {
        buffer.append(", ")
      }
      buffer.append(keyAt(i))
      buffer.append('=')
      buffer.append(valueAt(i))
    }
    buffer.append('}')
    return buffer.toString()
  }
}
