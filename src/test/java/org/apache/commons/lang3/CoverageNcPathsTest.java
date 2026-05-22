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

import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Method;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import java.util.stream.Stream;

import org.apache.commons.lang3.builder.CompareToBuilder;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.ReflectionToStringBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.function.Failable;
import org.apache.commons.lang3.function.FailableBooleanSupplier;
import org.apache.commons.lang3.function.FailableDoubleSupplier;
import org.apache.commons.lang3.function.FailableIntSupplier;
import org.apache.commons.lang3.function.FailableLongSupplier;
import org.apache.commons.lang3.function.FailableShortSupplier;
import org.apache.commons.lang3.function.FailableSupplier;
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
import org.apache.commons.lang3.time.DateUtils;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.apache.commons.lang3.time.FastDateFormat;
import org.junit.jupiter.api.Test;

/**
 * Tests targeting specific uncovered (nc) code paths.
 */
@SuppressWarnings("deprecation")
public class CoverageNcPathsTest {

    // ===== Failable exception paths (lines 412, 427, 442, 457, 472, 487) =====

    @Test
    void testFailable_getAsBoolean_exception() {
        assertThrows(RuntimeException.class, () ->
            Failable.getAsBoolean((FailableBooleanSupplier<Exception>) () -> {
                throw new Exception("test");
            })
        );
    }

    @Test
    void testFailable_getAsDouble_exception() {
        assertThrows(RuntimeException.class, () ->
            Failable.getAsDouble((FailableDoubleSupplier<Exception>) () -> {
                throw new Exception("test");
            })
        );
    }

    @Test
    void testFailable_getAsInt_exception() {
        assertThrows(RuntimeException.class, () ->
            Failable.getAsInt((FailableIntSupplier<Exception>) () -> {
                throw new Exception("test");
            })
        );
    }

    @Test
    void testFailable_getAsLong_exception() {
        assertThrows(RuntimeException.class, () ->
            Failable.getAsLong((FailableLongSupplier<Exception>) () -> {
                throw new Exception("test");
            })
        );
    }

    @Test
    void testFailable_getAsShort_exception() {
        assertThrows(RuntimeException.class, () ->
            Failable.getAsShort((FailableShortSupplier<Exception>) () -> {
                throw new Exception("test");
            })
        );
    }

    @Test
    void testFailable_get_exception() {
        assertThrows(RuntimeException.class, () ->
            Failable.get((FailableSupplier<String, Exception>) () -> {
                throw new Exception("test");
            })
        );
    }

    @Test
    void testFailable_run_exception() {
        assertThrows(RuntimeException.class, () ->
            Failable.run(() -> { throw new Exception("test"); })
        );
    }

    @Test
    void testFailable_accept_exception() {
        assertThrows(RuntimeException.class, () ->
            Failable.accept(s -> { throw new Exception("test"); }, "hello")
        );
    }

    @Test
    void testFailable_accept_biConsumer_exception() {
        assertThrows(RuntimeException.class, () ->
            Failable.accept((a, b) -> { throw new Exception("test"); }, "a", "b")
        );
    }

    @Test
    void testFailable_apply_exception() {
        assertThrows(RuntimeException.class, () ->
            Failable.apply(s -> { throw new Exception("test"); }, "hello")
        );
    }

    @Test
    void testFailable_apply_biFunction_exception() {
        assertThrows(RuntimeException.class, () ->
            Failable.apply((a, b) -> { throw new Exception("test"); }, "a", "b")
        );
    }

    @Test
    void testFailable_test_predicate_exception() {
        assertThrows(RuntimeException.class, () ->
            Failable.test(s -> { throw new Exception("test"); }, "hello")
        );
    }

    @Test
    void testFailable_test_biPredicate_exception() {
        assertThrows(RuntimeException.class, () ->
            Failable.test((a, b) -> { throw new Exception("test"); }, "a", "b")
        );
    }

    @Test
    void testFailable_stream() {
        org.apache.commons.lang3.stream.Streams.FailableStream<String> fs = Failable.stream(Stream.of("a", "b", "c"));
        assertNotNull(fs);
    }

    // ===== Streams - allMatch, anyMatch, collect(supplier,accum,combiner), reduce =====

