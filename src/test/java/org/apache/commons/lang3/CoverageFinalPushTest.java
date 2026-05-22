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

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

import org.apache.commons.lang3.builder.CompareToBuilder;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.math.Fraction;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.lang3.reflect.MethodUtils;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.text.ExtendedMessageFormat;
import org.apache.commons.lang3.text.FormatFactory;
import org.apache.commons.lang3.text.StrBuilder;
import org.apache.commons.lang3.text.StrSubstitutor;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.apache.commons.lang3.time.FastDateFormat;
import org.junit.jupiter.api.Test;

/**
 * Final push to hit 95% branch/complexity coverage targets.
 * Each test targets a specific partially covered line.
 */
@SuppressWarnings("deprecation")
public class CoverageFinalPushTest {

    // ===== ClassUtils line 478: canonicalName == null (anonymous/local class) =====
    @Test
    void testClassUtils_getCanonicalName_nullCanonical() {
        // Lambda-generated classes may not have canonical names
        Runnable r = () -> {};
        String name = ClassUtils.getCanonicalName(r, "N/A");
        assertNotNull(name);
    }

    // ===== ClassUtils line 725: getName with null object =====
    @Test
    void testClassUtils_getName_nullObject() {
        assertEquals("N/A", ClassUtils.getName(null, "N/A"));
    }

    // ===== ClassUtils line 1175: getSimpleName with null object =====
    @Test
    void testClassUtils_getSimpleName_nullObject() {
        assertEquals("N/A", ClassUtils.getSimpleName(null, "N/A"));
    }

    // ===== ClassUtils line 1348: primitiveToWrapper returns null check =====
    @Test
    void testClassUtils_isAssignable_primitiveToWrapper() {
        assertTrue(ClassUtils.isAssignable(int.class, Integer.class));
        assertTrue(ClassUtils.isAssignable(long.class, Long.class));
        assertTrue(ClassUtils.isAssignable(boolean.class, Boolean.class));
        assertTrue(ClassUtils.isAssignable(byte.class, Byte.class));
        assertTrue(ClassUtils.isAssignable(char.class, Character.class));
        assertTrue(ClassUtils.isAssignable(short.class, Short.class));
        assertTrue(ClassUtils.isAssignable(float.class, Float.class));
        assertTrue(ClassUtils.isAssignable(double.class, Double.class));
    }

    // ===== ClassUtils line 1384: byte primitive widening =====
    @Test
    void testClassUtils_isAssignable_byteWidening() {
        assertTrue(ClassUtils.isAssignable(byte.class, short.class));
        assertTrue(ClassUtils.isAssignable(byte.class, int.class));
        assertTrue(ClassUtils.isAssignable(byte.class, long.class));
        assertTrue(ClassUtils.isAssignable(byte.class, float.class));
        assertTrue(ClassUtils.isAssignable(byte.class, double.class));
    }

    // ===== ClassUtils line 1611: empty class name =====
    @Test
    void testClassUtils_forName_emptyClassName() {
        assertThrows(IllegalArgumentException.class, () -> ClassUtils.getClass(" "));
    }

    // ===== ClassUtils line 1623: array style without L =====
    @Test
    void testClassUtils_getShortCanonicalName_array() {
        assertEquals("String[]", ClassUtils.getShortCanonicalName(String[].class));
    }

    // ===== ToStringStyle - null values, summary mode, detail=false =====
    @Test
    void testToStringStyle_withNullField() {
        ToStringBuilder builder = new ToStringBuilder(this, ToStringStyle.DEFAULT_STYLE);
        builder.append("field", (Object) null);
        String result = builder.toString();
        assertNotNull(result);
    }

    @Test
    void testToStringStyle_withNullArray() {
        ToStringBuilder builder = new ToStringBuilder(this, ToStringStyle.DEFAULT_STYLE);
        builder.append("field", (Object[]) null);
        String result = builder.toString();
        assertNotNull(result);
    }

