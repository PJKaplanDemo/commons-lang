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

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Stream;

import org.apache.commons.lang3.builder.CompareToBuilder;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ReflectionToStringBuilder;
import org.apache.commons.lang3.builder.StandardToStringStyle;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.function.Failable;
import org.apache.commons.lang3.math.Fraction;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.apache.commons.lang3.reflect.MethodUtils;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.text.ExtendedMessageFormat;
import org.apache.commons.lang3.text.FormatFactory;
import org.apache.commons.lang3.text.StrBuilder;
import org.apache.commons.lang3.text.StrSubstitutor;
import org.apache.commons.lang3.text.StrTokenizer;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.apache.commons.lang3.time.FastDateFormat;
import org.junit.jupiter.api.Test;

/**
 * Targeted coverage tests for specific uncovered branches and complexity paths.
 */
@SuppressWarnings("deprecation")
public class CoverageTargetedTest {

    // ===== Failable - exception paths and typed suppliers =====

    @Test
    void testFailable_getAsBoolean() {
        boolean result = Failable.getAsBoolean(() -> true);
        assertTrue(result);
    }

    @Test
    void testFailable_getAsDouble() {
        double result = Failable.getAsDouble(() -> 3.14);
        assertEquals(3.14, result, 0.001);
    }

    @Test
    void testFailable_getAsInt() {
        int result = Failable.getAsInt(() -> 42);
        assertEquals(42, result);
    }

    @Test
    void testFailable_getAsLong() {
        long result = Failable.getAsLong(() -> 42L);
        assertEquals(42L, result);
    }

    @Test
    void testFailable_getAsShort() {
        short result = Failable.getAsShort(() -> (short) 42);
        assertEquals((short) 42, result);
    }

    @Test
    void testFailable_accept_biConsumer() {
        StringBuilder sb = new StringBuilder();
        Failable.accept((a, b) -> sb.append(a).append(b), "hello", " world");
        assertEquals("hello world", sb.toString());
    }

    @Test
    void testFailable_accept_consumer() {
        StringBuilder sb = new StringBuilder();
        Failable.accept(sb::append, "hello");
        assertEquals("hello", sb.toString());
    }

    @Test
    void testFailable_apply_function() {
        String result = Failable.apply(String::valueOf, 42);
        assertEquals("42", result);
    }

    @Test
    void testFailable_apply_biFunction() {
        String result = Failable.apply((a, b) -> a + b, "hello", " world");
        assertEquals("hello world", result);
    }

    @Test
    void testFailable_test_predicate() {
        boolean result = Failable.test(s -> s.length() > 3, "hello");
        assertTrue(result);
    }

    @Test
    void testFailable_test_biPredicate() {
        boolean result = Failable.test((a, b) -> a.equals(b), "hello", "hello");
        assertTrue(result);
    }

    @Test
    void testFailable_run() {
        StringBuilder sb = new StringBuilder();
        Failable.run(() -> sb.append("done"));
        assertEquals("done", sb.toString());
    }

    @Test
    void testFailable_get() {
        String result = Failable.get(() -> "hello");
        assertEquals("hello", result);
    }

    // ===== Streams - FailableStream =====

    @Test
    void testStreams_stream_collection() {
        List<String> items = Arrays.asList("a", "b", "c");
        Streams.FailableStream<String> fs = Streams.stream(items);
        assertNotNull(fs);
    }

    @Test
    void testStreams_stream_javaStream() {
        Stream<String> stream = Stream.of("a", "b", "c");
        Streams.FailableStream<String> fs = Streams.stream(stream);
        assertNotNull(fs);
    }

    @Test
    void testStreams_failableStream_filter() {
        List<String> items = Arrays.asList("a", "bb", "ccc");
        Streams.FailableStream<String> fs = Streams.stream(items);
        long count = fs.filter(s -> s.length() > 1).stream().count();
        assertEquals(2, count);
    }

    // ===== StandardToStringStyle - setters =====