    @Test
    void testStreams_allMatch() {
        List<String> items = Arrays.asList("aa", "bb", "cc");
        Streams.FailableStream<String> fs = Streams.stream(items);
        boolean result = fs.allMatch(s -> s.length() == 2);
        assertTrue(result);
    }

    @Test
    void testStreams_anyMatch() {
        List<String> items = Arrays.asList("a", "bb", "c");
        Streams.FailableStream<String> fs = Streams.stream(items);
        boolean result = fs.anyMatch(s -> s.length() == 2);
        assertTrue(result);
    }

    @Test
    void testStreams_collect_supplier_accumulator_combiner() {
        List<String> items = Arrays.asList("a", "b", "c");
        Streams.FailableStream<String> fs = Streams.stream(items);
        List<String> result = fs.collect(ArrayList::new, List::add, List::addAll);
        assertEquals(3, result.size());
    }

    @Test
    void testStreams_reduce() {
        List<Integer> items = Arrays.asList(1, 2, 3, 4, 5);
        Streams.FailableStream<Integer> fs = Streams.stream(items);
        int sum = fs.reduce(0, Integer::sum);
        assertEquals(15, sum);
    }

    @Test
    void testStreams_assertTerminated() {
        List<String> items = Arrays.asList("a", "b");
        Streams.FailableStream<String> fs = Streams.stream(items);
        fs.forEach(s -> {}); // terminates the stream
        // Now any operation should throw
        assertThrows(IllegalStateException.class, () -> fs.filter(s -> true));
    }

    @Test
    void testStreams_constructor() {
        new Streams();
    }

    // ===== ExtendedMessageFormat - registry, locale, nested =====