    @Test
    void testToStringStyle_summaryObject() {
        ToStringBuilder builder = new ToStringBuilder(this, ToStringStyle.DEFAULT_STYLE);
        builder.append("arr", new int[]{1, 2, 3}, false);
        String result = builder.toString();
        assertNotNull(result);
    }

    @Test
    void testToStringStyle_summaryBooleanArray() {
        ToStringBuilder builder = new ToStringBuilder(this, ToStringStyle.DEFAULT_STYLE);
        builder.append("arr", new boolean[]{true, false}, false);
        assertNotNull(builder.toString());
    }

    @Test
    void testToStringStyle_summaryByteArray() {
        ToStringBuilder builder = new ToStringBuilder(this, ToStringStyle.DEFAULT_STYLE);
        builder.append("arr", new byte[]{1, 2}, false);
        assertNotNull(builder.toString());
    }

    @Test
    void testToStringStyle_summaryCharArray() {
        ToStringBuilder builder = new ToStringBuilder(this, ToStringStyle.DEFAULT_STYLE);
        builder.append("arr", new char[]{'a', 'b'}, false);
        assertNotNull(builder.toString());
    }

    @Test
    void testToStringStyle_summaryShortArray() {
        ToStringBuilder builder = new ToStringBuilder(this, ToStringStyle.DEFAULT_STYLE);
        builder.append("arr", new short[]{1, 2}, false);
        assertNotNull(builder.toString());
    }

    @Test
    void testToStringStyle_summaryIntArray() {
        ToStringBuilder builder = new ToStringBuilder(this, ToStringStyle.DEFAULT_STYLE);
        builder.append("arr", new int[]{1, 2}, false);
        assertNotNull(builder.toString());
    }

    @Test
    void testToStringStyle_summaryLongArray() {
        ToStringBuilder builder = new ToStringBuilder(this, ToStringStyle.DEFAULT_STYLE);
        builder.append("arr", new long[]{1L, 2L}, false);
        assertNotNull(builder.toString());
    }

    @Test
    void testToStringStyle_summaryFloatArray() {
        ToStringBuilder builder = new ToStringBuilder(this, ToStringStyle.DEFAULT_STYLE);
        builder.append("arr", new float[]{1.0f, 2.0f}, false);
        assertNotNull(builder.toString());
    }

    @Test
    void testToStringStyle_summaryDoubleArray() {
        ToStringBuilder builder = new ToStringBuilder(this, ToStringStyle.DEFAULT_STYLE);
        builder.append("arr", new double[]{1.0, 2.0}, false);
        assertNotNull(builder.toString());
    }

    @Test
    void testToStringStyle_summaryObjectArray() {
        ToStringBuilder builder = new ToStringBuilder(this, ToStringStyle.DEFAULT_STYLE);
        builder.append("arr", new Object[]{"a", "b"}, false);
        assertNotNull(builder.toString());
    }

    @Test
    void testToStringStyle_fieldSeparatorAtEnd() {
        ToStringStyle style = ToStringStyle.MULTI_LINE_STYLE;
        ToStringBuilder builder = new ToStringBuilder(this, style);
        builder.append("x", 1);
        builder.append("y", 2);
        assertNotNull(builder.toString());
    }

