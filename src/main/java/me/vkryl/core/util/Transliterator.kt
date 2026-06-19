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
 * File created on 11/09/2022, 23:00.
 */

package me.vkryl.core.util

import me.vkryl.core.normalizeCodePoint

object Transliterator {
  @JvmStatic
  fun hasCyrillicLetters (str: String): Boolean {
    return hasCyrillicLetters(str, 0, str.length)
  }

  @JvmStatic
  fun hasCyrillicLetters (str: String, start: Int, end: Int): Boolean {
    var i = start
    while (i < end) {
      val codePoint = str.codePointAt(i)
      if (isCyrillicLetter(codePoint))
        return true
      i += Character.charCount(codePoint)
    }
    return false
  }

  @JvmStatic
  fun hasLatinLetters (str: String): Boolean {
    return hasLatinLetters(str, 0, str.length)
  }

  @JvmStatic
  fun hasLatinLetters (str: String, start: Int, end: Int): Boolean {
    var i = start
    while (i < end) {
      val codePoint = str.codePointAt(i)
      if (isLatinLatter(codePoint))
        return true
      i += Character.charCount(codePoint)
    }
    return false
  }

  @JvmStatic
  fun isLatinLatter (codePoint: Int): Boolean {
    when (codePoint) {
      'A'.code, 'a'.code,
      'B'.code, 'b'.code,
      'C'.code, 'c'.code,
      'D'.code, 'd'.code,
      'E'.code, 'e'.code,
      'F'.code, 'f'.code,
      'G'.code, 'g'.code,
      'H'.code, 'h'.code,
      'I'.code, 'i'.code,
      'J'.code, 'j'.code,
      'K'.code, 'k'.code,
      'L'.code, 'l'.code,
      'M'.code, 'm'.code,
      'N'.code, 'n'.code,
      'O'.code, 'o'.code,
      'P'.code, 'p'.code,
      'Q'.code, 'q'.code,
      'R'.code, 'r'.code,
      'S'.code, 's'.code,
      'T'.code, 't'.code,
      'U'.code, 'u'.code,
      'V'.code, 'v'.code,
      'W'.code, 'w'.code,
      'X'.code, 'x'.code,
      'Y'.code, 'y'.code,
      'Z'.code, 'z'.code ->
        return true
    }
    return false
  }

  @JvmStatic
  fun isCyrillicLetter (codePoint: Int): Boolean {
    when (codePoint) {
      'А'.code, 'а'.code,
      'Б'.code, 'б'.code,
      'В'.code, 'в'.code,
      'Г'.code, 'г'.code,
      'Д'.code, 'д'.code,
      'Е'.code, 'е'.code,
      'Ё'.code, 'ё'.code,
      'Ж'.code, 'ж'.code,
      'З'.code, 'з'.code,
      'И'.code, 'и'.code,
      'Й'.code, 'й'.code,
      'К'.code, 'к'.code,
      'Л'.code, 'л'.code,
      'М'.code, 'м'.code,
      'Н'.code, 'н'.code,
      'О'.code, 'о'.code,
      'П'.code, 'п'.code,
      'Р'.code, 'р'.code,
      'С'.code, 'с'.code,
      'Т'.code, 'т'.code,
      'У'.code, 'у'.code,
      'Ф'.code, 'ф'.code,
      'Х'.code, 'х'.code,
      'Ц'.code, 'ц'.code,
      'Ч'.code, 'ч'.code,
      'Ш'.code, 'ш'.code,
      'Щ'.code, 'щ'.code,
      'Ъ'.code, 'ъ'.code,
      'Ы'.code, 'ы'.code,
      'Ь'.code, 'ь'.code,
      'Э'.code, 'э'.code,
      'Ю'.code, 'ю'.code,
      'Я'.code, 'я'.code -> {
        return true
      }
    }
    return false
  }