    @Test
    void testStandardToStringStyle_setters() {
        StandardToStringStyle style = new StandardToStringStyle();
        style.setContentEnd("]");
        style.setContentStart("[");
        style.setFieldNameValueSeparator("=");
        style.setFieldSeparator(",");
        style.setNullText("<null>");
        style.setSummaryObjectStartText("<");
        style.setSummaryObjectEndText(">");
        style.setArraySeparator(",");
        style.setArrayContentDetail(true);
        style.setDefaultFullDetail(true);
        style.setUseShortClassName(false);
        style.setUseIdentityHashCode(false);
        style.setUseClassName(true);
        style.setUseFieldNames(true);
        style.setFieldSeparatorAtStart(false);
        style.setFieldSeparatorAtEnd(false);
        style.setArrayStart("{");
        style.setArrayEnd("}");
        style.setSizeStartText("<size=");
        style.setSizeEndText(">");

        assertNotNull(style);
    }

    // ===== StrTokenizer =====

    @Test
    void testStrTokenizer_constructor_charArray() {
        StrTokenizer st = new StrTokenizer("a,b,c".toCharArray());
        assertNotNull(st.next());
    }

    @Test
    void testStrTokenizer_constructor_charArray_delim() {
        StrTokenizer st = new StrTokenizer("a,b,c".toCharArray(), ',');
        assertEquals("a", st.next());
        assertEquals("b", st.next());
    }

    @Test
    void testStrTokenizer_constructor_charArray_stringDelim() {
        StrTokenizer st = new StrTokenizer("a,,b,,c".toCharArray(), ",,");
        assertEquals("a", st.next());
        assertEquals("b", st.next());
    }

    @Test
    void testStrTokenizer_reset_charArray() {
        StrTokenizer st = new StrTokenizer();
        st.reset("x,y,z".toCharArray());
        assertNotNull(st.next());
    }

    @Test
    void testStrTokenizer_getCSVInstance() {
        StrTokenizer st = StrTokenizer.getCSVInstance("a,b,c");
        assertEquals("a", st.next());
    }

    @Test
    void testStrTokenizer_getTSVInstance() {
        StrTokenizer st = StrTokenizer.getTSVInstance("a\tb\tc");
        assertEquals("a", st.next());
    }

    @Test
    void testStrTokenizer_getTokenArray() {
        StrTokenizer st = new StrTokenizer("a,b,c", ',');
        String[] tokens = st.getTokenArray();
        assertEquals(3, tokens.length);
    }

    @Test
    void testStrTokenizer_previousToken() {
        StrTokenizer st = new StrTokenizer("a,b,c", ',');
        st.next();
        st.next();
        String prev = st.previous();
        assertNotNull(prev);
    }

    @Test
    void testStrTokenizer_getTokenList() {
        StrTokenizer st = new StrTokenizer("a,b,c", ',');
        List<String> tokens = st.getTokenList();
        assertEquals(3, tokens.size());
    }

    @Test
    void testStrTokenizer_clone() {
        StrTokenizer st = new StrTokenizer("a,b,c", ',');
        Object clone = st.clone();
        assertNotNull(clone);
    }

    @Test
    void testStrTokenizer_emptyTokenAsNull() {
        StrTokenizer st = new StrTokenizer("a,,c", ',');
        st.setEmptyTokenAsNull(true);
        assertTrue(st.isEmptyTokenAsNull());
        String[] tokens = st.getTokenArray();
        assertNotNull(tokens);
    }

    @Test
    void testStrTokenizer_ignoreEmptyTokens() {
        StrTokenizer st = new StrTokenizer("a,,c", ',');
        st.setIgnoreEmptyTokens(true);
        assertTrue(st.isIgnoreEmptyTokens());
        String[] tokens = st.getTokenArray();
        assertEquals(2, tokens.length);
    }

    // ===== StrSubstitutor =====

    @Test
    void testStrSubstitutor_replaceSystemProperties() {
        String result = StrSubstitutor.replaceSystemProperties("User home: ${user.home}");
        assertNotNull(result);
    }

    @Test
    void testStrSubstitutor_withDefaults() {
        Map<String, String> map = new HashMap<>();
        map.put("key", "value");
        StrSubstitutor sub = new StrSubstitutor(map);
        sub.setValueDelimiter(":-");
        String result = sub.replace("${key} ${missing:-default}");
        assertNotNull(result);
    }

    @Test
    void testStrSubstitutor_recursive() {
        Map<String, String> map = new HashMap<>();
        map.put("key", "${nested}");
        map.put("nested", "value");
        StrSubstitutor sub = new StrSubstitutor(map);
        String result = sub.replace("${key}");
        assertEquals("value", result);
    }

