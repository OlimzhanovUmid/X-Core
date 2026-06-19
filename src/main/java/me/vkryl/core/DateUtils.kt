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
 * File created on 28/04/2015 at 18:18
 */

@file:JvmName("DateUtils")

package me.vkryl.core

import me.vkryl.core.util.LocalVar
import java.util.Calendar
import java.util.Date
import java.util.GregorianCalendar
import java.util.concurrent.TimeUnit

private var now: LocalVar<Date>? = null
private var date: LocalVar<Date>? = null
private var nowCalendar: LocalVar<Calendar>? = null
private var calendar: LocalVar<Calendar>? = null

fun clearCache () {
  synchronized(Date::class.java) {
    now?.clear()
    date?.clear()
    nowCalendar?.clear()
    calendar?.clear()
  }
}

fun getNow (): Date {
  if (now == null) {
    synchronized(Date::class.java) {
      if (now == null) {
        now = LocalVar()
      }
    }
  }
  var d = now!!.get()
  if (d == null) {
    d = Date()
    now!!.set(d)
  } else {
    d.time = System.currentTimeMillis()
  }
  return d
}

fun getNowCalendar (): Calendar {
  if (nowCalendar == null) {
    synchronized(Date::class.java) {
      if (nowCalendar == null) {
        nowCalendar = LocalVar()
      }
    }
  }
  var c = nowCalendar!!.get()
  if (c == null) {
    c = Calendar.getInstance()
    nowCalendar!!.set(c)
  }
  c.time = getNow()
  return c
}

fun calendarInstance (mills: Long): Calendar {
  if (calendar == null) {
    synchronized(Date::class.java) {
      if (calendar == null) {
        calendar = LocalVar()
      }
    }
  }
  var c = calendar!!.get()
  if (c == null) {
    c = GregorianCalendar.getInstance()
    calendar!!.set(c)
  }
  c.time = dateInstance(mills)
  return c
}

fun dateInstance (millis: Long): Date {
  if (date == null) {
    synchronized(Date::class.java) {
      if (date == null) {
        date = LocalVar()
      }
    }
  }
  var d = date!!.get()
  if (d == null) {
    // date!!.set(d = Date(millis))
    d = Date(millis)
  } else {
    d.time = millis
  }
  return d
}

fun isSameTimeIgnoringDate (date1: Long, date2: Long, unit: TimeUnit): Boolean {
  var c = calendarInstance(unit.toMillis(date1))
  val hourOfDay = c.get(Calendar.HOUR_OF_DAY)
  val minute = c.get(Calendar.MINUTE)
  val second = c.get(Calendar.SECOND)
  val ms = c.get(Calendar.MILLISECOND)
  c = calendarInstance(unit.toMillis(date2))
  return c.get(Calendar.HOUR_OF_DAY) == hourOfDay && c.get(Calendar.MINUTE) == minute && c.get(Calendar.SECOND) == second && c.get(Calendar.MILLISECOND) == ms
}

fun resetToStartOfDay (c: Calendar) {
  c.set(Calendar.HOUR_OF_DAY, 0)
  c.set(Calendar.MINUTE, 0)
  c.set(Calendar.SECOND, 0)
  c.set(Calendar.MILLISECOND, 0)
}

fun getStartOfDay (c: Calendar): Long {
  val hourOfDay = c.get(Calendar.HOUR_OF_DAY)
  val minute = c.get(Calendar.MINUTE)
  val second = c.get(Calendar.SECOND)
  val millisecond = c.get(Calendar.MILLISECOND)
  resetToStartOfDay(c)
  val result = c.timeInMillis
  c.set(Calendar.HOUR_OF_DAY, hourOfDay)
  c.set(Calendar.MINUTE, minute)
  c.set(Calendar.SECOND, second)
  c.set(Calendar.MILLISECOND, millisecond)
  return result
}

fun getStartOfToday (): Long {
  val c = calendarInstance(System.currentTimeMillis())
  resetToStartOfDay(c)
  return c.timeInMillis
}

fun isSameDay (date1: Int, date2: Int): Boolean {
  var target = calendarInstance(date1 * 1000L)
  val y1 = target.get(Calendar.YEAR)
  val d1 = target.get(Calendar.DAY_OF_YEAR)
  target = calendarInstance(date2 * 1000L)
  return d1 == target.get(Calendar.DAY_OF_YEAR) && y1 == target.get(Calendar.YEAR)
}

