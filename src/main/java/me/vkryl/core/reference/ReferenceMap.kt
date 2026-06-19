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
 * File created on 26/02/2018
 */

package me.vkryl.core.reference

import me.vkryl.core.util.CombinedIterator

open class ReferenceMap<K, T> @JvmOverloads constructor (
  private val isThreadSafe: Boolean = false,
  private val cacheIterator: Boolean = true,
  fullnessListener: FullnessListener<K, T>? = null
) {
  fun interface FullnessListener <KK, TT> {
    fun onFullnessStateChanged (list: ReferenceMap<KK, TT>, isFull: Boolean)
  }

  private var fullnessCounter = 0

  private val fullnessListenerHelper: ReferenceList.FullnessListener? =
    if (fullnessListener != null) {
      ReferenceList.FullnessListener { _, isFull ->
        synchronized(fullnessListener) {
          if (isFull) {
            if (fullnessCounter++ == 0) {
              fullnessListener.onFullnessStateChanged(this, true)
            }
          } else {
            if (--fullnessCounter == 0) {
              fullnessListener.onFullnessStateChanged(this, false)
            }
          }
        }
      }
    } else {
      null
    }

  private var reuse: ReferenceList<T>? = null

  protected val map: MutableMap<K, ReferenceList<T>> = HashMap()

  fun add (key: K, item: T): Boolean {
    synchronized(map) {
      var list = map[key]
      if (list == null) {
        val reused = reuse
        if (reused != null) {
          list = reused
          reuse = reused.next
          reused.next = null
        } else {
          list = ReferenceList(isThreadSafe, cacheIterator, fullnessListenerHelper)
        }
        map[key] = list
      }
      return list.add(item)
    }
  }

  fun has (key: K): Boolean {
    synchronized(map) {
      val list = map[key]
      return list != null && !list.isEmpty()
    }
  }

  fun removeAll (key: K): ReferenceList<T>? {
    synchronized(map) {
      return map.remove(key)
    }
  }

  fun remove (key: K, item: T) {
    synchronized(map) {
      val list = map[key]
      if (list != null) {
        list.remove(item)
        if (list.isEmpty()) {
          map.remove(key)
          list.next = reuse
          reuse = list
        }
      }
    }
  }

  fun move (oldKey: K, newKey: K) {
    synchronized(map) {
      val oldList = map.remove(oldKey) ?: return
      val newList = map[newKey]
      if (newList != null) {
        newList.addAll(oldList)
        oldList.clear()
        oldList.next = reuse
        reuse = oldList
      } else {
        map[newKey] = oldList
      }
    }
  }

  fun clear () {
    synchronized(map) {
      for (entry in map.entries) {
        val list = entry.value
        list.clear()
        list.next = reuse
        reuse = list
      }
      map.clear()
    }
  }

  fun iterator (key: K): Iterator<T>? {
    synchronized(map) {
      val list = map[key]
      return list?.iterator()
    }
  }

  fun combinedIterator (): Iterator<T>? {
    // Note: when the same object is registered with multiple keys,
    // it will be returned via iterator.next() the same amount of times as occurrences in the map
    synchronized(map) {
      if (map.isEmpty()) {
        return null
      }
      val iterators = ArrayList<Iterator<T>>(map.size)
      for (value in map.values) {
        iterators.add(value.iterator())
      }
      return CombinedIterator(iterators)
    }
  }

  /**
   * Requires prior synchronization on ReferenceMap instance
   */
  fun keySetUnchecked (): Set<K>? = if (map.isEmpty()) null else map.keys

  fun mapUnchecked (): Any = map
}
