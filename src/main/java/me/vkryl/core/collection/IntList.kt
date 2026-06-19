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
 * File created on 07/02/2016 at 21:25
 */

package me.vkryl.core.collection

class IntList (initialCapacity: Int) {
  private var data: IntArray = IntArray(initialCapacity)
  private var count = 0

  constructor (source: IntArray) : this(0) {
    data = source
    count = source.size
  }

  fun ensureCapacity (x: Int, increaseCount: Int) {
    if (data.size < x) {
      val dest = IntArray(maxOf(x, data.size + increaseCount))
      System.arraycopy(data, 0, dest, 0, data.size)
      data = dest
    }
  }

  private fun trim () {
    if (count < data.size) {
      val dest = IntArray(count)
      System.arraycopy(data, 0, dest, 0, count)
      data = dest
    }
  }

  fun clear () {
    count = 0
  }

  fun append (x: Int) {
    ensureCapacity(count + 1, 10)
    data[count++] = x
  }

  fun contains (x: Int): Boolean {
    var i = 0
    for (cx in data) {
      if (i++ == count) {
        break
      }
      if (cx == x) {
        return true
      }
    }
    return false
  }

  fun appendAll (x: IntArray) {
    ensureCapacity(count + x.size, 10)
    System.arraycopy(x, 0, data, count, x.size)
    count += x.size
  }

  fun appendAll (list: IntList) {
    if (list.count > 0) {
      ensureCapacity(count + list.count, 0)
      list.trim()
      System.arraycopy(list.data, 0, data, count, list.data.size)
      count += list.count
    }
  }

  fun get (): IntArray {
    trim()
    return data
  }

  fun set (i: Int, value: Int) {
    data[i] = value
  }

  fun remove (value: Int): Boolean {
    val i = indexOf(value)
    if (i == -1) {
      return false
    }
    removeAt(i)
    return true
  }

  fun removeAt (i: Int) {
    if (i < 0 || i >= count) {
      throw IndexOutOfBoundsException()
    }
    if (i + 1 < count) {
      System.arraycopy(data, i + 1, data, i, count - i - 1)
    }
    this.count--
  }

  fun indexOf (value: Int): Int {
    for (i in 0 until count) {
      if (data[i] == value) {
        return i
      }
    }
    return -1
  }

  fun removeLast (): Int = data[--count]

  fun size (): Int = count

  fun get (i: Int): Int = data[i]

  fun last (): Int = data[count - 1]

  fun isEmpty (): Boolean = count == 0
}
