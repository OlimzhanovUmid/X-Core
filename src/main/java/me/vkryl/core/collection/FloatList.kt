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
 * File created on 25/02/2017
 */

package me.vkryl.core.collection

class FloatList (initialCapacity: Int) {
  private var data: FloatArray = FloatArray(initialCapacity)
  private var count = 0

  constructor (source: FloatArray) : this(0) {
    data = source
    count = source.size
  }

  fun ensureCapacity (x: Int, increaseCount: Int) {
    if (data.size < x) {
      val dest = FloatArray(maxOf(x, data.size + increaseCount))
      System.arraycopy(data, 0, dest, 0, data.size)
      data = dest
    }
  }

  fun trim () {
    if (count < data.size) {
      val dest = FloatArray(count)
      System.arraycopy(data, 0, dest, 0, count)
      data = dest
    }
  }

  fun clear () {
    count = 0
  }

  fun append (x: Float) {
    ensureCapacity(count + 1, if (data.size == 0) 10 else data.size shl 1)
    data[count++] = x
  }

  fun contains (x: Float): Boolean {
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

  fun appendAll (x: FloatArray) {
    ensureCapacity(count + x.size, 10)
    System.arraycopy(x, 0, data, count, x.size)
    count += x.size
  }

  fun appendAll (list: FloatList) {
    if (list.count > 0) {
      ensureCapacity(count + list.count, 0)
      list.trim()
      System.arraycopy(list.data, 0, data, count, list.data.size)
      count += list.count
    }
  }

  fun sum (): Float {
    var x = 0f
    for (i in 0 until count) {
      x += data[i]
    }
    return x
  }

  fun get (): FloatArray {
    trim()
    return data
  }

  fun size (): Int = count

  fun get (i: Int): Float = data[i]

  fun last (): Float = data[count - 1]

  fun isEmpty (): Boolean = count == 0
}