  @JvmStatic
  fun latinToCyrillic (latin: String): String {
    val b = StringBuilder()
    var i = 0
    while (i < latin.length) {
      val codePoint = latin.codePointAt(i)
      val codePointSize = Character.charCount(codePoint)
      val nextCodePoint = if (i + codePointSize < latin.length) latin.codePointAt(i + codePointSize) else 0
      val nextCodePointSize = if (nextCodePoint != 0) Character.charCount(nextCodePoint) else 0

      var addSize = codePointSize

      when (codePoint) {
        'A'.code -> b.append('А')
        'a'.code -> b.append('а')
        'B'.code -> b.append('Б')
        'b'.code -> b.append('б')
        'D'.code -> b.append('Д')
        'd'.code -> b.append('д')
        'E'.code -> b.append('Е')
        'e'.code -> b.append('е')
        'F'.code -> b.append('Ф')
        'f'.code -> b.append('ф')
        'G'.code -> b.append('Г')
        'g'.code -> b.append('г')
        'H'.code -> b.append('Х')
        'h'.code -> b.append('х')
        'J'.code -> b.append("Дж")
        'j'.code -> b.append("дж")
        'K'.code -> b.append('K')
        'k'.code -> b.append('к')
        'L'.code -> b.append('Л')
        'l'.code -> b.append('л')
        'M'.code -> b.append('М')
        'm'.code -> b.append('м')
        'N'.code -> b.append('Н')
        'n'.code -> b.append('н')
        'O'.code -> b.append('О')
        'o'.code -> b.append('о')
        'R'.code -> b.append('Р')
        'r'.code -> b.append('р')
        'U'.code -> b.append('У')
        'u'.code -> b.append('у')
        'V'.code -> b.append('В')
        'v'.code -> b.append('в')
        'Q'.code -> b.append('К')
        'q'.code -> b.append('к')
        'X'.code -> b.append("Кс")
        'x'.code -> b.append("кс")
        'T'.code, 't'.code -> {
          // Th -> З, T -> Т
          val isUpperCase = codePoint == 'T'.code
          when (nextCodePoint) {
            'H'.code, 'h'.code -> { b.append(if (isUpperCase) 'З' else 'з'); addSize += nextCodePointSize }
            else -> b.append(if (isUpperCase) 'Т' else 'т')
          }
        }
        'P'.code, 'p'.code -> {
          // Ph -> Ф, else -> П
          val isUpperCase = codePoint == 'P'.code
          when (nextCodePoint) {
            'H'.code, 'h'.code -> { b.append(if (isUpperCase) 'Ф' else 'ф'); addSize += nextCodePointSize }
            else -> b.append(if (isUpperCase) 'П' else 'п')
          }
        }
        'Z'.code, 'z'.code -> {
          // Zh -> Ж, else -> З
          val isUpperCase = codePoint == 'Z'.code
          when (nextCodePoint) {
            'H'.code, 'h'.code -> { b.append(if (isUpperCase) 'Ж' else 'ж'); addSize += nextCodePointSize }
            else -> b.append(if (isUpperCase) 'З' else 'з')
          }
        }
        'W'.code, 'w'.code -> {
          // Wh, else -> В
          val isUpperCase = codePoint == 'W'.code
          if (nextCodePoint == 'H'.code || nextCodePoint == 'h'.code) {
            addSize += nextCodePointSize
          }
          b.append(if (isUpperCase) 'В' else 'в')
        }
        'C'.code, 'c'.code -> {
          // Ch -> Ч, Ce -> Се, Сi -> Си, else -> К
          val isUpperCase = codePoint == 'C'.code
          when (nextCodePoint) {
            'H'.code, 'h'.code -> { b.append(if (isUpperCase) 'Ч' else 'ч'); addSize += nextCodePointSize }
            'E'.code, 'e'.code -> { b.append(if (isUpperCase) "Се" else "се"); addSize += nextCodePointSize }
            'I'.code, 'o'.code -> { b.append(if (isUpperCase) "Си" else "си"); addSize += nextCodePointSize }
            else -> b.append(if (isUpperCase) 'К' else 'к')
          }
        }
        'S'.code, 's'.code -> {
          // Sch -> Щ, Sh -> Ш, else -> С
          val isUpperCase = codePoint == 'S'.code
          when (nextCodePoint) {
            'H'.code, 'h'.code -> { b.append(if (isUpperCase) 'Ш' else 'ш'); addSize += nextCodePointSize }
            'C'.code, 'c'.code -> {
              val afterNextCodePoint = if (i + codePointSize + nextCodePointSize < latin.length) latin.codePointAt(i + codePointSize + nextCodePointSize) else 0
              if (afterNextCodePoint == 'H'.code || afterNextCodePoint == 'h'.code) {
                b.append(if (isUpperCase) 'Щ' else 'щ')
                addSize += nextCodePointSize + Character.charCount(afterNextCodePoint)
              } else {
                // default:
                b.append(if (isUpperCase) 'С' else 'с')
              }
            }
            else -> b.append(if (isUpperCase) 'С' else 'с')
          }
        }
        'Y'.code, 'y'.code -> {
          // Ya -> Я, Yo -> Ё, Yu -> Ю, else -> Й
          val isUpperCase = codePoint == 'Y'.code
          when (nextCodePoint) {
            'A'.code, 'a'.code -> { b.append(if (isUpperCase) 'Я' else 'я'); addSize += nextCodePointSize }
            'O'.code, 'o'.code -> { b.append(if (isUpperCase) 'Ё' else 'ё'); addSize += nextCodePointSize }
            'U'.code, 'u'.code -> { b.append(if (isUpperCase) 'Ю' else 'ю'); addSize += nextCodePointSize }
            'Y'.code, 'y'.code -> { b.append(if (isUpperCase) "Ый" else "ый"); addSize += nextCodePointSize }
            else -> {
              if (i + codePointSize + nextCodePointSize == latin.length) {
                b.append(if (isUpperCase) 'Й' else 'й')
              } else {
                b.append(if (isUpperCase) 'Ы' else 'ы')
              }
            }
          }
        }
        'I'.code, 'i'.code -> {
          // Ight -> Айт, Ia -> Я, Iu -> Ю, Io -> Ё, else -> И
          val isUpperCase = codePoint == 'I'.code
          when (nextCodePoint) {
            'A'.code, 'a'.code -> { b.append(if (isUpperCase) 'Я' else 'я'); addSize += nextCodePointSize }
            'O'.code, 'o'.code -> { b.append(if (isUpperCase) 'Ё' else 'ё'); addSize += nextCodePointSize }
            'U'.code, 'u'.code -> { b.append(if (isUpperCase) 'Ю' else 'ю'); addSize += nextCodePointSize }
            'Y'.code, 'y'.code -> { b.append(if (isUpperCase) "Ий" else "ий"); addSize += nextCodePointSize }
            'G'.code, 'g'.code -> {
              var processed = false
              if (latin.length - (i + codePointSize + nextCodePointSize) >= 2) {
                val c1 = latin[i + codePointSize + nextCodePointSize]
                val c2 = latin[i + codePointSize + nextCodePointSize + 1]
                if ((c1 == 'H' || c1 == 'h') && (c2 == 'T' || c2 == 't')) {
                  b.append(if (isUpperCase) "Айт" else "айт")
                  addSize += nextCodePointSize + 2
                  processed = true
                }
              }
              if (!processed) {
                // default:
                if (i + codePointSize + nextCodePointSize == latin.length) {
                  b.append(if (isUpperCase) 'Й' else 'й')
                } else {
                  b.append(if (isUpperCase) 'И' else 'и')
                }
              }
            }
            else -> {
              if (i + codePointSize + nextCodePointSize == latin.length) {
                b.append(if (isUpperCase) 'Й' else 'й')
              } else {
                b.append(if (isUpperCase) 'И' else 'и')
              }
            }
          }
        }
        else -> {
          b.appendCodePoint(codePoint)
        }
      }
      i += addSize
    }
    return b.toString()
  }

