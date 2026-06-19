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
 * File created on 19/12/2017
 */

package me.vkryl.core.util

import android.os.Looper
import java.util.HashMap

class LocalVar<T> {
  private var mainVar: T? = null
  private var looperMap: HashMap<Looper, T>? = null
  private var threadMap: HashMap<Thread, T>? = null

  fun getMain (): T? = mainVar

  fun setMain (var0: T?) {
    this.mainVar = var0
  }

  fun get (): T? {
    val looper = Looper.myLooper()
    return if (looper == Looper.getMainLooper()) {
      mainVar
    } else if (looper != null) {
      synchronized(this) {
        looperMap?.get(looper)
      }
    } else {
      val thread = Thread.currentThread()
      synchronized(this) {
        threadMap?.get(thread)
      }
    }
  }

  fun set (value: T?) {
    val looper = Looper.myLooper()
    if (looper == Looper.getMainLooper()) {
      mainVar = value
    } else if (value == null) {
      if (looper != null) {
        synchronized(this) {
          looperMap?.remove(looper)
        }
      } else {
        val thread = Thread.currentThread()
        synchronized(this) {
          threadMap?.remove(thread)
        }
      }
    } else {
      if (looper != null) {
        synchronized(this) {
          if (looperMap == null) {
            looperMap = HashMap()
          }
          looperMap!![looper] = value
        }
      } else {
        val thread = Thread.currentThread()
        synchronized(this) {
          if (threadMap == null) {
            threadMap = HashMap()
          }
          threadMap!![thread] = value
        }
      }
    }
  }

  fun clear () {
    synchronized(this) {
      mainVar = null
      looperMap?.clear()
      threadMap?.clear()
    }
  }
}
