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
 * File created on 08/12/2016
 */

package me.vkryl.core.collection

import me.vkryl.core.EMPTY_INTS
import me.vkryl.core.EMPTY_LONGS
import java.util.Arrays

class LongSparseIntArray @JvmOverloads constructor (initialCapacity: Int = 10) : Cloneable {
  private var mKeys: LongArray
  private var mValues: IntArray
  private var mSize: Int = 0

  init {
    if (initialCapacity == 0) {
      mKeys = EMPTY_LONGS
      mValues = EMPTY_INTS
    } else {
      val capacity = ContainerHelpers.idealLongArraySize(initialCapacity)
      mKeys = LongArray(capacity)
      mValues = IntArray(capacity)
    }
  }

  public override fun clone (): LongSparseIntArray {
    val clone = super.clone() as LongSparseIntArray
    clone.mKeys = mKeys.clone()
    clone.mValues = mValues.clone()
    return clone
  }

  fun get (key: Long): Int = get(key, 0)

  fun get (key: Long, valueIfKeyNotFound: Int): Int {
    val i = ContainerHelpers.binarySearch(mKeys, mSize, key)
    return if (i < 0) valueIfKeyNotFound else mValues[i]
  }

  fun delete (key: Long) {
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

  fun put (key: Long, value: Int) {
    var i = ContainerHelpers.binarySearch(mKeys, mSize, key)
    if (i >= 0) {
      mValues[i] = value
    } else {
      i = i.inv()
      mKeys = ContainerHelpers.insert(mKeys, mSize, i, key)
      mValues = ContainerHelpers.insert(mValues, mSize, i, value)
      mSize++
    }
  }

  fun size (): Int = mSize

  fun keyAt (index: Int): Long = mKeys[index]

  fun valueAt (index: Int): Int = mValues[index]

  fun setValueAt (index: Int, value: Int) {
    mValues[index] = value
  }

  fun indexOfKey (key: Long): Int = ContainerHelpers.binarySearch(mKeys, mSize, key)

  fun indexOfValue (value: Int): Int {
    for (i in 0 until mSize)
      if (mValues[i] == value)
        return i
    return -1
  }

  fun clear () {
    mSize = 0
  }

  fun append (key: Long, value: Int) {
    if (mSize != 0 && key <= mKeys[mSize - 1]) {
      put(key, value)
      return
    }
    mKeys = ContainerHelpers.append(mKeys, mSize, key)
    mValues = ContainerHelpers.append(mValues, mSize, value)
    mSize++
  }

  fun copyKeys (): LongArray? {
    if (size() == 0) {
      return null
    }
    return Arrays.copyOf(mKeys, size())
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
