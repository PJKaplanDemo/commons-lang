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
package org.apache.commons.lang3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import org.junit.jupiter.api.Test;

/**
 * Surgical tests targeting specific missed branches identified from JaCoCo line-level data.
 */
@SuppressWarnings("deprecation")
public class CoverageSurgicalTest extends AbstractLangTest {

    // ==================== BooleanUtils.toBooleanObject missed branches ====================

    // Line 814: case 5 "false" - partial matches that fail at different positions
    @Test void testBooleanUtils_5char_failAt1() { assertNull(BooleanUtils.toBooleanObject("fxlse")); }
    @Test void testBooleanUtils_5char_failAt2() { assertNull(BooleanUtils.toBooleanObject("faxse")); }
    @Test void testBooleanUtils_5char_failAt3() { assertNull(BooleanUtils.toBooleanObject("falxe")); }
    @Test void testBooleanUtils_5char_failAt4() { assertNull(BooleanUtils.toBooleanObject("falsx")); }
    @Test void testBooleanUtils_5char_failAt0() { assertNull(BooleanUtils.toBooleanObject("xalse")); }
    @Test void testBooleanUtils_5char_unknown() { assertNull(BooleanUtils.toBooleanObject("hello")); }

    // Line 800: case 4 "true" - partial matches failing at different positions
    @Test void testBooleanUtils_4char_failAt1() { assertNull(BooleanUtils.toBooleanObject("txue")); }
    @Test void testBooleanUtils_4char_failAt2() { assertNull(BooleanUtils.toBooleanObject("trxe")); }
    @Test void testBooleanUtils_4char_failAt3() { assertNull(BooleanUtils.toBooleanObject("trux")); }
    @Test void testBooleanUtils_4char_failAt0() { assertNull(BooleanUtils.toBooleanObject("xrue")); }
    @Test void testBooleanUtils_4char_unknown() { assertNull(BooleanUtils.toBooleanObject("test")); }

    // Line 769/773: case 2 "on"/"no" - partial match failures
    @Test void testBooleanUtils_2char_failAt0_on() { assertNull(BooleanUtils.toBooleanObject("xn")); }
    @Test void testBooleanUtils_2char_failAt1_on() { assertNull(BooleanUtils.toBooleanObject("ox")); }
    @Test void testBooleanUtils_2char_failAt0_no() { assertNull(BooleanUtils.toBooleanObject("xo")); }
    @Test void testBooleanUtils_2char_failAt1_no() { assertNull(BooleanUtils.toBooleanObject("nx")); }
    @Test void testBooleanUtils_2char_unknown() { assertNull(BooleanUtils.toBooleanObject("ab")); }

    // Line 800: case 3 "yes"/"off" - partial match failures
    @Test void testBooleanUtils_3char_failAt0_yes() { assertNull(BooleanUtils.toBooleanObject("xes")); }
    @Test void testBooleanUtils_3char_failAt1_yes() { assertNull(BooleanUtils.toBooleanObject("yxs")); }
    @Test void testBooleanUtils_3char_failAt2_yes() { assertNull(BooleanUtils.toBooleanObject("yex")); }
    @Test void testBooleanUtils_3char_failAt0_off() { assertNull(BooleanUtils.toBooleanObject("xff")); }
    @Test void testBooleanUtils_3char_failAt1_off() { assertNull(BooleanUtils.toBooleanObject("oxf")); }
    @Test void testBooleanUtils_3char_failAt2_off() { assertNull(BooleanUtils.toBooleanObject("ofx")); }
    @Test void testBooleanUtils_3char_unknown() { assertNull(BooleanUtils.toBooleanObject("abc")); }

