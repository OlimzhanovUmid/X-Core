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
 * File created on 05/04/2015 at 08:47
 */

package me.vkryl.core.util

import me.vkryl.core.UTF_8
import me.vkryl.core.isEmpty
import java.io.IOException
import java.io.RandomAccessFile
import java.util.Arrays
import java.util.zip.CRC32

class Blob {
  private var index = 0
  private var data: ByteArray? = null

  private var crc32: CRC32? = null

  constructor ()

  constructor (size: Int) {
    data = ByteArray(size)
  }

  constructor (source: ByteArray) {
    this.data = source
  }

  fun reset (size: Int) {
    index = 0
    data = ByteArray(size)
  }

  fun reset (source: ByteArray) {
    index = 0
    data = source
  }

  fun reset (source: Blob) {
    index = 0
    data = source.data
  }

  fun destroy () {
    index = 0
    data = null
  }

  fun seekToStart () {
    index = 0
  }

  fun trim () {
    val d = data!!
    if (index != d.size) {
      data = Arrays.copyOf(d, index)
    }
  }

  fun toByteArray (): ByteArray {
    trim()
    return data!!
  }

  fun size (): Int = data?.size ?: 0

  fun remaining (): Int = size() - index

  /* Public utils */

  fun ensureCapacity (more: Int) {
    val d = data
    if (d == null) {
      data = ByteArray(more)
    } else if (index + more > d.size) {
      data = Arrays.copyOf(d, index + more)
    }
  }

  fun checkCapacity (more: Int) {
    val d = data ?: throw RuntimeException("Blob.data == null")
    if (index + more > d.size) {
      throw RuntimeException("Blob.data.length < index + more")
    }
  }

  /* Private utils */

  private fun arrange (capacity: Int) {
    val d = data
    if (d == null) {
      data = ByteArray(capacity)
    } else if (index + capacity > d.size) {
      data = Arrays.copyOf(d, index + capacity)
    }
  }

  /* Input methods */

  fun writeByte (i: Byte) {
    arrange(1)
    data!![index] = i
    index++
  }

  fun writeBoolean (i: Boolean): Boolean {
    writeByte((if (i) 1 else 0).toByte())
    return i
  }

  fun writeRaw (i: ByteArray) {
    arrange(i.size)
    for (j in i) {
      data!![index] = j
      index++
    }
  }

  fun writeRaw (i: ByteArray, x: Int) {
    arrange(x)
    for (j in 0 until x) {
      data!![index] = i[j]
      index++
    }
  }

  fun writeInt16 (i: Int) {
    arrange(2)
    data!![index] = ((i shr 8) and 0xff).toByte()
    index++
    data!![index] = (i and 0xff).toByte()
    index++
  }

  fun writeInt (i: Int) {
    arrange(4)
    writeInt(data!!, index, i)
    index += 4
  }

  fun writeFloat (i: Float) {
    writeInt(java.lang.Float.floatToIntBits(i))
  }

  fun writeVarint (i: Int) {
    var v = i
    arrange(sizeOf(v))
    while ((v and 0xffffff80.toInt()) != 0) {
      data!![index] = ((v and 0x7f) or 0x80).toByte()
      index++
      v = v ushr 7
    }
    data!![index] = (v and 0x7f).toByte()
    index++
  }

  fun writeVarLong (i: Long) {
    arrange(sizeOf(i))
    var v = encodeZigZag64(i)
    while (true) {
      if ((v and 0x7FL.inv()) == 0L) {
        data!![index++] = v.toByte()
        return
      } else {
        data!![index++] = ((v.toInt() and 0x7F) or 0x80).toByte()
        v = v ushr 7
      }
    }
  }

  fun writeLong (i: Long) {
    arrange(8)
    writeLong(data!!, index, i)
    index += 8
  }

  fun writeDouble (i: Double) {
    writeLong(java.lang.Double.doubleToLongBits(i))
  }

  fun writeByteArray (i: ByteArray) {
    arrange(sizeOf(i.size) + i.size)
    writeVarint(i.size)
    for (j in i) {
      data!![index] = j
      index++
    }
  }

  fun writeIntArray (i: IntArray) {
    arrange(sizeOf(i.size) + i.size * 4)
    writeVarint(i.size)
    for (j in i) {
      writeInt(j)
    }
  }

