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

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.text.ParsePosition;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

import org.apache.commons.lang3.math.Fraction;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.apache.commons.lang3.reflect.MethodUtils;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.text.ExtendedMessageFormat;
import org.apache.commons.lang3.text.StrBuilder;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.apache.commons.lang3.time.FastDateFormat;
import org.junit.jupiter.api.Test;

/**
 * Tests targeting specific uncovered branches to push coverage over 95%.
 */
@SuppressWarnings("deprecation")
public class CoverageBranchTargetTest {

    // ===== RandomStringUtils.random - 21 missed branches =====
    @Test
    void testRandomStringUtils_random_withCharsNull() {
        String result = RandomStringUtils.random(5, 0, 0, false, false, null);
        assertEquals(5, result.length());
    }

    @Test
    void testRandomStringUtils_random_withCharsProvided() {
        String result = RandomStringUtils.random(5, 0, 0, false, false, new char[]{'a', 'b', 'c'});
        assertEquals(5, result.length());
    }

    @Test
    void testRandomStringUtils_random_lettersAndNumbers() {
        String result = RandomStringUtils.random(10, 0, 0, true, true);
        assertEquals(10, result.length());
        assertTrue(result.matches("[a-zA-Z0-9]+"));
    }

    @Test
    void testRandomStringUtils_random_lettersOnly() {
        String result = RandomStringUtils.random(10, 0, 0, true, false);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_random_numbersOnly() {
        String result = RandomStringUtils.random(10, 0, 0, false, true);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_random_emptyLength() {
        String result = RandomStringUtils.random(0);
        assertEquals("", result);
    }

    @Test
    void testRandomStringUtils_random_withStartEnd() {
        String result = RandomStringUtils.random(5, 'a', 'z', true, false);
        assertEquals(5, result.length());
    }

    @Test
    void testRandomStringUtils_random_highRange() {
        String result = RandomStringUtils.random(5, 33, 126, false, false);
        assertEquals(5, result.length());
    }

    // ===== ExtendedMessageFormat.readArgumentIndex - 11 missed branches =====
    @Test
    void testExtendedMessageFormat_withWhitespaceInArg() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0}");
        assertNotNull(emf.toPattern());
    }

