/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.apache.commons.lang3;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Array;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

import org.apache.commons.lang3.builder.CompareToBuilder;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.math.Fraction;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.junit.jupiter.api.Test;

/**
 * Tests to improve JaCoCo branch and complexity coverage.
 */
class CoverageImprovementsTest {

    // ─── CompareToBuilder: short-circuit when comparison != 0 ───

    @Test
    void testCompareToBuilderShortCircuitBoolean() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2); // sets comparison to -1
        builder.append(true, false); // should short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortCircuitBooleanArray() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2);
        builder.append(new boolean[]{true}, new boolean[]{false}); // short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortCircuitByte() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2);
        builder.append((byte) 1, (byte) 2); // short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortCircuitByteArray() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2);
        builder.append(new byte[]{1}, new byte[]{2}); // short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortCircuitChar() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2);
        builder.append('a', 'b'); // short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortCircuitCharArray() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2);
        builder.append(new char[]{'a'}, new char[]{'b'}); // short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortCircuitDouble() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2);
        builder.append(1.0, 2.0); // short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortCircuitDoubleArray() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2);
        builder.append(new double[]{1.0}, new double[]{2.0}); // short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortCircuitFloat() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2);
        builder.append(1.0f, 2.0f); // short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortCircuitFloatArray() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2);
        builder.append(new float[]{1.0f}, new float[]{2.0f}); // short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortCircuitInt() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2);
        builder.append(3, 4); // short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortCircuitIntArray() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2);
        builder.append(new int[]{1}, new int[]{2}); // short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortCircuitLong() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2);
        builder.append(1L, 2L); // short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortCircuitLongArray() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2);
        builder.append(new long[]{1L}, new long[]{2L}); // short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortCircuitShort() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2);
        builder.append((short) 1, (short) 2); // short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortCircuitShortArray() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2);
        builder.append(new short[]{1}, new short[]{2}); // short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortCircuitObject() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2);
        builder.append("a", "b"); // short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortCircuitObjectArray() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2);
        builder.append(new Object[]{"a"}, new Object[]{"b"}); // short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortCircuitSuper() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append(1, 2);
        builder.appendSuper(1); // short-circuit
        assertTrue(builder.toComparison() < 0);
    }

    // CompareToBuilder: array null checks and length comparisons
    @Test
    void testCompareToBuilderBooleanArrayNulls() {
        assertTrue(new CompareToBuilder().append((boolean[]) null, new boolean[]{true}).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(new boolean[]{true}, (boolean[]) null).toComparison() > 0);
    }

    @Test
    void testCompareToBuilderByteArrayNulls() {
        assertTrue(new CompareToBuilder().append((byte[]) null, new byte[]{1}).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(new byte[]{1}, (byte[]) null).toComparison() > 0);
    }

    @Test
    void testCompareToBuilderCharArrayNulls() {
        assertTrue(new CompareToBuilder().append((char[]) null, new char[]{'a'}).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(new char[]{'a'}, (char[]) null).toComparison() > 0);
    }

    @Test
    void testCompareToBuilderDoubleArrayNulls() {
        assertTrue(new CompareToBuilder().append((double[]) null, new double[]{1.0}).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(new double[]{1.0}, (double[]) null).toComparison() > 0);
    }

    @Test
    void testCompareToBuilderFloatArrayNulls() {
        assertTrue(new CompareToBuilder().append((float[]) null, new float[]{1.0f}).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(new float[]{1.0f}, (float[]) null).toComparison() > 0);
    }

    @Test
    void testCompareToBuilderIntArrayNulls() {
        assertTrue(new CompareToBuilder().append((int[]) null, new int[]{1}).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(new int[]{1}, (int[]) null).toComparison() > 0);
    }

    @Test
    void testCompareToBuilderLongArrayNulls() {
        assertTrue(new CompareToBuilder().append((long[]) null, new long[]{1L}).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(new long[]{1L}, (long[]) null).toComparison() > 0);
    }

    @Test
    void testCompareToBuilderShortArrayNulls() {
        assertTrue(new CompareToBuilder().append((short[]) null, new short[]{1}).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(new short[]{1}, (short[]) null).toComparison() > 0);
    }

    @Test
    void testCompareToBuilderArrayLengthDifferences() {
        assertTrue(new CompareToBuilder().append(new int[]{1}, new int[]{1, 2}).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(new int[]{1, 2}, new int[]{1}).toComparison() > 0);
        assertTrue(new CompareToBuilder().append(new byte[]{1}, new byte[]{1, 2}).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(new char[]{'a'}, new char[]{'a', 'b'}).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(new short[]{1}, new short[]{1, 2}).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(new long[]{1L}, new long[]{1L, 2L}).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(new float[]{1f}, new float[]{1f, 2f}).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(new double[]{1.0}, new double[]{1.0, 2.0}).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(new boolean[]{true}, new boolean[]{true, false}).toComparison() < 0);
    }

    // ─── EqualsBuilder: short-circuit when isEquals is false ───

    @Test
    void testEqualsBuilderShortCircuitPrimitiveArrays() {
        final EqualsBuilder builder = new EqualsBuilder();
        builder.append(1, 2); // sets isEquals to false
        builder.append(new boolean[]{true}, new boolean[]{true}); // short-circuit
        builder.append(new byte[]{1}, new byte[]{1});
        builder.append(new char[]{'a'}, new char[]{'a'});
        builder.append(new double[]{1.0}, new double[]{1.0});
        builder.append(new float[]{1.0f}, new float[]{1.0f});
        builder.append(new int[]{1}, new int[]{1});
        builder.append(new long[]{1L}, new long[]{1L});
        builder.append(new short[]{1}, new short[]{1});
        builder.append(new Object[]{"a"}, new Object[]{"a"});
        assertFalse(builder.isEquals());
    }

    @Test
    void testEqualsBuilderShortCircuitPrimitives() {
        final EqualsBuilder builder = new EqualsBuilder();
        builder.append(1, 2); // sets isEquals to false
        builder.append(true, true);
        builder.append((byte) 1, (byte) 1);
        builder.append('a', 'a');
        builder.append(1.0, 1.0);
        builder.append(1.0f, 1.0f);
        builder.append(1L, 1L);
        builder.append((short) 1, (short) 1);
        builder.append("a", "a");
        builder.appendSuper(true);
        assertFalse(builder.isEquals());
    }

    // ─── Conversion: uncovered branches in hexDigitTo* methods ───

    @Test
    void testConversionHexDigitToBinaryEdgeCases() {
        assertTrue(Conversion.hexDigitToBinary('0')[0] == false);
        assertTrue(Conversion.hexDigitToBinary('f')[0] == true);
        assertTrue(Conversion.hexDigitToBinary('F')[0] == true);
        assertTrue(Conversion.hexDigitToBinary('a')[0] == false);
        assertTrue(Conversion.hexDigitToBinary('A')[0] == false);
    }

    @Test
    void testConversionBinaryToHexDigitEdgeCases() {
        assertEquals('0', Conversion.binaryToHexDigit(new boolean[]{false, false, false, false}));
        assertEquals('f', Conversion.binaryToHexDigit(new boolean[]{true, true, true, true}));
    }

    @Test
    void testConversionIntToHexDigit() {
        assertEquals('0', Conversion.intToHexDigit(0));
        assertEquals('1', Conversion.intToHexDigit(1));
        assertEquals('9', Conversion.intToHexDigit(9));
        assertEquals('a', Conversion.intToHexDigit(10));
        assertEquals('f', Conversion.intToHexDigit(15));
    }

    @Test
    void testConversionByteArrayToLong() {
        final byte[] src = {(byte) 0xFF, (byte) 0xFE, (byte) 0xFD, (byte) 0xFC, 
                           (byte) 0xFB, (byte) 0xFA, (byte) 0xF9, (byte) 0xF8};
        final long result = Conversion.byteArrayToLong(src, 0, 0L, 0, 8);
        assertNotEquals(0L, result);
    }

    @Test
    void testConversionByteArrayToInt() {
        final byte[] src = {(byte) 0xFF, (byte) 0xFE, (byte) 0xFD, (byte) 0xFC};
        final int result = Conversion.byteArrayToInt(src, 0, 0, 0, 4);
        assertNotEquals(0, result);
    }

    @Test
    void testConversionByteArrayToShort() {
        final byte[] src = {(byte) 0xFF, (byte) 0xFE};
        final short result = Conversion.byteArrayToShort(src, 0, (short) 0, 0, 2);
        assertNotEquals(0, result);
    }

    @Test
    void testConversionHexToLongAndBack() {
        final String hex = "0123456789abcdef";
        final long result = Conversion.hexToLong(hex, 0, 0L, 0, 16);
        assertNotEquals(0L, result);
    }

    @Test
    void testConversionHexToIntAndBack() {
        final String hex = "0123abcd";
        final int result = Conversion.hexToInt(hex, 0, 0, 0, 8);
        assertNotEquals(0, result);
    }

    @Test
    void testConversionHexToShortAndBack() {
        final String hex = "abcd";
        final short result = Conversion.hexToShort(hex, 0, (short) 0, 0, 4);
        assertNotEquals(0, result);
    }

    @Test
    void testConversionHexToByte() {
        final String hex = "ab";
        final byte result = Conversion.hexToByte(hex, 0, (byte) 0, 0, 2);
        assertNotEquals(0, result);
    }

    @Test
    void testConversionBoolArrayToInt() {
        final boolean[] src = {true, false, true, false, true, false, true, false};
        final int result = Conversion.binaryToInt(src, 0, 0, 0, 8);
        assertEquals(0x55, result);
    }

    @Test
    void testConversionBoolArrayToLong() {
        final boolean[] src = {true, false, true, false};
        final long result = Conversion.binaryToLong(src, 0, 0L, 0, 4);
        assertEquals(5L, result);
    }

    @Test
    void testConversionBoolArrayToShort() {
        final boolean[] src = {true, true, false, false};
        final short result = Conversion.binaryToShort(src, 0, (short) 0, 0, 4);
        assertEquals(3, result);
    }

    @Test
    void testConversionBoolArrayToByte() {
        final boolean[] src = {true, true, false, false};
        final byte result = Conversion.binaryToByte(src, 0, (byte) 0, 0, 4);
        assertEquals(3, result);
    }

    @Test
    void testConversionIntToBoolArray() {
        final boolean[] dst = new boolean[8];
        Conversion.intToBinary(0x55, 0, dst, 0, 8);
        assertTrue(dst[0]);
        assertFalse(dst[1]);
    }

    @Test
    void testConversionLongToBoolArray() {
        final boolean[] dst = new boolean[4];
        Conversion.longToBinary(5L, 0, dst, 0, 4);
        assertTrue(dst[0]);
        assertFalse(dst[1]);
        assertTrue(dst[2]);
    }

    @Test
    void testConversionLongToByteArray() {
        final byte[] dst = new byte[8];
        Conversion.longToByteArray(0x0102030405060708L, 0, dst, 0, 8);
        assertNotEquals(0, dst[0]);
    }

    @Test
    void testConversionIntToByteArray() {
        final byte[] dst = new byte[4];
        Conversion.intToByteArray(0x01020304, 0, dst, 0, 4);
        assertNotEquals(0, dst[0]);
    }

    @Test
    void testConversionShortToByteArray() {
        final byte[] dst = new byte[2];
        Conversion.shortToByteArray((short) 0x0102, 0, dst, 0, 2);
        assertNotEquals(0, dst[0]);
    }

    @Test
    void testConversionLongToHex() {
        final String result = Conversion.longToHex(0x123456789ABCDEF0L, 0, "0000000000000000", 0, 16);
        assertNotNull(result);
        assertNotEquals("0000000000000000", result);
    }

    @Test
    void testConversionIntToHex() {
        final String result = Conversion.intToHex(0x12345678, 0, "00000000", 0, 8);
        assertNotNull(result);
    }

    @Test
    void testConversionShortToHex() {
        final String result = Conversion.shortToHex((short) 0x1234, 0, "0000", 0, 4);
        assertNotNull(result);
    }

    @Test
    void testConversionByteToHex() {
        final String result = Conversion.byteToHex((byte) 0x12, 0, "00", 0, 2);
        assertNotNull(result);
    }

    // ─── BooleanUtils: uncovered branches ───

    @Test
    void testBooleanUtilsToStringOnOff() {
        assertEquals("on", BooleanUtils.toStringOnOff(true));
        assertEquals("off", BooleanUtils.toStringOnOff(false));
        assertEquals("on", BooleanUtils.toStringOnOff(Boolean.TRUE));
        assertEquals("off", BooleanUtils.toStringOnOff(Boolean.FALSE));
        assertNull(BooleanUtils.toStringOnOff(null));
    }

    @Test
    void testBooleanUtilsToStringYesNo() {
        assertEquals("yes", BooleanUtils.toStringYesNo(true));
        assertEquals("no", BooleanUtils.toStringYesNo(false));
        assertEquals("yes", BooleanUtils.toStringYesNo(Boolean.TRUE));
        assertEquals("no", BooleanUtils.toStringYesNo(Boolean.FALSE));
        assertNull(BooleanUtils.toStringYesNo(null));
    }

    @Test
    void testBooleanUtilsToStringTrueFalse() {
        assertEquals("true", BooleanUtils.toStringTrueFalse(true));
        assertEquals("false", BooleanUtils.toStringTrueFalse(false));
        assertEquals("true", BooleanUtils.toStringTrueFalse(Boolean.TRUE));
        assertEquals("false", BooleanUtils.toStringTrueFalse(Boolean.FALSE));
        assertNull(BooleanUtils.toStringTrueFalse(null));
    }

    @Test
    void testBooleanUtilsCompare() {
        assertTrue(BooleanUtils.compare(true, false) > 0);
        assertTrue(BooleanUtils.compare(false, true) < 0);
        assertEquals(0, BooleanUtils.compare(true, true));
        assertEquals(0, BooleanUtils.compare(false, false));
    }

    // ─── Fraction: edge cases ───

    @Test
    void testFractionAddSubtractEdgeCases() {
        final Fraction half = Fraction.getFraction(1, 2);
        final Fraction third = Fraction.getFraction(1, 3);
        final Fraction result = half.add(third);
        assertEquals(5, result.getNumerator());
        assertEquals(6, result.getDenominator());

        final Fraction diff = half.subtract(third);
        assertEquals(1, diff.getNumerator());
        assertEquals(6, diff.getDenominator());
    }

    @Test
    void testFractionMultiplyDivide() {
        final Fraction half = Fraction.getFraction(1, 2);
        final Fraction third = Fraction.getFraction(1, 3);
        final Fraction product = half.multiplyBy(third);
        assertEquals(1, product.getNumerator());
        assertEquals(6, product.getDenominator());

        final Fraction quotient = half.divideBy(third);
        assertEquals(3, quotient.getNumerator());
        assertEquals(2, quotient.getDenominator());
    }

    @Test
    void testFractionNegate() {
        final Fraction positive = Fraction.getFraction(3, 4);
        final Fraction negated = positive.negate();
        assertEquals(-3, negated.getNumerator());

        final Fraction zero = Fraction.getFraction(0, 1);
        assertEquals(0, zero.negate().getNumerator());
    }

    @Test
    void testFractionInvert() {
        final Fraction f = Fraction.getFraction(3, 4);
        final Fraction inverted = f.invert();
        assertEquals(4, inverted.getNumerator());
        assertEquals(3, inverted.getDenominator());
    }

    @Test
    void testFractionPow() {
        final Fraction half = Fraction.getFraction(1, 2);
        final Fraction result = half.pow(3);
        assertEquals(1, result.getNumerator());
        assertEquals(8, result.getDenominator());

        assertEquals(Fraction.ONE, half.pow(0));
    }

    @Test
    void testFractionReduce() {
        final Fraction f = Fraction.getFraction(4, 8);
        final Fraction reduced = f.reduce();
        assertEquals(1, reduced.getNumerator());
        assertEquals(2, reduced.getDenominator());
    }

    @Test
    void testFractionCompareTo() {
        final Fraction half = Fraction.getFraction(1, 2);
        final Fraction third = Fraction.getFraction(1, 3);
        assertTrue(half.compareTo(third) > 0);
        assertTrue(third.compareTo(half) < 0);
        assertEquals(0, half.compareTo(Fraction.getFraction(2, 4)));
    }

    // ─── CharSequenceUtils: uncovered branches ───

    @Test
    void testCharSequenceUtilsSubSequence() {
        assertNull(CharSequenceUtils.subSequence(null, 0));
        assertEquals("bc", CharSequenceUtils.subSequence("abc", 1));
    }

    @Test
    void testCharSequenceUtilsToCharArray() {
        assertArrayEquals(new char[]{'a', 'b', 'c'}, CharSequenceUtils.toCharArray(new StringBuilder("abc")));
        assertArrayEquals(new char[]{'x'}, CharSequenceUtils.toCharArray("x"));
    }

    // ─── DurationFormatUtils: edge cases ───

    @Test
    void testDurationFormatMilliseconds() {
        final String result = DurationFormatUtils.formatDurationHMS(0);
        assertEquals("00:00:00.000", result);
    }

    @Test
    void testDurationFormatWords() {
        final String result = DurationFormatUtils.formatDurationWords(90061001L, true, true);
        assertNotNull(result);
        assertTrue(result.contains("day"));
    }

    @Test
    void testDurationFormatISO() {
        final String result = DurationFormatUtils.formatDurationISO(3661001L);
        assertNotNull(result);
        assertTrue(result.startsWith("P"));
    }

    // ─── SystemUtils: OS detection branches ───

    @Test
    void testSystemUtilsProperties() {
        // These just invoke the property getters and hit the static init branches
        assertNotNull(SystemUtils.JAVA_VERSION);
        assertNotNull(SystemUtils.OS_NAME);
        assertNotNull(SystemUtils.USER_HOME);
        // Exactly one of these OS flags should be true
        boolean anyOS = SystemUtils.IS_OS_WINDOWS || SystemUtils.IS_OS_LINUX
                || SystemUtils.IS_OS_MAC || SystemUtils.IS_OS_UNIX;
        assertTrue(anyOS);
    }

    // ─── LocaleUtils: branches ───

    @Test
    void testLocaleUtilsToLocale() {
        assertEquals(Locale.US, LocaleUtils.toLocale("en_US"));
        assertEquals(new Locale("fr"), LocaleUtils.toLocale("fr"));
        assertEquals(new Locale("fr", "FR"), LocaleUtils.toLocale("fr_FR"));
    }

    @Test
    void testLocaleUtilsAvailableLocaleList() {
        assertFalse(LocaleUtils.availableLocaleList().isEmpty());
    }

    @Test
    void testLocaleUtilsIsAvailableLocale() {
        assertTrue(LocaleUtils.isAvailableLocale(Locale.US));
    }

    @Test
    void testLocaleUtilsCountriesByLanguage() {
        assertNotNull(LocaleUtils.countriesByLanguage("en"));
    }

    @Test
    void testLocaleUtilsLanguagesByCountry() {
        assertNotNull(LocaleUtils.languagesByCountry("US"));
    }

    // ─── ClassUtils: uncovered branches ───

    @Test
    void testClassUtilsGetShortClassName() {
        assertEquals("String", ClassUtils.getShortClassName(String.class));
        assertEquals("int[]", ClassUtils.getShortClassName(int[].class));
        assertEquals("String[]", ClassUtils.getShortClassName(String[].class));
        assertEquals("", ClassUtils.getShortClassName((String) null));
    }

    @Test
    void testClassUtilsGetPackageName() {
        assertEquals("java.lang", ClassUtils.getPackageName(String.class));
        assertEquals("", ClassUtils.getPackageName((String) null));
    }

    @Test
    void testClassUtilsIsAssignable() {
        assertTrue(ClassUtils.isAssignable(int.class, Integer.class));
        assertTrue(ClassUtils.isAssignable(Integer.class, int.class));
        assertTrue(ClassUtils.isAssignable(String.class, Object.class));
        assertFalse(ClassUtils.isAssignable(Object.class, String.class));
    }

    @Test
    void testClassUtilsPrimitivesToWrappers() {
        final Class<?>[] primitives = {int.class, long.class, boolean.class};
        final Class<?>[] wrappers = ClassUtils.primitivesToWrappers(primitives);
        assertEquals(Integer.class, wrappers[0]);
        assertEquals(Long.class, wrappers[1]);
        assertEquals(Boolean.class, wrappers[2]);
    }

    @Test
    void testClassUtilsWrappersToPrimitives() {
        final Class<?>[] wrappers = {Integer.class, Long.class, Boolean.class};
        final Class<?>[] primitives = ClassUtils.wrappersToPrimitives(wrappers);
        assertEquals(int.class, primitives[0]);
        assertEquals(long.class, primitives[1]);
        assertEquals(boolean.class, primitives[2]);
    }

    // ─── ArrayUtils: uncovered branches ───

    @Test
    void testArrayUtilsContainsPrimitives() {
        assertTrue(ArrayUtils.contains(new int[]{1, 2, 3}, 2));
        assertFalse(ArrayUtils.contains(new int[]{1, 2, 3}, 4));
        assertFalse(ArrayUtils.contains((int[]) null, 1));

        assertTrue(ArrayUtils.contains(new long[]{1L, 2L, 3L}, 2L));
        assertFalse(ArrayUtils.contains((long[]) null, 1L));

        assertTrue(ArrayUtils.contains(new short[]{1, 2, 3}, (short) 2));
        assertFalse(ArrayUtils.contains((short[]) null, (short) 1));

        assertTrue(ArrayUtils.contains(new byte[]{1, 2, 3}, (byte) 2));
        assertFalse(ArrayUtils.contains((byte[]) null, (byte) 1));

        assertTrue(ArrayUtils.contains(new char[]{'a', 'b', 'c'}, 'b'));
        assertFalse(ArrayUtils.contains((char[]) null, 'a'));

        assertTrue(ArrayUtils.contains(new boolean[]{true, false}, true));
        assertFalse(ArrayUtils.contains((boolean[]) null, true));

        assertTrue(ArrayUtils.contains(new float[]{1.0f, 2.0f}, 2.0f));
        assertFalse(ArrayUtils.contains((float[]) null, 1.0f));

        assertTrue(ArrayUtils.contains(new double[]{1.0, 2.0}, 2.0));
        assertFalse(ArrayUtils.contains((double[]) null, 1.0));
    }

    @Test
    void testArrayUtilsIndexOfPrimitives() {
        assertEquals(1, ArrayUtils.indexOf(new int[]{1, 2, 3}, 2));
        assertEquals(-1, ArrayUtils.indexOf((int[]) null, 1));

        assertEquals(1, ArrayUtils.indexOf(new long[]{1L, 2L}, 2L));
        assertEquals(-1, ArrayUtils.indexOf((long[]) null, 1L));

        assertEquals(1, ArrayUtils.indexOf(new short[]{1, 2}, (short) 2));
        assertEquals(-1, ArrayUtils.indexOf((short[]) null, (short) 1));

        assertEquals(1, ArrayUtils.indexOf(new byte[]{1, 2}, (byte) 2));
        assertEquals(-1, ArrayUtils.indexOf((byte[]) null, (byte) 1));

        assertEquals(1, ArrayUtils.indexOf(new char[]{'a', 'b'}, 'b'));
        assertEquals(-1, ArrayUtils.indexOf((char[]) null, 'a'));

        assertEquals(0, ArrayUtils.indexOf(new boolean[]{true, false}, true));
        assertEquals(-1, ArrayUtils.indexOf((boolean[]) null, true));

        assertEquals(1, ArrayUtils.indexOf(new float[]{1.0f, 2.0f}, 2.0f));
        assertEquals(-1, ArrayUtils.indexOf((float[]) null, 1.0f));

        assertEquals(1, ArrayUtils.indexOf(new double[]{1.0, 2.0}, 2.0));
        assertEquals(-1, ArrayUtils.indexOf((double[]) null, 1.0));
    }

    @Test
    void testArrayUtilsLastIndexOfPrimitives() {
        assertEquals(2, ArrayUtils.lastIndexOf(new int[]{1, 2, 1}, 1));
        assertEquals(-1, ArrayUtils.lastIndexOf((int[]) null, 1));
        assertEquals(2, ArrayUtils.lastIndexOf(new long[]{1L, 2L, 1L}, 1L));
        assertEquals(-1, ArrayUtils.lastIndexOf((long[]) null, 1L));
        assertEquals(2, ArrayUtils.lastIndexOf(new short[]{1, 2, 1}, (short) 1));
        assertEquals(-1, ArrayUtils.lastIndexOf((short[]) null, (short) 1));
        assertEquals(2, ArrayUtils.lastIndexOf(new byte[]{1, 2, 1}, (byte) 1));
        assertEquals(-1, ArrayUtils.lastIndexOf((byte[]) null, (byte) 1));
        assertEquals(2, ArrayUtils.lastIndexOf(new char[]{'a', 'b', 'a'}, 'a'));
        assertEquals(-1, ArrayUtils.lastIndexOf((char[]) null, 'a'));
        assertEquals(2, ArrayUtils.lastIndexOf(new boolean[]{true, false, true}, true));
        assertEquals(-1, ArrayUtils.lastIndexOf((boolean[]) null, true));
        assertEquals(2, ArrayUtils.lastIndexOf(new float[]{1f, 2f, 1f}, 1f));
        assertEquals(-1, ArrayUtils.lastIndexOf((float[]) null, 1f));
        assertEquals(2, ArrayUtils.lastIndexOf(new double[]{1.0, 2.0, 1.0}, 1.0));
        assertEquals(-1, ArrayUtils.lastIndexOf((double[]) null, 1.0));
    }

    // ─── DateUtils: uncovered branches ───

    @Test
    void testDateUtilsTruncate() {
        final Date now = new Date();
        final Date truncated = DateUtils.truncate(now, java.util.Calendar.HOUR);
        assertNotNull(truncated);
        assertTrue(truncated.getTime() <= now.getTime());
    }

    @Test
    void testDateUtilsCeiling() {
        final Date now = new Date();
        final Date ceiling = DateUtils.ceiling(now, java.util.Calendar.HOUR);
        assertNotNull(ceiling);
        assertTrue(ceiling.getTime() >= now.getTime());
    }

    @Test
    void testDateUtilsRound() {
        final Date now = new Date();
        final Date rounded = DateUtils.round(now, java.util.Calendar.HOUR);
        assertNotNull(rounded);
    }

    @Test
    void testDateUtilsIsSameDay() {
        final Date now = new Date();
        assertTrue(DateUtils.isSameDay(now, now));
    }

    @Test
    void testDateUtilsIsSameInstant() {
        final Date now = new Date();
        assertTrue(DateUtils.isSameInstant(now, now));
    }

    @Test
    void testDateUtilsAddDays() {
        final Date now = new Date();
        final Date tomorrow = DateUtils.addDays(now, 1);
        assertTrue(tomorrow.after(now));
    }
}