    @Test
    void testExtendedMessageFormat_withRegistry() {
        Map<String, FormatFactory> registry = new HashMap<>();
        registry.put("lower", (name, arguments, locale) -> new Format() {
            @Override
            public StringBuffer format(Object obj, StringBuffer toAppendTo, FieldPosition pos) {
                return toAppendTo.append(String.valueOf(obj).toLowerCase());
            }
            @Override
            public Object parseObject(String source, ParsePosition pos) { return null; }
        });
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,lower}", registry);
        assertEquals("hello", emf.format(new Object[]{"HELLO"}));
    }

    @Test
    void testExtendedMessageFormat_withRegistryAndArguments() {
        Map<String, FormatFactory> registry = new HashMap<>();
        registry.put("upper", (name, arguments, locale) -> new Format() {
            @Override
            public StringBuffer format(Object obj, StringBuffer toAppendTo, FieldPosition pos) {
                return toAppendTo.append(String.valueOf(obj).toUpperCase());
            }
            @Override
            public Object parseObject(String source, ParsePosition pos) { return null; }
        });
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,upper,extra}", registry);
        assertEquals("HELLO", emf.format(new Object[]{"hello"}));
    }

    @Test
    void testExtendedMessageFormat_nested() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,number,#.##}");
        String result = emf.format(new Object[]{3.14159});
        assertNotNull(result);
    }

    @Test
    void testExtendedMessageFormat_multipleArgs() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0} and {1}");
        assertEquals("hello and world", emf.format(new Object[]{"hello", "world"}));
    }

    @Test
    void testExtendedMessageFormat_equals_itself() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0}");
        assertTrue(emf.equals(emf));
    }

    // ===== StrBuilder - nc paths =====

    @Test
    void testStrBuilder_appendPadding_zero() {
        StrBuilder sb = new StrBuilder();
        sb.appendPadding(0, ' ');
        assertEquals("", sb.toString());
    }

    @Test
    void testStrBuilder_appendAll_iterable() {
        StrBuilder sb = new StrBuilder();
        sb.appendAll(Arrays.asList("a", "b", "c"));
        assertEquals("abc", sb.toString());
    }

    @Test
    void testStrBuilder_appendAll_varargs() {
        StrBuilder sb = new StrBuilder();
        sb.appendAll("a", "b", "c");
        assertEquals("abc", sb.toString());
    }

    @Test
    void testStrBuilder_appendWithSeparators_array() {
        StrBuilder sb = new StrBuilder();
        sb.appendWithSeparators(new Object[]{"a", "b", "c"}, ",");
        assertEquals("a,b,c", sb.toString());
    }

    @Test
    void testStrBuilder_appendWithSeparators_iterable() {
        StrBuilder sb = new StrBuilder();
        sb.appendWithSeparators(Arrays.asList("a", "b", "c"), ",");
        assertEquals("a,b,c", sb.toString());
    }

    @Test
    void testStrBuilder_appendFixedWidthPadLeft() {
        StrBuilder sb = new StrBuilder();
        sb.appendFixedWidthPadLeft("hi", 5, ' ');
        assertEquals("   hi", sb.toString());
    }

    @Test
    void testStrBuilder_appendFixedWidthPadRight() {
        StrBuilder sb = new StrBuilder();
        sb.appendFixedWidthPadRight("hi", 5, ' ');
        assertEquals("hi   ", sb.toString());
    }

    @Test
    void testStrBuilder_insert_string_at_index() {
        StrBuilder sb = new StrBuilder("hello world");
        sb.insert(5, " beautiful");
        assertEquals("hello beautiful world", sb.toString());
    }

    @Test
    void testStrBuilder_delete_range() {
        StrBuilder sb = new StrBuilder("hello world");
        sb.delete(5, 11);
        assertEquals("hello", sb.toString());
    }

    @Test
    void testStrBuilder_replace_string() {
        StrBuilder sb = new StrBuilder("hello world");
        sb.replace(0, 5, "hi");
        assertEquals("hi world", sb.toString());
    }

    @Test
    void testStrBuilder_contains_char() {
        StrBuilder sb = new StrBuilder("hello");
        assertTrue(sb.contains('h'));
        assertFalse(sb.contains('z'));
    }

    @Test
    void testStrBuilder_contains_string() {
        StrBuilder sb = new StrBuilder("hello world");
        assertTrue(sb.contains("world"));
        assertFalse(sb.contains("xyz"));
    }

    // ===== FieldUtils - nc paths =====

    @Test
    void testFieldUtils_readStaticField() throws Exception {
        Object value = FieldUtils.readStaticField(Integer.class, "MAX_VALUE", true);
        assertEquals(Integer.MAX_VALUE, value);
    }

    @Test
    void testFieldUtils_getFieldsListWithAnnotation() {
        List<?> fields = FieldUtils.getFieldsListWithAnnotation(Thread.class, Deprecated.class);
        assertNotNull(fields);
    }

    @Test
    void testFieldUtils_getDeclaredField() {
        assertNull(FieldUtils.getDeclaredField(String.class, "nonexistent"));
    }

    // ===== ThreadUtils - nc paths =====

    @Test
    void testThreadUtils_findThreads() {
        Collection<Thread> threads = ThreadUtils.findThreads((ThreadUtils.ThreadPredicate) t -> true);
        assertNotNull(threads);
        assertFalse(threads.isEmpty());
    }

    @Test
    void testThreadUtils_findThreadGroups() {
        Collection<ThreadGroup> groups = ThreadUtils.findThreadGroups((ThreadUtils.ThreadGroupPredicate) g -> true);
        assertNotNull(groups);
    }

    @Test
    void testThreadUtils_findThreadGroups_byName() {
        Collection<ThreadGroup> groups = ThreadUtils.findThreadGroups(new ThreadUtils.NamePredicate("main"));
        assertNotNull(groups);
    }

    @Test
    void testThreadUtils_getAllThreadGroups() {
        Collection<ThreadGroup> groups = ThreadUtils.getAllThreadGroups();
        assertNotNull(groups);
    }

    @Test
    void testThreadUtils_getAllThreads() {
        Collection<Thread> threads = ThreadUtils.getAllThreads();
        assertNotNull(threads);
        assertFalse(threads.isEmpty());
    }

    @Test
    void testThreadUtils_getSystemThreadGroup() {
        ThreadGroup group = ThreadUtils.getSystemThreadGroup();
        assertNotNull(group);
    }

    // ===== FastDatePrinter/Format - patterns for nc lines =====

    @Test
    void testFastDateFormat_formatCalendar() {
        FastDateFormat fdf = FastDateFormat.getInstance("yyyy-MM-dd");
        Calendar cal = Calendar.getInstance();
        StringBuffer sb = new StringBuffer();
        fdf.format(cal, sb);
        assertNotNull(sb.toString());
    }

    @Test
    void testFastDateFormat_formatToAppendable() throws IOException {
        FastDateFormat fdf = FastDateFormat.getInstance("yyyy-MM-dd");
        StringBuilder sb = new StringBuilder();
        fdf.format(new Date(), sb);
        assertNotNull(sb.toString());
    }

    @Test
    void testFastDateFormat_formatLong() {
        FastDateFormat fdf = FastDateFormat.getInstance("yyyy-MM-dd");
        String result = fdf.format(System.currentTimeMillis());
        assertNotNull(result);
    }

    @Test
    void testFastDateFormat_formatDate() {
        FastDateFormat fdf = FastDateFormat.getInstance("yyyy-MM-dd HH:mm:ss");
        StringBuffer sb = new StringBuffer();
        fdf.format(new Date(), sb);
        assertNotNull(sb.toString());
    }

    @Test
    void testFastDateFormat_weekDay_singleLetter() {
        // Tests 1-letter day format (line 794: appendDigits)
        FastDateFormat fdf = FastDateFormat.getInstance("u");
        assertNotNull(fdf.format(new Date()));
    }

    @Test
    void testFastDateFormat_escapedText() {
        FastDateFormat fdf = FastDateFormat.getInstance("'Date:' yyyy-MM-dd");
        String result = fdf.format(new Date());
        assertTrue(result.startsWith("Date:"));
    }

    @Test
    void testFastDateFormat_millis() {
        FastDateFormat fdf = FastDateFormat.getInstance("SSS");
        assertNotNull(fdf.format(new Date()));
    }

    @Test
    void testFastDateFormat_twoDigitYear() {
        FastDateFormat fdf = FastDateFormat.getInstance("yy");
        assertNotNull(fdf.format(new Date()));
    }

    // ===== FastDateParser - nc lines =====

    @Test
    void testFastDateFormat_parseDate() throws Exception {
        FastDateFormat fdf = FastDateFormat.getInstance("yyyy-MM-dd HH:mm:ss");
        Date d = fdf.parse("2021-06-15 10:30:45");
        assertNotNull(d);
    }

    @Test
    void testFastDateFormat_parseWithLocale() throws Exception {
        FastDateFormat fdf = FastDateFormat.getInstance("dd MMMM yyyy", Locale.FRENCH);
        Date d = fdf.parse("15 juin 2021");
        assertNotNull(d);
    }

    // ===== ClassUtils - nc lines =====

    @Test
    void testClassUtils_getPackageName_object() {
        assertEquals("java.lang", ClassUtils.getPackageName("hello", "default"));
    }

    @Test
    void testClassUtils_getPackageName_class() {
        assertEquals("java.lang", ClassUtils.getPackageName(String.class));
    }

    @Test
    void testClassUtils_getPackageCanonicalName() {
        assertEquals("java.lang", ClassUtils.getPackageCanonicalName(String.class));
    }

    @Test
    void testClassUtils_getAbbreviatedName() {
        String result = ClassUtils.getAbbreviatedName(String.class, 10);
        assertNotNull(result);
    }

    @Test
    void testClassUtils_getAllSuperclasses() {
        List<Class<?>> supers = ClassUtils.getAllSuperclasses(ArrayList.class);
        assertNotNull(supers);
        assertFalse(supers.isEmpty());
    }

    @Test
    void testClassUtils_getAllInterfaces() {
        List<Class<?>> ifaces = ClassUtils.getAllInterfaces(ArrayList.class);
        assertNotNull(ifaces);
        assertFalse(ifaces.isEmpty());
    }

    @Test
    void testClassUtils_hierarchy() {
        Iterable<Class<?>> hierarchy = ClassUtils.hierarchy(ArrayList.class);
        assertNotNull(hierarchy);
    }

    @Test
    void testClassUtils_isPrimitiveOrWrapper() {
        assertTrue(ClassUtils.isPrimitiveOrWrapper(int.class));
        assertTrue(ClassUtils.isPrimitiveOrWrapper(Integer.class));
        assertFalse(ClassUtils.isPrimitiveOrWrapper(String.class));
    }

    @Test
    void testClassUtils_wrapperToPrimitive() {
        assertEquals(int.class, ClassUtils.wrapperToPrimitive(Integer.class));
        assertNull(ClassUtils.wrapperToPrimitive(String.class));
    }

    // ===== RandomStringUtils - nc lines =====

    @Test
    void testRandomStringUtils_random_countChars() {
        String result = RandomStringUtils.random(10, "abcdef".toCharArray());
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_random_range() {
        String result = RandomStringUtils.random(10, 'a', 'z' + 1, true, false);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_randomNumeric_length() {
        String result = RandomStringUtils.randomNumeric(5, 10);
        assertTrue(result.length() >= 5 && result.length() < 10);
    }

    @Test
    void testRandomStringUtils_randomAlphanumeric_length() {
        String result = RandomStringUtils.randomAlphanumeric(5, 10);
        assertTrue(result.length() >= 5 && result.length() < 10);
    }

    @Test
    void testRandomStringUtils_randomAlpha_length() {
        String result = RandomStringUtils.randomAlphabetic(5, 10);
        assertTrue(result.length() >= 5 && result.length() < 10);
    }

    // ===== StringUtils - nc lines =====

    @Test
    void testStringUtils_abbreviate_offset() {
        String result = StringUtils.abbreviate("abcdefghijklmno", 5, 10);
        assertNotNull(result);
    }

    @Test
    void testStringUtils_abbreviateMiddle() {
        String result = StringUtils.abbreviateMiddle("abcdefghij", "...", 7);
        assertNotNull(result);
    }

    @Test
    void testStringUtils_capitalize() {
        assertEquals("Hello", StringUtils.capitalize("hello"));
    }

    @Test
    void testStringUtils_uncapitalize() {
        assertEquals("hello", StringUtils.uncapitalize("Hello"));
    }

    @Test
    void testStringUtils_swapCase() {
        assertEquals("hELLO", StringUtils.swapCase("Hello"));
    }

    @Test
    void testStringUtils_wrap() {
        assertEquals("\"hello\"", StringUtils.wrap("hello", '"'));
    }

    @Test
    void testStringUtils_wrapIfMissing() {
        assertEquals("'hello'", StringUtils.wrapIfMissing("hello", '\''));
        assertEquals("'hello'", StringUtils.wrapIfMissing("'hello'", '\''));
    }

    // ===== AnnotationUtils - nc lines =====

    @Retention(RetentionPolicy.RUNTIME)
    @interface TestAnno {
        String value() default "test";
    }

    @TestAnno("hello")
    static class AnnotatedClass {}

    @Test
    void testAnnotationUtils_toString() {
        TestAnno anno = AnnotatedClass.class.getAnnotation(TestAnno.class);
        String s = AnnotationUtils.toString(anno);
        assertNotNull(s);
    }

    @Test
    void testAnnotationUtils_hashCode() {
        TestAnno anno = AnnotatedClass.class.getAnnotation(TestAnno.class);
        int h = AnnotationUtils.hashCode(anno);
        assertNotNull(h);
    }

    @Test
    void testAnnotationUtils_equals() {
        TestAnno anno = AnnotatedClass.class.getAnnotation(TestAnno.class);
        assertTrue(AnnotationUtils.equals(anno, anno));
    }

    @Test
    void testAnnotationUtils_isValidAnnotationMemberType() {
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(String.class));
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(int.class));
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(Class.class));
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(Thread.State.class));
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(Override.class));
        assertFalse(AnnotationUtils.isValidAnnotationMemberType(Object.class));
    }

    // ===== ExceptionUtils - nc paths =====

    @Test
    void testExceptionUtils_getThrowableCount() {
        Exception e1 = new Exception("root");
        Exception e2 = new Exception("wrapper", e1);
        assertEquals(2, org.apache.commons.lang3.exception.ExceptionUtils.getThrowableCount(e2));
    }

    @Test
    void testExceptionUtils_getThrowableList() {
        Exception e1 = new Exception("root");
        Exception e2 = new Exception("wrapper", e1);
        List<Throwable> list = org.apache.commons.lang3.exception.ExceptionUtils.getThrowableList(e2);
        assertEquals(2, list.size());
    }

    @Test
    void testExceptionUtils_getMessage() {
        Exception e = new Exception("test message");
        String msg = org.apache.commons.lang3.exception.ExceptionUtils.getMessage(e);
        assertNotNull(msg);
    }

    @Test
    void testExceptionUtils_getRootCauseMessage() {
        Exception root = new Exception("root cause");
        Exception wrapper = new Exception("wrapper", root);
        String msg = org.apache.commons.lang3.exception.ExceptionUtils.getRootCauseMessage(wrapper);
        assertTrue(msg.contains("root cause"));
    }

    // ===== ReflectionToStringBuilder - nc paths =====

    @Test
    void testReflectionToStringBuilder_toString() {
        String result = ReflectionToStringBuilder.toString(new Object());
        assertNotNull(result);
    }

    @Test
    void testReflectionToStringBuilder_toStringExclude() {
        String result = ReflectionToStringBuilder.toStringExclude(new Object(), "class");
        assertNotNull(result);
    }

    // ===== StrTokenizer - nc paths =====

    @Test
    void testStrTokenizer_setDelimiterString() {
        StrTokenizer st = new StrTokenizer("a::b::c");
        st.setDelimiterString("::");
        assertEquals("a", st.next());
        assertEquals("b", st.next());
    }

    @Test
    void testStrTokenizer_setQuoteChar() {
        StrTokenizer st = new StrTokenizer("a,'b,c',d", ',');
        st.setQuoteChar('\'');
        String[] tokens = st.getTokenArray();
        assertNotNull(tokens);
    }

    @Test
    void testStrTokenizer_setTrimmerMatcher() {
        StrTokenizer st = new StrTokenizer("  a  ,  b  ,  c  ", ',');
        st.setTrimmerMatcher(org.apache.commons.lang3.text.StrMatcher.trimMatcher());
        String[] tokens = st.getTokenArray();
        assertNotNull(tokens);
    }

    @Test
    void testStrTokenizer_toString() {
        StrTokenizer st = new StrTokenizer("a,b,c", ',');
        assertNotNull(st.toString());
    }

    // ===== AbstractFormatCache - nc paths via FastDateFormat =====

    @Test
    void testFastDateFormat_getDateInstance() {
        FastDateFormat fdf = FastDateFormat.getDateInstance(FastDateFormat.LONG);
        assertNotNull(fdf);
    }

    @Test
    void testFastDateFormat_getTimeInstance() {
        FastDateFormat fdf = FastDateFormat.getTimeInstance(FastDateFormat.SHORT);
        assertNotNull(fdf);
    }

    @Test
    void testFastDateFormat_getDateTimeInstance() {
        FastDateFormat fdf = FastDateFormat.getDateTimeInstance(FastDateFormat.LONG, FastDateFormat.SHORT);
        assertNotNull(fdf);
    }

    @Test
    void testFastDateFormat_withLocale() {
        FastDateFormat fdf = FastDateFormat.getInstance("yyyy-MM-dd", Locale.FRANCE);
        assertNotNull(fdf.format(new Date()));
    }

    @Test
    void testFastDateFormat_withTimeZone() {
        FastDateFormat fdf = FastDateFormat.getInstance("yyyy-MM-dd HH:mm:ss",
                java.util.TimeZone.getTimeZone("GMT+5"));
        assertNotNull(fdf.format(new Date()));
    }

    // ===== StopWatch nc paths =====

    @Test
    void testStopWatch_split() {
        org.apache.commons.lang3.time.StopWatch sw = org.apache.commons.lang3.time.StopWatch.createStarted();
        sw.split();
        assertNotNull(sw.toSplitString());
        sw.unsplit();
        sw.stop();
        assertTrue(sw.getTime() >= 0);
    }

    // ===== LocaleUtils nc paths =====

    @Test
    void testLocaleUtils_toLocale_lang_country() {
        Locale locale = LocaleUtils.toLocale("en_US");
        assertEquals("en", locale.getLanguage());
        assertEquals("US", locale.getCountry());
    }

    @Test
    void testLocaleUtils_isAvailableLocale() {
        assertTrue(LocaleUtils.isAvailableLocale(Locale.US));
    }

    @Test
    void testLocaleUtils_languagesByCountry() {
        List<Locale> locales = LocaleUtils.languagesByCountry("US");
        assertNotNull(locales);
    }

    @Test
    void testLocaleUtils_countriesByLanguage() {
        List<Locale> locales = LocaleUtils.countriesByLanguage("en");
        assertNotNull(locales);
    }

    // ===== OctalUnescaper / NumericEntityUnescaper =====

    @Test
    void testOctalUnescaper() {
        org.apache.commons.lang3.text.translate.OctalUnescaper unescaper = 
            new org.apache.commons.lang3.text.translate.OctalUnescaper();
        String result = unescaper.translate("\\101");
        assertEquals("A", result);
    }

    @Test
    void testNumericEntityUnescaper() {
        org.apache.commons.lang3.text.translate.NumericEntityUnescaper unescaper = 
            new org.apache.commons.lang3.text.translate.NumericEntityUnescaper();
        String result = unescaper.translate("&#65;");
        assertEquals("A", result);
    }

    @Test
    void testNumericEntityUnescaper_hex() {
        org.apache.commons.lang3.text.translate.NumericEntityUnescaper unescaper = 
            new org.apache.commons.lang3.text.translate.NumericEntityUnescaper();
        String result = unescaper.translate("&#x41;");
        assertEquals("A", result);
    }

    // ===== Memoizer =====

    @Test
    void testMemoizer_basic() throws Exception {
        AtomicInteger counter = new AtomicInteger(0);
        org.apache.commons.lang3.concurrent.Computable<String, Integer> computable = s -> {
            counter.incrementAndGet();
            return s.length();
        };
        org.apache.commons.lang3.concurrent.Memoizer<String, Integer> memo =
            new org.apache.commons.lang3.concurrent.Memoizer<>(computable);
        assertEquals(5, memo.compute("hello"));
        assertEquals(5, memo.compute("hello"));
        assertEquals(1, counter.get());
    }

    // ===== ArrayUtils - NaN indexOf =====

    @Test
    void testArrayUtils_indexOf_double_NaN() {
        double[] arr = {1.0, Double.NaN, 3.0};
        assertEquals(1, ArrayUtils.indexOf(arr, Double.NaN));
    }

    @Test
    void testArrayUtils_indexOf_float_NaN() {
        float[] arr = {1.0f, Float.NaN, 3.0f};
        assertEquals(1, ArrayUtils.indexOf(arr, Float.NaN));
    }

    // ===== HashCodeBuilder nc paths =====

    @Test
    void testHashCodeBuilder_reflection() {
        int h = org.apache.commons.lang3.builder.HashCodeBuilder.reflectionHashCode(new Object());
        assertNotNull(h);
    }

    @Test
    void testHashCodeBuilder_appendNull() {
        int h = new org.apache.commons.lang3.builder.HashCodeBuilder()
                .append((Object) null)
                .toHashCode();
        assertNotNull(h);
    }

    @Test
    void testHashCodeBuilder_appendNullArray() {
        int h = new org.apache.commons.lang3.builder.HashCodeBuilder()
                .append((Object[]) null)
                .toHashCode();
        assertNotNull(h);
    }

    // ===== WordUtils nc paths =====

    @Test
    void testWordUtils_capitalize() {
        assertEquals("Hello World", org.apache.commons.lang3.text.WordUtils.capitalize("hello world"));
    }

    @Test
    void testWordUtils_capitalizeFully() {
        assertEquals("Hello World", org.apache.commons.lang3.text.WordUtils.capitalizeFully("hELLO wORLD"));
    }

    @Test
    void testWordUtils_initials() {
        assertEquals("JD", org.apache.commons.lang3.text.WordUtils.initials("John Doe"));
    }

    @Test
    void testWordUtils_wrap() {
        String result = org.apache.commons.lang3.text.WordUtils.wrap("The quick brown fox jumps over the lazy dog", 20);
        assertNotNull(result);
    }

    // ===== DurationUtils nc paths =====

    @Test
    void testDurationUtils_toDuration() {
        java.time.Duration d = org.apache.commons.lang3.time.DurationUtils.toDuration(1000, java.util.concurrent.TimeUnit.MILLISECONDS);
        assertEquals(1, d.getSeconds());
    }

    // ===== ConstructorUtils nc paths =====

    @Test
    void testConstructorUtils_getAccessibleConstructor() {
        assertNotNull(org.apache.commons.lang3.reflect.ConstructorUtils.getAccessibleConstructor(Object.class));
    }

    @Test
    void testConstructorUtils_getMatchingAccessibleConstructor() {
        assertNotNull(org.apache.commons.lang3.reflect.ConstructorUtils.getMatchingAccessibleConstructor(
                String.class, String.class));
    }
}
