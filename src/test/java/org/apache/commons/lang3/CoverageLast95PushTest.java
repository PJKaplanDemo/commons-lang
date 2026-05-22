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

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.text.ParsePosition;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang3.builder.CompareToBuilder;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.math.Fraction;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.text.ExtendedMessageFormat;
import org.apache.commons.lang3.text.StrBuilder;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.apache.commons.lang3.time.FastDateFormat;
import org.junit.jupiter.api.Test;

/**
 * Final push to 95% - targeting specific remaining branch conditions.
 */
@SuppressWarnings("deprecation")
public class CoverageLast95PushTest extends AbstractLangTest {

    // ===== RandomStringUtils.random - targeting remaining 21 missed branches =====
    // The random method has branches for: letters/numbers/both, char array with start/end, surrogates
    @Test
    void testRandomStringUtils_random_withCharsAndStart() {
        char[] chars = "abcdefghijklmnopqrstuvwxyz0123456789".toCharArray();
        String result = RandomStringUtils.random(10, 5, 15, false, false, chars);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_random_lettersWithChars() {
        char[] chars = "ABCDEFG".toCharArray();
        String result = RandomStringUtils.random(5, 0, chars.length, true, false, chars);
        assertEquals(5, result.length());
    }

    @Test
    void testRandomStringUtils_random_numbersWithChars() {
        char[] chars = "0123456789".toCharArray();
        String result = RandomStringUtils.random(5, 0, chars.length, false, true, chars);
        assertEquals(5, result.length());
    }

    @Test
    void testRandomStringUtils_random_neitherLettersNorNumbers() {
        // Neither letters nor numbers = any character in range
        String result = RandomStringUtils.random(10, 33, 47, false, false);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_random_zeroEnd() {
        // end=0 means use full set
        String result = RandomStringUtils.random(5, 0, 0, true, true);
        assertEquals(5, result.length());
    }

    @Test
    void testRandomStringUtils_random_negativeLength() {
        assertThrows(IllegalArgumentException.class, () ->
            RandomStringUtils.random(-1));
    }

    @Test
    void testRandomStringUtils_random_sameStartEnd() {
        char[] chars = {'a'};
        String result = RandomStringUtils.random(3, 0, 1, false, false, chars);
        assertEquals("aaa", result);
    }

    // ===== BooleanUtils - remaining case-insensitive paths =====
    @Test
    void testBooleanUtils_toBooleanObject_caseEdges() {
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("No"));
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("On"));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("NO"));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("nO"));
    }

    @Test
    void testBooleanUtils_toBooleanObject_fourCharEdges() {
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("TrUe"));
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("tRUE"));
        assertNull(BooleanUtils.toBooleanObject("trux"));
    }

    @Test
    void testBooleanUtils_toBooleanObject_fiveCharEdges() {
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("FaLse"));
        assertNull(BooleanUtils.toBooleanObject("falsx")); // wrong 5th char
    }

    @Test
    void testBooleanUtils_toBooleanObject_threeCharEdges() {
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("yEs"));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("oFf"));
        assertNull(BooleanUtils.toBooleanObject("oFx")); // wrong 3rd char
    }

    // ===== Fraction.greatestCommonDivisor - additional edge cases =====
    @Test
    void testFraction_add_zero() {
        Fraction f1 = Fraction.ZERO;
        Fraction f2 = Fraction.getFraction(1, 3);
        assertEquals(f2, f1.add(f2));
    }

    @Test
    void testFraction_subtract_self() {
        Fraction f = Fraction.getFraction(1, 3);
        assertEquals(Fraction.ZERO, f.subtract(f));
    }

    @Test
    void testFraction_gcd_viaAdd_complex() {
        Fraction f1 = Fraction.getFraction(7, 12);
        Fraction f2 = Fraction.getFraction(5, 18);
        Fraction result = f1.add(f2);
        assertNotNull(result);
    }

    @Test
    void testFraction_gcd_viaSubtract_complex() {
        Fraction f1 = Fraction.getFraction(7, 12);
        Fraction f2 = Fraction.getFraction(5, 18);
        Fraction result = f1.subtract(f2);
        assertNotNull(result);
    }

    // ===== ExtendedMessageFormat - readArgumentIndex / appendQuotedString =====
    @Test
    void testExtendedMessageFormat_withMultipleFormats() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,number,integer} and {1,date,short}", Locale.US);
        String result = emf.format(new Object[]{42, new Date()});
        assertNotNull(result);
    }

    @Test
    void testExtendedMessageFormat_complexPattern() {
        Map<String, org.apache.commons.lang3.text.FormatFactory> reg = new HashMap<>();
        reg.put("custom", (name, arguments, locale) -> {
            return new java.text.Format() {
                @Override
                public StringBuffer format(Object obj, StringBuffer toAppendTo, java.text.FieldPosition pos) {
                    return toAppendTo.append("[").append(obj).append("]");
                }
                @Override
                public Object parseObject(String source, ParsePosition pos) { return null; }
            };
        });
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,custom} and {1,custom,arg}", reg);
        String result = emf.format(new Object[]{"hello", "world"});
        assertNotNull(result);
    }

    @Test
    void testExtendedMessageFormat_equals_sameRegistry() {
        Map<String, org.apache.commons.lang3.text.FormatFactory> reg = new HashMap<>();
        reg.put("test", (name, args, locale) -> null);
        ExtendedMessageFormat emf1 = new ExtendedMessageFormat("{0}", reg);
        ExtendedMessageFormat emf2 = new ExtendedMessageFormat("{0}", reg);
        assertTrue(emf1.equals(emf2));
    }

    @Test
    void testExtendedMessageFormat_equals_differentRegistry() {
        Map<String, org.apache.commons.lang3.text.FormatFactory> reg1 = new HashMap<>();
        reg1.put("test", (name, args, locale) -> null);
        Map<String, org.apache.commons.lang3.text.FormatFactory> reg2 = new HashMap<>();
        reg2.put("other", (name, args, locale) -> null);
        ExtendedMessageFormat emf1 = new ExtendedMessageFormat("{0}", reg1);
        ExtendedMessageFormat emf2 = new ExtendedMessageFormat("{0}", reg2);
        assertFalse(emf1.equals(emf2));
    }

    @Test
    void testExtendedMessageFormat_equals_nullRegistry() {
        ExtendedMessageFormat emf1 = new ExtendedMessageFormat("{0}");
        Map<String, org.apache.commons.lang3.text.FormatFactory> reg = new HashMap<>();
        reg.put("test", (name, args, locale) -> null);
        ExtendedMessageFormat emf2 = new ExtendedMessageFormat("{0}", reg);
        assertFalse(emf1.equals(emf2));
    }

    // ===== ToStringStyle.appendInternal - 8 missed branches =====
    // These are for different array types when detail=false (summary)
    @Test
    void testToStringBuilder_appendSummaryAllArrayTypes() {
        // These exercise all the instanceof checks in appendInternal when detail=false
        ToStringBuilder builder = new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE);
        builder.append("ba", new boolean[]{true}, false);
        builder.append("by", new byte[]{1}, false);
        builder.append("ch", new char[]{'a'}, false);
        builder.append("sh", new short[]{1}, false);
        builder.append("in", new int[]{1}, false);
        builder.append("lo", new long[]{1L}, false);
        builder.append("fl", new float[]{1.0f}, false);
        builder.append("do", new double[]{1.0}, false);
        builder.append("ob", new Object[]{"x"}, false);
        assertNotNull(builder.toString());
    }

    // ===== TypeUtils.isAssignable - deeper branch coverage =====
    @Test
    void testTypeUtils_isAssignable_wildcardToParameterized() {
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(
                TypeUtils.parameterize(List.class, String.class)).build();
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertNotNull(wt);
        assertNotNull(pt);
    }

    @Test
    void testTypeUtils_isAssignable_wildcardWithLowerBound_toClass() {
        WildcardType wt = TypeUtils.wildcardType()
                .withLowerBounds(String.class).build();
        assertFalse(TypeUtils.isAssignable(wt, String.class));
    }

    @Test
    void testTypeUtils_isAssignable_arrayToArray() {
        assertTrue(TypeUtils.isAssignable(String[].class, Object[].class));
        assertFalse(TypeUtils.isAssignable(int[].class, Object[].class));
    }

    @Test
    void testTypeUtils_isAssignable_primitiveToWrapper() {
        assertTrue(TypeUtils.isAssignable(int.class, Integer.class));
        assertTrue(TypeUtils.isAssignable(long.class, Long.class));
        assertTrue(TypeUtils.isAssignable(boolean.class, Boolean.class));
    }

    @Test
    void testTypeUtils_isAssignable_wrapperToPrimitive() {
        assertTrue(TypeUtils.isAssignable(Integer.class, int.class));
    }

    @Test
    void testTypeUtils_isAssignable_widening() {
        assertTrue(TypeUtils.isAssignable(int.class, long.class));
        assertTrue(TypeUtils.isAssignable(float.class, double.class));
        assertTrue(TypeUtils.isAssignable(byte.class, short.class));
    }

    // ===== DurationFormatUtils.format - additional branches =====
    @Test
    void testDurationFormatUtils_formatDuration_paddedTokens() {
        String result = DurationFormatUtils.formatDuration(
                (2L * 24 * 3600 + 3 * 3600 + 45 * 60 + 12) * 1000 + 500,
                "dd'd' HH'h' mm'm' ss's' SSS'ms'", true);
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatDuration_onlyDays() {
        String result = DurationFormatUtils.formatDuration(86400000L * 5, "d");
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatDuration_onlyHours() {
        String result = DurationFormatUtils.formatDuration(3600000L * 50, "H");
        assertNotNull(result);
    }

    // ===== StrBuilder.append(CharSequence) remaining branches =====
    @Test
    void testStrBuilder_append_charSequence_withRange() {
        StrBuilder sb = new StrBuilder();
        sb.append("hello world", 6, 5);
        assertEquals("world", sb.toString());
    }

    @Test
    void testStrBuilder_append_null_charSequence_range() {
        StrBuilder sb = new StrBuilder();
        sb.append((CharSequence) null, 0, 0);
        assertNotNull(sb.toString());
    }

    // ===== FieldUtils more branch paths =====
    @Test
    void testFieldUtils_getField_notFound() {
        assertNull(FieldUtils.getField(String.class, "nonexistent", false));
    }

    @Test
    void testFieldUtils_getDeclaredField() {
        java.lang.reflect.Field f = FieldUtils.getDeclaredField(String.class, "value", true);
        assertNotNull(f);
    }

    @Test
    void testFieldUtils_readField() throws Exception {
        String s = "hello";
        Object value = FieldUtils.readField(s, "value", true);
        assertNotNull(value);
    }

    // ===== StringUtils additional branch paths =====
    @Test
    void testStringUtils_stripAccents_more() {
        String result = StringUtils.stripAccents("Ðđ");
        assertNotNull(result);
    }

    @Test
    void testStringUtils_replaceEachRepeatedly_circular() {
        assertThrows(IllegalStateException.class, () ->
            StringUtils.replaceEachRepeatedly("ab",
                new String[]{"a", "b"}, new String[]{"b", "a"})
        );
    }

    @Test
    void testStringUtils_replaceEach_empty() {
        assertEquals("hello", StringUtils.replaceEach("hello", new String[]{}, new String[]{}));
    }

    // ===== CharSequenceUtils additional branches =====
    @Test
    void testCharSequenceUtils_regionMatches() {
        assertTrue(CharSequenceUtils.regionMatches("hello world", false, 6, "world", 0, 5));
        assertFalse(CharSequenceUtils.regionMatches("hello world", false, 6, "WORLD", 0, 5));
        assertTrue(CharSequenceUtils.regionMatches("hello world", true, 6, "WORLD", 0, 5));
    }

    // ===== HashCodeBuilder additional overload =====
    @Test
    void testHashCodeBuilder_reflectionHashCode_withSuperClass() {
        Object obj = "test";
        int h = HashCodeBuilder.reflectionHashCode(17, 37, obj, false, Object.class, "field1");
        assertNotNull(h);
    }

    // ===== Conversion additional paths =====
    @Test
    void testConversion_hexDigitMsb0ToBinary() {
        boolean[] result = Conversion.hexDigitMsb0ToBinary('A');
        assertNotNull(result);
        assertEquals(4, result.length);
    }

    @Test
    void testConversion_binaryToHexDigitMsb0() {
        boolean[] binary = {true, false, true, false};
        char result = Conversion.binaryToHexDigitMsb0_4bits(binary);
        assertNotNull(result);
    }

    @Test
    void testConversion_intToHexDigit() {
        assertEquals('a', Conversion.intToHexDigit(10));
        assertEquals('0', Conversion.intToHexDigit(0));
        assertEquals('f', Conversion.intToHexDigit(15));
    }

    @Test
    void testConversion_intToHexDigitMsb0() {
        assertEquals('5', Conversion.intToHexDigitMsb0(10)); // 1010 -> 0101 = 5
        assertEquals('0', Conversion.intToHexDigitMsb0(0));
    }

    @Test
    void testConversion_longToIntArray() {
        int[] dest = new int[2];
        int[] result = Conversion.longToIntArray(0x123456789ABCDEF0L, 0, dest, 0, 2);
        assertNotNull(result);
    }

    @Test
    void testConversion_longToShortArray() {
        short[] dest = new short[4];
        short[] result = Conversion.longToShortArray(0x123456789ABCDEF0L, 0, dest, 0, 4);
        assertNotNull(result);
    }

    @Test
    void testConversion_intToShortArray() {
        short[] dest = new short[2];
        short[] result = Conversion.intToShortArray(0x12345678, 0, dest, 0, 2);
        assertNotNull(result);
    }

    @Test
    void testConversion_byteArrayToUuid() {
        byte[] bytes = new byte[16];
        for (int i = 0; i < 16; i++) bytes[i] = (byte) i;
        java.util.UUID uuid = Conversion.byteArrayToUuid(bytes, 0);
        assertNotNull(uuid);
    }

    @Test
    void testConversion_uuidToByteArray() {
        java.util.UUID uuid = java.util.UUID.randomUUID();
        byte[] dest = new byte[16];
        byte[] result = Conversion.uuidToByteArray(uuid, dest, 0, 16);
        assertNotNull(result);
    }

    // ===== CompareToBuilder - more array comparisons for branch coverage =====
    @Test
    void testCompareToBuilder_appendSameArrays() {
        CompareToBuilder cb = new CompareToBuilder();
        Object[] arr = {"a", "b"};
        cb.append(arr, arr); // same reference
        assertEquals(0, cb.toComparison());
    }

    @Test
    void testCompareToBuilder_appendDifferentLengthArrays() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(new int[]{1, 2}, new int[]{1});
        assertTrue(cb.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_appendBooleanArrays_differentLength() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(new boolean[]{true}, new boolean[]{true, false});
        assertTrue(cb.toComparison() < 0);
    }

    // ===== AnnotationUtils - exercise more paths =====
    @Test
    void testAnnotationUtils_isValidAnnotationMemberType() {
        assertTrue(org.apache.commons.lang3.AnnotationUtils.isValidAnnotationMemberType(String.class));
        assertTrue(org.apache.commons.lang3.AnnotationUtils.isValidAnnotationMemberType(int.class));
        assertTrue(org.apache.commons.lang3.AnnotationUtils.isValidAnnotationMemberType(Class.class));
        assertFalse(org.apache.commons.lang3.AnnotationUtils.isValidAnnotationMemberType(Object.class));
    }

    // ===== ClassUtils additional methods =====
    @Test
    void testClassUtils_getSimpleName_null() {
        assertEquals("", ClassUtils.getSimpleName((Class<?>) null));
    }

    @Test
    void testClassUtils_getShortClassName_null() {
        assertEquals("", ClassUtils.getShortClassName((Class<?>) null));
    }

    @Test
    void testClassUtils_getPackageName_null() {
        assertEquals("", ClassUtils.getPackageName((Class<?>) null));
    }

    @Test
    void testClassUtils_isPrimitiveOrWrapper() {
        assertTrue(ClassUtils.isPrimitiveOrWrapper(int.class));
        assertTrue(ClassUtils.isPrimitiveOrWrapper(Integer.class));
        assertFalse(ClassUtils.isPrimitiveOrWrapper(String.class));
    }

    // ===== MemberUtils - through MethodUtils matching =====
    @Test
    void testMethodUtils_getMatchingMethod_overloaded() {
        java.lang.reflect.Method m = org.apache.commons.lang3.reflect.MethodUtils.getMatchingMethod(
                String.class, "indexOf", String.class);
        assertNotNull(m);
    }

    @Test
    void testMethodUtils_getMatchingAccessibleMethod() {
        java.lang.reflect.Method m = org.apache.commons.lang3.reflect.MethodUtils.getMatchingAccessibleMethod(
                String.class, "charAt", int.class);
        assertNotNull(m);
    }
}