  fun writeLongArray (i: LongArray) {
    arrange(sizeOf(i.size) + i.size * 8)
    writeVarint(i.size)
    for (j in i) {
      writeLong(j)
    }
  }

  fun writeString (i: String) {
    val rawString = i.toByteArray(UTF_8)
    writeByteArray(rawString)
  }

  /* Output methods */

  fun readByte (): Byte {
    checkCapacity(1)
    return data!![index++]
  }

  fun readBoolean (): Boolean = readByte().toInt() == 1

  fun readRaw (): ByteArray {
    val d = data!!
    if (index == 0)
      return d
    checkCapacity(d.size - index)
    val i = Arrays.copyOfRange(d, index, d.size)
    index = d.size
    return i
  }

  fun readRaw (size: Int): ByteArray {
    checkCapacity(size)
    val i = Arrays.copyOfRange(data!!, index, index + size)
    index += size
    return i
  }

  fun readInt16 (): Int {
    checkCapacity(2)
    return ((0xff and data!![index++].toInt()) shl 8) or (0xff and data!![index++].toInt())
  }

  fun readInt (): Int {
    checkCapacity(4)
    return ((0xff and data!![index++].toInt()) shl 24) or ((0xff and data!![index++].toInt()) shl 16) or
      ((0xff and data!![index++].toInt()) shl 8) or (0xff and data!![index++].toInt())
  }

  fun readFloat (): Float = java.lang.Float.intBitsToFloat(readInt())

  fun readVarint (): Int {
    var value = 0
    var i = 0
    var b: Int
    while ((data!![index++].toInt().also { b = it } and 0x80) != 0) {
      value = value or ((b and 0x7F) shl i)
      i += 7
      if (i > 35)
        throw RuntimeException("varint read failed")
    }
    return value or (b shl i)
  }

  fun readVarLong (): Long {
    var shift = 0
    var result: Long = 0
    while (shift < 64) {
      val b = data!![index++]
      result = result or ((b.toLong() and 0x7F) shl shift)
      if ((b.toInt() and 0x80) == 0)
        return decodeZigZag64(result)
      shift += 7
    }
    throw RuntimeException("varlong read failed")
  }

  fun readLong (): Long {
    checkCapacity(8)
    var value: Long = 0
    for (i in 0 until 8) {
      value = (value shl 8) + (data!![index++].toInt() and 0xff)
    }
    return value
  }

  fun readDouble (): Double = java.lang.Double.longBitsToDouble(readLong())

  /**
   * Skips byte array without allocating any buffer
   */
  fun skipByteArray () {
    val length = readVarint()
    checkCapacity(length)
    index += length
  }

  fun readByteArray (): ByteArray {
    val length = readVarint()
    checkCapacity(length)
    val i = ByteArray(length)
    for (j in i.indices) {
      i[j] = data!![index++]
    }
    return i
  }

  fun readIntArray (): IntArray {
    val length = readVarint()
    checkCapacity(4 * length)
    val i = IntArray(length)
    checkCapacity(4 * i.size)
    for (j in i.indices) {
      i[j] = readInt()
    }
    return i
  }

  fun readLongArray (): LongArray {
    val length = readVarint()
    checkCapacity(8 * length)
    val i = LongArray(length)
    checkCapacity(8 * i.size)
    for (j in i.indices) {
      i[j] = readLong()
    }
    return i
  }

  fun readString (): String = String(readByteArray(), UTF_8)

  /**
   * Skips string without allocating buffer
   */
  fun skipString () {
    skipByteArray()
  }

  fun crc32 (): Long {
    val c = crc32 ?: CRC32().also { crc32 = it }
    c.reset()
    c.update(data!!)
    return c.value
  }