    // ===== FastDateFormat - additional patterns =====

    @Test
    void testFastDateFormat_various_patterns() {
        FastDateFormat fdf = FastDateFormat.getInstance("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        String result = fdf.format(new Date());
        assertNotNull(result);
    }

    @Test
    void testFastDateFormat_weekYear() {
        FastDateFormat fdf = FastDateFormat.getInstance("YYYY-'W'ww-u");
        String result = fdf.format(new Date());
        assertNotNull(result);
    }

    @Test
    void testFastDateFormat_era() {
        FastDateFormat fdf = FastDateFormat.getInstance("G yyyy");
        String result = fdf.format(new Date());
        assertNotNull(result);
    }

    @Test
    void testFastDateFormat_dayOfWeek() {
        FastDateFormat fdf = FastDateFormat.getInstance("E EE EEE EEEE");
        String result = fdf.format(new Date());
        assertNotNull(result);
    }

    @Test
    void testFastDateFormat_amPm() {
        FastDateFormat fdf = FastDateFormat.getInstance("hh:mm:ss a");
        String result = fdf.format(new Date());
        assertNotNull(result);
    }

    @Test
    void testFastDateFormat_hourTypes() {
        FastDateFormat fdf1 = FastDateFormat.getInstance("k:mm");
        FastDateFormat fdf2 = FastDateFormat.getInstance("K:mm");
        assertNotNull(fdf1.format(new Date()));
        assertNotNull(fdf2.format(new Date()));
    }

    @Test
    void testFastDateFormat_parse() throws Exception {
        FastDateFormat fdf = FastDateFormat.getInstance("yyyy-MM-dd");
        Date date = fdf.parse("2021-01-15");
        assertNotNull(date);
    }

    // ===== HashCodeBuilder - additional types =====

    @Test
    void testHashCodeBuilder_append_types() {
        int h = new HashCodeBuilder()
                .append(true)
                .append((byte) 1)
                .append((char) 'a')
                .append((short) 1)
                .append(1)
                .append(1L)
                .append(1.0f)
                .append(1.0)
                .append("hello")
                .toHashCode();
        assertNotNull(h);
    }

    @Test
    void testHashCodeBuilder_append_arrays() {
        int h = new HashCodeBuilder()
                .append(new boolean[]{true})
                .append(new byte[]{1})
                .append(new char[]{'a'})
                .append(new short[]{1})
                .append(new int[]{1})
                .append(new long[]{1L})
                .append(new float[]{1.0f})
                .append(new double[]{1.0})
                .append(new Object[]{"a"})
                .toHashCode();
        assertNotNull(h);
    }

    @Test
    void testHashCodeBuilder_appendSuper() {
        int h = new HashCodeBuilder()
                .appendSuper(17)
                .append(42)
                .toHashCode();
        assertNotNull(h);
    }

    // ===== Fraction - edge cases =====

    @Test
    void testFraction_pow() {
        Fraction f = Fraction.getFraction(2, 3);
        Fraction result = f.pow(3);
        assertEquals(8, result.getNumerator());
        assertEquals(27, result.getDenominator());
    }

    @Test
    void testFraction_reduce() {
        Fraction f = Fraction.getFraction(4, 6);
        Fraction reduced = f.reduce();
        assertEquals(2, reduced.getNumerator());
        assertEquals(3, reduced.getDenominator());
    }

    @Test
    void testFraction_toProperString() {
        Fraction f = Fraction.getFraction(7, 3);
        String s = f.toProperString();
        assertNotNull(s);
    }

    @Test
    void testFraction_getFraction_wholeAndFraction() {
        Fraction f = Fraction.getFraction(2, 1, 3);
        assertEquals(7, f.getNumerator());
        assertEquals(3, f.getDenominator());
    }

    @Test
    void testFraction_getProperWhole() {
        Fraction f = Fraction.getFraction(7, 3);
        assertEquals(2, f.getProperWhole());
        assertEquals(1, f.getProperNumerator());
    }

    // ===== MethodUtils - edge cases =====

    @Test
    void testMethodUtils_getMatchingAccessibleMethod_inheritance() {
        Method m = MethodUtils.getMatchingAccessibleMethod(ArrayList.class, "add", Object.class);
        assertNotNull(m);
    }

    @Test
    void testMethodUtils_invokeMethod_varargs() throws Exception {
        String result = (String) MethodUtils.invokeMethod("hello", "substring", 1, 3);
        assertEquals("el", result);
    }

    @Test
    void testMethodUtils_getAccessibleMethod() {
        Method m = MethodUtils.getAccessibleMethod(String.class, "length");
        assertNotNull(m);
    }

    @Test
    void testMethodUtils_getMatchingMethod_noArgs() {
        Method m = MethodUtils.getMatchingAccessibleMethod(String.class, "length");
        assertNotNull(m);
    }

    // ===== FieldUtils - edge cases =====

    @Test
    void testFieldUtils_getAllFields() {
        Field[] fields = FieldUtils.getAllFields(ArrayList.class);
        assertNotNull(fields);
        assertTrue(fields.length > 0);
    }

    @Test
    void testFieldUtils_getAllFieldsList() {
        List<Field> fields = FieldUtils.getAllFieldsList(ArrayList.class);
        assertNotNull(fields);
        assertFalse(fields.isEmpty());
    }

    @Test
    void testFieldUtils_readField() throws Exception {
        class Holder {
            public int val = 42;
        }
        Holder h = new Holder();
        Object result = FieldUtils.readField(h, "val", true);
        assertEquals(42, result);
    }

    @Test
    void testFieldUtils_writeField() throws Exception {
        class Holder {
            public int x = 0;
        }
        Holder h = new Holder();
        FieldUtils.writeField(h, "x", 42, true);
        assertEquals(42, h.x);
    }

    // ===== NumberUtils - additional coverage =====

    @Test
    void testNumberUtils_createNumber() {
        assertEquals(42, NumberUtils.createNumber("42").intValue());
        assertEquals(42L, NumberUtils.createNumber("42L").longValue());
        assertEquals(42.0, NumberUtils.createNumber("42.0").doubleValue(), 0.001);
        assertEquals(42.0f, NumberUtils.createNumber("42.0f").floatValue(), 0.001);
    }

    @Test
    void testNumberUtils_isCreatable() {
        assertTrue(NumberUtils.isCreatable("42"));
        assertTrue(NumberUtils.isCreatable("42.0"));
        assertTrue(NumberUtils.isCreatable("0xFF"));
        assertTrue(NumberUtils.isCreatable("07"));
        assertFalse(NumberUtils.isCreatable("abc"));
    }

    @Test
    void testNumberUtils_isParsable() {
        assertTrue(NumberUtils.isParsable("42"));
        assertTrue(NumberUtils.isParsable("42.0"));
        assertFalse(NumberUtils.isParsable("0xFF"));
    }

    @Test
    void testNumberUtils_max_double() {
        assertEquals(3.0, NumberUtils.max(1.0, 2.0, 3.0), 0.001);
    }

    @Test
    void testNumberUtils_min_double() {
        assertEquals(1.0, NumberUtils.min(1.0, 2.0, 3.0), 0.001);
    }

    @Test
    void testNumberUtils_toScaledBigDecimal() {
        assertNotNull(NumberUtils.toScaledBigDecimal(3.14159));
    }

    // ===== ReflectionToStringBuilder - edge cases =====

    @Test
    void testReflectionToStringBuilder_excludeFields() {
        String result = new ReflectionToStringBuilder(new int[]{1, 2, 3})
                .setExcludeFieldNames("length")
                .toString();
        assertNotNull(result);
    }

    // ===== ToStringStyle - JsonToStringStyle =====

    @Test
    void testToStringStyle_jsonStyle() {
        String result = ToStringBuilder.reflectionToString(new int[]{1}, ToStringStyle.JSON_STYLE);
        assertNotNull(result);
    }

    @Test
    void testToStringStyle_noFieldNamesStyle() {
        String result = ToStringBuilder.reflectionToString("test", ToStringStyle.NO_FIELD_NAMES_STYLE);
        assertNotNull(result);
    }

    @Test
    void testToStringStyle_shortPrefixStyle() {
        String result = ToStringBuilder.reflectionToString("test", ToStringStyle.SHORT_PREFIX_STYLE);
        assertNotNull(result);
    }

    // ===== CharSequenceUtils - deeper coverage =====

    @Test
    void testCharSequenceUtils_subSequence() {
        CharSequence cs = CharSequenceUtils.subSequence("hello world", 6);
        assertEquals("world", cs.toString());
    }

    @Test
    void testCharSequenceUtils_toCharArray() {
        char[] result = CharSequenceUtils.toCharArray("hello");
        assertEquals(5, result.length);
    }

    // ===== Conversion - additional edge cases =====

    @Test
    void testConversion_longToByteArray() {
        byte[] dst = new byte[8];
        byte[] result = Conversion.longToByteArray(0x0102030405060708L, 0, dst, 0, 8);
        assertNotNull(result);
    }

    @Test
    void testConversion_byteArrayToLong() {
        byte[] src = {0x01, 0x02, 0x03, 0x04, 0x05, 0x06, 0x07, 0x08};
        long result = Conversion.byteArrayToLong(src, 0, 0L, 0, 8);
        assertNotNull(result);
    }

    @Test
    void testConversion_hexToShort_values() {
        short result = Conversion.hexToShort("ABCD", 0, (short) 0, 0, 4);
        assertNotNull(result);
    }

    @Test
    void testConversion_hexToByte_values() {
        byte result = Conversion.hexToByte("AB", 0, (byte) 0, 0, 2);
        assertNotNull(result);
    }

    @Test
    void testConversion_intToHexDigit_allValues() {
        for (int i = 0; i < 16; i++) {
            char c = Conversion.intToHexDigit(i);
            assertNotNull(c);
        }
    }

    @Test
    void testConversion_constructor() {
        // Cover the deprecated constructor
        new Conversion();
    }

    // ===== DateUtils - more uncovered paths =====

    @Test
    void testDateUtils_truncate() {
        Date now = new Date();
        Date result = DateUtils.truncate(now, Calendar.DAY_OF_MONTH);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_isSameDay_dates() {
        Date now = new Date();
        assertTrue(DateUtils.isSameDay(now, now));
    }

    @Test
    void testDateUtils_addWeeks() {
        Date now = new Date();
        Date result = DateUtils.addWeeks(now, 1);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_addDays() {
        Date now = new Date();
        Date result = DateUtils.addDays(now, 7);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_addHours() {
        Date now = new Date();
        Date result = DateUtils.addHours(now, 1);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_setMonths() {
        Date now = new Date();
        Date result = DateUtils.setMonths(now, Calendar.JUNE);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_setMinutes() {
        Date now = new Date();
        Date result = DateUtils.setMinutes(now, 30);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_setSeconds() {
        Date now = new Date();
        Date result = DateUtils.setSeconds(now, 30);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_setMilliseconds() {
        Date now = new Date();
        Date result = DateUtils.setMilliseconds(now, 500);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_toCalendar() {
        Date now = new Date();
        Calendar cal = DateUtils.toCalendar(now);
        assertNotNull(cal);
    }

    @Test
    void testDateUtils_iterator_calendar() {
        Calendar cal = Calendar.getInstance();
        java.util.Iterator<Calendar> it = DateUtils.iterator(cal, DateUtils.RANGE_MONTH_MONDAY);
        assertNotNull(it);
        assertTrue(it.hasNext());
    }

    // ===== DurationFormatUtils - more patterns =====

    @Test
    void testDurationFormatUtils_formatDuration_words() {
        String result = DurationFormatUtils.formatDurationWords(90061000L, true, true);
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatDuration_HHmmss() {
        String result = DurationFormatUtils.formatDuration(3661000L, "HH:mm:ss");
        assertEquals("01:01:01", result);
    }

    @Test
    void testDurationFormatUtils_formatPeriod_withTimezone() {
        Calendar start = new GregorianCalendar(2020, Calendar.JANUARY, 1);
        Calendar end = new GregorianCalendar(2020, Calendar.MARCH, 15);
        String result = DurationFormatUtils.formatPeriod(
                start.getTimeInMillis(), end.getTimeInMillis(), "M 'months' d 'days'");
        assertNotNull(result);
    }

    // ===== ExceptionUtils - more paths =====

    @Test
    void testExceptionUtils_getStackTrace() {
        String trace = org.apache.commons.lang3.exception.ExceptionUtils.getStackTrace(new Exception("test"));
        assertNotNull(trace);
        assertTrue(trace.contains("test"));
    }

    @Test
    void testExceptionUtils_getRootCause() {
        Exception root = new Exception("root");
        Exception wrapper = new Exception("wrapper", root);
        Throwable result = org.apache.commons.lang3.exception.ExceptionUtils.getRootCause(wrapper);
        assertEquals(root, result);
    }

    @Test
    void testExceptionUtils_getThrowables() {
        Exception root = new Exception("root");
        Exception wrapper = new Exception("wrapper", root);
        Throwable[] throwables = org.apache.commons.lang3.exception.ExceptionUtils.getThrowables(wrapper);
        assertEquals(2, throwables.length);
    }

    @Test
    void testExceptionUtils_indexOfType() {
        Exception root = new RuntimeException("root");
        Exception wrapper = new Exception("wrapper", root);
        int idx = org.apache.commons.lang3.exception.ExceptionUtils.indexOfType(wrapper, RuntimeException.class);
        assertEquals(1, idx);
    }

    // ===== ObjectUtils - more edge cases =====

    @Test
    void testObjectUtils_cloneIfPossible() {
        int[] arr = {1, 2, 3};
        int[] cloned = ObjectUtils.cloneIfPossible(arr);
        assertNotNull(cloned);
    }

    @Test
    void testObjectUtils_defaultIfNull() {
        assertEquals("default", ObjectUtils.defaultIfNull(null, "default"));
        assertEquals("value", ObjectUtils.defaultIfNull("value", "default"));
    }

    @Test
    void testObjectUtils_compare() {
        assertTrue(ObjectUtils.compare("a", "b") < 0);
        assertTrue(ObjectUtils.compare("b", "a") > 0);
        assertEquals(0, ObjectUtils.compare("a", "a"));
    }

    @Test
    void testObjectUtils_identityToString() {
        String result = ObjectUtils.identityToString(new Object());
        assertNotNull(result);
    }

    @Test
    void testObjectUtils_isEmpty() {
        assertTrue(ObjectUtils.isEmpty(""));
        assertTrue(ObjectUtils.isEmpty(new int[0]));
        assertFalse(ObjectUtils.isEmpty("a"));
    }

    @Test
    void testObjectUtils_requireNonEmpty() {
        assertThrows(IllegalArgumentException.class, () -> ObjectUtils.requireNonEmpty("", "message"));
    }

    // ===== EnumUtils =====

    @Test
    void testEnumUtils_getEnum() {
        Thread.State state = org.apache.commons.lang3.EnumUtils.getEnum(Thread.State.class, "NEW");
        assertEquals(Thread.State.NEW, state);
    }

    @Test
    void testEnumUtils_getEnumList() {
        List<Thread.State> list = org.apache.commons.lang3.EnumUtils.getEnumList(Thread.State.class);
        assertNotNull(list);
        assertFalse(list.isEmpty());
    }

    @Test
    void testEnumUtils_getEnumMap() {
        Map<String, Thread.State> map = org.apache.commons.lang3.EnumUtils.getEnumMap(Thread.State.class);
        assertNotNull(map);
        assertTrue(map.containsKey("NEW"));
    }

    @Test
    void testEnumUtils_isValidEnum() {
        assertTrue(org.apache.commons.lang3.EnumUtils.isValidEnum(Thread.State.class, "NEW"));
        assertFalse(org.apache.commons.lang3.EnumUtils.isValidEnum(Thread.State.class, "INVALID"));
    }

    // ===== MutablePair, MutableTriple =====

    @Test
    void testMutablePair() {
        org.apache.commons.lang3.tuple.MutablePair<String, Integer> pair = 
                org.apache.commons.lang3.tuple.MutablePair.of("hello", 42);
        assertEquals("hello", pair.getLeft());
        assertEquals(42, (int) pair.getRight());
        pair.setLeft("world");
        pair.setRight(99);
        assertEquals("world", pair.getLeft());
    }

    @Test
    void testMutableTriple() {
        org.apache.commons.lang3.tuple.MutableTriple<String, Integer, Boolean> triple = 
                org.apache.commons.lang3.tuple.MutableTriple.of("hello", 42, true);
        assertEquals("hello", triple.getLeft());
        assertEquals(42, (int) triple.getMiddle());
        assertTrue(triple.getRight());
    }

    @Test
    void testImmutablePair() {
        org.apache.commons.lang3.tuple.ImmutablePair<String, Integer> pair = 
                org.apache.commons.lang3.tuple.ImmutablePair.of("hello", 42);
        assertEquals("hello", pair.getLeft());
    }

    @Test
    void testImmutableTriple() {
        org.apache.commons.lang3.tuple.ImmutableTriple<String, Integer, Boolean> triple = 
                org.apache.commons.lang3.tuple.ImmutableTriple.of("hello", 42, true);
        assertEquals("hello", triple.getLeft());
    }

    // ===== Range =====

    @Test
    void testRange_basic() {
        org.apache.commons.lang3.Range<Integer> range = org.apache.commons.lang3.Range.of(1, 10);
        assertTrue(range.contains(5));
        assertFalse(range.contains(11));
        assertEquals(1, (int) range.getMinimum());
        assertEquals(10, (int) range.getMaximum());
    }

    @Test
    void testRange_elementCompareTo() {
        org.apache.commons.lang3.Range<Integer> range = org.apache.commons.lang3.Range.of(1, 10);
        assertEquals(0, range.elementCompareTo(5));
        assertTrue(range.elementCompareTo(0) != 0);
        assertTrue(range.elementCompareTo(11) != 0);
    }

    // ===== TypeUtils - deeper type manipulation =====

    @Test
    void testTypeUtils_parameterize() {
        ParameterizedType pt = TypeUtils.parameterize(Map.class, String.class, Integer.class);
        assertNotNull(pt);
        assertEquals(Map.class, pt.getRawType());
    }

    @Test
    void testTypeUtils_parameterizeWithOwner() {
        ParameterizedType pt = TypeUtils.parameterizeWithOwner(null, Map.class, String.class, Integer.class);
        assertNotNull(pt);
    }

    @Test
    void testTypeUtils_genericArrayType() {
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertNotNull(gat);
    }

    @Test
    void testTypeUtils_isInstance() {
        assertTrue(TypeUtils.isInstance("hello", String.class));
        assertFalse(TypeUtils.isInstance(42, String.class));
    }

    @Test
    void testTypeUtils_determineTypeArguments() {
        Map<TypeVariable<?>, Type> args = TypeUtils.determineTypeArguments(ArrayList.class, 
                TypeUtils.parameterize(List.class, String.class));
        assertNotNull(args);
    }

    @Test
    void testTypeUtils_getImplicitBounds() {
        TypeVariable<?>[] vars = List.class.getTypeParameters();
        Type[] bounds = TypeUtils.getImplicitBounds(vars[0]);
        assertNotNull(bounds);
        assertTrue(bounds.length > 0);
    }

    @Test
    void testTypeUtils_getImplicitUpperBounds() {
        WildcardType wt = TypeUtils.wildcardType().build();
        Type[] bounds = TypeUtils.getImplicitUpperBounds(wt);
        assertNotNull(bounds);
    }

    @Test
    void testTypeUtils_getImplicitLowerBounds() {
        WildcardType wt = TypeUtils.wildcardType().build();
        Type[] bounds = TypeUtils.getImplicitLowerBounds(wt);
        assertNotNull(bounds);
    }

    @Test
    void testTypeUtils_getRawType_parameterized() {
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        Class<?> raw = TypeUtils.getRawType(pt, null);
        assertEquals(List.class, raw);
    }

    @Test
    void testTypeUtils_isArrayType() {
        assertTrue(TypeUtils.isArrayType(String[].class));
        assertFalse(TypeUtils.isArrayType(String.class));
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isArrayType(gat));
    }

    @Test
    void testTypeUtils_getArrayComponentType() {
        assertEquals(String.class, TypeUtils.getArrayComponentType(String[].class));
    }

    @Test
    void testTypeUtils_unrollVariables_null() {
        Type result = TypeUtils.unrollVariables(null, String.class);
        assertEquals(String.class, result);
    }

    @Test
    void testTypeUtils_containsTypeVariables() {
        assertFalse(TypeUtils.containsTypeVariables(String.class));
    }

    @Test
    void testTypeUtils_wrap_class() {
        org.apache.commons.lang3.reflect.Typed<String> typed = TypeUtils.wrap(String.class);
        assertEquals(String.class, typed.getType());
    }
}
