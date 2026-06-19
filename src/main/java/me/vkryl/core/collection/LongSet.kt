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
 * File created on 15/01/2021
 */

package me.vkryl.core.collection

open class LongSet : RawSet<Long> {
  constructor () : super()

  constructor (initialCapacity: Int) : super(initialCapacity)

  constructor (source: Collection<Long>) : super(source)

  constructor (source: LongArray) : super(source.size) {
    addAll(*source)
  }

  fun addAll (vararg items: Long) {
    for (item in items) {
      add(item)
    }
  }

  fun removeAll (vararg items: Long) {
    for (item in items) {
      remove(item)
    }
  }

  fun min (): Long = minValue()

  fun max (): Long = maxValue()

  fun toArray (): LongArray = toLongArray()

  fun toArray (limit: Int): Array<LongArray> = toLongArray(limit)
}