  @JvmStatic
  fun cyrillicToLatin (cyrillic: String): String {
    val b = StringBuilder()
    var i = 0
    while (i < cyrillic.length) {
      val codePoint = cyrillic.codePointAt(i)
      val codePointSize = Character.charCount(codePoint)
      val nextCodePoint = if (i + codePointSize < cyrillic.length) cyrillic.codePointAt(i + codePointSize) else 0
      val nextCodePointSize = if (nextCodePoint != 0) Character.charCount(nextCodePoint) else 0

      var addSize = codePointSize

      when (codePoint) {
        'А'.code -> b.append('A')
        'а'.code -> b.append('a')
        'Б'.code -> b.append('B')
        'б'.code -> b.append('b')
        'В'.code -> b.append('V')
        'в'.code -> b.append('v')
        'Г'.code -> b.append('G')
        'г'.code -> b.append('g')
        'Е'.code -> b.append('E')
        'е'.code -> b.append('e')
        'Ё'.code -> b.append("Yo")
        'ё'.code -> b.append("yo")
        'Ж'.code -> b.append("Zh")
        'ж'.code -> b.append("zh")
        'З'.code -> b.append('Z')
        'з'.code -> b.append('z')
        'И'.code -> b.append('I')
        'и'.code -> b.append('i')
        'Й'.code -> b.append('Y')
        'й'.code -> b.append('y')
        'К'.code -> b.append('K')
        'к'.code -> b.append('k')
        'Л'.code -> b.append('L')
        'л'.code -> b.append('l')
        'М'.code -> b.append('M')
        'м'.code -> b.append('m')
        'Н'.code -> b.append('N')
        'н'.code -> b.append('n')
        'О'.code -> b.append('O')
        'о'.code -> b.append('o')
        'П'.code -> b.append('P')
        'п'.code -> b.append('p')
        'Р'.code -> b.append('R')
        'р'.code -> b.append('r')
        'С'.code -> b.append('S')
        'с'.code -> b.append('s')
        'Т'.code -> b.append('T')
        'т'.code -> b.append('t')
        'У'.code -> b.append('U')
        'у'.code -> b.append('u')
        'Ф'.code -> b.append('F')
        'ф'.code -> b.append('f')
        'Х'.code -> b.append('H')
        'х'.code -> b.append('h')
        'Ц'.code -> b.append("Ts")
        'ц'.code -> b.append("ts")
        'Ч'.code -> b.append("Ch")
        'ч'.code -> b.append("ch")
        'Ш'.code -> b.append("Sh")
        'ш'.code -> b.append("sh")
        'Щ'.code -> b.append("Sch")
        'щ'.code -> b.append("sch")
        'Ы'.code -> b.append("Y")
        'ы'.code -> b.append("y")
        'Э'.code -> b.append("E")
        'э'.code -> b.append("e")
        'Ю'.code -> b.append("Yu")
        'ю'.code -> b.append("yu")
        'Я'.code -> b.append("Ya")
        'я'.code -> b.append("ya")
        'Д'.code, 'д'.code -> {
          val isUpperCase = codePoint == 'Д'.code
          when (nextCodePoint) {
            'Ж'.code, 'ж'.code -> { b.append(if (isUpperCase) 'J' else 'j'); addSize += nextCodePointSize }
            else -> b.append('D')
          }
        }
        'Ъ'.code, 'ъ'.code,
        'Ь'.code, 'ь'.code -> {}
        else -> {
          b.appendCodePoint(codePoint)
        }
      }

      i += addSize
    }
    return b.toString()
  }

  class PrefixResult(@JvmField val contentLength: Int, @JvmField val prefixLength: Int)

  private fun isSeparatorCodePoint (codePoint: Int): Boolean {
    val codePointType = Character.getType(codePoint)
    when (codePointType) {
      Character.SPACE_SEPARATOR.toInt(),
      Character.LINE_SEPARATOR.toInt(),
      Character.CONTROL.toInt() ->
        return true
    }
    return false
  }

