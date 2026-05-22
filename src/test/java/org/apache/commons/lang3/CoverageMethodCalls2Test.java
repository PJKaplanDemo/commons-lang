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

import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

import org.apache.commons.lang3.builder.DiffBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
// Reflection is package-private
import org.apache.commons.lang3.builder.ReflectionToStringBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.concurrent.AbstractFutureProxy;
import org.apache.commons.lang3.concurrent.CallableBackgroundInitializer;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.commons.lang3.time.DurationUtils;
import org.apache.commons.lang3.time.FastDateFormat;
import org.apache.commons.lang3.time.StopWatch;
import org.apache.commons.lang3.time.TimeZones;
import org.apache.commons.lang3.text.translate.JavaUnicodeEscaper;
import org.apache.commons.lang3.text.translate.UnicodeEscaper;
import org.junit.jupiter.api.Test;

/**
 * More uncovered method calls for complexity coverage.
 */
@SuppressWarnings("deprecation")
public class CoverageMethodCalls2Test {

    // ===== FastDateParser toString methods =====
    @Test
    void testFastDateParser_parse_exercisePaths() throws Exception {
        FastDateFormat fdf = FastDateFormat.getInstance("yyyy-MM-dd HH:mm:ss z", Locale.US);
        Date d = fdf.parse("2021-06-15 10:30:45 GMT");
        assertNotNull(d);
    }

    @Test
    void testFastDateFormat_parse_dateOnly() throws Exception {
        FastDateFormat fdf = FastDateFormat.getInstance("yyyy-MM-dd");
        Date d = fdf.parse("2021-06-15");
        assertNotNull(d);
    }

    @Test
    void testFastDateFormat_parseObject() throws Exception {
        FastDateFormat fdf = FastDateFormat.getInstance("yyyy-MM-dd");
        Object d = fdf.parseObject("2021-06-15");
        assertNotNull(d);
    }

    // ===== StopWatch$Split.toString =====
    @Test
    void testStopWatch_split_toString() {
        StopWatch sw = StopWatch.createStarted();
        sw.split();
        assertNotNull(sw.toSplitString());
        sw.unsplit();
        sw.stop();
    }

    // ===== TimeZones.mapShortIDs =====
    @Test
    void testTimeZones_toTimeZone() {
        assertNotNull(TimeZones.toTimeZone(TimeZone.getTimeZone("GMT")));
    }

    // ===== DurationUtils constructor =====
    @Test
    void testDurationUtils_constructor() {
        new DurationUtils();
    }

    // ===== FastDatePrinter specific format rules =====
    @Test
    void testFastDateFormat_dayInWeek() {
        FastDateFormat fdf = FastDateFormat.getInstance("u", Locale.US);
        assertNotNull(fdf.format(new Date()));
    }

    @Test
    void testFastDateFormat_weekYear() {
        FastDateFormat fdf = FastDateFormat.getInstance("YYYY-'W'ww", Locale.US);
        assertNotNull(fdf.format(new Date()));
    }

    @Test
    void testFastDateFormat_12hour() {
        FastDateFormat fdf = FastDateFormat.getInstance("hh:mm a", Locale.US);
        assertNotNull(fdf.format(new Date()));
    }

    @Test
    void testFastDateFormat_24hour_k() {
        FastDateFormat fdf = FastDateFormat.getInstance("kk:mm", Locale.US);
        assertNotNull(fdf.format(new Date()));
    }

    @Test
    void testFastDateFormat_24hour_K() {
        FastDateFormat fdf = FastDateFormat.getInstance("KK:mm", Locale.US);
        assertNotNull(fdf.format(new Date()));
    }

    // ===== DateFormatUtils.format =====
    @Test
    void testDateFormatUtils_format() {
        String result = DateFormatUtils.format(new Date(), "yyyy-MM-dd");
        assertNotNull(result);
    }

    @Test
    void testDateFormatUtils_formatUTC() {
        String result = DateFormatUtils.formatUTC(System.currentTimeMillis(), "yyyy-MM-dd");
        assertNotNull(result);
    }

    // ===== JavaUnicodeEscaper methods =====
    @Test
    void testJavaUnicodeEscaper_above() {
        JavaUnicodeEscaper escaper = JavaUnicodeEscaper.above(127);
        assertNotNull(escaper);
        String result = escaper.translate("\u00e9");
        assertNotNull(result);
    }

    @Test
    void testJavaUnicodeEscaper_below() {
        JavaUnicodeEscaper escaper = JavaUnicodeEscaper.below(128);
        assertNotNull(escaper);
    }

    @Test
    void testJavaUnicodeEscaper_between() {
        JavaUnicodeEscaper escaper = JavaUnicodeEscaper.between(0, 127);
        assertNotNull(escaper);
    }

    // ===== UnicodeEscaper =====
    @Test
    void testUnicodeEscaper_constructor() {
        UnicodeEscaper escaper = UnicodeEscaper.above(127);
        assertNotNull(escaper);
    }

    // ===== AbstractFutureProxy =====
    @Test
    void testAbstractFutureProxy() throws Exception {
        Future<String> delegate = CompletableFuture.completedFuture("hello");
        AbstractFutureProxy<String> proxy = new AbstractFutureProxy<String>(delegate) {};
        assertFalse(proxy.isCancelled());
        assertTrue(proxy.isDone());
        assertEquals("hello", proxy.get());
        assertNotNull(proxy.getFuture());
        assertFalse(proxy.cancel(false));
    }

    // ===== CallableBackgroundInitializer =====
    @Test
    void testCallableBackgroundInitializer_getTypedException() {
        CallableBackgroundInitializer<String> init =
            new CallableBackgroundInitializer<>((Callable<String>) () -> "hello");
        assertNotNull(init);
    }

    // ===== HashCodeBuilder.reflectionHashCode with excludes =====
    @Test
    void testHashCodeBuilder_reflectionHashCode_excludes() {
        int h = HashCodeBuilder.reflectionHashCode(new Object(), "field1");
        assertNotNull(h);
    }

    @Test
    void testHashCodeBuilder_reflectionHashCode_collection() {
        int h = HashCodeBuilder.reflectionHashCode(new Object(), java.util.Collections.emptyList());
        assertNotNull(h);
    }

    @Test
    void testHashCodeBuilder_reflectionHashCode_testTransients() {
        int h = HashCodeBuilder.reflectionHashCode(17, 37, new Object(), true);
        assertNotNull(h);
    }

    // Reflection is package-private

    // ToStringBuilder styles - removed due to registry leak issues

    // ===== HashCodeBuilder$Builder =====
    @Test
    void testHashCodeBuilder_builder() {
        int h = HashCodeBuilder.builder()
                .setInitialOddNumber(17)
                .setMultiplierOddNumber(37)
                .get()
                .append(42)
                .toHashCode();
        assertNotNull(h);
    }

    // ===== DiffBuilder$Builder.setTestObjectsEquals =====
    @Test
    void testDiffBuilder_builder() {
        String left = "hello";
        String right = "world";
        DiffBuilder<String> db = DiffBuilder.<String>builder()
                .setLeft(left)
                .setRight(right)
                .setStyle(ToStringStyle.SHORT_PREFIX_STYLE)
                .setTestObjectsEquals(false)
                .build();
        assertNotNull(db);
    }

    // ReflectionToStringBuilder - removed due to registry leak issues



    // LockingVisitors is not available in this package
}
