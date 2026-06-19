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
 * File created on 25/03/2019
 */

package me.vkryl.core.util

import me.vkryl.core.lambda.FutureBool
import me.vkryl.core.lambda.RunnableBool
import java.util.concurrent.LinkedBlockingQueue

/**
 * Class that consumes [Runnable] and executes them when [condition] returns true
 */
class ConditionalExecutor (private val condition: FutureBool) {
  private var onTaskAdded: RunnableBool? = null
  private var onTaskRemoved: RunnableBool? = null

  init {
    checkCondition()
  }

  fun onAddRemove (onTaskAdded: RunnableBool?, onTaskRemoved: RunnableBool?): ConditionalExecutor {
    this.onTaskAdded = onTaskAdded
    this.onTaskRemoved = onTaskRemoved
    return this
  }

  private val pendingTasks = LinkedBlockingQueue<Runnable>()

  private val lock = Any()
  private var currentState = false

  private fun checkCondition (): Boolean {
    val newState = condition.getBoolValue()
    val stateChanged: Boolean
    synchronized(lock) {
      stateChanged = this.currentState != newState
      this.currentState = newState
    }
    if (stateChanged && newState) {
      executePendingTasks()
    }
    return newState
  }

  private fun notifyTaskAdded (isAboutToExecute: Boolean) {
    onTaskAdded?.runWithBool(isAboutToExecute)
  }

  private fun notifyTaskRemoved (justFinishedExecution: Boolean) {
    onTaskRemoved?.runWithBool(justFinishedExecution)
  }

  private fun performTask (task: Runnable) {
    notifyTaskAdded(true)
    var error: RuntimeException? = null
    try {
      task.run()
    } catch (e: RuntimeException) {
      error = e
    }
    notifyTaskRemoved(true)
    if (error != null) {
      throw error
    }
  }

  private fun executePendingTasks () {
    var task: Runnable?
    while (pendingTasks.poll().also { task = it } != null) {
      performTask(task!!)
      notifyTaskRemoved(false)
    }
  }

  fun executeOrPostponeTask (task: Runnable) {
    val execute = checkCondition()
    val taskScheduled: Boolean = if (!execute) {
      synchronized(lock) {
        // Making sure we don't add task to the pendingTasks when no longer needed
        !this.currentState && pendingTasks.offer(task)
      }
    } else {
      false
    }
    if (!taskScheduled) {
      performTask(task)
    } else {
      notifyTaskAdded(false)
    }
  }

  @JvmOverloads
  fun notifyConditionChanged (forceExecutePendingTasks: Boolean = false) {
    if (!checkCondition() && forceExecutePendingTasks) {
      executePendingTasks()
    }
  }
}