  @JvmStatic
  fun findPrefix (content: String, start: Int, end: Int,
                  prefix: String, prefixStart: Int, prefixEnd: Int): PrefixResult? {
    var prefixLength = 0
    var contentLength = 0

    var prefixSeparatorLength = 0
    var contentSeparatorLength = 0

    while (start + contentLength < end && prefixStart + prefixLength < prefixEnd) {
      val contentCodePoint = content.codePointAt(start + contentLength)
      val contentCodePointSize = Character.charCount(contentCodePoint)
      val contentCodePointIsSeparator = isSeparatorCodePoint(contentCodePoint)

      val prefixCodePoint = prefix.codePointAt(prefixStart + prefixLength)
      val prefixCodePointSize = Character.charCount(prefixCodePoint)
      val prefixCodePointIsSeparator = isSeparatorCodePoint(prefixCodePoint)

      if (contentCodePoint == prefixCodePoint || (contentCodePointIsSeparator && prefixCodePointIsSeparator) || normalizeCodePoint(contentCodePoint) == normalizeCodePoint(prefixCodePoint)) {
        contentLength += contentCodePointSize
        prefixLength += prefixCodePointSize
        if (contentCodePointIsSeparator && prefixCodePointIsSeparator) {
          contentSeparatorLength += contentCodePointSize
          prefixSeparatorLength += prefixCodePointSize
        }
        continue
      }

      val nextContentCodePointIndex = (start + contentLength + contentCodePointSize)
      val nextContentCodePoint = if (nextContentCodePointIndex < end) content.codePointAt(nextContentCodePointIndex) else 0
      val nextContentCodePointSize = Character.charCount(nextContentCodePoint)

      val nextPrefixCodePointIndex = (prefixStart + prefixLength + prefixCodePointSize)
      val nextPrefixCodePoint = if (nextPrefixCodePointIndex < prefixEnd) prefix.codePointAt(nextPrefixCodePointIndex) else 0
      val nextPrefixCodePointSize = if (nextPrefixCodePoint != 0) Character.charCount(nextPrefixCodePoint) else 0

      var addContentSize = 0
      var addPrefixSize = 0
      var ok = false

      if (isLatinLatter(prefixCodePoint) && isCyrillicLetter(contentCodePoint)) {
        when (prefixCodePoint) {
          'D'.code, 'd'.code ->
            ok = contentCodePoint == 'Д'.code || contentCodePoint == 'д'.code
          'B'.code, 'b'.code ->
            ok = contentCodePoint == 'Б'.code || contentCodePoint == 'б'.code
          'F'.code, 'f'.code ->
            ok = contentCodePoint == 'Ф'.code || contentCodePoint == 'ф'.code
          'H'.code, 'h'.code ->
            ok = contentCodePoint == 'Х'.code || contentCodePoint == 'х'.code
          'K'.code, 'k'.code ->
            ok = contentCodePoint == 'К'.code || contentCodePoint == 'к'.code
          'L'.code, 'l'.code ->
            ok = contentCodePoint == 'Л'.code || contentCodePoint == 'л'.code
          'M'.code, 'm'.code ->
            ok = contentCodePoint == 'М'.code || contentCodePoint == 'м'.code
          'N'.code, 'n'.code ->
            ok = contentCodePoint == 'Н'.code || contentCodePoint == 'н'.code
          'R'.code, 'r'.code ->
            ok = contentCodePoint == 'Р'.code || contentCodePoint == 'р'.code
          'V'.code, 'v'.code ->
            ok = contentCodePoint == 'В'.code || contentCodePoint == 'в'.code
          'W'.code, 'w'.code ->
            when (contentCodePoint) {
              'В'.code, 'в'.code ->
                ok = true
              'У'.code, 'у'.code ->
                if (nextContentCodePoint == 'А'.code || nextContentCodePoint == 'а'.code) {
                  addPrefixSize = prefixCodePointSize
                  addContentSize = contentCodePointSize + nextContentCodePointSize
                }
            }
          'U'.code, 'u'.code ->
            when (contentCodePoint) {
              'У'.code, 'у'.code,
              'А'.code, 'а'.code,
              'Ю'.code, 'ю'.code ->
                ok = true
            }
          'T'.code, 't'.code -> {
            // T -> Т, Th -> З
            when (contentCodePoint) {
              'Т'.code, 'т'.code -> {
                addPrefixSize = prefixCodePointSize
                addContentSize = contentCodePointSize
              }
              'З'.code, 'з'.code ->
                if (nextPrefixCodePoint == 'H'.code || nextPrefixCodePoint == 'h'.code) {
                  addPrefixSize = prefixCodePointSize + nextPrefixCodePointSize
                  addContentSize = contentCodePointSize
                }
            }
          }
          'P'.code, 'p'.code -> {
            // P -> П, Ph -> Ф
            when (contentCodePoint) {
              'П'.code, 'п'.code -> {
                addPrefixSize = prefixCodePointSize
                addContentSize = contentCodePointSize
              }
              'Ф'.code, 'ф'.code ->
                if (nextPrefixCodePoint == 'H'.code || nextPrefixCodePoint == 'h'.code) {
                  addPrefixSize = prefixCodePointSize + nextPrefixCodePointSize
                  addContentSize = contentCodePointSize
                }
            }
          }
          'G'.code, 'g'.code -> {
            when (contentCodePoint) {
              'Г'.code, 'г'.code -> {
                addPrefixSize = prefixCodePointSize
                addContentSize = contentCodePointSize
              }
              'Д'.code, 'д'.code ->
                if (nextContentCodePoint == 'Ж'.code || nextContentCodePoint == 'ж'.code) {
                  addPrefixSize = prefixCodePointSize
                  addContentSize = contentCodePointSize + nextContentCodePointSize
                }
            }
          }
          'J'.code, 'j'.code -> {
            when (contentCodePoint) {
              'Ж'.code, 'ж'.code -> {
                addPrefixSize = prefixCodePointSize
                addContentSize = contentCodePointSize
              }
              'Д'.code, 'д'.code ->
                if (nextContentCodePoint == 'Ж'.code || nextContentCodePoint == 'ж'.code) {
                  addPrefixSize = prefixCodePointSize
                  addContentSize = contentCodePointSize + nextContentCodePointSize
                }
            }
          }
          'Z'.code, 'z'.code -> {
            // Z -> З, Zh -> Ж
            when (contentCodePoint) {
              'З'.code, 'з'.code -> {
                addPrefixSize = prefixCodePointSize
                addContentSize = contentCodePointSize
              }
              'Ж'.code, 'ж'.code ->
                if (nextPrefixCodePoint == 'H'.code || nextPrefixCodePoint == 'h'.code) {
                  addPrefixSize = prefixCodePointSize + nextPrefixCodePointSize
                  addContentSize = contentCodePointSize
                }
            }
          }
          'S'.code, 's'.code -> {
            // S -> С, Sh -> Ш, Sch -> Щ
            when (contentCodePoint) {
              'С'.code, 'с'.code -> {
                addPrefixSize = prefixCodePointSize
                addContentSize = contentCodePointSize
              }
              'Ш'.code, 'ш'.code,
              'Щ'.code, 'щ'.code ->
                if (nextPrefixCodePoint == 'H'.code || nextPrefixCodePoint == 'h'.code) {
                  addPrefixSize = prefixCodePointSize + nextPrefixCodePointSize
                  addContentSize = contentCodePointSize
                } else if ((contentCodePoint == 'Щ'.code || contentCodePoint == 'щ'.code) &&
                  (nextPrefixCodePoint == 'C'.code || nextPrefixCodePoint == 'c'.code)) {
                  val afterNextPrefixCodePointIndex = nextPrefixCodePointIndex + nextPrefixCodePointSize
                  val afterNextPrefixCodePoint = if (afterNextPrefixCodePointIndex < prefixEnd) prefix.codePointAt(afterNextPrefixCodePointIndex) else 0
                  if (afterNextPrefixCodePoint == 'H'.code || afterNextPrefixCodePoint == 'h'.code) {
                    addPrefixSize = prefixCodePointSize + nextPrefixCodePointSize + Character.charCount(afterNextPrefixCodePoint)
                    addContentSize = contentCodePointSize
                  }
                }
            }
          }
          'C'.code, 'c'.code -> {
            // C -> К, С, Ц, Ch -> Ч, Ck -> К
            when (contentCodePoint) {
              'С'.code, 'c'.code,
              'Ц'.code, 'ц'.code -> {
                addPrefixSize = prefixCodePointSize
                addContentSize = contentCodePointSize
              }
              'К'.code, 'к'.code -> {
                addPrefixSize = prefixCodePointSize
                addContentSize = contentCodePointSize
                if ((nextPrefixCodePoint == 'K'.code || nextPrefixCodePoint == 'k'.code) && !(nextContentCodePoint == 'К'.code || nextContentCodePoint == 'к'.code)) {
                  addPrefixSize += nextPrefixCodePointSize
                }
              }
              'Ч'.code, 'ч'.code ->
                if (nextPrefixCodePoint == 'H'.code || nextPrefixCodePoint == 'h'.code) {
                  addPrefixSize = prefixCodePointSize + nextPrefixCodePointSize
                  addContentSize = contentCodePointSize
                }
            }
          }
          'A'.code, 'a'.code -> {
            // A -> А, Э, Эй
            when (contentCodePoint) {
              'А'.code, 'а'.code -> {
                addPrefixSize = prefixCodePointSize
                addContentSize = contentCodePointSize
              }
              'Э'.code, 'э'.code -> {
                addPrefixSize = prefixCodePointSize
                addContentSize = contentCodePointSize
                if (nextContentCodePoint == 'Й'.code || nextContentCodePoint == 'й'.code) {
                  addContentSize += nextContentCodePointSize
                  if (nextPrefixCodePoint == 'I'.code || nextPrefixCodePoint == 'i'.code ||
                    nextPrefixCodePoint == 'Y'.code || nextPrefixCodePointSize == 'y'.code) {
                    addPrefixSize += nextPrefixCodePointSize
                  }
                }
              }
            }
          }
          'O'.code, 'o'.code -> {
            // O -> О, Оу
            // Oo -> У
            when (contentCodePoint) {
              'О'.code, 'о'.code -> {
                addPrefixSize = prefixCodePointSize
                addContentSize = contentCodePointSize
                if ((nextContentCodePoint == 'У'.code || nextContentCodePoint == 'у'.code) &&
                   !(nextPrefixCodePoint == 'U'.code || nextPrefixCodePoint == 'u'.code)) {
                  addContentSize += nextContentCodePointSize
                }
              }
              'У'.code, 'у'.code ->
                if (nextPrefixCodePoint == 'O'.code || nextPrefixCodePoint == 'o'.code) {
                  addPrefixSize = prefixCodePointSize + nextPrefixCodePointSize
                  addContentSize = contentCodePointSize
                }
            }
          }
          'X'.code, 'x'.code -> {
            // X -> Кс, Икс
            when (contentCodePoint) {
              'К'.code, 'к'.code ->
                if (nextContentCodePoint == 'С'.code || nextContentCodePoint == 'с'.code) {
                  addPrefixSize = prefixCodePointSize
                  addContentSize = contentCodePointSize + nextContentCodePointSize
                }
              'И'.code, 'и'.code -> {
                if (nextContentCodePoint == 'К'.code || nextContentCodePoint == 'к'.code) {
                  val afterNextContentCodePointIndex = nextContentCodePointIndex + nextContentCodePointSize
                  val afterNextContentCodePoint = if (afterNextContentCodePointIndex < end) content.codePointAt(afterNextContentCodePointIndex) else 0
                  if (afterNextContentCodePoint == 'С'.code || afterNextContentCodePoint == 'с'.code) {
                    addPrefixSize = prefixCodePointSize
                    addContentSize = contentCodePointSize + nextContentCodePointSize + Character.charCount(afterNextContentCodePoint)
                  }
                }
              }
            }
          }
          'E'.code, 'e'.code -> {
            when (contentCodePoint) {
              'Е'.code, 'е'.code,
              'Э'.code, 'э'.code -> {
                addPrefixSize = prefixCodePointSize
                addContentSize = contentCodePointSize
              }
              'И'.code, 'и'.code -> {
                addPrefixSize = prefixCodePointSize
                addContentSize = contentCodePointSize
                if ((nextPrefixCodePoint == 'E'.code || nextPrefixCodePoint == 'e'.code) && !(
                  nextContentCodePoint == 'Е'.code || nextContentCodePoint == 'е'.code ||
                  nextContentCodePoint == 'Э'.code || nextContentCodePoint == 'э'.code ||
                  nextContentCodePoint == 'И'.code || nextContentCodePoint == 'и'.code
                  )) {
                  addPrefixSize += nextPrefixCodePointSize
                }
              }
            }
          }

          'Y'.code, 'y'.code ->
            when (contentCodePoint) {
              'Й'.code, 'й'.code,
              'Ь'.code, 'ь'.code,
              'Ъ'.code, 'ъ'.code,
              'Ы'.code, 'ы'.code ->
                ok = true
              'Я'.code, 'я'.code ->
                if (nextPrefixCodePoint == 'A'.code || nextPrefixCodePoint == 'a'.code) {
                  addPrefixSize = prefixCodePointSize + nextPrefixCodePointSize
                  addContentSize = contentCodePointSize
                }
              'Ю'.code, 'ю'.code ->
                if (nextPrefixCodePoint == 'U'.code || nextPrefixCodePoint == 'u'.code) {
                  addPrefixSize = prefixCodePointSize + nextPrefixCodePointSize
                  addContentSize = contentCodePointSize
                }
              'Е'.code, 'е'.code ->
                if (nextPrefixCodePoint == 'E'.code || nextPrefixCodePoint == 'e'.code) {
                  addPrefixSize = prefixCodePointSize + nextPrefixCodePointSize
                  addContentSize = contentCodePointSize
                }
            }
          'I'.code, 'i'.code ->
            when (contentCodePoint) {
              'И'.code, 'и'.code ->
                ok = true
              'А'.code, 'а'.code ->
                if (nextContentCodePoint == 'Й'.code || nextContentCodePoint == 'й'.code) {
                  addPrefixSize = prefixCodePointSize
                  addContentSize = contentCodePointSize + nextContentCodePointSize
                }
              'Я'.code, 'я'.code ->
                if (nextPrefixCodePoint == 'A'.code || nextPrefixCodePoint == 'a'.code) {
                  addPrefixSize = prefixCodePointSize + nextPrefixCodePointSize
                  addContentSize = contentCodePointSize
                }
              'Ю'.code, 'ю'.code ->
                if (nextPrefixCodePoint == 'U'.code || nextPrefixCodePoint == 'u'.code) {
                  addPrefixSize = prefixCodePointSize + nextPrefixCodePointSize
                  addContentSize = contentCodePointSize
                }
              'Е'.code, 'е'.code ->
                if (nextPrefixCodePoint == 'E'.code || nextPrefixCodePoint == 'e'.code) {
                  addPrefixSize = prefixCodePointSize + nextPrefixCodePointSize
                  addContentSize = contentCodePointSize
                }
            }
          'Q'.code, 'q'.code ->
            when (contentCodePoint) {
              'К'.code, 'к'.code -> {
                addPrefixSize = prefixCodePointSize
                addContentSize = contentCodePointSize
                if ((nextContentCodePoint == 'Ь'.code || nextContentCodePoint == 'ь'.code) && !(
                  nextPrefixCodePoint == 'Y'.code || nextPrefixCodePoint == 'y'.code
                )) {
                  addContentSize += nextContentCodePointSize
                }
              }
            }
        }
      } else if (isCyrillicLetter(prefixCodePoint) && isLatinLatter(contentCodePoint)) {
        when (prefixCodePoint) {
          'Б'.code, 'б'.code ->
            ok = contentCodePoint == 'B'.code || contentCodePoint == 'b'.code
          'Г'.code, 'г'.code ->
            ok = contentCodePoint == 'G'.code || contentCodePoint == 'g'.code
          'Д'.code, 'д'.code ->
            ok = contentCodePoint == 'D'.code || contentCodePoint == 'd'.code
          'З'.code, 'з'.code ->
            ok = contentCodePoint == 'Z'.code || contentCodePoint == 'z'.code
          'Л'.code, 'л'.code ->
            ok = contentCodePoint == 'L'.code || contentCodePoint == 'l'.code
          'М'.code, 'м'.code ->
            ok = contentCodePoint == 'M'.code || contentCodePoint == 'm'.code
          'Н'.code, 'н'.code ->
            ok = contentCodePoint == 'N'.code || contentCodePoint == 'n'.code
          'О'.code, 'о'.code ->
            ok = contentCodePoint == 'O'.code || contentCodePoint == 'o'.code
          'П'.code, 'п'.code ->
            ok = contentCodePoint == 'P'.code || contentCodePoint == 'p'.code
          'Р'.code, 'р'.code ->
            ok = contentCodePoint == 'R'.code || contentCodePoint == 'r'.code
          'Т'.code, 'т'.code ->
            ok = contentCodePoint == 'T'.code || contentCodePoint == 't'.code
          'Х'.code, 'х'.code ->
            ok = contentCodePoint == 'H'.code || contentCodePoint == 'h'.code
          'Э'.code, 'э'.code ->
            ok = contentCodePoint == 'E'.code || contentCodePoint == 'e'.code
          'У'.code, 'у'.code ->
            ok = contentCodePoint == 'U'.code || contentCodePoint == 'u'.code
          'К'.code, 'к'.code ->
            when (contentCodePoint) {
              'K'.code, 'k'.code ->
                ok = true
              'C'.code, 'c'.code ->
                if ((nextContentCodePoint == 'K'.code || nextContentCodePoint == 'k'.code) && (nextPrefixCodePoint != 'К'.code && nextPrefixCodePoint != 'к'.code)) {
                  // К <-> Ck
                  addPrefixSize = prefixCodePointSize
                  addContentSize = contentCodePointSize + nextContentCodePointSize
                } else {
                  ok = true
                }
              'X'.code ->
                if (nextPrefixCodePoint == 'С'.code || nextPrefixCodePoint == 'c'.code) {
                  addPrefixSize = prefixCodePointSize + nextPrefixCodePointSize
                  addContentSize = contentCodePointSize
                }
            }
          'А'.code, 'а'.code ->
            // A, U
            when (contentCodePoint) {
              'A'.code, 'a'.code,
              'U'.code, 'u'.code ->
                ok = true
            }
          'В'.code, 'в'.code ->
            // V, W
            when (contentCodePoint) {
              'V'.code, 'v'.code,
              'W'.code, 'w'.code ->
                ok = true
            }
          'Е'.code, 'е'.code ->
            // E, Ye, Ie
            when (contentCodePoint) {
              'E'.code, 'e'.code ->
                ok = true
              'Y'.code, 'y'.code,
              'I'.code, 'i'.code ->
                if (nextContentCodePoint == 'E'.code || nextContentCodePoint == 'e'.code) {
                  addPrefixSize = prefixCodePointSize
                  addContentSize = contentCodePointSize + nextContentCodePointSize
                }
            }
          'Ё'.code, 'ё'.code ->
            // Yo, Io
            when (contentCodePoint) {
              'Y'.code, 'y'.code,
              'I'.code, 'i'.code ->
                if (nextContentCodePoint == 'O'.code || nextContentCodePoint == 'o'.code) {
                  addPrefixSize = prefixCodePointSize
                  addContentSize = contentCodePointSize + nextContentCodePointSize
                }
            }
          'Ю'.code, 'ю'.code ->
            // Yu, Iu
            when (contentCodePoint) {
              'Y'.code, 'y'.code,
              'I'.code, 'i'.code ->
                if (nextContentCodePoint == 'U'.code || nextContentCodePoint == 'u'.code) {
                  addPrefixSize = prefixCodePointSize
                  addContentSize = contentCodePointSize + nextContentCodePointSize
                }
            }
          'Я'.code, 'я'.code ->
            // Ya, Ia
            when (contentCodePoint) {
              'Y'.code, 'y'.code,
              'I'.code, 'i'.code ->
                if (nextContentCodePoint == 'A'.code || nextContentCodePoint == 'a'.code) {
                  addPrefixSize = prefixCodePointSize
                  addContentSize = contentCodePointSize + nextContentCodePointSize
                }
            }
          'Ж'.code, 'ж'.code ->
            // Zh, J
            when (contentCodePoint) {
              'J'.code, 'j'.code ->
                ok = true
              'Z'.code, 'z'.code ->
                if (nextContentCodePoint == 'H'.code || nextContentCodePoint == 'h'.code) {
                  addPrefixSize = prefixCodePointSize
                  addContentSize = contentCodePointSize + nextContentCodePointSize
                }
            }
          'И'.code, 'и'.code ->
            // I, E, Ee, X
            when (contentCodePoint) {
              'I'.code, 'i'.code ->
                ok = true
              'E'.code, 'e'.code -> {
                addPrefixSize = prefixCodePointSize
                addContentSize = contentCodePointSize
                if ((nextContentCodePoint == 'E'.code || nextContentCodePoint == 'e'.code) && !(
                  nextPrefixCodePoint == 'И'.code || nextPrefixCodePoint == 'и'.code
                )) {
                  addContentSize += nextContentCodePointSize
                }
              }
              'X'.code ->
                if (nextPrefixCodePoint == 'К'.code || nextPrefixCodePoint == 'к'.code) {
                  val afterNextPrefixCodePointIndex = nextPrefixCodePointIndex + nextPrefixCodePointSize
                  val afterNextPrefixCodePoint = if (afterNextPrefixCodePointIndex < prefixEnd) prefix.codePointAt(afterNextPrefixCodePointIndex) else 0
                  if (afterNextPrefixCodePoint == 'С'.code || afterNextPrefixCodePoint == 'с'.code) {
                    addPrefixSize = prefixCodePointSize + nextPrefixCodePointSize + Character.charCount(afterNextPrefixCodePoint)
                    addContentSize = contentCodePointSize
                  }
                }
            }
          'Й'.code, 'й'.code ->
            // Y, I
            when (contentCodePoint) {
              'Y'.code, 'y'.code,
              'I'.code, 'i'.code ->
                ok = true
            }
          'С'.code, 'с'.code ->
            // S, C
            when (contentCodePoint) {
              'S'.code, 's'.code,
              'C'.code, 'c'.code ->
                ok = true
            }
          'Ф'.code, 'ф'.code ->
            // F, Ph
            when (contentCodePoint) {
              'F'.code, 'f'.code ->
                ok = true
              'P'.code, 'p'.code ->
                if (nextContentCodePoint == 'H'.code || nextContentCodePoint == 'h'.code) {
                  addPrefixSize = prefixCodePointSize
                  addContentSize = contentCodePointSize + nextContentCodePointSize
                }
            }
          'Ц'.code, 'ц'.code ->
            // Ts, C
            when (contentCodePoint) {
              'C'.code, 'c'.code ->
                ok = true
              'T'.code, 't'.code ->
                if (nextContentCodePoint == 'S'.code || nextContentCodePoint == 's'.code) {
                  addPrefixSize = prefixCodePointSize
                  addContentSize = contentCodePointSize + nextContentCodePointSize
                }
            }
          'Ч'.code, 'ч'.code ->
            // Ch
            if ((contentCodePoint == 'C'.code || contentCodePoint == 'c'.code) && (nextContentCodePoint == 'H'.code || nextContentCodePoint == 'h'.code)) {
              addPrefixSize = prefixCodePointSize
              addContentSize = contentCodePointSize + nextContentCodePointSize
            }
          'Ш'.code, 'ш'.code ->
            // Sh
            if ((contentCodePoint == 'S'.code || contentCodePoint == 's'.code) && (nextContentCodePoint == 'H'.code || nextContentCodePoint == 'h'.code)) {
              addPrefixSize = prefixCodePointSize
              addContentSize = contentCodePointSize + nextContentCodePointSize
            }
          'Щ'.code, 'щ'.code ->
            // Sh, Sch
            if ((contentCodePoint == 'S'.code || contentCodePoint == 's'.code)) {
              if (nextContentCodePoint == 'H'.code || nextContentCodePoint == 'h'.code) {
                addPrefixSize = prefixCodePointSize
                addContentSize = contentCodePointSize + nextContentCodePointSize
              } else if (nextContentCodePoint == 'C'.code || nextContentCodePoint == 'c'.code) {
                val afterNextContentCodePointIndex = nextContentCodePointIndex + nextContentCodePointSize
                val afterNextContentCodePoint = if (afterNextContentCodePointIndex < end) content.codePointAt(afterNextContentCodePointIndex) else 0
                if (afterNextContentCodePoint == 'H'.code || afterNextContentCodePoint == 'h'.code) {
                  addPrefixSize = prefixCodePointSize
                  addContentSize = contentCodePointSize + nextContentCodePointSize + Character.charCount(afterNextContentCodePoint)
                }
              }
            }
          'Ъ'.code, 'ъ'.code,
          'Ы'.code, 'ы'.code,
          'Ь'.code, 'ь'.code ->
            ok = contentCodePoint == 'Y'.code || contentCodePoint == 'y'.code
        }
      }

      if (addContentSize == 0 && addPrefixSize == 0) {
        if (ok) {
          addPrefixSize = prefixCodePointSize
          addContentSize = contentCodePointSize
        } else {
          break
        }
      }

      prefixLength += addPrefixSize
      contentLength += addContentSize
    }

    // Force ignore lookup result if only separators were found
    if (contentLength - contentSeparatorLength > 0 && prefixLength - prefixSeparatorLength > 0) {
      return PrefixResult(contentLength, prefixLength)
    }
    return null
  }
}
