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
 * File created on 11/03/2017
 */

package me.vkryl.core

object CurrencyUtils {
  const val FLAG_SYMBOL_LEFT = 1
  const val FLAG_SPACE_BETWEEN = 1 shl 1

  class Currency (
    @JvmField val symbol: String,
    @JvmField val shortSymbol: String?,
    @JvmField val iconSymbol: String?,
    @JvmField val thousandSeparator: String,
    @JvmField val decimalSeparator: String,
    @JvmField val exp: Int,
    @JvmField val flags: Int
  )

  @JvmField val MAP: HashMap<String, Currency> = generateMap()
  @JvmField val DEFAULT_CURRENCY = Currency("$", null, null, ",", ".", 2, FLAG_SYMBOL_LEFT)

  private fun generateMap (): HashMap<String, Currency> {
    val map = HashMap<String, Currency>()

    map["AED"] = Currency("AED", "د.إ.‏", null, ",", ".", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["AFN"] = Currency("AFN", "؋", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["ALL"] = Currency("ALL", "Lek", null, ".", ",", 2, 0)
    map["AMD"] = Currency("AMD", "դր.", null, ",", ".", 2, FLAG_SPACE_BETWEEN)
    map["ARS"] = Currency("ARS", "$", null, ".", ",", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["AUD"] = Currency("AU$", "$", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["AZN"] = Currency("AZN", "ман.", null, " ", ",", 2, FLAG_SPACE_BETWEEN)
    map["BAM"] = Currency("BAM", "KM", null, ".", ",", 2, FLAG_SPACE_BETWEEN)
    map["BDT"] = Currency("BDT", "৳", null, ",", ".", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["BGN"] = Currency("BGN", "лв.", null, " ", ",", 2, FLAG_SPACE_BETWEEN)
    map["BND"] = Currency("BND", "$", null, ".", ",", 2, FLAG_SYMBOL_LEFT)
    map["BOB"] = Currency("BOB", "Bs", null, ".", ",", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["BRL"] = Currency("R$", "R$", null, ".", ",", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["CAD"] = Currency("CA$", "$", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["CHF"] = Currency("CHF", "CHF", null, "'", ".", 2, FLAG_SPACE_BETWEEN)
    map["CLP"] = Currency("CLP", "$", null, ".", ",", 0, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["CNY"] = Currency("CN¥", "CN¥", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["COP"] = Currency("COP", "$", null, ".", ",", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["CRC"] = Currency("CRC", "₡", null, ".", ",", 2, FLAG_SYMBOL_LEFT)
    map["CZK"] = Currency("CZK", "Kč", null, " ", ",", 2, FLAG_SPACE_BETWEEN)
    map["DKK"] = Currency("DKK", "kr", null, "", ",", 2, FLAG_SPACE_BETWEEN)
    map["DOP"] = Currency("DOP", "$", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["DZD"] = Currency("DZD", "د.ج.‏", null, ",", ".", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["EGP"] = Currency("EGP", "ج.م.‏", null, ",", ".", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["EUR"] = Currency("€", "€", null, " ", ",", 2, FLAG_SPACE_BETWEEN)
    map["GBP"] = Currency("£", "£", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["GEL"] = Currency("GEL", "GEL", null, " ", ",", 2, FLAG_SPACE_BETWEEN)
    map["GTQ"] = Currency("GTQ", "Q", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["HKD"] = Currency("HK$", "$", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["HNL"] = Currency("HNL", "L", null, ",", ".", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["HRK"] = Currency("HRK", "kn", null, ".", ",", 2, FLAG_SPACE_BETWEEN)
    map["HUF"] = Currency("HUF", "Ft", null, " ", ",", 2, FLAG_SPACE_BETWEEN)
    map["IDR"] = Currency("IDR", "Rp", null, ".", ",", 2, FLAG_SYMBOL_LEFT)
    map["ILS"] = Currency("₪", "₪", null, ",", ".", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["INR"] = Currency("₹", "₹", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["ISK"] = Currency("ISK", "kr", null, ".", ",", 0, FLAG_SPACE_BETWEEN)
    map["JMD"] = Currency("JMD", "$", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["JPY"] = Currency("¥", "￥", "¥", ",", ".", 0, FLAG_SYMBOL_LEFT)
    map["KES"] = Currency("KES", "Ksh", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["KGS"] = Currency("KGS", "KGS", null, " ", "-", 2, FLAG_SPACE_BETWEEN)
    map["KRW"] = Currency("₩", "₩", null, ",", ".", 0, FLAG_SYMBOL_LEFT)
    map["KZT"] = Currency("KZT", "₸", null, " ", "-", 2, FLAG_SYMBOL_LEFT)
    map["LBP"] = Currency("LBP", "ل.ل.‏", "£", ",", ".", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["LKR"] = Currency("LKR", "රු.", "₨", ",", ".", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["MAD"] = Currency("MAD", "د.م.‏", null, ",", ".", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["MDL"] = Currency("MDL", "MDL", null, ",", ".", 2, FLAG_SPACE_BETWEEN)
    map["MNT"] = Currency("MNT", "MNT", null, " ", ",", 2, FLAG_SYMBOL_LEFT)
    map["MUR"] = Currency("MUR", "MUR", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["MVR"] = Currency("MVR", "MVR", null, ",", ".", 2, FLAG_SPACE_BETWEEN)
    map["MXN"] = Currency("MX$", "$", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["MYR"] = Currency("MYR", "RM", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["MZN"] = Currency("MZN", "MTn", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["NGN"] = Currency("NGN", "₦", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["NIO"] = Currency("NIO", "C$", null, ",", ".", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["NOK"] = Currency("NOK", "kr", null, " ", ",", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["NPR"] = Currency("NPR", "नेरू", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["NZD"] = Currency("NZ$", "$", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["PAB"] = Currency("PAB", "B/.", null, ",", ".", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["PEN"] = Currency("PEN", "S/.", null, ",", ".", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["PHP"] = Currency("PHP", "₱", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["PKR"] = Currency("PKR", "₨", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["PLN"] = Currency("PLN", "zł", null, " ", ",", 2, FLAG_SPACE_BETWEEN)
    map["PYG"] = Currency("PYG", "₲", null, ".", ",", 0, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["QAR"] = Currency("QAR", "ر.ق.‏", null, ",", ".", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["RON"] = Currency("RON", "RON", null, ".", ",", 2, FLAG_SPACE_BETWEEN)
    map["RSD"] = Currency("RSD", "дин.", null, ".", ",", 2, FLAG_SPACE_BETWEEN)
    map["RUB"] = Currency("RUB", "₽", null, " ", ",", 2, FLAG_SPACE_BETWEEN)
    map["SAR"] = Currency("SAR", "ر.س.‏", "﷼", ",", ".", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["SEK"] = Currency("SEK", "kr", null, ".", ",", 2, FLAG_SPACE_BETWEEN)
    map["SGD"] = Currency("SGD", "$", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["THB"] = Currency("฿", "฿", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["TJS"] = Currency("TJS", "TJS", null, " ", ";", 2, FLAG_SPACE_BETWEEN)
    map["TRY"] = Currency("TRY", "TL", null, ".", ",", 2, FLAG_SPACE_BETWEEN)
    map["TTD"] = Currency("TTD", "$", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["TWD"] = Currency("NT$", "NT$", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["TZS"] = Currency("TZS", "TSh", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["UAH"] = Currency("UAH", "₴", null, " ", ",", 2, 0)
    map["UGX"] = Currency("UGX", "USh", null, ",", ".", 0, FLAG_SYMBOL_LEFT)
    map["USD"] = Currency("$", "$", null, ",", ".", 2, FLAG_SYMBOL_LEFT)
    map["UYU"] = Currency("UYU", "$", null, ".", ",", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["UZS"] = Currency("UZS", "UZS", null, " ", ",", 2, FLAG_SPACE_BETWEEN)
    map["VND"] = Currency("₫", "₫", null, ".", ",", 0, FLAG_SPACE_BETWEEN)
    map["YER"] = Currency("YER", "ر.ي.‏", "﷼", ",", ".", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)
    map["ZAR"] = Currency("ZAR", "R", null, ",", ".", 2, FLAG_SYMBOL_LEFT or FLAG_SPACE_BETWEEN)

    return map
  }

  @JvmStatic
  fun getCurrency (currency: String?): Currency {
    if (!isEmpty(currency)) {
      val data = MAP[currency]
      if (data != null) {
        return data
      }
    }
    return DEFAULT_CURRENCY
  }

  @JvmStatic
  fun getCurrencyChar (currency: String?): String? {
    if (isEmpty(currency)) {
      return currency
    }
    val data = getCurrency(currency)
    return if (isEmpty(data.iconSymbol)) data.shortSymbol else data.iconSymbol
  }

  @JvmStatic
  fun buildAmount (currency: String?, amount: Long): String {
    var amount = amount
    val data = getCurrency(currency)

    val b = StringBuilder()
    val symbol = if (isEmpty(data.iconSymbol)) data.shortSymbol else data.iconSymbol

    if ((data.flags and FLAG_SYMBOL_LEFT) != 0) {
      b.append(symbol)
      if ((data.flags and FLAG_SPACE_BETWEEN) != 0) {
        b.append(' ')
      }
    }

    var decimal: Long = -1
    var exp: Long = -1

    if (data.exp != 0) {
      exp = Math.pow(10.0, data.exp.toDouble()).toLong()
      decimal = amount % exp
      amount /= exp
    }

    if (amount == 0L) {
      b.append('0')
    } else {
      val i = b.length
      var first = true
      while (amount > 0) {
        val remain = amount % 1000
        if (first) {
          first = false
        } else {
          b.insert(i, data.thousandSeparator)
        }
        amount /= 1000
        b.insert(i, remain)
        if (amount > 0 && remain < 100) {
          b.insert(i, '0')
          if (remain < 10) {
            b.insert(i, '0')
          }
        }
      }
      if (decimal != -1L && decimal != 0L) {
        b.append(data.decimalSeparator)
        val j = b.length
        b.append(decimal)
        exp /= 10
        while ((exp / 10).also { exp = it } != 0L) {
          if (decimal < exp) {
            b.insert(j, '0')
          }
        }
      }
    }

    if ((data.flags and FLAG_SYMBOL_LEFT) == 0) {
      if ((data.flags and FLAG_SPACE_BETWEEN) != 0) {
        b.append(' ')
      }
      b.append(symbol)
    }

    return b.toString()
  }
}
