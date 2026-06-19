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
 * File created on 27/08/2022, 01:33.
 */

package me.vkryl.core.collection

import java.util.TreeSet
import kotlin.math.ceil

abstract class RawSet<T> : Iterable<T> where T : Number, T : Comparable<T> {
  @JvmField protected val set: TreeSet<T>

  constructor () {
    this.set = TreeSet()
  }

  constructor (initialCapacity: Int) : this() {
    // keeping in case underlying data set type changes
  }

  constructor (source: Collection<T>) {
    this.set = TreeSet(source)
  }

  fun ensureCapacity (minCapacity: Int) {
    // keeping in case underlying data set type changes
  }

  fun addAll (items: Collection<T>) {
    ensureCapacity(size() + items.size)
    this.set.addAll(items)
  }

  fun addAll (items: RawSet<T>) {
    ensureCapacity(size() + items.size())
    this.set.addAll(items.set)
  }

  fun removeAll (items: Collection<T>) {
    this.set.removeAll(items)
  }

  fun removeAll (items: RawSet<T>) {
    this.set.removeAll(items.set)
  }

  fun add (item: T): Boolean = this.set.add(item)

  fun remove (item: T): Boolean = this.set.remove(item)

  fun has (item: T): Boolean = this.set.contains(item)

  fun replace (item: T, withItem: T): Boolean {
    if (remove(item)) {
      add(withItem)
      return true
    }
    return false
  }

  fun clear () {
    this.set.clear()
  }

  fun size (): Int = this.set.size

  fun isEmpty (): Boolean = this.set.isEmpty()

  override fun iterator (): Iterator<T> = this.set.iterator()

  fun minValue (): T = set.first()

  protected fun maxValue (): T = set.last()

  protected fun toIntArray (): IntArray {
    val result = IntArray(size())
    var index = 0
    for (item in this) {
      result[index] = item.toInt()
      index++
    }
    return result
  }

  protected fun toIntArray (limit: Int): Array<IntArray> {
    val size = size()
    if (size == 0) {
      return emptyArray()
    }
    if (size <= limit) {
      return arrayOf(toIntArray())
    }
    val arrayCount = ceil(size.toDouble() / limit.toDouble()).toInt()
    val result = arrayOfNulls<IntArray>(arrayCount)
    var index = 0
    for (item in this) {
      val arrayIndex = index / limit
      val itemIndex = index - limit * arrayIndex
      if (itemIndex == 0) {
        result[arrayIndex] = IntArray(minOf(limit, size - index))
      }
      result[arrayIndex]!![itemIndex] = item.toInt()
      index++
    }
    @Suppress("UNCHECKED_CAST")
    return result as Array<IntArray>
  }

  protected fun toLongArray (): LongArray {
    val result = LongArray(size())
    var index = 0
    for (item in this) {
      result[index] = item.toLong()
      index++
    }
    return result
  }

  protected fun toLongArray (limit: Int): Array<LongArray> {
    val size = size()
    if (size == 0) {
      return emptyArray()
    }
    if (size <= limit) {
      return arrayOf(toLongArray())
    }
    val arrayCount = ceil(size.toDouble() / limit.toDouble()).toInt()
    val result = arrayOfNulls<LongArray>(arrayCount)
    var index = 0
    for (item in this) {
      val arrayIndex = index / limit
      val itemIndex = index - limit * arrayIndex
      if (itemIndex == 0) {
        result[arrayIndex] = LongArray(minOf(limit, size - index))
      }
      result[arrayIndex]!![itemIndex] = item.toLong()
      index++
    }
    @Suppress("UNCHECKED_CAST")
    return result as Array<LongArray>
  }
}