fun isSameHour (date1: Int, date2: Int): Boolean {
  var target = calendarInstance(date1 * 1000L)
  val y1 = target.get(Calendar.YEAR)
  val d1 = target.get(Calendar.DAY_OF_YEAR)
  val h1 = target.get(Calendar.HOUR_OF_DAY)
  val m1 = target.get(Calendar.MINUTE)
  target = calendarInstance(date2 * 1000L)
  return m1 / 15 == target.get(Calendar.MINUTE) / 20 && h1 == target.get(Calendar.HOUR_OF_DAY) && d1 == target.get(Calendar.DAY_OF_YEAR) && y1 == target.get(Calendar.YEAR)
}

fun isSameMonth (date1: Int, date2: Int): Boolean {
  var target = calendarInstance(date1 * 1000L)
  val y1 = target.get(Calendar.YEAR)
  val m1 = target.get(Calendar.MONTH)
  target = calendarInstance(date2 * 1000L)
  return m1 == target.get(Calendar.MONTH) && y1 == target.get(Calendar.YEAR)
}

fun isThisMonth (unixTime: Int): Boolean {
  val current = getNowCalendar()

  var months = current.get(Calendar.MONTH)
  var years = current.get(Calendar.YEAR)

  val target = calendarInstance(unixTime * 1000L)

  months -= target.get(Calendar.MONTH)
  years -= target.get(Calendar.YEAR)

  return months == 0 && years == 0
}

fun isPastWeek (unixTime: Int): Boolean {
  val current = getNowCalendar()

  var weeks = current.get(Calendar.WEEK_OF_YEAR)
  var years = current.get(Calendar.YEAR)
  val currentDay = current.get(Calendar.DAY_OF_WEEK)

  val target = calendarInstance(unixTime * 1000L)

  weeks -= target.get(Calendar.WEEK_OF_YEAR)
  years -= target.get(Calendar.YEAR)

  return (weeks == 1 || (weeks == 0 && currentDay != Calendar.SUNDAY && target.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY)) && years == 0
}

fun isWithinWeek (unixTime: Int): Boolean {
  val nowMs = getStartOfToday()
  val c = calendarInstance(unixTime.toLong() * 1000L)
  resetToStartOfDay(c)
  val unixTimeMs = c.timeInMillis
  val days = TimeUnit.MILLISECONDS.toDays(nowMs - unixTimeMs)
  return days < 7 && days >= 0
}

fun getDayOfWeek (unixTime: Int): Int {
  val target = calendarInstance(unixTime * 1000L)
  return target.get(Calendar.DAY_OF_WEEK)
}

fun isToday (unixTime: Long, unit: TimeUnit): Boolean {
  val current = getNowCalendar()

  var days = current.get(Calendar.DAY_OF_YEAR)
  var years = current.get(Calendar.YEAR)

  val target = calendarInstance(unit.toMillis(unixTime))

  days -= target.get(Calendar.DAY_OF_YEAR)
  years -= target.get(Calendar.YEAR)

  return days == 0 && years == 0
}

fun isYesterday (unixTime: Long, unit: TimeUnit): Boolean {
  val current = getNowCalendar()

  var days = current.get(Calendar.DAY_OF_YEAR)
  var years = current.get(Calendar.YEAR)

  val target = calendarInstance(unit.toMillis(unixTime))

  days -= target.get(Calendar.DAY_OF_YEAR)
  years -= target.get(Calendar.YEAR)

  return days == 1 && years == 0
}

fun isTomorrow (unixTime: Long, unit: TimeUnit): Boolean {
  val current = getNowCalendar()

  var days = current.get(Calendar.DAY_OF_YEAR)
  var years = current.get(Calendar.YEAR)

  val target = calendarInstance(unit.toMillis(unixTime))

  days -= target.get(Calendar.DAY_OF_YEAR)
  years -= target.get(Calendar.YEAR)

  return days == -1 && years == 0
}

fun isThisYear (unixTime: Long, unit: TimeUnit): Boolean {
  val current = getNowCalendar()

  val year = current.get(Calendar.YEAR)

  val target = calendarInstance(unit.toMillis(unixTime))

  return year == target.get(Calendar.YEAR)
}
