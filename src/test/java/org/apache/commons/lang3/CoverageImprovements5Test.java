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

import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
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
import org.apache.commons.lang3.reflect.MethodUtils;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.text.ExtendedMessageFormat;
import org.apache.commons.lang3.text.FormatFactory;
import org.apache.commons.lang3.text.StrBuilder;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.junit.jupiter.api.Test;

/**
 * Batch 5: Targeted tests for remaining branch/complexity gaps.
 */
@SuppressWarnings("deprecation")
class CoverageImprovements5Test {

    // ─── ThreadUtils: NamePredicate and ThreadIdPredicate (0% → 100%) ───

    @Test
    void testThreadUtilsNamePredicateTestThread() {
        final ThreadUtils.NamePredicate pred = new ThreadUtils.NamePredicate("main");
        assertTrue(pred.test(Thread.currentThread()));
        assertFalse(pred.test(new Thread("other")));
        assertFalse(pred.test((Thread) null));
    }

    @Test
    void testThreadUtilsNamePredicateTestThreadGroup() {
        final ThreadUtils.NamePredicate pred = new ThreadUtils.NamePredicate("main");
        final ThreadGroup mainGroup = Thread.currentThread().getThreadGroup();
        assertTrue(pred.test(mainGroup));
        assertFalse(pred.test((ThreadGroup) null));
    }

    @Test
    void testThreadUtilsNamePredicateNullName() {
        assertThrows(NullPointerException.class, () -> new ThreadUtils.NamePredicate(null));
    }

    @Test
    void testThreadUtilsThreadIdPredicateTestThread() {
        final long id = Thread.currentThread().getId();
        final ThreadUtils.ThreadIdPredicate pred = new ThreadUtils.ThreadIdPredicate(id);
        assertTrue(pred.test(Thread.currentThread()));
        assertFalse(pred.test((Thread) null));
    }

    @Test
    void testThreadUtilsThreadIdPredicateInvalidId() {
        assertThrows(IllegalArgumentException.class, () -> new ThreadUtils.ThreadIdPredicate(0));
        assertThrows(IllegalArgumentException.class, () -> new ThreadUtils.ThreadIdPredicate(-1));
    }

    @Test
    void testThreadUtilsFindThreadById() {
        final long id = Thread.currentThread().getId();
        final Thread found = ThreadUtils.findThreadById(id);
        assertNotNull(found);
        assertEquals(id, found.getId());
    }

    @Test
    void testThreadUtilsFindThreadsByNameAndGroup() {
        final Collection<Thread> threads = ThreadUtils.findThreadsByName("main",
                Thread.currentThread().getThreadGroup().getName());
        assertNotNull(threads);
    }

    @Test
    void testThreadUtilsFindThreadGroupsByName() {
        final Collection<ThreadGroup> groups = ThreadUtils.findThreadGroupsByName("main");
        assertNotNull(groups);
    }

    // ─── ExtendedMessageFormat: registry and formatting ───

    static class TestFormatFactory implements FormatFactory {
        @Override
        public Format getFormat(final String name, final String arguments, final Locale locale) {
            if ("date".equals(name)) {
                return arguments != null ? new SimpleDateFormat(arguments) : new SimpleDateFormat();
            }
            return null;
        }
    }