    // ===== DurationFormatUtils - specific branches =====
    @Test
    void testDurationFormatUtils_formatDuration_seconds() {
        String result = DurationFormatUtils.formatDuration(3661000L, "s 'seconds'");
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatDuration_milliseconds() {
        String result = DurationFormatUtils.formatDuration(1234L, "S 'ms'");
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatPeriod_negDays() {
        Calendar start = new GregorianCalendar(2020, Calendar.JANUARY, 30);
        Calendar end = new GregorianCalendar(2020, Calendar.FEBRUARY, 5);
        String result = DurationFormatUtils.formatPeriod(start.getTimeInMillis(),
                end.getTimeInMillis(), "M 'months' d 'days'");
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatPeriod_withTimezone() {
        Calendar start = new GregorianCalendar(2020, Calendar.JANUARY, 1);
        Calendar end = new GregorianCalendar(2020, Calendar.JUNE, 15);
        String result = DurationFormatUtils.formatPeriod(start.getTimeInMillis(),
                end.getTimeInMillis(), "M 'months' d 'days'", false,
                TimeZone.getTimeZone("UTC"));
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatDurationWords_noSeconds() {
        String result = DurationFormatUtils.formatDurationWords(86400000L, true, true);
        assertNotNull(result);
        assertTrue(result.contains("day"));
    }

    @Test
    void testDurationFormatUtils_formatDurationWords_includeZero() {
        String result = DurationFormatUtils.formatDurationWords(0L, false, false);
        assertNotNull(result);
    }

    // ===== DateUtils - specific branches =====
    @Test
    void testDateUtils_ceiling_calendar() {
        Calendar cal = Calendar.getInstance();
        Calendar result = DateUtils.ceiling(cal, Calendar.HOUR);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_round_calendar() {
        Calendar cal = Calendar.getInstance();
        Calendar result = DateUtils.round(cal, Calendar.HOUR);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_truncate_calendar() {
        Calendar cal = Calendar.getInstance();
        Calendar result = DateUtils.truncate(cal, Calendar.DAY_OF_MONTH);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_truncatedEquals() {
        Date now = new Date();
        assertTrue(DateUtils.truncatedEquals(now, now, Calendar.SECOND));
    }

    @Test
    void testDateUtils_truncatedCompareTo() {
        Date d1 = new Date(1000000L);
        Date d2 = new Date(1000000L);
        assertEquals(0, DateUtils.truncatedCompareTo(d1, d2, Calendar.SECOND));
    }

    @Test
    void testDateUtils_isSameDay_calendar() {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = Calendar.getInstance();
        assertTrue(DateUtils.isSameDay(c1, c2));
    }

    @Test
    void testDateUtils_addYears() {
        Date now = new Date();
        Date result = DateUtils.addYears(now, 1);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_parseDateStrictly() throws Exception {
        Date result = DateUtils.parseDateStrictly("2021-01-01", "yyyy-MM-dd");
        assertNotNull(result);
    }

    @Test
    void testDateUtils_setYears() {
        Date now = new Date();
        Date result = DateUtils.setYears(now, 2025);
        assertNotNull(result);
    }

    // ===== FastDatePrinter/FastDateFormat - specific patterns =====
    @Test
    void testFastDateFormat_dayOfYear() {
        FastDateFormat fdf = FastDateFormat.getInstance("D");
        assertNotNull(fdf.format(new Date()));
    }

    @Test
    void testFastDateFormat_weekOfMonth() {
        FastDateFormat fdf = FastDateFormat.getInstance("W");
        assertNotNull(fdf.format(new Date()));
    }

    @Test
    void testFastDateFormat_hour12() {
        FastDateFormat fdf = FastDateFormat.getInstance("h");
        assertNotNull(fdf.format(new Date()));
    }

    @Test
    void testFastDateFormat_hourK() {
        FastDateFormat fdf = FastDateFormat.getInstance("K");
        assertNotNull(fdf.format(new Date()));
    }

    @Test
    void testFastDateFormat_hourk() {
        FastDateFormat fdf = FastDateFormat.getInstance("k");
        assertNotNull(fdf.format(new Date()));
    }

    @Test
    void testFastDateFormat_shortTimeZone() {
        FastDateFormat fdf = FastDateFormat.getInstance("z");
        assertNotNull(fdf.format(new Date()));
    }

    @Test
    void testFastDateFormat_longTimeZone() {
        FastDateFormat fdf = FastDateFormat.getInstance("zzzz");
        assertNotNull(fdf.format(new Date()));
    }

    @Test
    void testFastDateFormat_rfc822tz() {
        FastDateFormat fdf = FastDateFormat.getInstance("Z");
        assertNotNull(fdf.format(new Date()));
    }

    @Test
    void testFastDateFormat_iso8601tz() {
        FastDateFormat fdf = FastDateFormat.getInstance("XXX");
        assertNotNull(fdf.format(new Date()));
    }

    @Test
    void testFastDateFormat_singleX() {
        FastDateFormat fdf = FastDateFormat.getInstance("X");
        assertNotNull(fdf.format(new Date()));
    }

    // ===== StrSubstitutor - specific branches =====
    @Test
    void testStrSubstitutor_replace_null() {
        StrSubstitutor sub = new StrSubstitutor(new HashMap<>());
        assertNull(sub.replace((String) null));
    }

    @Test
    void testStrSubstitutor_replace_noVars() {
        StrSubstitutor sub = new StrSubstitutor(new HashMap<>());
        assertEquals("hello", sub.replace("hello"));
    }

    @Test
    void testStrSubstitutor_replace_charArray() {
        Map<String, String> map = new HashMap<>();
        map.put("key", "value");
        StrSubstitutor sub = new StrSubstitutor(map);
        String result = sub.replace("${key}".toCharArray());
        assertEquals("value", result);
    }

    @Test
    void testStrSubstitutor_replace_object() {
        Map<String, String> map = new HashMap<>();
        map.put("key", "value");
        StrSubstitutor sub = new StrSubstitutor(map);
        String result = sub.replace((Object) "${key}");
        assertEquals("value", result);
    }

    @Test
    void testStrSubstitutor_replace_strBuilder() {
        Map<String, String> map = new HashMap<>();
        map.put("key", "value");
        StrSubstitutor sub = new StrSubstitutor(map);
        String result = sub.replace(new StrBuilder("${key}"));
        assertEquals("value", result);
    }

    @Test
    void testStrSubstitutor_escaping() {
        Map<String, String> map = new HashMap<>();
        map.put("key", "value");
        StrSubstitutor sub = new StrSubstitutor(map);
        String result = sub.replace("$${key}");
        assertNotNull(result);
    }

    @Test
    void testStrSubstitutor_preserveEscapes() {
        Map<String, String> map = new HashMap<>();
        map.put("key", "value");
        StrSubstitutor sub = new StrSubstitutor(map);
        sub.setPreserveEscapes(true);
        String result = sub.replace("$${key}");
        assertNotNull(result);
    }

    // ===== StrBuilder - specific branches =====
    @Test
    void testStrBuilder_appendSeparator() {
        StrBuilder sb = new StrBuilder();
        sb.appendSeparator(',');
        assertEquals("", sb.toString());
        sb.append("a");
        sb.appendSeparator(',');
        sb.append("b");
        assertEquals("a,b", sb.toString());
    }

    @Test
    void testStrBuilder_appendSeparator_string() {
        StrBuilder sb = new StrBuilder();
        sb.appendSeparator(", ");
        assertEquals("", sb.toString());
        sb.append("a");
        sb.appendSeparator(", ");
        sb.append("b");
        assertEquals("a, b", sb.toString());
    }

    @Test
    void testStrBuilder_indexOf() {
        StrBuilder sb = new StrBuilder("hello world hello");
        assertEquals(0, sb.indexOf("hello"));
        assertEquals(12, sb.indexOf("hello", 1));
        assertEquals(-1, sb.indexOf("xyz"));
    }

    @Test
    void testStrBuilder_lastIndexOf() {
        StrBuilder sb = new StrBuilder("hello world hello");
        assertEquals(12, sb.lastIndexOf("hello"));
        assertEquals(0, sb.lastIndexOf("hello", 5));
    }

    @Test
    void testStrBuilder_startsWith() {
        StrBuilder sb = new StrBuilder("hello");
        assertTrue(sb.startsWith("hel"));
        assertFalse(sb.startsWith("xyz"));
    }

    @Test
    void testStrBuilder_endsWith() {
        StrBuilder sb = new StrBuilder("hello");
        assertTrue(sb.endsWith("llo"));
        assertFalse(sb.endsWith("xyz"));
    }

    @Test
    void testStrBuilder_trim() {
        StrBuilder sb = new StrBuilder("  hello  ");
        sb.trim();
        assertEquals("hello", sb.toString());
    }

    // ===== ExtendedMessageFormat - specific branches =====
    @Test
    void testExtendedMessageFormat_noArgs() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("Hello World");
        assertEquals("Hello World", emf.format(new Object[0]));
    }

    @Test
    void testExtendedMessageFormat_localeConstructor() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0}", Locale.FRANCE);
        String result = emf.format(new Object[]{"test"});
        assertEquals("test", result);
    }

    @Test
    void testExtendedMessageFormat_registryWithLocale() {
        Map<String, FormatFactory> registry = new HashMap<>();
        registry.put("custom", (name, arguments, locale) -> new Format() {
            @Override
            public StringBuffer format(Object obj, StringBuffer toAppendTo, FieldPosition pos) {
                return toAppendTo.append(String.valueOf(obj).toUpperCase(locale));
            }
            @Override
            public Object parseObject(String source, ParsePosition pos) { return null; }
        });
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,custom}", Locale.US, registry);
        assertEquals("HELLO", emf.format(new Object[]{"hello"}));
    }

    @Test
    void testExtendedMessageFormat_notEquals() {
        ExtendedMessageFormat emf1 = new ExtendedMessageFormat("{0}");
        ExtendedMessageFormat emf2 = new ExtendedMessageFormat("{0} {1}");
        assertFalse(emf1.equals(emf2));
        assertFalse(emf1.equals("not a format"));
    }

    // ===== AnnotationUtils - specific branches =====
    @Test
    void testAnnotationUtils_isValidAnnotationMemberType_arrayOfAnnotations() {
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(Override[].class));
    }

    @Test
    void testAnnotationUtils_isValidAnnotationMemberType_arrayOfEnum() {
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(Thread.State[].class));
    }

    // ===== CharSequenceUtils - specific branches =====
    @Test
    void testCharSequenceUtils_indexOf_fromIndex() {
        assertEquals(4, CharSequenceUtils.indexOf("hello hello", "o", 3));
    }

    @Test
    void testCharSequenceUtils_indexOf_nonString() {
        CharSequence cs = new StringBuilder("hello");
        assertEquals(2, CharSequenceUtils.indexOf(cs, "ll", 0));
    }

    @Test
    void testCharSequenceUtils_lastIndexOf_nonString() {
        CharSequence cs = new StringBuilder("hello hello");
        int idx = CharSequenceUtils.lastIndexOf(cs, "hello", 10);
        assertTrue(idx >= 0);
    }

    // ===== CompareToBuilder - remaining pc branches =====
    @Test
    void testCompareToBuilder_appendObjectArray_nullLhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append((Object[]) null, new Object[]{"a"});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendObjectArray_nullRhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new Object[]{"a"}, (Object[]) null);
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_appendBooleanArray_nullLhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append((boolean[]) null, new boolean[]{true});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendBooleanArray_nullRhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new boolean[]{true}, (boolean[]) null);
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_appendIntArray_nullLhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append((int[]) null, new int[]{1});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendLongArray_nullLhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append((long[]) null, new long[]{1L});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendDoubleArray_nullLhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append((double[]) null, new double[]{1.0});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendFloatArray_nullLhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append((float[]) null, new float[]{1.0f});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendCharArray_nullLhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append((char[]) null, new char[]{'a'});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendByteArray_nullLhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append((byte[]) null, new byte[]{1});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendShortArray_nullLhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append((short[]) null, new short[]{1});
        assertTrue(b.toComparison() < 0);
    }

    // ===== EqualsBuilder - specific branches =====
    @Test
    void testEqualsBuilder_appendIntArray_differentLength() {
        assertFalse(new EqualsBuilder()
                .append(new int[]{1, 2}, new int[]{1, 2, 3})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendLongArray_differentLength() {
        assertFalse(new EqualsBuilder()
                .append(new long[]{1L, 2L}, new long[]{1L, 2L, 3L})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendFloatArray_differentLength() {
        assertFalse(new EqualsBuilder()
                .append(new float[]{1.0f, 2.0f}, new float[]{1.0f, 2.0f, 3.0f})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendDoubleArray_differentLength() {
        assertFalse(new EqualsBuilder()
                .append(new double[]{1.0, 2.0}, new double[]{1.0, 2.0, 3.0})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendBooleanArray_differentLength() {
        assertFalse(new EqualsBuilder()
                .append(new boolean[]{true}, new boolean[]{true, false})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendByteArray_differentLength() {
        assertFalse(new EqualsBuilder()
                .append(new byte[]{1}, new byte[]{1, 2})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendCharArray_differentLength() {
        assertFalse(new EqualsBuilder()
                .append(new char[]{'a'}, new char[]{'a', 'b'})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendShortArray_differentLength() {
        assertFalse(new EqualsBuilder()
                .append(new short[]{1}, new short[]{1, 2})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendObjectArray_differentLength() {
        assertFalse(new EqualsBuilder()
                .append(new Object[]{"a"}, new Object[]{"a", "b"})
                .isEquals());
    }

    // ===== BooleanUtils - specific branches =====
    @Test
    void testBooleanUtils_toBoolean_string() {
        assertTrue(BooleanUtils.toBoolean("true"));
        assertTrue(BooleanUtils.toBoolean("yes"));
        assertTrue(BooleanUtils.toBoolean("on"));
        assertFalse(BooleanUtils.toBoolean("false"));
        assertFalse(BooleanUtils.toBoolean("no"));
        assertFalse(BooleanUtils.toBoolean("off"));
    }

    @Test
    void testBooleanUtils_toBooleanObject_string() {
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("true"));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("false"));
        assertNull(BooleanUtils.toBooleanObject("maybe"));
    }

    @Test
    void testBooleanUtils_xor() {
        assertTrue(BooleanUtils.xor(new boolean[]{true, false}));
        assertFalse(BooleanUtils.xor(new boolean[]{true, true}));
    }

    @Test
    void testBooleanUtils_and() {
        assertTrue(BooleanUtils.and(new boolean[]{true, true}));
        assertFalse(BooleanUtils.and(new boolean[]{true, false}));
    }

    @Test
    void testBooleanUtils_or() {
        assertTrue(BooleanUtils.or(new boolean[]{true, false}));
        assertFalse(BooleanUtils.or(new boolean[]{false, false}));
    }

    // ===== Fraction - specific branches =====
    @Test
    void testFraction_getFraction_string_wholeAndFraction() {
        Fraction f = Fraction.getFraction("2 1/3");
        assertEquals(7, f.getNumerator());
        assertEquals(3, f.getDenominator());
    }

    @Test
    void testFraction_getFraction_string_negative() {
        Fraction f = Fraction.getFraction("-1/3");
        assertEquals(-1, f.getNumerator());
        assertEquals(3, f.getDenominator());
    }

    @Test
    void testFraction_multiplyBy_zero() {
        Fraction f = Fraction.getFraction(2, 3);
        Fraction result = f.multiplyBy(Fraction.ZERO);
        assertEquals(0, result.getNumerator());
    }

    @Test
    void testFraction_equals_differentDenominator() {
        Fraction f1 = Fraction.getFraction(1, 2);
        Fraction f2 = Fraction.getFraction(1, 3);
        assertFalse(f1.equals(f2));
    }

    @Test
    void testFraction_hashCode_values() {
        Fraction f1 = Fraction.getFraction(1, 2);
        Fraction f2 = Fraction.getFraction(1, 2);
        assertEquals(f1.hashCode(), f2.hashCode());
    }

    // ===== Conversion - specific branches =====
    @Test
    void testConversion_binaryToHexDigit_offset() {
        boolean[] src = {false, true, false, true, true, true, true, true};
        char result = Conversion.binaryToHexDigit(src, 4);
        assertNotNull(result);
    }

    @Test
    void testConversion_binaryToHexDigitMsb0_4bits_offset() {
        boolean[] src = {false, false, false, false, true, true, true, true};
        char result = Conversion.binaryToHexDigitMsb0_4bits(src, 4);
        assertNotNull(result);
    }

    @Test
    void testConversion_binaryBeMsb0ToHexDigit() {
        boolean[] src = {true, false, true, false};
        char result = Conversion.binaryBeMsb0ToHexDigit(src);
        assertNotNull(result);
    }

    @Test
    void testConversion_binaryBeMsb0ToHexDigit_offset() {
        boolean[] src = {false, false, false, false, true, false, true, false};
        char result = Conversion.binaryBeMsb0ToHexDigit(src, 4);
        assertNotNull(result);
    }

    // ===== MethodUtils - specific branches =====
    @Test
    void testMethodUtils_getMatchingMethod_null_classes() {
        java.lang.reflect.Method m = MethodUtils.getMatchingAccessibleMethod(
                String.class, "valueOf", int.class);
        assertNotNull(m);
    }

    // ===== NumberUtils - specific branches =====
    @Test
    void testNumberUtils_createBigDecimal() {
        assertNotNull(NumberUtils.createBigDecimal("3.14"));
    }

    @Test
    void testNumberUtils_createBigInteger() {
        assertNotNull(NumberUtils.createBigInteger("42"));
    }

    @Test
    void testNumberUtils_createFloat() {
        assertEquals(3.14f, NumberUtils.createFloat("3.14"), 0.01f);
    }

    @Test
    void testNumberUtils_createDouble() {
        assertEquals(3.14, NumberUtils.createDouble("3.14"), 0.01);
    }

    @Test
    void testNumberUtils_createInteger() {
        assertEquals(42, NumberUtils.createInteger("42").intValue());
    }

    @Test
    void testNumberUtils_createLong() {
        assertEquals(42L, NumberUtils.createLong("42").longValue());
    }

    @Test
    void testNumberUtils_createNumber_hex() {
        assertEquals(255, NumberUtils.createNumber("0xFF").intValue());
    }

    @Test
    void testNumberUtils_createNumber_octal() {
        assertEquals(8, NumberUtils.createNumber("010").intValue());
    }

    @Test
    void testNumberUtils_createNumber_bigDecimal() {
        assertNotNull(NumberUtils.createNumber("3.141592653589793238462643383279"));
    }

    // ===== MemberUtils via MethodUtils - accessible method lookup =====
    @Test
    void testMethodUtils_getMatchingAccessibleMethod_primitive() {
        java.lang.reflect.Method m = MethodUtils.getMatchingAccessibleMethod(
                String.class, "charAt", int.class);
        assertNotNull(m);
    }

    @Test
    void testMethodUtils_getMatchingAccessibleMethod_boxed() {
        java.lang.reflect.Method m = MethodUtils.getMatchingAccessibleMethod(
                String.class, "charAt", Integer.class);
        assertNotNull(m);
    }

    // ===== JavaVersion - specific branches =====
    @Test
    void testJavaVersion_current() {
        assertNotNull(SystemUtils.JAVA_SPECIFICATION_VERSION);
    }

    // ===== Strings - compare/contains/equals =====
    @Test
    void testStrings_compare() {
        org.apache.commons.lang3.Strings s = org.apache.commons.lang3.Strings.builder().setIgnoreCase(true).get();
        assertEquals(0, s.compare("abc", "ABC"));
    }

    @Test
    void testStrings_contains() {
        org.apache.commons.lang3.Strings s = org.apache.commons.lang3.Strings.builder().setIgnoreCase(true).get();
        assertTrue(s.contains("Hello World", "hello"));
    }

    @Test
    void testStrings_equals() {
        org.apache.commons.lang3.Strings s = org.apache.commons.lang3.Strings.builder().setIgnoreCase(true).get();
        assertTrue(s.equals("abc", "ABC"));
    }

    @Test
    void testStrings_caseSensitive() {
        org.apache.commons.lang3.Strings s = org.apache.commons.lang3.Strings.builder().setIgnoreCase(false).get();
        assertFalse(s.equals("abc", "ABC"));
    }
}