  companion object {
    @JvmStatic
    fun writeInt (data: ByteArray, index: Int, i: Int) {
      var idx = index
      data[idx] = ((i shr 24) and 0xff).toByte()
      idx++
      data[idx] = ((i shr 16) and 0xff).toByte()
      idx++
      data[idx] = ((i shr 8) and 0xff).toByte()
      idx++
      data[idx] = (i and 0xff).toByte()
    }

    @JvmStatic
    fun writeFloat (data: ByteArray, index: Int, i: Float) {
      writeInt(data, index, java.lang.Float.floatToIntBits(i))
    }

    @JvmStatic
    @Throws(IOException::class)
    fun writeVarint (file: RandomAccessFile, i: Int) {
      var v = i
      while ((v and 0xffffff80.toInt()) != 0) {
        file.write((v and 0x7f) or 0x80)
        v = v ushr 7
      }
      file.write(v and 0x7f)
    }

    @JvmStatic
    fun writeLong (data: ByteArray, index: Int, i: Long) {
      var idx = index
      data[idx] = ((i ushr 56) and 0xff).toByte()
      idx++
      data[idx] = ((i ushr 48) and 0xff).toByte()
      idx++
      data[idx] = ((i ushr 40) and 0xff).toByte()
      idx++
      data[idx] = ((i ushr 32) and 0xff).toByte()
      idx++
      data[idx] = ((i ushr 24) and 0xff).toByte()
      idx++
      data[idx] = ((i ushr 16) and 0xff).toByte()
      idx++
      data[idx] = ((i ushr 8) and 0xff).toByte()
      idx++
      data[idx] = (i and 0xff).toByte()
    }

    @JvmStatic
    fun writeDouble (data: ByteArray, index: Int, i: Double) {
      writeLong(data, index, java.lang.Double.doubleToLongBits(i))
    }

    @JvmStatic
    @Throws(IOException::class)
    fun readByte (file: RandomAccessFile): Byte = file.read().toByte()

    @JvmStatic
    @Throws(IOException::class)
    fun readVarint (file: RandomAccessFile): Int {
      var value = 0
      var i = 0
      var b: Int
      while ((file.read().also { b = it } and 0x80) != 0) {
        value = value or ((b and 0x7F) shl i)
        i += 7
        if (i > 35)
          throw RuntimeException("varint read failed")
      }
      return value or (b shl i)
    }

    @JvmStatic
    fun readLong (data: ByteArray, index: Int): Long {
      var idx = index
      if (data.size - idx < 8)
        throw IllegalArgumentException()
      var value: Long = 0
      for (i in 0 until 8) {
        value = (value shl 8) + (data[idx++].toInt() and 0xff)
      }
      return value
    }

    @JvmStatic
    fun readDouble (data: ByteArray, index: Int): Double = java.lang.Double.longBitsToDouble(readLong(data, index))

    @JvmStatic
    fun readInt (data: ByteArray, index: Int): Int {
      var idx = index
      if (data.size - idx < 4)
        throw IllegalArgumentException()
      return ((0xff and data[idx++].toInt()) shl 24) or ((0xff and data[idx++].toInt()) shl 16) or
        ((0xff and data[idx++].toInt()) shl 8) or (0xff and data[idx++].toInt())
    }

    @JvmStatic
    fun readFloat (data: ByteArray, index: Int): Float = java.lang.Float.intBitsToFloat(readInt(data, index))

    @JvmStatic
    @Throws(IOException::class)
    fun readByteArray (file: RandomAccessFile): ByteArray {
      val length = readVarint(file)
      val i = ByteArray(length)
      file.read(i, 0, i.size)
      return i
    }

    @JvmStatic
    @Throws(IOException::class)
    fun readString (r: RandomAccessFile): String = String(readByteArray(r), UTF_8)

    private fun decodeZigZag64 (n: Long): Long = (n ushr 1) xor -(n and 1)

    private fun encodeZigZag64 (n: Long): Long = (n shl 1) xor (n shr 63)

    /* Public utils */

    @JvmStatic
    fun sizeOf (i: Long): Int {
      var v = encodeZigZag64(i)
      var size = 0
      while (true) {
        if ((v and 0x7FL.inv()) == 0L) {
          return ++size
        } else {
          size++
          v = v ushr 7
        }
      }
    }

    @JvmStatic
    fun sizeOf (i: Int): Int {
      var v = i
      var size = 1
      while ((v and 0xffffff80.toInt()) != 0) {
        size++
        v = v ushr 7
      }
      return size
    }

    @JvmStatic
    fun sizeOf (v: ByteArray): Int = sizeOf(v.size) + v.size

    @JvmStatic
    fun sizeOf (str: String?, allowEmpty: Boolean): Int {
      return if (isEmpty(str)) {
        if (allowEmpty) sizeOf(0) else 0
      } else {
        sizeOf(str!!.length) + str.length // TODO calculate better
      }
    }

    @JvmStatic
    fun sizeOf (v: IntArray): Int = sizeOf(v.size) + 4 * v.size

    @JvmStatic
    fun sizeOf (v: LongArray): Int = sizeOf(v.size) + 8 * v.size
  }
}