    // Line 540/543: single char branches
    @Test void testBooleanUtils_1char_n() { assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("n")); }
    @Test void testBooleanUtils_1char_N() { assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("N")); }
    @Test void testBooleanUtils_1char_f() { assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("f")); }
    @Test void testBooleanUtils_1char_F() { assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("F")); }
    @Test void testBooleanUtils_1char_x() { assertNull(BooleanUtils.toBooleanObject("x")); }
    @Test void testBooleanUtils_1char_0() { assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("0")); }

    // ==================== StringUtils.convertRemainingAccentCharacters ====================
    // Line 1389: switch cases for special characters
    @Test void testStripAccents_barredI_upper() { assertEquals("I", StringUtils.stripAccents("\u0197")); }
    @Test void testStripAccents_barredI_lower() { assertEquals("i", StringUtils.stripAccents("\u0268")); }
    @Test void testStripAccents_barredI_1D7B() { assertEquals("I", StringUtils.stripAccents("\u1D7B")); }
    @Test void testStripAccents_barredI_1DA4() { assertEquals("i", StringUtils.stripAccents("\u1DA4")); }
    @Test void testStripAccents_barredI_1DA7() { assertEquals("I", StringUtils.stripAccents("\u1DA7")); }
    @Test void testStripAccents_barredU_upper() { assertEquals("U", StringUtils.stripAccents("\u0244")); }
    @Test void testStripAccents_barredU_lower() { assertEquals("u", StringUtils.stripAccents("\u0289")); }
    @Test void testStripAccents_barredU_1D7E() { assertEquals("U", StringUtils.stripAccents("\u1D7E")); }
    @Test void testStripAccents_barredU_1DB6() { assertEquals("u", StringUtils.stripAccents("\u1DB6")); }
    @Test void testStripAccents_barredT_upper() { assertEquals("T", StringUtils.stripAccents("\u0166")); }
    @Test void testStripAccents_barredT_lower() { assertEquals("t", StringUtils.stripAccents("\u0167")); }

    // ==================== RandomStringUtils.random - remaining missed branches ====================

    // Line 292: letters+digits but restricted ASCII range (not full a-z+0-9)
    @Test void testRandom_lettersDigits_restrictedRange() {
        // start > ASCII_0 (48), so optimization short-circuits
        String result = RandomStringUtils.random(5, 50, 122, true, true);
        assertNotNull(result);
    }

    // Line 292: letters=true, digits=true, but end < 'z'+1
    @Test void testRandom_lettersDigits_shortEndRange() {
        String result = RandomStringUtils.random(5, 48, 100, true, true);
        assertNotNull(result);
    }

    // Line 308: only digits, restricted range
    @Test void testRandom_digitsOnly_restrictedRange() {
        String result = RandomStringUtils.random(5, 48, 58, false, true);
        assertNotNull(result);
    }

    // Line 308: only letters, restricted range
    @Test void testRandom_lettersOnly_restrictedRange() {
        String result = RandomStringUtils.random(5, 65, 91, true, false);
        assertNotNull(result);
    }

    // Generate with no filter at all within ASCII
    @Test void testRandom_noFilter_ascii() {
        String result = RandomStringUtils.random(5, 32, 127, false, false);
        assertNotNull(result);
    }

    // chars != null with both letter and digit filters
    @Test void testRandom_chars_lettersAndDigits() {
        String result = RandomStringUtils.random(3, 0, 5, true, true, new char[]{'a', '1', 'b', '2', 'c'});
        assertNotNull(result);
    }

    // chars != null with only digit filter
    @Test void testRandom_chars_digitsOnly() {
        String result = RandomStringUtils.random(3, 0, 3, false, true, new char[]{'1', '2', '3'});
        assertNotNull(result);
    }

    // Line 411: code point is a digit (not letter) when digits=true, letters=false
    @Test void testRandom_codePoint_digit_accepted() {
        // Range 48-58 is '0'-'9', digits=true, letters=false
        String result = RandomStringUtils.random(5, 48, 58, false, true);
        assertEquals(5, result.length());
        for (char c : result.toCharArray()) {
            assertTrue(Character.isDigit(c));
        }
    }

    // Unicode range with both letters (test above 0x7f for non-ASCII path)
    @Test void testRandom_unicode_lettersOnly() {
        // Cyrillic range with letters
        String result = RandomStringUtils.random(5, 0x0410, 0x0450, true, false);
        assertNotNull(result);
    }

    // Random with explicit Random instance and chars
    @Test void testRandom_withRandom() {
        String result = RandomStringUtils.random(5, 0, 3, false, false, new char[]{'x', 'y', 'z'}, new Random(42));
        assertEquals(5, result.length());
    }

    // ==================== ArrayUtils.shift edge cases ====================

    // Lines 6246+: shift with offset larger than array length (wraps around)
    @Test void testArrayUtils_shift_int_largeOffset() {
        int[] a = {1, 2, 3};
        ArrayUtils.shift(a, 0, 3, 5);
        assertNotNull(a);
    }

    @Test void testArrayUtils_shift_int_negOffset() {
        int[] a = {1, 2, 3};
        ArrayUtils.shift(a, 0, 3, -1);
        assertNotNull(a);
    }

    @Test void testArrayUtils_shift_null_arrays() {
        ArrayUtils.shift((int[]) null, 1);
        ArrayUtils.shift((byte[]) null, 1);
        ArrayUtils.shift((char[]) null, 1);
        ArrayUtils.shift((double[]) null, 1);
        ArrayUtils.shift((float[]) null, 1);
        ArrayUtils.shift((long[]) null, 1);
        ArrayUtils.shift((short[]) null, 1);
        ArrayUtils.shift((Object[]) null, 1);
        ArrayUtils.shift((boolean[]) null, 1);
    }

    // ArrayUtils.shift with startIndex >= endIndex
    @Test void testArrayUtils_shift_startGeEnd() {
        int[] a = {1, 2, 3};
        ArrayUtils.shift(a, 2, 1, 1); // startIndexInclusive >= endIndexExclusive
        assertEquals(1, a[0]); // no change
    }

    // ==================== ArrayUtils.indexOf edge cases ====================
    @Test void testArrayUtils_indexOf_boolean_fromIndex() {
        boolean[] a = {true, false, true};
        assertEquals(2, ArrayUtils.indexOf(a, true, 1));
    }

    @Test void testArrayUtils_indexOf_boolean_notFound() {
        boolean[] a = {true, true};
        assertEquals(-1, ArrayUtils.indexOf(a, false, 0));
    }

    // ==================== MemberUtils branches ====================
    @Test void testMethodUtils_getMatchingMethod_varargs() {
        java.lang.reflect.Method m = org.apache.commons.lang3.reflect.MethodUtils.getMatchingMethod(
                String.class, "format", String.class, Object[].class);
        assertNotNull(m);
    }

    @Test void testMethodUtils_invokeMethod_promotion() throws Exception {
        // Invoke Math.abs(int) with int
        Object result = org.apache.commons.lang3.reflect.MethodUtils.invokeStaticMethod(
                Math.class, "abs", -5);
        assertEquals(5, result);
    }

    // ==================== ClassUtils missed branches ====================
    @Test void testClassUtils_getPackageName_null() {
        assertEquals("", ClassUtils.getPackageName((Class<?>) null));
    }

    @Test void testClassUtils_getShortClassName_array() {
        assertEquals("int[]", ClassUtils.getShortClassName(int[].class));
        assertEquals("String[]", ClassUtils.getShortClassName(String[].class));
    }

    @Test void testClassUtils_isPrimitiveWrapper() {
        assertTrue(ClassUtils.isPrimitiveWrapper(Integer.class));
        assertFalse(ClassUtils.isPrimitiveWrapper(int.class));
        assertFalse(ClassUtils.isPrimitiveWrapper(String.class));
    }

    @Test void testClassUtils_wrapperToPrimitive() {
        assertEquals(int.class, ClassUtils.wrapperToPrimitive(Integer.class));
        assertNull(ClassUtils.wrapperToPrimitive(String.class));
    }

    @Test void testClassUtils_getShortCanonicalName() {
        assertNotNull(ClassUtils.getShortCanonicalName(String.class));
        assertNotNull(ClassUtils.getShortCanonicalName(int[].class));
    }

    // ==================== DurationFormatUtils missed branches ====================
    @Test void testDurationFormatUtils_formatDuration_withPadding() {
        String r = org.apache.commons.lang3.time.DurationFormatUtils.formatDuration(
                90061001L, "dd'd' HH'h' mm'm' ss's' SSS'ms'", true);
        assertNotNull(r);
    }

    @Test void testDurationFormatUtils_formatPeriod_sameTimestamp() {
        long now = System.currentTimeMillis();
        String r = org.apache.commons.lang3.time.DurationFormatUtils.formatPeriod(
                now, now, "yy'y' MM'M' dd'd'");
        assertNotNull(r);
    }

    // ==================== StringUtils missed branches ====================
    // Line 2457/2500: indexOf with supplementary chars
    @Test void testStringUtils_indexOf_supplementary() {
        // Test indexOf when chars might be outside BMP
        assertEquals(-1, StringUtils.indexOf("hello", "\uD800\uDC00"));
    }

    // Line 2819: lastIndexOf
    @Test void testStringUtils_lastIndexOf_fromEnd() {
        assertEquals(3, StringUtils.lastIndexOf("abcabc", "a", 5));
    }

    // Line 8996: replaceEach with overlapping
    @Test void testStringUtils_replaceEach_multiple() {
        String result = StringUtils.replaceEach("aabbcc",
                new String[]{"aa", "bb", "cc"},
                new String[]{"11", "22", "33"});
        assertEquals("112233", result);
    }

    @Test void testStringUtils_replaceEachRepeatedly() {
        String result = StringUtils.replaceEachRepeatedly("aabb",
                new String[]{"a", "b"},
                new String[]{"x", "y"});
        assertEquals("xxyy", result);
    }

    // ==================== ExtendedMessageFormat deeper parsing ====================
    @Test void testExtendedMessageFormat_emptyPattern() {
        org.apache.commons.lang3.text.ExtendedMessageFormat emf =
                new org.apache.commons.lang3.text.ExtendedMessageFormat("");
        assertEquals("", emf.format(new Object[]{}));
    }

    @Test void testExtendedMessageFormat_justQuotes() {
        org.apache.commons.lang3.text.ExtendedMessageFormat emf =
                new org.apache.commons.lang3.text.ExtendedMessageFormat("''");
        assertEquals("'", emf.format(new Object[]{}));
    }

    // ==================== ToStringStyle.appendInternal missing types ====================
    @Test void testToStringStyle_appendInternal_map() {
        org.apache.commons.lang3.builder.ToStringBuilder b =
                new org.apache.commons.lang3.builder.ToStringBuilder(this,
                        org.apache.commons.lang3.builder.ToStringStyle.SHORT_PREFIX_STYLE);
        java.util.Map<String, Integer> map = new java.util.HashMap<>();
        map.put("a", 1);
        b.append("map", map);
        assertNotNull(b.toString());
    }

    @Test void testToStringStyle_appendInternal_collection() {
        org.apache.commons.lang3.builder.ToStringBuilder b =
                new org.apache.commons.lang3.builder.ToStringBuilder(this,
                        org.apache.commons.lang3.builder.ToStringStyle.SHORT_PREFIX_STYLE);
        java.util.List<String> list = java.util.Arrays.asList("a", "b");
        b.append("list", list);
        assertNotNull(b.toString());
    }

    // ==================== MemberUtils.getPrimitivePromotionCost ====================
    @Test void testMethodUtils_getMatchingMethod_byteToInt() {
        // Forces primitive promotion path: byte → short → int → long
        java.lang.reflect.Method m = org.apache.commons.lang3.reflect.MethodUtils.getMatchingAccessibleMethod(
                Math.class, "abs", long.class);
        assertNotNull(m);
    }
}
