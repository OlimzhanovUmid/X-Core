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
 * File created on 28/11/2016
 */

package me.vkryl.core.collection

import me.vkryl.core.toString

class LongList (initialCapacity: Int) {
  private var data: LongArray = LongArray(initialCapacity)
  private var count = 0

  constructor (source: LongArray) : this(0) {
    this.data = source
    this.count = source.size
  }

  fun ensureCapacity (x: Int, increaseCount: Int) {
    if (data.size < x) {
      val dest = LongArray(maxOf(x, data.size + increaseCount))
      System.arraycopy(data, 0, dest, 0, data.size)
      data = dest
    }
  }

  private fun trim () {
    if (count < data.size) {
      val dest = LongArray(count)
      System.arraycopy(data, 0, dest, 0, count)
      data = dest
    }
  }

  fun clear () {
    count = 0
  }

  fun append (x: Long) {
    ensureCapacity(count + 1, 10)
    data[count++] = x
  }

  fun contains (x: Long): Boolean {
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

  fun appendAll (x: LongArray) {
    if (x.isNotEmpty()) {
      ensureCapacity(count + x.size, 10)
      System.arraycopy(x, 0, data, count, x.size)
      count += x.size
    }
  }

  fun appendAll (list: LongList) {
    if (list.count > 0) {
      ensureCapacity(count + list.count, 0)
      System.arraycopy(list.data, 0, data, count, list.count)
      count += list.count
    }
  }

  fun get (): LongArray {
    trim()
    return data
  }

  fun size (): Int = count

  fun get (i: Int): Long = data[i]

  fun last (): Long = data[count - 1]

  fun isEmpty (): Boolean = count == 0

  fun removeAt (i: Int) {
    if (i < 0 || i >= count) {
      throw IndexOutOfBoundsException()
    }
    if (i + 1 < count) {
      System.arraycopy(data, i + 1, data, i, count - i - 1)
    }
    this.count--
  }

  fun remove (value: Long): Boolean {
    val i = indexOf(value)
    if (i == -1) {
      return false
    }
    removeAt(i)
    return true
  }

  fun indexOf (value: Long): Int {
    for (i in 0 until count) {
      if (data[i] == value) {
        return i
      }
    }
    return -1
  }

  fun toStringBuilder (b: StringBuilder) {
    var first = true
    var i = 0
    while (i++ < count) {
      if (first) {
        first = false
      } else {
        b.append(',')
      }
      b.append(data[i])
    }
  }

  override fun toString (): String = toString(data, count)
}