    @Test
    void testExtendedMessageFormatWithRegistry() {
        final Map<String, FormatFactory> registry = new HashMap<>();
        registry.put("date", new TestFormatFactory());
        final ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,date}", registry);
        assertNotNull(emf);
        final String result = emf.format(new Object[]{new Date(0)});
        assertNotNull(result);
    }

    @Test
    void testExtendedMessageFormatWithRegistryAndArgs() {
        final Map<String, FormatFactory> registry = new HashMap<>();
        registry.put("date", new TestFormatFactory());
        final ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,date,yyyy-MM-dd}", registry);
        assertNotNull(emf);
        final String result = emf.format(new Object[]{new Date(0)});
        assertNotNull(result);
    }

    @Test
    void testExtendedMessageFormatEquals() {
        final ExtendedMessageFormat a = new ExtendedMessageFormat("Hello {0}");
        final ExtendedMessageFormat b = new ExtendedMessageFormat("Hello {0}");
        assertEquals(a, b);
        assertNotEquals(a, "not a format");
        assertNotEquals(a, null);
    }

    @Test
    void testExtendedMessageFormatEqualsWithRegistry() {
        final Map<String, FormatFactory> registry = new HashMap<>();
        registry.put("date", new TestFormatFactory());
        final ExtendedMessageFormat a = new ExtendedMessageFormat("{0,date}", registry);
        final ExtendedMessageFormat b = new ExtendedMessageFormat("{0,date}", registry);
        assertEquals(a, b);
    }

    @Test
    void testExtendedMessageFormatHashCode() {
        final ExtendedMessageFormat a = new ExtendedMessageFormat("Hello {0}");
        final ExtendedMessageFormat b = new ExtendedMessageFormat("Hello {0}");
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void testExtendedMessageFormatToPattern() {
        final ExtendedMessageFormat emf = new ExtendedMessageFormat("Hello {0}");
        final String pattern = emf.toPattern();
        assertNotNull(pattern);
    }

    @Test
    void testExtendedMessageFormatSetFormatThrows() {
        final ExtendedMessageFormat emf = new ExtendedMessageFormat("Hello {0}");
        assertThrows(UnsupportedOperationException.class, () -> emf.setFormat(0, null));
    }

    @Test
    void testExtendedMessageFormatSetFormatByNameThrows() {
        final ExtendedMessageFormat emf = new ExtendedMessageFormat("Hello {0}");
        assertThrows(UnsupportedOperationException.class, () -> emf.setFormatByArgumentIndex(0, null));
    }

    @Test
    void testExtendedMessageFormatSetFormatsThrows() {
        final ExtendedMessageFormat emf = new ExtendedMessageFormat("Hello {0}");
        assertThrows(UnsupportedOperationException.class, () -> emf.setFormats(new Format[0]));
    }

    @Test
    void testExtendedMessageFormatSetFormatsByArgumentIndexThrows() {
        final ExtendedMessageFormat emf = new ExtendedMessageFormat("Hello {0}");
        assertThrows(UnsupportedOperationException.class, () -> emf.setFormatsByArgumentIndex(new Format[0]));
    }

    @Test
    void testExtendedMessageFormatWithLocale() {
        final ExtendedMessageFormat emf = new ExtendedMessageFormat("Hello {0}", Locale.US);
        final String result = emf.format(new Object[]{"World"});
        assertEquals("Hello World", result);
    }

    @Test
    void testExtendedMessageFormatQuotedText() {
        final ExtendedMessageFormat emf = new ExtendedMessageFormat("It''s {0}");
        assertEquals("It's World", emf.format(new Object[]{"World"}));
    }

    @Test
    void testExtendedMessageFormatMultipleFormatElements() {
        final ExtendedMessageFormat emf = new ExtendedMessageFormat("{0} is {1} years old");
        assertEquals("John is 30 years old", emf.format(new Object[]{"John", 30}));
    }

    // ─── CompareToBuilder: object array with null elements ───

    @Test
    void testCompareToBuilderObjectArrayNullElements() {
        final Object[] a = {"a", null, "c"};
        final Object[] b = {"a", "b", "c"};
        assertTrue(new CompareToBuilder().append(a, b).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(b, a).toComparison() > 0);
    }

    @Test
    void testCompareToBuilderObjectArrayDifferentLengths() {
        final Object[] a = {"a", "b"};
        final Object[] b = {"a", "b", "c"};
        assertTrue(new CompareToBuilder().append(a, b).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(b, a).toComparison() > 0);
    }

    @Test
    void testCompareToBuilderBooleanArrayDiffLengths() {
        assertTrue(new CompareToBuilder().append(new boolean[]{true}, new boolean[]{true, false}).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(new boolean[]{true, false}, new boolean[]{true}).toComparison() > 0);
    }

    @Test
    void testCompareToBuilderCharArrayDiffLengths() {
        assertTrue(new CompareToBuilder().append(new char[]{'a'}, new char[]{'a', 'b'}).toComparison() < 0);
    }

    @Test
    void testCompareToBuilderByteArrayDiffLengths() {
        assertTrue(new CompareToBuilder().append(new byte[]{1}, new byte[]{1, 2}).toComparison() < 0);
    }

    @Test
    void testCompareToBuilderDoubleArrayDiffLengths() {
        assertTrue(new CompareToBuilder().append(new double[]{1.0}, new double[]{1.0, 2.0}).toComparison() < 0);
    }

    @Test
    void testCompareToBuilderFloatArrayDiffLengths() {
        assertTrue(new CompareToBuilder().append(new float[]{1.0f}, new float[]{1.0f, 2.0f}).toComparison() < 0);
    }

    @Test
    void testCompareToBuilderIntArrayDiffLengths() {
        assertTrue(new CompareToBuilder().append(new int[]{1}, new int[]{1, 2}).toComparison() < 0);
    }

    @Test
    void testCompareToBuilderLongArrayDiffLengths() {
        assertTrue(new CompareToBuilder().append(new long[]{1L}, new long[]{1L, 2L}).toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortArrayDiffLengths() {
        assertTrue(new CompareToBuilder().append(new short[]{1}, new short[]{1, 2}).toComparison() < 0);
    }

    // ─── EqualsBuilder: short-circuit on already-not-equal ───

    @Test
    void testEqualsBuilderShortCircuitWithPrimitives() {
        final EqualsBuilder eb = new EqualsBuilder();
        eb.append(1, 2); // not equal
        eb.append(true, true); // skipped
        eb.append((byte) 1, (byte) 1);
        eb.append('a', 'a');
        eb.append(1.0, 1.0);
        eb.append(1.0f, 1.0f);
        eb.append(1L, 1L);
        eb.append((short) 1, (short) 1);
        eb.append("a", "a");
        assertFalse(eb.isEquals());
    }

    @Test
    void testEqualsBuilderPrimitiveArrayNotEqual() {
        assertFalse(new EqualsBuilder().append(new int[]{1, 2}, new int[]{1, 3}).isEquals());
        assertFalse(new EqualsBuilder().append(new long[]{1L, 2L}, new long[]{1L, 3L}).isEquals());
        assertFalse(new EqualsBuilder().append(new short[]{1, 2}, new short[]{1, 3}).isEquals());
        assertFalse(new EqualsBuilder().append(new byte[]{1, 2}, new byte[]{1, 3}).isEquals());
        assertFalse(new EqualsBuilder().append(new char[]{'a', 'b'}, new char[]{'a', 'c'}).isEquals());
        assertFalse(new EqualsBuilder().append(new boolean[]{true, true}, new boolean[]{true, false}).isEquals());
        assertFalse(new EqualsBuilder().append(new float[]{1.0f, 2.0f}, new float[]{1.0f, 3.0f}).isEquals());
        assertFalse(new EqualsBuilder().append(new double[]{1.0, 2.0}, new double[]{1.0, 3.0}).isEquals());
    }

    // ─── ToStringStyle: JSON with various value types ───

    @Test
    void testJsonToStringStyleBooleanArray() {
        final ToStringBuilder b = new ToStringBuilder(new Object(), ToStringStyle.JSON_STYLE);
        b.append("field", true);
        b.append("nullField", (Object) null);
        final String s = b.toString();
        assertNotNull(s);
    }

    @Test
    void testJsonToStringStyleNumber() {
        final ToStringBuilder b = new ToStringBuilder(new Object(), ToStringStyle.JSON_STYLE);
        b.append("intField", 42);
        b.append("floatField", 3.14f);
        b.append("doubleField", 3.14);
        b.append("longField", 42L);
        final String s = b.toString();
        assertTrue(s.contains("42"));
    }

    // ─── StrBuilder: more method coverage ───

    @Test
    void testStrBuilderDeleteFirst() {
        final StrBuilder sb = new StrBuilder("aababab");
        sb.deleteFirst("ab");
        assertEquals("aabab", sb.toString());
    }

    @Test
    void testStrBuilderReplaceFirst() {
        final StrBuilder sb = new StrBuilder("aababab");
        sb.replaceFirst("ab", "xy");
        assertEquals("axyabab", sb.toString());
    }

    @Test
    void testStrBuilderContainsMatcher() {
        final StrBuilder sb = new StrBuilder("hello world");
        assertTrue(sb.contains("world"));
        assertFalse(sb.contains("xyz"));
    }

    @Test
    void testStrBuilderLeftString() {
        final StrBuilder sb = new StrBuilder("hello world");
        assertEquals("hello", sb.leftString(5));
    }

    @Test
    void testStrBuilderRightString() {
        final StrBuilder sb = new StrBuilder("hello world");
        assertEquals("world", sb.rightString(5));
    }

    @Test
    void testStrBuilderMidString() {
        final StrBuilder sb = new StrBuilder("hello world");
        assertEquals("lo wo", sb.midString(3, 5));
    }

    @Test
    void testStrBuilderAppendAll() {
        final StrBuilder sb = new StrBuilder();
        sb.appendAll("a", "b", "c");
        assertEquals("abc", sb.toString());
    }

    @Test
    void testStrBuilderAppendWithSeparators() {
        final StrBuilder sb = new StrBuilder();
        sb.appendWithSeparators(new String[]{"a", "b", "c"}, ",");
        assertEquals("a,b,c", sb.toString());
    }

    @Test
    void testStrBuilderToCharArray() {
        final StrBuilder sb = new StrBuilder("hello");
        final char[] chars = sb.toCharArray();
        assertArrayEquals(new char[]{'h', 'e', 'l', 'l', 'o'}, chars);
    }

    @Test
    void testStrBuilderIsEmpty() {
        assertTrue(new StrBuilder().isEmpty());
        assertFalse(new StrBuilder("x").isEmpty());
    }

    // ─── DurationFormatUtils: more format patterns ───

    @Test
    void testDurationFormatUtilsYearsMonths() {
        // 1 year, 2 months, 3 days, 4 hours
        final long millis = (365L * 24 * 3600 + 2 * 30 * 24 * 3600 + 3 * 24 * 3600 + 4 * 3600) * 1000;
        final String result = DurationFormatUtils.formatDuration(millis, "d'd' H'h'");
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtilsMillisOnly() {
        final String result = DurationFormatUtils.formatDuration(999L, "SSS 'ms'");
        assertEquals("999 ms", result);
    }

    @Test
    void testDurationFormatWordsOnlyMinutes() {
        final long millis = 3 * 60 * 1000;
        final String result = DurationFormatUtils.formatDurationWords(millis, true, true);
        assertEquals("3 minutes", result);
    }

    @Test
    void testDurationFormatWordsOnlyHours() {
        final long millis = 2 * 3600 * 1000;
        final String result = DurationFormatUtils.formatDurationWords(millis, true, true);
        assertEquals("2 hours", result);
    }

    @Test
    void testDurationFormatWordsSingular() {
        final long millis = (24 * 3600 + 3600 + 60 + 1) * 1000L;
        final String result = DurationFormatUtils.formatDurationWords(millis, false, false);
        assertTrue(result.contains("1 day"));
        assertTrue(result.contains("1 hour"));
        assertTrue(result.contains("1 minute"));
        assertTrue(result.contains("1 second"));
    }

    // ─── Fraction: more edge cases ───

    @Test
    void testFractionReduceAlreadyReduced() {
        final Fraction f = Fraction.getFraction(3, 7);
        final Fraction reduced = f.reduce();
        assertEquals(3, reduced.getNumerator());
        assertEquals(7, reduced.getDenominator());
    }

    @Test
    void testFractionAddSameDenominator() {
        final Fraction a = Fraction.getFraction(1, 4);
        final Fraction b = Fraction.getFraction(2, 4);
        final Fraction result = a.add(b);
        assertEquals(Fraction.getFraction(3, 4), result);
    }

    @Test
    void testFractionSubtractResult() {
        final Fraction a = Fraction.getFraction(3, 4);
        final Fraction b = Fraction.getFraction(1, 4);
        final Fraction result = a.subtract(b);
        assertEquals(Fraction.getFraction(1, 2), result);
    }

    @Test
    void testFractionMultiplyByFraction() {
        final Fraction a = Fraction.getFraction(2, 3);
        final Fraction b = Fraction.getFraction(3, 4);
        final Fraction result = a.multiplyBy(b);
        assertEquals(Fraction.getFraction(1, 2), result);
    }

    @Test
    void testFractionDivideByFraction() {
        final Fraction a = Fraction.getFraction(2, 3);
        final Fraction b = Fraction.getFraction(4, 3);
        final Fraction result = a.divideBy(b);
        assertEquals(Fraction.getFraction(1, 2), result);
    }

    @Test
    void testFractionInvert() {
        final Fraction f = Fraction.getFraction(2, 3);
        final Fraction inv = f.invert();
        assertEquals(3, inv.getNumerator());
        assertEquals(2, inv.getDenominator());
    }

    @Test
    void testFractionCompareTo() {
        final Fraction a = Fraction.getFraction(1, 3);
        final Fraction b = Fraction.getFraction(2, 3);
        assertTrue(a.compareTo(b) < 0);
        assertTrue(b.compareTo(a) > 0);
        assertEquals(0, a.compareTo(a));
    }

    @Test
    void testFractionZero() {
        final Fraction f = Fraction.ZERO;
        assertEquals(0, f.getNumerator());
        assertEquals(1, f.getDenominator());
    }

    // ─── BooleanUtils: remaining branches ───

    @Test
    void testBooleanUtilsToBooleanString() {
        final String trueStr = "true";
        final String falseStr = "false";
        assertTrue(BooleanUtils.toBoolean(trueStr));
        assertTrue(BooleanUtils.toBoolean("yes"));
        assertTrue(BooleanUtils.toBoolean("on"));
        assertFalse(BooleanUtils.toBoolean(falseStr));
        assertFalse(BooleanUtils.toBoolean("no"));
        assertFalse(BooleanUtils.toBoolean("off"));
        assertFalse(BooleanUtils.toBoolean((String) null));
    }

    @Test
    void testBooleanUtilsToBooleanInt() {
        assertTrue(BooleanUtils.toBoolean(1));
        assertFalse(BooleanUtils.toBoolean(0));
    }

    @Test
    void testBooleanUtilsToBooleanObject() {
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject(1));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject(0));
        assertNotNull(BooleanUtils.toBooleanObject(2));
    }

    @Test
    void testBooleanUtilsToBooleanObjectString() {
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("true"));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("false"));
        assertNull(BooleanUtils.toBooleanObject("abc"));
    }

    @Test
    void testBooleanUtilsToInteger() {
        assertEquals(1, BooleanUtils.toInteger(true));
        assertEquals(0, BooleanUtils.toInteger(false));
    }

    @Test
    void testBooleanUtilsAndPrimitive() {
        assertTrue(BooleanUtils.and(new boolean[]{true, true}));
        assertFalse(BooleanUtils.and(new boolean[]{true, false}));
    }

    @Test
    void testBooleanUtilsOrPrimitive() {
        assertTrue(BooleanUtils.or(new boolean[]{true, false}));
        assertFalse(BooleanUtils.or(new boolean[]{false, false}));
    }

    @Test
    void testBooleanUtilsXorPrimitive() {
        assertTrue(BooleanUtils.xor(new boolean[]{true, false}));
        assertFalse(BooleanUtils.xor(new boolean[]{true, true}));
    }

    // ─── CharSequenceUtils: more branches ───

    @Test
    void testCharSequenceUtilsSubSequenceEdgeCases() {
        assertEquals("", CharSequenceUtils.subSequence("hello", 5));
        assertEquals("hello", CharSequenceUtils.subSequence("hello", 0));
    }

    @Test
    void testCharSequenceUtilsToCharArrayEdgeCases() {
        assertArrayEquals(new char[]{}, CharSequenceUtils.toCharArray(new StringBuilder()));
        assertArrayEquals(new char[]{'h', 'i'}, CharSequenceUtils.toCharArray("hi"));
    }

    // ─── ClassUtils: more branches ───

    @Test
    void testClassUtilsGetClassByArray() throws Exception {
        final Class<?> cls = ClassUtils.getClass("[Ljava.lang.String;");
        assertNotNull(cls);
        assertTrue(cls.isArray());
    }

    @Test
    void testClassUtilsGetShortClassNameArray() {
        assertEquals("String[]", ClassUtils.getShortClassName(String[].class));
        assertEquals("int[][]", ClassUtils.getShortClassName(int[][].class));
    }

    @Test
    void testClassUtilsGetPackageNameForArray() {
        assertEquals("java.lang", ClassUtils.getPackageName(String[].class));
    }

    @Test
    void testClassUtilsIsAssignableAutoboxing() {
        assertTrue(ClassUtils.isAssignable(int.class, Integer.class));
        assertTrue(ClassUtils.isAssignable(Integer.class, int.class));
    }

    @Test
    void testClassUtilsGetShortCanonicalName() {
        assertEquals("String", ClassUtils.getShortCanonicalName(String.class));
    }

    // ─── LocaleUtils: more branches ───

    @Test
    void testLocaleUtilsToLocaleLanguageCountry() {
        final Locale loc = LocaleUtils.toLocale("en_US");
        assertEquals("en", loc.getLanguage());
        assertEquals("US", loc.getCountry());
    }

    @Test
    void testLocaleUtilsToLocaleLanguageOnly() {
        final Locale loc = LocaleUtils.toLocale("fr");
        assertEquals("fr", loc.getLanguage());
    }

    @Test
    void testLocaleUtilsAvailableLocaleSet() {
        assertFalse(LocaleUtils.availableLocaleSet().isEmpty());
    }

    @Test
    void testLocaleUtilsIsAvailableLocaleTrue() {
        assertTrue(LocaleUtils.isAvailableLocale(Locale.US));
    }

    @Test
    void testLocaleUtilsCountriesByLanguage() {
        final List<Locale> locales = LocaleUtils.countriesByLanguage("en");
        assertFalse(locales.isEmpty());
    }

    @Test
    void testLocaleUtilsLanguagesByCountry() {
        final List<Locale> locales = LocaleUtils.languagesByCountry("US");
        assertFalse(locales.isEmpty());
    }

    // ─── AnnotationUtils: additional branches ───

    @Test
    void testAnnotationUtilsIsValidAnnotationMemberTypeEnum() {
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(Thread.State.class));
    }

    @Test
    void testAnnotationUtilsIsValidAnnotationMemberTypeAnnotation() {
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(Deprecated.class));
    }

    @Test
    void testAnnotationUtilsIsValidAnnotationMemberTypeArray() {
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(int[].class));
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(String[].class));
    }

    // ─── FastDatePrinter: format patterns ───

    @Test
    void testFastDateFormatPatterns() {
        final org.apache.commons.lang3.time.FastDateFormat fdf =
                org.apache.commons.lang3.time.FastDateFormat.getInstance("yyyy-MM-dd HH:mm:ss.SSS z");
        final String formatted = fdf.format(new Date(0));
        assertNotNull(formatted);
    }

    @Test
    void testFastDateFormatDayOfWeek() {
        final org.apache.commons.lang3.time.FastDateFormat fdf =
                org.apache.commons.lang3.time.FastDateFormat.getInstance("E EEEE");
        final String formatted = fdf.format(new Date());
        assertNotNull(formatted);
    }

    @Test
    void testFastDateFormatAmPm() {
        final org.apache.commons.lang3.time.FastDateFormat fdf =
                org.apache.commons.lang3.time.FastDateFormat.getInstance("hh:mm a");
        final String formatted = fdf.format(new Date());
        assertNotNull(formatted);
    }

    // ─── TypeUtils: more isAssignable(Type, Type) branches ───

    @Test
    void testTypeUtilsIsAssignableGenericArrayToArray() {
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable(gat, Object[].class));
    }

    @Test
    void testTypeUtilsIsAssignableClassToWildcard() {
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        assertTrue(TypeUtils.isAssignable(Integer.class, wt));
    }

    @Test
    void testTypeUtilsIsAssignableTypeVariableToWildcard() {
        final TypeVariable<?>[] vars = ArrayList.class.getTypeParameters();
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Object.class).build();
        assertTrue(TypeUtils.isAssignable(vars[0], wt));
    }

    @Test
    void testTypeUtilsIsAssignableParameterizedToWildcardBound() {
        final ParameterizedType listOfInt = TypeUtils.parameterize(List.class, Integer.class);
        final WildcardType extendsCollection = TypeUtils.wildcardType()
                .withUpperBounds(TypeUtils.parameterize(Collection.class,
                        TypeUtils.wildcardType().withUpperBounds(Number.class).build()))
                .build();
        assertTrue(TypeUtils.isAssignable(listOfInt, extendsCollection));
    }

    @Test
    void testTypeUtilsIsAssignableGenericArrayToWildcard() {
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Object.class).build();
        assertTrue(TypeUtils.isAssignable(gat, wt));
    }

    @Test
    void testTypeUtilsIsAssignableWildcardToWildcardUpper() {
        final WildcardType inner = TypeUtils.wildcardType().withUpperBounds(Integer.class).build();
        final WildcardType outer = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        assertTrue(TypeUtils.isAssignable(inner, outer));
    }

    @Test
    void testTypeUtilsIsAssignableWildcardToWildcardLower() {
        final WildcardType inner = TypeUtils.wildcardType().withLowerBounds(Number.class).build();
        final WildcardType outer = TypeUtils.wildcardType().withLowerBounds(Integer.class).build();
        assertTrue(TypeUtils.isAssignable(inner, outer));
    }

    @Test
    void testTypeUtilsIsAssignableClassToClassViaTypeInterface() {
        assertTrue(TypeUtils.isAssignable((Type) Integer.class, (Type) Number.class));
        assertTrue(TypeUtils.isAssignable((Type) String.class, (Type) Object.class));
    }
}
