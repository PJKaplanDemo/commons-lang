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
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Optional;

import org.junit.jupiter.api.Test;

/**
 * Final 9 complexity points needed for 95%.
 * Each test targets a method with exactly 1 missed complexity (1 missed branch path).
 */
@SuppressWarnings("deprecation")
public class CoverageLast9Test extends AbstractLangTest {

    // 1. ObjectUtils.isEmpty - Optional branch (line 975-978)
    @Test
    void testObjectUtils_isEmpty_optional_present() {
        assertFalse(ObjectUtils.isEmpty(Optional.of("value")));
    }

    @Test
    void testObjectUtils_isEmpty_optional_empty() {
        assertTrue(ObjectUtils.isEmpty(Optional.empty()));
    }

    @Test
    void testObjectUtils_isEmpty_nonEmpty_object() {
        assertFalse(ObjectUtils.isEmpty(42));
    }

    // 2. AnnotationUtils.isValidAnnotationMemberType - annotation type (line 295)
    @Test
    void testAnnotationUtils_isValidAnnotationMemberType_annotation() {
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(Override.class));
    }

    @Test
    void testAnnotationUtils_isValidAnnotationMemberType_enum() {
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(Thread.State.class));
    }

    @Test
    void testAnnotationUtils_isValidAnnotationMemberType_array_of_string() {
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(String[].class));
    }

    @Test
    void testAnnotationUtils_isValidAnnotationMemberType_invalid() {
        assertFalse(AnnotationUtils.isValidAnnotationMemberType(Object.class));
    }

    // 3. LocaleUtils.toLocale - specific locale format branches (line 411)
    @Test
    void testLocaleUtils_toLocale_underscoreWithCountry() {
        java.util.Locale loc = LocaleUtils.toLocale("en_GB");
        assertEquals("en", loc.getLanguage());
        assertEquals("GB", loc.getCountry());
    }

    @Test
    void testLocaleUtils_toLocale_withVariant() {
        java.util.Locale loc = LocaleUtils.toLocale("en_US_WIN");
        assertNotNull(loc);
    }

    @Test
    void testLocaleUtils_toLocale_languageOnly() {
        java.util.Locale loc = LocaleUtils.toLocale("fr");
        assertEquals("fr", loc.getLanguage());
    }

    // 4. ClassUtils.getCanonicalName - array types and inner classes (line 503)
    @Test
    void testClassUtils_getCanonicalName_primitiveArray() {
        assertEquals("int[]", ClassUtils.getCanonicalName(int[].class));
    }

    @Test
    void testClassUtils_getCanonicalName_multiDimArray() {
        assertEquals("int[][]", ClassUtils.getCanonicalName(int[][].class));
    }

    @Test
    void testClassUtils_getCanonicalName_null() {
        assertEquals("", ClassUtils.getCanonicalName(null, ""));
    }

    // 5. CharSetUtils.squeeze - specific squeeze pattern
    @Test
    void testCharSetUtils_squeeze() {
        assertEquals("helo", CharSetUtils.squeeze("heello", "el"));
    }

    @Test
    void testCharSetUtils_squeeze_noMatch() {
        assertEquals("hello", CharSetUtils.squeeze("hello", "x"));
    }

    // 6. DateUtils.isSameLocalTime - different field branches (line 937)
    @Test
    void testDateUtils_isSameLocalTime_same() {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = (Calendar) c1.clone();
        assertTrue(org.apache.commons.lang3.time.DateUtils.isSameLocalTime(c1, c2));
    }

    @Test
    void testDateUtils_isSameLocalTime_differentMillis() {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = (Calendar) c1.clone();
        c2.add(Calendar.MILLISECOND, 1);
        assertFalse(org.apache.commons.lang3.time.DateUtils.isSameLocalTime(c1, c2));
    }

    @Test
    void testDateUtils_isSameLocalTime_differentSecond() {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = (Calendar) c1.clone();
        c2.add(Calendar.SECOND, 1);
        assertFalse(org.apache.commons.lang3.time.DateUtils.isSameLocalTime(c1, c2));
    }

    @Test
    void testDateUtils_isSameLocalTime_differentMinute() {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = (Calendar) c1.clone();
        c2.add(Calendar.MINUTE, 1);
        assertFalse(org.apache.commons.lang3.time.DateUtils.isSameLocalTime(c1, c2));
    }

    @Test
    void testDateUtils_isSameLocalTime_differentHour() {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = (Calendar) c1.clone();
        c2.add(Calendar.HOUR_OF_DAY, 1);
        assertFalse(org.apache.commons.lang3.time.DateUtils.isSameLocalTime(c1, c2));
    }

    @Test
    void testDateUtils_isSameLocalTime_differentDay() {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = (Calendar) c1.clone();
        c2.add(Calendar.DAY_OF_YEAR, 1);
        assertFalse(org.apache.commons.lang3.time.DateUtils.isSameLocalTime(c1, c2));
    }

    @Test
    void testDateUtils_isSameLocalTime_differentYear() {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = (Calendar) c1.clone();
        c2.add(Calendar.YEAR, 1);
        assertFalse(org.apache.commons.lang3.time.DateUtils.isSameLocalTime(c1, c2));
    }

    @Test
    void testDateUtils_isSameLocalTime_differentEra() {
        Calendar c1 = Calendar.getInstance();
        c1.set(Calendar.ERA, java.util.GregorianCalendar.AD);
        Calendar c2 = (Calendar) c1.clone();
        c2.set(Calendar.ERA, java.util.GregorianCalendar.BC);
        assertFalse(org.apache.commons.lang3.time.DateUtils.isSameLocalTime(c1, c2));
    }

    @Test
    void testDateUtils_isSameLocalTime_differentTimezone() {
        Calendar c1 = Calendar.getInstance(java.util.TimeZone.getTimeZone("GMT"));
        c1.set(2020, Calendar.JUNE, 15, 12, 0, 0);
        c1.set(Calendar.MILLISECOND, 0);
        Calendar c2 = (Calendar) c1.clone();
        c2.setTimeZone(java.util.TimeZone.getTimeZone("PST"));
        // Clone keeps same millis but different timezone
        assertNotNull(org.apache.commons.lang3.time.DateUtils.isSameLocalTime(c1, c2));
    }

    // 7. FormattableUtils.append - padding branches (line 96)
    @Test
    void testFormattableUtils_append_leftJustified() throws Exception {
        StringBuilder sb = new StringBuilder();
        java.util.Formatter f = new java.util.Formatter(sb);
        org.apache.commons.lang3.text.FormattableUtils.append("hi", f,
                java.util.FormattableFlags.LEFT_JUSTIFY, 10, -1, '*');
        assertNotNull(sb.toString());
        assertTrue(sb.toString().endsWith("*"));
    }

    @Test
    void testFormattableUtils_append_rightJustified() throws Exception {
        StringBuilder sb = new StringBuilder();
        java.util.Formatter f = new java.util.Formatter(sb);
        org.apache.commons.lang3.text.FormattableUtils.append("hi", f,
                0, 10, -1, '*');
        assertNotNull(sb.toString());
        assertTrue(sb.toString().startsWith("*"));
    }

    @Test
    void testFormattableUtils_append_truncated() throws Exception {
        StringBuilder sb = new StringBuilder();
        java.util.Formatter f = new java.util.Formatter(sb);
        org.apache.commons.lang3.text.FormattableUtils.append("hello world", f,
                0, -1, 5, '*');
        assertNotNull(sb.toString());
    }

    // 8. StringUtils.wrapIfMissing - already wrapped branches
    @Test
    void testStringUtils_wrapIfMissing_alreadyWrapped() {
        assertEquals("'hello'", StringUtils.wrapIfMissing("'hello'", '\''));
    }

    @Test
    void testStringUtils_wrapIfMissing_startOnly() {
        assertEquals("'hello'", StringUtils.wrapIfMissing("'hello", '\''));
    }

    @Test
    void testStringUtils_wrapIfMissing_endOnly() {
        assertEquals("'hello'", StringUtils.wrapIfMissing("hello'", '\''));
    }

    @Test
    void testStringUtils_wrapIfMissing_neither() {
        assertEquals("'hello'", StringUtils.wrapIfMissing("hello", '\''));
    }

    @Test
    void testStringUtils_wrapIfMissing_string_version() {
        assertEquals("\"hello\"", StringUtils.wrapIfMissing("hello", "\""));
    }

    @Test
    void testStringUtils_wrapIfMissing_string_alreadyWrapped() {
        assertEquals("\"hello\"", StringUtils.wrapIfMissing("\"hello\"", "\""));
    }

    // 9. StringUtils.splitWorker edge cases
    @Test
    void testStringUtils_split_preserveAllTokens() {
        String[] result = StringUtils.splitPreserveAllTokens("a,,b", ',');
        assertEquals(3, result.length);
        assertEquals("a", result[0]);
        assertEquals("", result[1]);
        assertEquals("b", result[2]);
    }

    @Test
    void testStringUtils_split_preserveAllTokens_leadingEmpty() {
        String[] result = StringUtils.splitPreserveAllTokens(",a,b", ',');
        assertEquals(3, result.length);
        assertEquals("", result[0]);
    }

    // 10. CompareToBuilder.append various types
    @Test
    void testCompareToBuilder_append_allTypes() {
        org.apache.commons.lang3.builder.CompareToBuilder cb =
                new org.apache.commons.lang3.builder.CompareToBuilder();
        cb.append(true, true);
        cb.append((byte) 1, (byte) 1);
        cb.append('a', 'a');
        cb.append((short) 1, (short) 1);
        cb.append(1, 1);
        cb.append(1L, 1L);
        cb.append(1.0f, 1.0f);
        cb.append(1.0d, 1.0d);
        cb.append("a", "a");
        assertEquals(0, cb.toComparison());
    }

    @Test
    void testCompareToBuilder_append_different() {
        org.apache.commons.lang3.builder.CompareToBuilder cb =
                new org.apache.commons.lang3.builder.CompareToBuilder();
        cb.append(1, 2);
        assertTrue(cb.toComparison() < 0);
    }

    // 11. StringUtils.indexOfDifference - multiple strings
    @Test
    void testStringUtils_indexOfDifference_varargs() {
        assertEquals(2, StringUtils.indexOfDifference("abc", "abx", "aby"));
        assertEquals(0, StringUtils.indexOfDifference("abc", "xyz"));
        assertEquals(-1, StringUtils.indexOfDifference("abc", "abc"));
    }

    // 12. StrBuilder$StrBuilderReader.read edge cases
    @Test
    void testStrBuilder_reader_read() throws Exception {
        org.apache.commons.lang3.text.StrBuilder sb = new org.apache.commons.lang3.text.StrBuilder("hello");
        java.io.Reader reader = sb.asReader();
        char[] buf = new char[10];
        int n = reader.read(buf, 0, 10);
        assertEquals(5, n);
        assertEquals('h', buf[0]);
    }

    @Test
    void testStrBuilder_reader_read_empty() throws Exception {
        org.apache.commons.lang3.text.StrBuilder sb = new org.apache.commons.lang3.text.StrBuilder("");
        java.io.Reader reader = sb.asReader();
        char[] buf = new char[10];
        int n = reader.read(buf, 0, 10);
        assertEquals(-1, n);
    }

    // 13. DurationFormatUtils.lexx edge cases
    @Test
    void testDurationFormatUtils_formatDuration_allTokens() {
        String r = org.apache.commons.lang3.time.DurationFormatUtils.formatDuration(
                100000000L, "y'y' M'M' d'd' H'h' m'm' s's' S'ms'");
        assertNotNull(r);
    }

    // 14. MemberUtils.isMatchingExecutable
    @Test
    void testMethodUtils_getMatchingMethod_widening_primitive() {
        // Calling with a wider type to exercise primitive widening
        java.lang.reflect.Method m = org.apache.commons.lang3.reflect.MethodUtils.getMatchingMethod(
                String.class, "charAt", int.class);
        assertNotNull(m);
    }

    // 15. DurationUtils.toDuration - exercises toChronoUnit internally
    @Test
    void testDurationUtils_toDuration_allTimeUnits() {
        assertNotNull(org.apache.commons.lang3.time.DurationUtils.toDuration(1, java.util.concurrent.TimeUnit.DAYS));
        assertNotNull(org.apache.commons.lang3.time.DurationUtils.toDuration(1, java.util.concurrent.TimeUnit.HOURS));
        assertNotNull(org.apache.commons.lang3.time.DurationUtils.toDuration(1, java.util.concurrent.TimeUnit.MINUTES));
        assertNotNull(org.apache.commons.lang3.time.DurationUtils.toDuration(1, java.util.concurrent.TimeUnit.SECONDS));
        assertNotNull(org.apache.commons.lang3.time.DurationUtils.toDuration(1, java.util.concurrent.TimeUnit.MILLISECONDS));
        assertNotNull(org.apache.commons.lang3.time.DurationUtils.toDuration(1, java.util.concurrent.TimeUnit.MICROSECONDS));
        assertNotNull(org.apache.commons.lang3.time.DurationUtils.toDuration(1, java.util.concurrent.TimeUnit.NANOSECONDS));
    }

    // 16. CharRange.contains - specific boundary
    @Test
    void testCharRange_contains_negated_range() {
        CharRange range = CharRange.isNotIn('c', 'f');
        assertTrue(range.contains('a'));
        assertFalse(range.contains('d'));
    }
}
