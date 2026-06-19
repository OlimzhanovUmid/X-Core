/*
 * Copyright 2011 Fabian Barney
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package me.vkryl.core.unit

/**
 * @author Fabian Barney
 */
enum class ByteUnit {
  /** Byte (B) — 1 Byte */
  BYTE {
    override fun toBytes (size: Double): Long = size.toLong()
    override fun convert (size: Double, unit: ByteUnit): Double = unit.toBytes(size).toDouble()
  },
  /** Kibibyte (KiB) — 2^10 Byte */
  KIB {
    override fun toBytes (size: Double): Long = safeMulti(size, C_KIB).toLong()
    override fun convert (size: Double, unit: ByteUnit): Double = unit.toKiB(size)
  },
  /** Mebibyte (MiB) — 2^20 Byte */
  MIB {
    override fun toBytes (size: Double): Long = safeMulti(size, C_MIB).toLong()
    override fun convert (size: Double, unit: ByteUnit): Double = unit.toMiB(size)
  },
  /** Gibibyte (GiB) — 2^30 Byte */
  GIB {
    override fun toBytes (size: Double): Long = safeMulti(size, C_GIB).toLong()
    override fun convert (size: Double, unit: ByteUnit): Double = unit.toGiB(size)
  },
  /** Tebibyte (TiB) — 2^40 Byte */
  TIB {
    override fun toBytes (size: Double): Long = safeMulti(size, C_TIB).toLong()
    override fun convert (size: Double, unit: ByteUnit): Double = unit.toTiB(size)
  },
  /** Pebibyte (PiB) — 2^50 Byte */
  PIB {
    override fun toBytes (size: Double): Long = safeMulti(size, C_PIB).toLong()
    override fun convert (size: Double, unit: ByteUnit): Double = unit.toPiB(size)
  },
  /** Kilobyte (kB) — 10^3 Byte */
  KB {
    override fun toBytes (size: Double): Long = safeMulti(size, C_KB).toLong()
    override fun convert (size: Double, u: ByteUnit): Double = u.toKB(size)
  },
  /** Megabyte (MB) — 10^6 Byte */
  MB {
    override fun toBytes (size: Double): Long = safeMulti(size, C_MB).toLong()
    override fun convert (size: Double, u: ByteUnit): Double = u.toMB(size)
  },
  /** Gigabyte (GB) — 10^9 Byte */
  GB {
    override fun toBytes (size: Double): Long = safeMulti(size, C_GB).toLong()
    override fun convert (size: Double, u: ByteUnit): Double = u.toGB(size)
  },
  /** Terabyte (TB) — 10^12 Byte */
  TB {
    override fun toBytes (size: Double): Long = safeMulti(size, C_TB).toLong()
    override fun convert (size: Double, u: ByteUnit): Double = u.toTB(size)
  },
  /** Petabyte (PB) — 10^15 Byte */
  PB {
    override fun toBytes (size: Double): Long = safeMulti(size, C_PB).toLong()
    override fun convert (size: Double, u: ByteUnit): Double = u.toPB(size)
  };

  abstract fun toBytes (d: Double): Long

  fun toKiB (d: Double): Double = toBytes(d) / C_KIB
  fun toMiB (d: Double): Double = toBytes(d) / C_MIB
  fun toGiB (d: Double): Double = toBytes(d) / C_GIB
  fun toTiB (d: Double): Double = toBytes(d) / C_TIB
  fun toPiB (d: Double): Double = toBytes(d) / C_PIB

  fun toKB (d: Double): Double = toBytes(d) / C_KB
  fun toMB (d: Double): Double = toBytes(d) / C_MB
  fun toGB (d: Double): Double = toBytes(d) / C_GB
  fun toTB (d: Double): Double = toBytes(d) / C_TB
  fun toPB (d: Double): Double = toBytes(d) / C_PB

  abstract fun convert (d: Double, u: ByteUnit): Double

  fun convert (d: Double, u: BitUnit): Double = convert(d, u, Byte.SIZE_BITS)

  fun convert (d: Double, u: BitUnit, wordSize: Int): Double {
    val bytes = u.toBits(d) / wordSize
    return convert(bytes, BYTE)
  }

  /*
   * Komfort-Methoden für Cross-Konvertierung
   */
  fun toBits (size: Double): Double = BitUnit.BIT.convert(size, this)
  fun toBits (size: Double, wordSize: Int): Double = BitUnit.BIT.convert(size, this, wordSize)

  fun toKibit (size: Double): Double = BitUnit.KIBIT.convert(size, this)
  fun toMibit (size: Double): Double = BitUnit.MIBIT.convert(size, this)
  fun toGibit (size: Double): Double = BitUnit.GIBIT.convert(size, this)
  fun toTibit (size: Double): Double = BitUnit.TIBIT.convert(size, this)
  fun toPibit (size: Double): Double = BitUnit.PIBIT.convert(size, this)

  fun toKibit (size: Double, wordSize: Int): Double = BitUnit.KIBIT.convert(size, this, wordSize)
  fun toMibit (size: Double, wordSize: Int): Double = BitUnit.MIBIT.convert(size, this, wordSize)
  fun toGibit (size: Double, wordSize: Int): Double = BitUnit.GIBIT.convert(size, this, wordSize)
  fun toTibit (size: Double, wordSize: Int): Double = BitUnit.TIBIT.convert(size, this, wordSize)
  fun toPibit (size: Double, wordSize: Int): Double = BitUnit.PIBIT.convert(size, this, wordSize)

  fun toKbit (size: Double): Double = BitUnit.KBIT.convert(size, this)
  fun toMbit (size: Double): Double = BitUnit.MBIT.convert(size, this)
  fun toGbit (size: Double): Double = BitUnit.GBIT.convert(size, this)
  fun toTbit (size: Double): Double = BitUnit.TBIT.convert(size, this)
  fun toPbit (size: Double): Double = BitUnit.PBIT.convert(size, this)

  fun toKbit (size: Double, wordSize: Int): Double = BitUnit.KBIT.convert(size, this, wordSize)
  fun toMbit (size: Double, wordSize: Int): Double = BitUnit.MBIT.convert(size, this, wordSize)
  fun toGbit (size: Double, wordSize: Int): Double = BitUnit.GBIT.convert(size, this, wordSize)
  fun toTbit (size: Double, wordSize: Int): Double = BitUnit.TBIT.convert(size, this, wordSize)
  fun toPbit (size: Double, wordSize: Int): Double = BitUnit.PBIT.convert(size, this, wordSize)

  companion object {
    internal val C_KIB = Math.pow(2.0, 10.0)
    internal val C_MIB = Math.pow(2.0, 20.0)
    internal val C_GIB = Math.pow(2.0, 30.0)
    internal val C_TIB = Math.pow(2.0, 40.0)
    internal val C_PIB = Math.pow(2.0, 50.0)

    internal val C_KB = Math.pow(10.0, 3.0)
    internal val C_MB = Math.pow(10.0, 6.0)
    internal val C_GB = Math.pow(10.0, 9.0)
    internal val C_TB = Math.pow(10.0, 12.0)
    internal val C_PB = Math.pow(10.0, 15.0)

    private const val MAX = Double.MAX_VALUE

    internal fun safeMulti (d: Double, multi: Double): Double {
      val limit = MAX / multi
      if (d > limit) {
        return Double.MAX_VALUE
      }
      if (d < -limit) {
        return Double.MIN_VALUE
      }
      return d * multi
    }
  }
}
