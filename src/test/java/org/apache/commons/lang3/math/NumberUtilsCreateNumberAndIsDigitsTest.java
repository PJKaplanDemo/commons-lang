/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.apache.commons.lang3.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.math.BigInteger;

import org.apache.commons.lang3.AbstractLangTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Unit tests for {@link NumberUtils#createNumber(String)} and {@link NumberUtils#isDigits(String)},
 * focusing on edge cases.
 */
class NumberUtilsCreateNumberAndIsDigitsTest extends AbstractLangTest {

    // -----------------------------------------------------------------------
    // createNumber - null and blank inputs
    // -----------------------------------------------------------------------

    @Test
    void testCreateNumber_nullReturnsNull() {
        assertNull(NumberUtils.createNumber(null));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "  ", "\t", "\n", "\r\n", " \t\n"})
    void testCreateNumber_blankStringThrows(final String input) {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber(input));
    }

    // -----------------------------------------------------------------------
    // createNumber - integer parsing
    // -----------------------------------------------------------------------

    @Test
    void testCreateNumber_simpleInteger() {
        assertEquals(Integer.valueOf(0), NumberUtils.createNumber("0"));
        assertEquals(Integer.valueOf(1), NumberUtils.createNumber("1"));
        assertEquals(Integer.valueOf(-1), NumberUtils.createNumber("-1"));
        assertEquals(Integer.valueOf(42), NumberUtils.createNumber("42"));
    }

    @Test
    void testCreateNumber_integerMaxAndMinBoundaries() {
        assertEquals(Integer.valueOf(Integer.MAX_VALUE), NumberUtils.createNumber(String.valueOf(Integer.MAX_VALUE)));
        assertEquals(Integer.valueOf(Integer.MIN_VALUE), NumberUtils.createNumber(String.valueOf(Integer.MIN_VALUE)));
    }

    @Test
    void testCreateNumber_overflowIntegerToLong() {
        final long aboveIntMax = (long) Integer.MAX_VALUE + 1;
        assertEquals(Long.valueOf(aboveIntMax), NumberUtils.createNumber(String.valueOf(aboveIntMax)));
        final long belowIntMin = (long) Integer.MIN_VALUE - 1;
        assertEquals(Long.valueOf(belowIntMin), NumberUtils.createNumber(String.valueOf(belowIntMin)));
    }

    @Test
    void testCreateNumber_longMaxAndMinBoundaries() {
        assertEquals(Long.valueOf(Long.MAX_VALUE), NumberUtils.createNumber(String.valueOf(Long.MAX_VALUE)));
        assertEquals(Long.valueOf(Long.MIN_VALUE), NumberUtils.createNumber(String.valueOf(Long.MIN_VALUE)));
    }

    @Test
    void testCreateNumber_overflowLongToBigInteger() {
        final BigInteger aboveLongMax = BigInteger.valueOf(Long.MAX_VALUE).add(BigInteger.ONE);
        assertEquals(aboveLongMax, NumberUtils.createNumber(aboveLongMax.toString()));
        final BigInteger belowLongMin = BigInteger.valueOf(Long.MIN_VALUE).subtract(BigInteger.ONE);
        assertEquals(belowLongMin, NumberUtils.createNumber(belowLongMin.toString()));
    }

    // -----------------------------------------------------------------------
    // createNumber - Long suffix 'L' / 'l'
    // -----------------------------------------------------------------------

    @Test
    void testCreateNumber_longSuffixLowerCase() {
        assertEquals(Long.valueOf(100), NumberUtils.createNumber("100l"));
    }

    @Test
    void testCreateNumber_longSuffixUpperCase() {
        assertEquals(Long.valueOf(100), NumberUtils.createNumber("100L"));
    }

    @Test
    void testCreateNumber_longSuffixZero() {
        assertEquals(Long.valueOf(0), NumberUtils.createNumber("0L"));
        assertEquals(Long.valueOf(0), NumberUtils.createNumber("-0L"));
    }

    @Test
    void testCreateNumber_longSuffixNegative() {
        assertEquals(Long.valueOf(-999), NumberUtils.createNumber("-999L"));
    }

    @Test
    void testCreateNumber_longSuffixOverflowToBigInteger() {
        final String bigNum = "12345678901234567890";
        assertInstanceOf(BigInteger.class, NumberUtils.createNumber(bigNum + "L"));
        assertEquals(new BigInteger(bigNum), NumberUtils.createNumber(bigNum + "L"));
    }

    @Test
    void testCreateNumber_longSuffixWithDecimalThrows() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("1.0L"));
    }

    @Test
    void testCreateNumber_longSuffixWithExponentThrows() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("1E2L"));
    }

    // -----------------------------------------------------------------------
    // createNumber - Float suffix 'F' / 'f'
    // -----------------------------------------------------------------------

    @Test
    void testCreateNumber_floatSuffix() {
        assertEquals(Float.valueOf("1234.5"), NumberUtils.createNumber("1234.5F"));
        assertEquals(Float.valueOf("1234.5"), NumberUtils.createNumber("1234.5f"));
    }

    @Test
    void testCreateNumber_floatSuffixOverflowToDouble() {
        final Number result = NumberUtils.createNumber("1.1E39F");
        assertInstanceOf(Double.class, result);
    }

    @Test
    void testCreateNumber_floatSuffixOverflowToBigDecimal() {
        final Number result = NumberUtils.createNumber("1.1E-700F");
        assertInstanceOf(BigDecimal.class, result);
    }

    // -----------------------------------------------------------------------
    // createNumber - Double suffix 'D' / 'd'
    // -----------------------------------------------------------------------

    @Test
    void testCreateNumber_doubleSuffix() {
        assertEquals(Double.valueOf("1234.5"), NumberUtils.createNumber("1234.5D"));
        assertEquals(Double.valueOf("1234.5"), NumberUtils.createNumber("1234.5d"));
    }

    @Test
    void testCreateNumber_doubleSuffixInteger() {
        assertEquals(Double.valueOf("0"), NumberUtils.createNumber("0D"));
        assertEquals(Double.valueOf("0"), NumberUtils.createNumber("0d"));
    }

    @Test
    void testCreateNumber_doubleSuffixOverflowToBigDecimal() {
        final Number result = NumberUtils.createNumber("1.1E-700D");
        assertInstanceOf(BigDecimal.class, result);
    }

    // -----------------------------------------------------------------------
    // createNumber - decimal point variations
    // -----------------------------------------------------------------------

    @Test
    void testCreateNumber_leadingDecimalPoint() {
        assertEquals(Float.valueOf(".5"), NumberUtils.createNumber(".5"));
        assertEquals(Float.valueOf(".0"), NumberUtils.createNumber(".0"));
    }

    @Test
    void testCreateNumber_trailingDecimalPoint() {
        assertEquals(Float.valueOf("2."), NumberUtils.createNumber("2."));
    }

    @Test
    void testCreateNumber_decimalPointOnly() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("."));
    }

    @Test
    void testCreateNumber_negativeLeadingDecimalPoint() {
        assertEquals(Float.valueOf("-.5"), NumberUtils.createNumber("-.5"));
    }

    @Test
    void testCreateNumber_positiveSignLeadingDecimalPoint() {
        assertEquals(Float.valueOf("+.5"), NumberUtils.createNumber("+.5"));
    }

    // -----------------------------------------------------------------------
    // createNumber - scientific notation
    // -----------------------------------------------------------------------

    @Test
    void testCreateNumber_scientificNotationLowerE() {
        assertEquals(Float.valueOf("1.5e2"), NumberUtils.createNumber("1.5e2"));
    }

    @Test
    void testCreateNumber_scientificNotationUpperE() {
        assertEquals(Float.valueOf("1.5E2"), NumberUtils.createNumber("1.5E2"));
    }

    @Test
    void testCreateNumber_scientificNotationNegativeExponent() {
        assertEquals(Float.valueOf("1.5e-2"), NumberUtils.createNumber("1.5e-2"));
    }

    @Test
    void testCreateNumber_scientificNotationPositiveExponent() {
        assertEquals(Float.valueOf("1.5e+2"), NumberUtils.createNumber("1.5e+2"));
    }

    @Test
    void testCreateNumber_scientificNotationNoDecimal() {
        assertEquals(Float.valueOf("15e1"), NumberUtils.createNumber("15e1"));
    }

    @Test
    void testCreateNumber_scientificNotationLargeExponent() {
        assertEquals(Double.valueOf("1.1E200"), NumberUtils.createNumber("1.1E200"));
    }

    @Test
    void testCreateNumber_scientificNotationVerySmallExponent() {
        assertEquals(Double.valueOf("1.1E-200"), NumberUtils.createNumber("1.1E-200"));
    }

    @Test
    void testCreateNumber_doubleExponentThrows() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("1eE+00001"));
    }

    @Test
    void testCreateNumber_bothEandeLowerUpper() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("-1.1E+0-7e00"));
    }

    @Test
    void testCreateNumber_missingExponentDigit() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("-123E"));
    }

    @Test
    void testCreateNumber_exponentWithSignOnly() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("-123E+-212"));
    }

    // -----------------------------------------------------------------------
    // createNumber - hexadecimal
    // -----------------------------------------------------------------------

    @Test
    void testCreateNumber_hex0xInteger() {
        assertEquals(Integer.valueOf(0xFADE), NumberUtils.createNumber("0xFADE"));
        assertEquals(Integer.valueOf(0xfade), NumberUtils.createNumber("0xfade"));
    }

    @Test
    void testCreateNumber_hex0XInteger() {
        assertEquals(Integer.valueOf(0xFADE), NumberUtils.createNumber("0XFADE"));
    }

    @Test
    void testCreateNumber_hexHashPrefix() {
        assertEquals(Integer.valueOf(0xFADE), NumberUtils.createNumber("#FADE"));
    }

    @Test
    void testCreateNumber_hexNegative() {
        assertEquals(Integer.valueOf(-0xFADE), NumberUtils.createNumber("-0xFADE"));
        assertEquals(Integer.valueOf(-0xFADE), NumberUtils.createNumber("-#FADE"));
    }

    @Test
    void testCreateNumber_hexPositiveSign() {
        assertEquals(Integer.decode("+0xF"), NumberUtils.createNumber("+0xF"));
    }

    @Test
    void testCreateNumber_hexOverflowIntToLong() {
        assertEquals(Long.valueOf(0x123456789L), NumberUtils.createNumber("0x123456789"));
    }

    @Test
    void testCreateNumber_hexOverflowLongToBigInteger() {
        final Number result = NumberUtils.createNumber("0x7fffffffffffffff0");
        assertInstanceOf(BigInteger.class, result);
        assertEquals(new BigInteger("7fffffffffffffff0", 16), result);
    }

    @Test
    void testCreateNumber_hexMaxLong() {
        assertEquals(Long.valueOf(0x7fffffffffffffffL), NumberUtils.createNumber("0x7fffffffffffffff"));
    }

    @Test
    void testCreateNumber_hexWithLongSuffix() {
        assertEquals(Long.decode("0xFFFFFFFF"), NumberUtils.createNumber("0xFFFFFFFFL"));
    }

    @Test
    void testCreateNumber_hexInvalid() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("0xGF"));
    }

    @Test
    void testCreateNumber_hexZero() {
        assertEquals(Integer.valueOf(0), NumberUtils.createNumber("0x0"));
        assertEquals(Integer.valueOf(0), NumberUtils.createNumber("#0"));
    }

    @Test
    void testCreateNumber_hexLeadingZeros() {
        assertEquals(Integer.valueOf(0xFF), NumberUtils.createNumber("0x00FF"));
    }

    // -----------------------------------------------------------------------
    // createNumber - octal
    // -----------------------------------------------------------------------

    @Test
    void testCreateNumber_octalInteger() {
        assertEquals(Integer.valueOf(01234), NumberUtils.createNumber("01234"));
    }

    @Test
    void testCreateNumber_octalNegative() {
        assertEquals(Integer.valueOf(-01234), NumberUtils.createNumber("-01234"));
    }

    @Test
    void testCreateNumber_octalOverflowToLong() {
        assertEquals(Long.valueOf(037777777777L), NumberUtils.createNumber("037777777777"));
    }

    @Test
    void testCreateNumber_octalOverflowToBigInteger() {
        final Number result = NumberUtils.createNumber("01777777777777777777777");
        assertInstanceOf(BigInteger.class, result);
    }

    @Test
    void testCreateNumber_octalZero() {
        assertEquals(Integer.valueOf(0), NumberUtils.createNumber("00"));
    }

    // -----------------------------------------------------------------------
    // createNumber - sign handling
    // -----------------------------------------------------------------------

    @Test
    void testCreateNumber_positiveSign() {
        assertEquals(Integer.valueOf(42), NumberUtils.createNumber("+42"));
    }

    @Test
    void testCreateNumber_negativeSign() {
        assertEquals(Integer.valueOf(-42), NumberUtils.createNumber("-42"));
    }

    @Test
    void testCreateNumber_doubleNegativeSignThrows() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("--1.1E-700F"));
    }

    @Test
    void testCreateNumber_signOnlyThrows() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("-"));
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("+"));
    }

    // -----------------------------------------------------------------------
    // createNumber - precision and type promotion
    // -----------------------------------------------------------------------

    @Test
    void testCreateNumber_floatVsDoublePromotion() {
        final Number floatResult = NumberUtils.createNumber("1234.56");
        assertInstanceOf(Float.class, floatResult);

        final Number doubleResult = NumberUtils.createNumber("1234.5678");
        assertInstanceOf(Double.class, doubleResult);
    }

    @Test
    void testCreateNumber_doublePrecisionToFloat() {
        assertEquals(Float.valueOf("1.1E20"), NumberUtils.createNumber("1.1E20"));
        assertInstanceOf(Float.class, NumberUtils.createNumber("1.1E20"));
    }

    @Test
    void testCreateNumber_doublePrecisionToDouble() {
        assertEquals(Double.valueOf("1.1E200"), NumberUtils.createNumber("1.1E200"));
        assertInstanceOf(Double.class, NumberUtils.createNumber("1.1E200"));
    }

    @Test
    void testCreateNumber_bigDecimalPrecision() {
        assertEquals(new BigDecimal("0.100000001490116121"), NumberUtils.createNumber("0.100000001490116121"));
        assertInstanceOf(BigDecimal.class, NumberUtils.createNumber("0.100000001490116121"));
    }

    @Test
    void testCreateNumber_floatMaxMagnitude() {
        assertEquals(Float.valueOf(Float.MAX_VALUE), NumberUtils.createNumber("3.4028235e+38"));
    }

    @Test
    void testCreateNumber_justAboveFloatMaxBecomesDouble() {
        assertInstanceOf(Double.class, NumberUtils.createNumber("3.4028236e+38"));
    }

    @Test
    void testCreateNumber_doubleMaxValue() {
        assertEquals(Double.valueOf(Double.MAX_VALUE), NumberUtils.createNumber(String.valueOf(Double.MAX_VALUE)));
    }

    @Test
    void testCreateNumber_justAboveDoubleMaxBecomesBigDecimal() {
        assertInstanceOf(BigDecimal.class, NumberUtils.createNumber("1.7976931348623159e+308"));
    }

    // -----------------------------------------------------------------------
    // createNumber - leading zeros with decimals
    // -----------------------------------------------------------------------

    @Test
    void testCreateNumber_leadingZerosWithDecimal() {
        assertEquals(Double.valueOf("001234.5678"), NumberUtils.createNumber("001234.5678"));
        assertEquals(Double.valueOf("+001234.5678"), NumberUtils.createNumber("+001234.5678"));
        assertEquals(Double.valueOf("-001234.5678"), NumberUtils.createNumber("-001234.5678"));
    }

    @Test
    void testCreateNumber_leadingZerosAllZeros() {
        assertEquals(Double.valueOf("0000.00000"), NumberUtils.createNumber("0000.00000d"));
    }

    @Test
    void testCreateNumber_leadingZerosScientificNotation() {
        assertEquals(Float.valueOf("001.1E20"), NumberUtils.createNumber("001.1E20"));
        assertEquals(Double.valueOf("001.1E200"), NumberUtils.createNumber("001.1E200"));
    }

    // -----------------------------------------------------------------------
    // createNumber - invalid trailing characters
    // -----------------------------------------------------------------------

    @Test
    void testCreateNumber_multipleTrailingFThrows() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("1234.5ff"));
    }

    @Test
    void testCreateNumber_multipleTrailingDThrows() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("1234.5dd"));
    }

    @Test
    void testCreateNumber_invalidTrailingCharThrows() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("1234x"));
    }

    @Test
    void testCreateNumber_trailingSpaceThrows() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("1234 "));
    }

    @Test
    void testCreateNumber_leadingSpaceThrows() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber(" 1234"));
    }

    // -----------------------------------------------------------------------
    // createNumber - miscellaneous edge cases
    // -----------------------------------------------------------------------

    @Test
    void testCreateNumber_negativeZero() {
        assertEquals(Integer.valueOf(0), NumberUtils.createNumber("-0"));
    }

    @Test
    void testCreateNumber_positiveZero() {
        assertEquals(Integer.valueOf(0), NumberUtils.createNumber("+0"));
    }

    @Test
    void testCreateNumber_singleDigit() {
        assertEquals(Integer.valueOf(0), NumberUtils.createNumber("0"));
        assertEquals(Integer.valueOf(9), NumberUtils.createNumber("9"));
    }

    @Test
    void testCreateNumber_eNotationString() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("E123e.3"));
    }

    @Test
    void testCreateNumber_decimalWithExponentAndDecimal() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("-123E2.12"));
    }

    @Test
    void testCreateNumber_hexWithSubtraction() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("0xFAE-1"));
    }

    @Test
    void testCreateNumber_multipleDecimalPoints() {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber(".12.3"));
    }

    @Test
    void testCreateNumber_negativeFloat() {
        assertEquals(Float.valueOf("-1234.5"), NumberUtils.createNumber("-1234.5"));
    }

    @Test
    void testCreateNumber_negativeDouble() {
        assertEquals(Double.valueOf("-1.1E200"), NumberUtils.createNumber("-1.1E200"));
    }

    @Test
    void testCreateNumber_negativeBigDecimalWithFloatSuffix() {
        final Number result = NumberUtils.createNumber("-1.1E-700F");
        assertInstanceOf(BigDecimal.class, result);
    }

    // -----------------------------------------------------------------------
    // isDigits - null and empty
    // -----------------------------------------------------------------------

    @Test
    void testIsDigits_nullReturnsFalse() {
        assertFalse(NumberUtils.isDigits(null));
    }

    @Test
    void testIsDigits_emptyReturnsFalse() {
        assertFalse(NumberUtils.isDigits(""));
    }

    // -----------------------------------------------------------------------
    // isDigits - valid digit strings
    // -----------------------------------------------------------------------

    @Test
    void testIsDigits_singleDigit() {
        assertTrue(NumberUtils.isDigits("0"));
        assertTrue(NumberUtils.isDigits("5"));
        assertTrue(NumberUtils.isDigits("9"));
    }

    @Test
    void testIsDigits_multipleDigits() {
        assertTrue(NumberUtils.isDigits("12345"));
        assertTrue(NumberUtils.isDigits("0000"));
        assertTrue(NumberUtils.isDigits("9999999999"));
    }

    @Test
    void testIsDigits_allDigitChars() {
        assertTrue(NumberUtils.isDigits("0123456789"));
    }

    // -----------------------------------------------------------------------
    // isDigits - invalid inputs
    // -----------------------------------------------------------------------

    @Test
    void testIsDigits_withDecimalPoint() {
        assertFalse(NumberUtils.isDigits("1234.5"));
    }

    @Test
    void testIsDigits_withLetters() {
        assertFalse(NumberUtils.isDigits("1ab"));
        assertFalse(NumberUtils.isDigits("abc"));
    }

    @Test
    void testIsDigits_withNegativeSign() {
        assertFalse(NumberUtils.isDigits("-1"));
        assertFalse(NumberUtils.isDigits("-123"));
    }

    @Test
    void testIsDigits_withPositiveSign() {
        assertFalse(NumberUtils.isDigits("+1"));
        assertFalse(NumberUtils.isDigits("+123"));
    }

    @Test
    void testIsDigits_withSpace() {
        assertFalse(NumberUtils.isDigits(" "));
        assertFalse(NumberUtils.isDigits("1 2"));
        assertFalse(NumberUtils.isDigits(" 123"));
        assertFalse(NumberUtils.isDigits("123 "));
    }

    @Test
    void testIsDigits_withSpecialChars() {
        assertFalse(NumberUtils.isDigits("12!3"));
        assertFalse(NumberUtils.isDigits("#123"));
        assertFalse(NumberUtils.isDigits("0x1A"));
    }

    @Test
    void testIsDigits_withWhitespaceChars() {
        assertFalse(NumberUtils.isDigits("\t"));
        assertFalse(NumberUtils.isDigits("\n"));
        assertFalse(NumberUtils.isDigits("12\t34"));
    }

    @Test
    void testIsDigits_withTypeSuffix() {
        assertFalse(NumberUtils.isDigits("123L"));
        assertFalse(NumberUtils.isDigits("123l"));
        assertFalse(NumberUtils.isDigits("123F"));
        assertFalse(NumberUtils.isDigits("123D"));
    }

    @Test
    void testIsDigits_withScientificNotation() {
        assertFalse(NumberUtils.isDigits("1E5"));
        assertFalse(NumberUtils.isDigits("1e5"));
    }

    @Test
    void testIsDigits_withHexPrefix() {
        assertFalse(NumberUtils.isDigits("0xFF"));
    }

    @Test
    void testIsDigits_unicodeDigits() {
        // Arabic-Indic digits are Unicode numeric characters
        assertTrue(NumberUtils.isDigits("\u0660\u0661\u0662"));
    }

    @Test
    void testIsDigits_mixedUnicodeAndAscii() {
        // Mix of unicode and regular digits - still all numeric
        assertTrue(NumberUtils.isDigits("123\u0660"));
    }

    @ParameterizedTest
    @NullSource
    void testIsDigits_parameterizedNull(final String input) {
        assertFalse(NumberUtils.isDigits(input));
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "1", "9", "12345", "000", "9999999"})
    void testIsDigits_parameterizedValidDigits(final String input) {
        assertTrue(NumberUtils.isDigits(input));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "abc", "1.0", "-1", "+1", "12 34", "1E5", "0xFF"})
    void testIsDigits_parameterizedInvalidInputs(final String input) {
        assertFalse(NumberUtils.isDigits(input));
    }
}