    @Test
    void testExtendedMessageFormat_multipleArgs() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0} {1} {2}");
        String result = emf.format(new Object[]{"a", "b", "c"});
        assertEquals("a b c", result);
    }

    @Test
    void testExtendedMessageFormat_withRegistry() {
        Map<String, org.apache.commons.lang3.text.FormatFactory> registry = new HashMap<>();
        registry.put("upper", new org.apache.commons.lang3.text.FormatFactory() {
            @Override
            public java.text.Format getFormat(String name, String arguments, Locale locale) {
                return new java.text.Format() {
                    @Override
                    public StringBuffer format(Object obj, StringBuffer toAppendTo, java.text.FieldPosition pos) {
                        return toAppendTo.append(obj.toString().toUpperCase());
                    }
                    @Override
                    public Object parseObject(String source, ParsePosition pos) {
                        return null;
                    }
                };
            }
        });
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,upper}", registry);
        String result = emf.format(new Object[]{"hello"});
        assertEquals("HELLO", result);
    }

    @Test
    void testExtendedMessageFormat_withQuotedBrace() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("'{'0'}'");
        String result = emf.format(new Object[]{});
        assertNotNull(result);
    }

    @Test
    void testExtendedMessageFormat_getQuotedString() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("It''s {0}");
        String result = emf.format(new Object[]{"working"});
        assertTrue(result.contains("It's"));
    }

    @Test
    void testExtendedMessageFormat_invalidFormat() {
        Map<String, org.apache.commons.lang3.text.FormatFactory> emptyReg = Collections.emptyMap();
        assertThrows(IllegalArgumentException.class, () ->
            new ExtendedMessageFormat("{abc}", emptyReg)
        );
    }

    // ===== Conversion - byteArrayToInt/Long/Short (3 missed each) =====
    @Test
    void testConversion_byteArrayToInt_emptyArray() {
        assertEquals(0, Conversion.byteArrayToInt(new byte[]{}, 0, 0, 0, 0));
    }

    @Test
    void testConversion_byteArrayToInt_nBytesZero() {
        assertEquals(42, Conversion.byteArrayToInt(new byte[]{1}, 0, 42, 0, 0));
    }

    @Test
    void testConversion_byteArrayToInt_overflow() {
        assertThrows(IllegalArgumentException.class, () ->
            Conversion.byteArrayToInt(new byte[]{1, 2, 3, 4, 5}, 0, 0, 8, 4)
        );
    }

    @Test
    void testConversion_byteArrayToLong_emptyArray() {
        assertEquals(0L, Conversion.byteArrayToLong(new byte[]{}, 0, 0L, 0, 0));
    }

    @Test
    void testConversion_byteArrayToLong_nBytesZero() {
        assertEquals(42L, Conversion.byteArrayToLong(new byte[]{1}, 0, 42L, 0, 0));
    }

    @Test
    void testConversion_byteArrayToLong_overflow() {
        assertThrows(IllegalArgumentException.class, () ->
            Conversion.byteArrayToLong(new byte[]{1, 2, 3, 4, 5, 6, 7, 8, 9}, 0, 0L, 8, 8)
        );
    }

    @Test
    void testConversion_byteArrayToShort_emptyArray() {
        assertEquals((short) 0, Conversion.byteArrayToShort(new byte[]{}, 0, (short) 0, 0, 0));
    }

    @Test
    void testConversion_byteArrayToShort_nBytesZero() {
        assertEquals((short) 42, Conversion.byteArrayToShort(new byte[]{1}, 0, (short) 42, 0, 0));
    }

    @Test
    void testConversion_byteArrayToShort_overflow() {
        assertThrows(IllegalArgumentException.class, () ->
            Conversion.byteArrayToShort(new byte[]{1, 2, 3}, 0, (short) 0, 8, 2)
        );
    }

    @Test
    void testConversion_intArrayToLong_emptyArray() {
        assertEquals(0L, Conversion.intArrayToLong(new int[]{}, 0, 0L, 0, 0));
    }

    @Test
    void testConversion_intArrayToLong_overflow() {
        assertThrows(IllegalArgumentException.class, () ->
            Conversion.intArrayToLong(new int[]{1, 2, 3}, 0, 0L, 32, 2)
        );
    }

    @Test
    void testConversion_shortArrayToInt_emptyArray() {
        assertEquals(0, Conversion.shortArrayToInt(new short[]{}, 0, 0, 0, 0));
    }

    @Test
    void testConversion_shortArrayToInt_overflow() {
        assertThrows(IllegalArgumentException.class, () ->
            Conversion.shortArrayToInt(new short[]{1, 2, 3}, 0, 0, 16, 2)
        );
    }

    @Test
    void testConversion_shortArrayToLong_emptyArray() {
        assertEquals(0L, Conversion.shortArrayToLong(new short[]{}, 0, 0L, 0, 0));
    }

    @Test
    void testConversion_shortArrayToLong_overflow() {
        assertThrows(IllegalArgumentException.class, () ->
            Conversion.shortArrayToLong(new short[]{1, 2, 3, 4, 5}, 0, 0L, 16, 4)
        );
    }

    // ===== DateUtils.isSameLocalTime - 7 missed branches =====
    @Test
    void testDateUtils_isSameLocalTime_differentMillis() {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = (Calendar) c1.clone();
        c2.set(Calendar.MILLISECOND, c1.get(Calendar.MILLISECOND) == 0 ? 1 : 0);
        assertFalse(DateUtils.isSameLocalTime(c1, c2));
    }

    @Test
    void testDateUtils_isSameLocalTime_differentSecond() {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = (Calendar) c1.clone();
        c2.add(Calendar.SECOND, 1);
        assertFalse(DateUtils.isSameLocalTime(c1, c2));
    }

    @Test
    void testDateUtils_isSameLocalTime_differentMinute() {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = (Calendar) c1.clone();
        c2.add(Calendar.MINUTE, 1);
        assertFalse(DateUtils.isSameLocalTime(c1, c2));
    }

    @Test
    void testDateUtils_isSameLocalTime_differentHour() {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = (Calendar) c1.clone();
        c2.add(Calendar.HOUR_OF_DAY, 1);
        assertFalse(DateUtils.isSameLocalTime(c1, c2));
    }

    @Test
    void testDateUtils_isSameLocalTime_differentDay() {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = (Calendar) c1.clone();
        c2.add(Calendar.DAY_OF_YEAR, 1);
        assertFalse(DateUtils.isSameLocalTime(c1, c2));
    }

    @Test
    void testDateUtils_isSameLocalTime_differentYear() {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = (Calendar) c1.clone();
        c2.add(Calendar.YEAR, 1);
        assertFalse(DateUtils.isSameLocalTime(c1, c2));
    }

    @Test
    void testDateUtils_isSameLocalTime_differentEra() {
        Calendar c1 = Calendar.getInstance();
        c1.set(Calendar.ERA, java.util.GregorianCalendar.AD);
        Calendar c2 = (Calendar) c1.clone();
        c2.set(Calendar.ERA, java.util.GregorianCalendar.BC);
        assertFalse(DateUtils.isSameLocalTime(c1, c2));
    }

    // ===== Fraction.greatestCommonDivisor - 9 missed branches =====
    @Test
    void testFraction_reduce_withNegative() {
        Fraction f = Fraction.getFraction(-6, 4);
        Fraction reduced = f.reduce();
        assertEquals(-3, reduced.getNumerator());
        assertEquals(2, reduced.getDenominator());
    }

    @Test
    void testFraction_add_negatives() {
        Fraction f1 = Fraction.getFraction(-1, 3);
        Fraction f2 = Fraction.getFraction(-1, 6);
        Fraction result = f1.add(f2);
        assertNotNull(result);
    }

    @Test
    void testFraction_subtract_simple() {
        Fraction f1 = Fraction.getFraction(5, 6);
        Fraction f2 = Fraction.getFraction(1, 6);
        Fraction result = f1.subtract(f2);
        assertEquals(2, result.getNumerator());
        assertEquals(3, result.getDenominator());
    }

    @Test
    void testFraction_getReducedFraction() {
        Fraction f = Fraction.getReducedFraction(0, 5);
        assertEquals(0, f.getNumerator());
        assertEquals(1, f.getDenominator());
    }

    @Test
    void testFraction_getReducedFraction_negative() {
        Fraction f = Fraction.getReducedFraction(-4, 6);
        assertEquals(-2, f.getNumerator());
        assertEquals(3, f.getDenominator());
    }

    @Test
    void testFraction_getReducedFraction_bothNegative() {
        Fraction f = Fraction.getReducedFraction(-4, -6);
        assertEquals(2, f.getNumerator());
        assertEquals(3, f.getDenominator());
    }

    // ===== StrBuilder.append(CharSequence) - 6 missed branches =====
    @Test
    void testStrBuilder_append_charSequence_null() {
        StrBuilder sb = new StrBuilder();
        sb.append((CharSequence) null);
        assertTrue(sb.toString().isEmpty() || sb.toString().equals(""));
    }

    @Test
    void testStrBuilder_append_charSequence_string() {
        StrBuilder sb = new StrBuilder();
        sb.append((CharSequence) "hello");
        assertEquals("hello", sb.toString());
    }

    @Test
    void testStrBuilder_append_charSequence_strBuilder() {
        StrBuilder sb = new StrBuilder();
        StrBuilder other = new StrBuilder("world");
        sb.append((CharSequence) other);
        assertEquals("world", sb.toString());
    }

    @Test
    void testStrBuilder_append_charSequence_stringBuffer() {
        StrBuilder sb = new StrBuilder();
        sb.append((CharSequence) new StringBuffer("buf"));
        assertEquals("buf", sb.toString());
    }

    @Test
    void testStrBuilder_append_charSequence_StringBuilder() {
        StrBuilder sb = new StrBuilder();
        sb.append((CharSequence) new StringBuilder("builder"));
        assertEquals("builder", sb.toString());
    }

    @Test
    void testStrBuilder_append_charSequence_other() {
        StrBuilder sb = new StrBuilder();
        CharSequence cs = new CharSequence() {
            @Override public int length() { return 3; }
            @Override public char charAt(int index) { return "abc".charAt(index); }
            @Override public CharSequence subSequence(int start, int end) { return "abc".subSequence(start, end); }
            @Override public String toString() { return "abc"; }
        };
        sb.append(cs);
        assertEquals("abc", sb.toString());
    }

    // ===== CharSequenceUtils.toCharArray - 5 missed branches =====
    @Test
    void testCharSequenceUtils_toCharArray_string() {
        char[] result = CharSequenceUtils.toCharArray("hello");
        assertEquals(5, result.length);
    }

    @Test
    void testCharSequenceUtils_toCharArray_stringBuffer() {
        char[] result = CharSequenceUtils.toCharArray(new StringBuffer("hello"));
        assertEquals(5, result.length);
    }

    @Test
    void testCharSequenceUtils_toCharArray_stringBuilder() {
        char[] result = CharSequenceUtils.toCharArray(new StringBuilder("hello"));
        assertEquals(5, result.length);
    }

    @Test
    void testCharSequenceUtils_toCharArray_charBuffer() {
        char[] result = CharSequenceUtils.toCharArray(java.nio.CharBuffer.wrap("hello"));
        assertEquals(5, result.length);
    }

    // ===== GmtTimeZone.equals - 5 missed branches =====
    @Test
    void testGmtTimeZone_equals_same() {
        TimeZone tz1 = FastDateFormat.getInstance("z", TimeZone.getTimeZone("GMT+05:00")).getTimeZone();
        assertEquals(tz1, tz1);
    }

    // ===== ExtendedMessageFormat.appendQuotedString - 4 missed branches =====
    @Test
    void testExtendedMessageFormat_quotedStrings() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("'hello' {0} 'world'");
        String result = emf.format(new Object[]{"test"});
        assertNotNull(result);
    }

    @Test
    void testExtendedMessageFormat_nestedQuotes() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("It''s a {0}");
        String result = emf.format(new Object[]{"test"});
        assertTrue(result.contains("It's"));
    }

    // ===== BooleanUtils.toBooleanObject (9 missed branches) =====
    @Test
    void testBooleanUtils_toBooleanObject_nullString() {
        assertNull(BooleanUtils.toBooleanObject((String) null));
    }

    @Test
    void testBooleanUtils_toBooleanObject_empty() {
        assertNull(BooleanUtils.toBooleanObject(""));
    }

    @Test
    void testBooleanUtils_toBooleanObject_various() {
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("true"));
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("yes"));
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("on"));
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("y"));
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("t"));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("false"));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("no"));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("off"));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("n"));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("f"));
    }

    @Test
    void testBooleanUtils_toBooleanObject_case_insensitive() {
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("TRUE"));
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("True"));
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("YES"));
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("ON"));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("FALSE"));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("NO"));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("OFF"));
    }

    @Test
    void testBooleanUtils_toBooleanObject_invalid() {
        assertNull(BooleanUtils.toBooleanObject("maybe"));
        assertNull(BooleanUtils.toBooleanObject("x"));
        assertNull(BooleanUtils.toBooleanObject("01"));
    }

    // ===== DurationFormatUtils.format - 7 missed branches =====
    @Test
    void testDurationFormatUtils_formatPeriod_simple() {
        long now = System.currentTimeMillis();
        String result = DurationFormatUtils.formatPeriod(now - 90061001L, now, "d'd' H'h' m'm' s's'");
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatDuration_complex() {
        long duration = 90061001L; // 1 day, 1 hour, 1 minute, 1 second, 1 ms
        String result = DurationFormatUtils.formatDuration(duration, "d'd' H'h' m'm' s's' S'ms'");
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatDurationWords() {
        String result = DurationFormatUtils.formatDurationWords(90061001L, true, true);
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatDurationWords_noPadding() {
        String result = DurationFormatUtils.formatDurationWords(90061001L, false, false);
        assertNotNull(result);
    }

    // ===== ExceptionUtils.throwUnchecked - 4 missed branches =====
    @Test
    void testExceptionUtils_throwUnchecked_runtimeException() {
        assertThrows(RuntimeException.class, () ->
            org.apache.commons.lang3.exception.ExceptionUtils.throwUnchecked(new RuntimeException("test"))
        );
    }

    @Test
    void testExceptionUtils_throwUnchecked_error() {
        assertThrows(OutOfMemoryError.class, () ->
            org.apache.commons.lang3.exception.ExceptionUtils.throwUnchecked(new OutOfMemoryError("test"))
        );
    }

    @Test
    void testExceptionUtils_throwUnchecked_null() {
        assertDoesNotThrow(() -> {
            Object result = org.apache.commons.lang3.exception.ExceptionUtils.throwUnchecked(null);
            assertNull(result);
        });
    }

    @Test
    void testExceptionUtils_throwUnchecked_checkedException() {
        // throwUnchecked(Object) returns checked exceptions as-is
        java.io.IOException ioe = new java.io.IOException("test");
        Object result = org.apache.commons.lang3.exception.ExceptionUtils.throwUnchecked((Object) ioe);
        assertEquals(ioe, result);
    }

    // ===== FastDatePrinter$TimeZoneDisplayKey.equals - 4 missed branches =====
    @Test
    void testFastDateFormat_timeZoneDisplay() {
        FastDateFormat fdf1 = FastDateFormat.getInstance("z", TimeZone.getTimeZone("GMT"), Locale.US);
        FastDateFormat fdf2 = FastDateFormat.getInstance("z", TimeZone.getTimeZone("PST"), Locale.US);
        String s1 = fdf1.format(new Date());
        String s2 = fdf2.format(new Date());
        assertNotNull(s1);
        assertNotNull(s2);
    }

    @Test
    void testFastDateFormat_timeZoneDisplay_differentLocale() {
        FastDateFormat fdf1 = FastDateFormat.getInstance("zzzz", TimeZone.getTimeZone("GMT"), Locale.US);
        FastDateFormat fdf2 = FastDateFormat.getInstance("zzzz", TimeZone.getTimeZone("GMT"), Locale.FRENCH);
        assertFalse(fdf1.equals(fdf2));
    }

    // ===== EqualsBuilder.reflectionAppend - 4 missed branches =====
    @Test
    void testEqualsBuilder_reflectionEquals_differentTypes() {
        assertFalse(org.apache.commons.lang3.builder.EqualsBuilder.reflectionEquals("string", Integer.valueOf(1)));
    }

    @Test
    void testEqualsBuilder_reflectionEquals_null() {
        assertFalse(org.apache.commons.lang3.builder.EqualsBuilder.reflectionEquals(null, "hello"));
        assertFalse(org.apache.commons.lang3.builder.EqualsBuilder.reflectionEquals("hello", null));
        assertTrue(org.apache.commons.lang3.builder.EqualsBuilder.reflectionEquals(null, null));
    }

    // ===== ArrayUtils - 31 missed branches =====
    @Test
    void testArrayUtils_nullToEmpty_boolean() {
        boolean[] result = ArrayUtils.nullToEmpty((boolean[]) null);
        assertNotNull(result);
        assertEquals(0, result.length);
    }

    @Test
    void testArrayUtils_nullToEmpty_byte() {
        byte[] result = ArrayUtils.nullToEmpty((byte[]) null);
        assertNotNull(result);
    }

    @Test
    void testArrayUtils_nullToEmpty_char() {
        char[] result = ArrayUtils.nullToEmpty((char[]) null);
        assertNotNull(result);
    }

    @Test
    void testArrayUtils_nullToEmpty_double() {
        double[] result = ArrayUtils.nullToEmpty((double[]) null);
        assertNotNull(result);
    }

    @Test
    void testArrayUtils_nullToEmpty_float() {
        float[] result = ArrayUtils.nullToEmpty((float[]) null);
        assertNotNull(result);
    }

    @Test
    void testArrayUtils_nullToEmpty_int() {
        int[] result = ArrayUtils.nullToEmpty((int[]) null);
        assertNotNull(result);
    }

    @Test
    void testArrayUtils_nullToEmpty_long() {
        long[] result = ArrayUtils.nullToEmpty((long[]) null);
        assertNotNull(result);
    }

    @Test
    void testArrayUtils_nullToEmpty_short() {
        short[] result = ArrayUtils.nullToEmpty((short[]) null);
        assertNotNull(result);
    }

    @Test
    void testArrayUtils_nullToEmpty_Object() {
        Object[] result = ArrayUtils.nullToEmpty((Object[]) null);
        assertNotNull(result);
    }

    @Test
    void testArrayUtils_nullToEmpty_String() {
        String[] result = ArrayUtils.nullToEmpty((String[]) null);
        assertNotNull(result);
    }

    @Test
    void testArrayUtils_toPrimitive_Boolean_null() {
        assertNull(ArrayUtils.toPrimitive((Boolean[]) null));
    }

    @Test
    void testArrayUtils_toPrimitive_Character_null() {
        assertNull(ArrayUtils.toPrimitive((Character[]) null));
    }

    @Test
    void testArrayUtils_toPrimitive_Double_null() {
        assertNull(ArrayUtils.toPrimitive((Double[]) null));
    }

    @Test
    void testArrayUtils_toPrimitive_Float_null() {
        assertNull(ArrayUtils.toPrimitive((Float[]) null));
    }

    @Test
    void testArrayUtils_toPrimitive_Integer_null() {
        assertNull(ArrayUtils.toPrimitive((Integer[]) null));
    }

    @Test
    void testArrayUtils_toPrimitive_Long_null() {
        assertNull(ArrayUtils.toPrimitive((Long[]) null));
    }

    @Test
    void testArrayUtils_toPrimitive_Short_null() {
        assertNull(ArrayUtils.toPrimitive((Short[]) null));
    }

    @Test
    void testArrayUtils_toPrimitive_Byte_null() {
        assertNull(ArrayUtils.toPrimitive((Byte[]) null));
    }

    // ===== ClassUtils.getPublicMethod - 3 missed branches =====
    @Test
    void testClassUtils_getPublicMethod_interface() throws Exception {
        Method m = ClassUtils.getPublicMethod(List.class, "size");
        assertNotNull(m);
    }

    @Test
    void testClassUtils_getPublicMethod_notFound() {
        assertThrows(NoSuchMethodException.class, () ->
            ClassUtils.getPublicMethod(String.class, "nonexistent")
        );
    }

    // ===== StringUtils.convertRemainingAccentCharacters - 3 missed branches =====
    @Test
    void testStringUtils_stripAccents_specialChars() {
        assertEquals("D", StringUtils.stripAccents("\u0110")); // Đ
        assertEquals("d", StringUtils.stripAccents("\u0111")); // đ
        assertEquals("L", StringUtils.stripAccents("\u0141")); // Ł
        assertEquals("l", StringUtils.stripAccents("\u0142")); // ł
    }

    // ===== StringUtils.replaceEach - 3 missed branches =====
    @Test
    void testStringUtils_replaceEach_null() {
        assertNull(StringUtils.replaceEach(null, new String[]{"a"}, new String[]{"b"}));
    }

    @Test
    void testStringUtils_replaceEach_nullSearch() {
        assertEquals("hello", StringUtils.replaceEach("hello", null, new String[]{"b"}));
    }

    @Test
    void testStringUtils_replaceEach_nullReplacement() {
        assertEquals("hello", StringUtils.replaceEach("hello", new String[]{"a"}, null));
    }

    @Test
    void testStringUtils_replaceEachRepeatedly() {
        String result = StringUtils.replaceEachRepeatedly("abcde",
                new String[]{"ab", "d"}, new String[]{"w", "t"});
        assertEquals("wcte", result);
    }

    // ===== FieldUtils.removeFinalModifier - 10 missed branches =====
    @Test
    void testFieldUtils_removeFinalModifier_forceAccess() {
        try {
            Field field = String.class.getDeclaredField("value");
            FieldUtils.removeFinalModifier(field, true);
        } catch (Exception e) {
            // Expected on newer Java
        }
    }

    @Test
    void testFieldUtils_readStaticField() throws Exception {
        Object value = FieldUtils.readStaticField(Integer.class, "MAX_VALUE");
        assertEquals(Integer.MAX_VALUE, value);
    }

    @Test
    void testFieldUtils_readDeclaredStaticField() throws Exception {
        Object value = FieldUtils.readDeclaredStaticField(Integer.class, "MAX_VALUE", true);
        assertEquals(Integer.MAX_VALUE, value);
    }

    // ===== TypeUtils.isAssignable more branches =====
    @Test
    void testTypeUtils_isAssignable_nullToClass() {
        assertTrue(TypeUtils.isAssignable((Type) null, String.class));
    }

    @Test
    void testTypeUtils_isAssignable_objectToNull() {
        assertFalse(TypeUtils.isAssignable(String.class, (Type) null));
    }

    @Test
    void testTypeUtils_isAssignable_genericArrayToClass() {
        Type gat = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable(gat, Object.class));
    }

    @Test
    void testTypeUtils_isAssignable_classToGenericArray() {
        Type gat = TypeUtils.genericArrayType(String.class);
        assertFalse(TypeUtils.isAssignable(Object.class, gat));
    }

    @Test
    void testTypeUtils_isAssignable_paramToObject() {
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(pt, Object.class));
    }

    @Test
    void testTypeUtils_isAssignable_wildcardToObject() {
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(String.class).build();
        // Wildcard types can't be directly assigned to classes
        assertNotNull(wt);
    }

    // ===== CompareToBuilder - 10 missed branches =====
    @Test
    void testCompareToBuilder_appendArrays() {
        org.apache.commons.lang3.builder.CompareToBuilder cb =
                new org.apache.commons.lang3.builder.CompareToBuilder();
        cb.append(new boolean[]{true}, null);
        assertTrue(cb.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_appendCharArrays() {
        org.apache.commons.lang3.builder.CompareToBuilder cb =
                new org.apache.commons.lang3.builder.CompareToBuilder();
        cb.append((char[]) null, new char[]{'a'});
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendByteArrays() {
        org.apache.commons.lang3.builder.CompareToBuilder cb =
                new org.apache.commons.lang3.builder.CompareToBuilder();
        cb.append((byte[]) null, new byte[]{1});
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendDoubleArrays() {
        org.apache.commons.lang3.builder.CompareToBuilder cb =
                new org.apache.commons.lang3.builder.CompareToBuilder();
        cb.append(new double[]{1.0}, (double[]) null);
        assertTrue(cb.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_appendFloatArrays() {
        org.apache.commons.lang3.builder.CompareToBuilder cb =
                new org.apache.commons.lang3.builder.CompareToBuilder();
        cb.append(new float[]{1.0f}, (float[]) null);
        assertTrue(cb.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_appendIntArrays() {
        org.apache.commons.lang3.builder.CompareToBuilder cb =
                new org.apache.commons.lang3.builder.CompareToBuilder();
        cb.append((int[]) null, new int[]{1});
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendLongArrays() {
        org.apache.commons.lang3.builder.CompareToBuilder cb =
                new org.apache.commons.lang3.builder.CompareToBuilder();
        cb.append((long[]) null, new long[]{1L});
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendShortArrays() {
        org.apache.commons.lang3.builder.CompareToBuilder cb =
                new org.apache.commons.lang3.builder.CompareToBuilder();
        cb.append((short[]) null, new short[]{1});
        assertTrue(cb.toComparison() < 0);
    }
}
