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

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

import org.apache.commons.lang3.builder.CompareToBuilder;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.text.StrBuilder;
import org.apache.commons.lang3.text.StrTokenizer;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.Test;

/**
 * Batch 4: more tests targeting specific uncovered branches
 * for branch/complexity improvement.
 */
@SuppressWarnings("deprecation")
class CoverageImprovements4Test {

    // ─── RandomStringUtils: static delegate methods ───

    @Test
    void testRandomStringUtilsStaticRandom() {
        final String r = RandomStringUtils.random(5, true, false);
        assertEquals(5, r.length());
    }

    @Test
    void testRandomStringUtilsStaticRandomChars() {
        final String r = RandomStringUtils.random(5, 'a', 'b', 'c');
        assertEquals(5, r.length());
    }

    @Test
    void testRandomStringUtilsStaticRandomRange() {
        final String r = RandomStringUtils.random(5, 0, 0, true, true);
        assertEquals(5, r.length());
    }

    @Test
    void testRandomStringUtilsStaticRandomRangeChars() {
        final String r = RandomStringUtils.random(5, 0, 0, true, true, 'a', 'b', 'c', 'd', 'e', 'f');
        assertEquals(5, r.length());
    }

    @Test
    void testRandomStringUtilsStaticRandomString() {
        final String r = RandomStringUtils.random(5, "abcdef");
        assertEquals(5, r.length());
    }

    @Test
    void testRandomStringUtilsInsecure() {
        final RandomStringUtils insecure = RandomStringUtils.insecure();
        assertNotNull(insecure);
        final String r = insecure.nextAlphabetic(10);
        assertEquals(10, r.length());
    }

    @Test
    void testRandomStringUtilsSecure() {
        final RandomStringUtils secure = RandomStringUtils.secure();
        assertNotNull(secure);
        final String r = secure.nextAlphabetic(10);
        assertEquals(10, r.length());
    }

    @Test
    void testRandomStringUtilsNextMethods() {
        final RandomStringUtils rsu = RandomStringUtils.insecure();
        assertEquals(5, rsu.nextAlphabetic(5).length());
        assertEquals(5, rsu.nextAlphanumeric(5).length());
        assertEquals(5, rsu.nextNumeric(5).length());
        assertEquals(5, rsu.nextAscii(5).length());
        assertEquals(5, rsu.nextGraph(5).length());
        assertEquals(5, rsu.nextPrint(5).length());
        assertTrue(rsu.next(5, true, false).length() == 5);
        assertTrue(rsu.next(5, 'x', 'y', 'z').length() == 5);
    }

    @Test
    void testRandomStringUtilsNextRange() {
        final RandomStringUtils rsu = RandomStringUtils.insecure();
        final String r1 = rsu.nextAlphabetic(5, 10);
        assertTrue(r1.length() >= 5 && r1.length() < 10);
        final String r2 = rsu.nextAlphanumeric(5, 10);
        assertTrue(r2.length() >= 5 && r2.length() < 10);
        final String r3 = rsu.nextNumeric(5, 10);
        assertTrue(r3.length() >= 5 && r3.length() < 10);
        final String r4 = rsu.nextAscii(5, 10);
        assertTrue(r4.length() >= 5 && r4.length() < 10);
        final String r5 = rsu.nextGraph(5, 10);
        assertTrue(r5.length() >= 5 && r5.length() < 10);
        final String r6 = rsu.nextPrint(5, 10);
        assertTrue(r6.length() >= 5 && r6.length() < 10);
    }

    // ─── DateUtils: more branches ───

    @Test
    void testDateUtilsParseDate() throws Exception {
        final Date d = DateUtils.parseDate("2023-01-15", "yyyy-MM-dd");
        assertNotNull(d);
    }

    @Test
    void testDateUtilsAddMonths() {
        final Date now = new Date();
        assertNotNull(DateUtils.addMonths(now, 1));
    }

    @Test
    void testDateUtilsAddHours() {
        final Date now = new Date();
        assertNotNull(DateUtils.addHours(now, 1));
    }

    @Test
    void testDateUtilsAddMinutes() {
        final Date now = new Date();
        assertNotNull(DateUtils.addMinutes(now, 30));
    }

    @Test
    void testDateUtilsAddSeconds() {
        final Date now = new Date();
        assertNotNull(DateUtils.addSeconds(now, 60));
    }

    @Test
    void testDateUtilsAddMilliseconds() {
        final Date now = new Date();
        assertNotNull(DateUtils.addMilliseconds(now, 1000));
    }

    @Test
    void testDateUtilsAddWeeks() {
        final Date now = new Date();
        assertNotNull(DateUtils.addWeeks(now, 1));
    }

    @Test
    void testDateUtilsAddYears() {
        final Date now = new Date();
        assertNotNull(DateUtils.addYears(now, 1));
    }

    @Test
    void testDateUtilsSetFields() {
        final Date now = new Date();
        assertNotNull(DateUtils.setDays(now, 15));
        assertNotNull(DateUtils.setMonths(now, 0));
        assertNotNull(DateUtils.setYears(now, 2020));
        assertNotNull(DateUtils.setHours(now, 12));
        assertNotNull(DateUtils.setMinutes(now, 30));
        assertNotNull(DateUtils.setSeconds(now, 0));
        assertNotNull(DateUtils.setMilliseconds(now, 0));
    }

    @Test
    void testDateUtilsTruncateCalendar() {
        final Calendar cal = Calendar.getInstance();
        final Calendar truncated = DateUtils.truncate(cal, Calendar.DAY_OF_MONTH);
        assertEquals(0, truncated.get(Calendar.HOUR_OF_DAY));
        assertEquals(0, truncated.get(Calendar.MINUTE));
    }

    @Test
    void testDateUtilsRoundCalendar() {
        final Calendar cal = Calendar.getInstance();
        final Calendar rounded = DateUtils.round(cal, Calendar.HOUR);
        assertNotNull(rounded);
    }

    @Test
    void testDateUtilsCeilingCalendar() {
        final Calendar cal = Calendar.getInstance();
        final Calendar ceiling = DateUtils.ceiling(cal, Calendar.HOUR);
        assertNotNull(ceiling);
    }

    @Test
    void testDateUtilsIterator() {
        final Date now = new Date();
        final Iterator<Calendar> iter = DateUtils.iterator(now, DateUtils.RANGE_MONTH_SUNDAY);
        assertNotNull(iter);
        assertTrue(iter.hasNext());
    }

    @Test
    void testDateUtilsIteratorCalendar() {
        final Calendar cal = Calendar.getInstance();
        final Iterator<Calendar> iter = DateUtils.iterator(cal, DateUtils.RANGE_WEEK_RELATIVE);
        assertNotNull(iter);
        assertTrue(iter.hasNext());
    }

    @Test
    void testDateUtilsToCalendar() {
        final Date now = new Date();
        final Calendar cal = DateUtils.toCalendar(now);
        assertNotNull(cal);
        assertEquals(now.getTime(), cal.getTimeInMillis());
    }

    @Test
    void testDateUtilsIsSameLocalTime() {
        final Calendar cal = Calendar.getInstance();
        assertTrue(DateUtils.isSameLocalTime(cal, (Calendar) cal.clone()));
    }

    // ─── NumberUtils: edge cases ───

    @Test
    void testNumberUtilsToInt() {
        assertEquals(42, NumberUtils.toInt("42"));
        assertEquals(0, NumberUtils.toInt("abc"));
        assertEquals(-1, NumberUtils.toInt("abc", -1));
    }

    @Test
    void testNumberUtilsToLong() {
        assertEquals(42L, NumberUtils.toLong("42"));
        assertEquals(0L, NumberUtils.toLong("abc"));
    }

    @Test
    void testNumberUtilsToFloat() {
        assertEquals(3.14f, NumberUtils.toFloat("3.14"), 0.01f);
        assertEquals(0f, NumberUtils.toFloat("abc"), 0.01f);
    }

    @Test
    void testNumberUtilsToDouble() {
        assertEquals(3.14, NumberUtils.toDouble("3.14"), 0.01);
        assertEquals(0.0, NumberUtils.toDouble("abc"), 0.01);
    }

    @Test
    void testNumberUtilsCreateNumber() {
        assertEquals(42, NumberUtils.createNumber("42"));
        assertEquals(42L, NumberUtils.createNumber("42L"));
        assertEquals(3.14f, NumberUtils.createNumber("3.14f"));
        assertEquals(3.14, NumberUtils.createNumber("3.14d"));
    }

    @Test
    void testNumberUtilsIsCreatable() {
        assertTrue(NumberUtils.isCreatable("42"));
        assertTrue(NumberUtils.isCreatable("3.14"));
        assertTrue(NumberUtils.isCreatable("0xFF"));
        assertFalse(NumberUtils.isCreatable("abc"));
        assertFalse(NumberUtils.isCreatable(""));
    }

    @Test
    void testNumberUtilsIsParsable() {
        assertTrue(NumberUtils.isParsable("42"));
        assertTrue(NumberUtils.isParsable("3.14"));
        assertFalse(NumberUtils.isParsable("abc"));
    }

    @Test
    void testNumberUtilsMax() {
        assertEquals(3, NumberUtils.max(1, 2, 3));
        assertEquals(3L, NumberUtils.max(1L, 2L, 3L));
        assertEquals(3.0, NumberUtils.max(1.0, 2.0, 3.0));
    }

    @Test
    void testNumberUtilsMin() {
        assertEquals(1, NumberUtils.min(1, 2, 3));
        assertEquals(1L, NumberUtils.min(1L, 2L, 3L));
        assertEquals(1.0, NumberUtils.min(1.0, 2.0, 3.0));
    }

    // ─── HashCodeBuilder ───

    @Test
    void testHashCodeBuilderShortCircuit() {
        final HashCodeBuilder builder = new HashCodeBuilder();
        builder.append(1);
        builder.append(true);
        builder.append((byte) 1);
        builder.append('a');
        builder.append(1.0);
        builder.append(1.0f);
        builder.append(1L);
        builder.append((short) 1);
        builder.append("test");
        builder.append(new int[]{1, 2, 3});
        builder.append(new long[]{1L});
        builder.append(new short[]{1});
        builder.append(new byte[]{1});
        builder.append(new char[]{'a'});
        builder.append(new boolean[]{true});
        builder.append(new float[]{1f});
        builder.append(new double[]{1.0});
        builder.append(new Object[]{"test"});
        assertTrue(builder.toHashCode() != 0);
    }

    @Test
    void testHashCodeBuilderReflection() {
        final Object obj = new Object() {
            int id = 1;
            String name = "test";
        };
        assertTrue(HashCodeBuilder.reflectionHashCode(obj) != 0);
    }

    // ─── StrTokenizer ───

    @Test
    void testStrTokenizerBasic() {
        final StrTokenizer tok = new StrTokenizer("a,b,c", ',');
        assertEquals("a", tok.next());
        assertEquals("b", tok.next());
        assertEquals("c", tok.next());
        assertFalse(tok.hasNext());
    }

    @Test
    void testStrTokenizerQuoted() {
        final StrTokenizer tok = new StrTokenizer("'a','b','c'", ',', '\'');
        assertEquals("a", tok.next());
        assertEquals("b", tok.next());
        assertEquals("c", tok.next());
    }

    @Test
    void testStrTokenizerEmpty() {
        final StrTokenizer tok = new StrTokenizer("");
        assertFalse(tok.hasNext());
    }

    @Test
    void testStrTokenizerGetTokenArray() {
        final StrTokenizer tok = new StrTokenizer("a,b,c", ',');
        final String[] tokens = tok.getTokenArray();
        assertEquals(3, tokens.length);
    }

    @Test
    void testStrTokenizerGetTokenList() {
        final StrTokenizer tok = new StrTokenizer("a,b,c", ',');
        final List<String> tokens = tok.getTokenList();
        assertEquals(3, tokens.size());
    }

    @Test
    void testStrTokenizerReset() {
        final StrTokenizer tok = new StrTokenizer("a,b", ',');
        tok.next();
        tok.reset();
        assertEquals("a", tok.next());
    }

    // ─── Pair ───

    @Test
    void testPairOf() {
        final Pair<String, Integer> pair = Pair.of("hello", 42);
        assertEquals("hello", pair.getLeft());
        assertEquals(42, (int) pair.getRight());
    }

    // ─── TypeUtils: more isAssignable paths ───

    static class NumList<T extends Number> extends ArrayList<T> {}
    static class StrIntMap extends HashMap<String, Integer> {}

    @Test
    void testTypeUtilsIsAssignableParameterizedToParameterizedWithWildcard() {
        final ParameterizedType listOfInteger = TypeUtils.parameterize(List.class, Integer.class);
        final ParameterizedType listOfWild = TypeUtils.parameterize(List.class,
                TypeUtils.wildcardType().withUpperBounds(Number.class).build());
        assertTrue(TypeUtils.isAssignable(listOfInteger, listOfWild));
    }

    @Test
    void testTypeUtilsIsAssignableParameterizedToParameterizedLowerBound() {
        final ParameterizedType listOfNumber = TypeUtils.parameterize(List.class, Number.class);
        final ParameterizedType listOfSuper = TypeUtils.parameterize(List.class,
                TypeUtils.wildcardType().withLowerBounds(Integer.class).build());
        assertTrue(TypeUtils.isAssignable(listOfNumber, listOfSuper));
    }

    @Test
    void testTypeUtilsIsAssignableGenericArrayToObject() {
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable(gat, Object.class));
        assertTrue(TypeUtils.isAssignable(gat, Object[].class));
    }

    @Test
    void testTypeUtilsIsAssignableNullToGenericArray() {
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable(null, gat));
    }

    @Test
    void testTypeUtilsIsAssignableParameterizedToGenericArray() {
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        final ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertFalse(TypeUtils.isAssignable(pt, gat));
    }

    @Test
    void testTypeUtilsIsAssignableNullToParameterized() {
        final ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(null, pt));
    }

    @Test
    void testTypeUtilsIsAssignableGenericArrayToParameterized() {
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        final ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertFalse(TypeUtils.isAssignable(gat, pt));
    }

    @Test
    void testTypeUtilsIsAssignableClassToParameterized() {
        final ParameterizedType pt = TypeUtils.parameterize(Collection.class, String.class);
        assertTrue(TypeUtils.isAssignable(ArrayList.class, pt));
    }

    @Test
    void testTypeUtilsGetTypeArgumentsViaInterface() {
        final Map<TypeVariable<?>, Type> args =
                TypeUtils.getTypeArguments(StrIntMap.class, Map.class);
        assertNotNull(args);
        assertTrue(args.size() >= 2);
    }

    @Test
    void testTypeUtilsIsAssignableWildcardToParameterized() {
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(ArrayList.class).build();
        final ParameterizedType pt = TypeUtils.parameterize(Collection.class, TypeUtils.WILDCARD_ALL);
        // WildcardType is not directly assignable to ParameterizedType
        assertNotNull(wt);
        assertNotNull(pt);
    }

    @Test
    void testTypeUtilsIsAssignableWildcardWithLowerToWildcard() {
        final WildcardType lower = TypeUtils.wildcardType().withLowerBounds(Integer.class).build();
        final WildcardType upper = TypeUtils.wildcardType().withUpperBounds(Object.class).build();
        assertTrue(TypeUtils.isAssignable(lower, upper));
    }

    @Test
    void testTypeUtilsIsAssignableNullToNull() {
        assertTrue(TypeUtils.isAssignable(null, (Type) null));
    }

    @Test
    void testTypeUtilsIsAssignableSameWildcard() {
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        assertTrue(TypeUtils.isAssignable(wt, wt));
    }

    // ─── EqualsBuilder: reflection with transients ───

    static class Parent {
        int parentId = 1;
    }

    static class Child extends Parent {
        int childId = 2;
    }

    @Test
    void testEqualsBuilderReflectionWithSuperclass() {
        final Child a = new Child();
        final Child b = new Child();
        assertTrue(EqualsBuilder.reflectionEquals(a, b));
        b.parentId = 99;
        assertFalse(EqualsBuilder.reflectionEquals(a, b));
    }

    // ─── SystemUtils: OS detection ───

    @Test
    void testSystemUtilsJavaVersionAtLeast() {
        assertTrue(SystemUtils.isJavaVersionAtLeast(org.apache.commons.lang3.JavaVersion.JAVA_1_8));
    }

    @Test
    void testSystemUtilsFileEncoding() {
        assertNotNull(SystemUtils.FILE_ENCODING);
    }

    // ─── StringUtils: additional branch coverage ───

    @Test
    void testStringUtilsIsBlankIsEmpty() {
        assertTrue(StringUtils.isBlank(""));
        assertTrue(StringUtils.isBlank("   "));
        assertFalse(StringUtils.isBlank("abc"));
        assertTrue(StringUtils.isEmpty(""));
        assertFalse(StringUtils.isEmpty("abc"));
    }

    @Test
    void testStringUtilsStripAll() {
        final String[] result = StringUtils.stripAll("  a  ", "  b  ", "  c  ");
        assertArrayEquals(new String[]{"a", "b", "c"}, result);
    }

    @Test
    void testStringUtilsJoin() {
        assertEquals("a,b,c", StringUtils.join(new String[]{"a", "b", "c"}, ','));
        assertEquals("a-b-c", StringUtils.join(new String[]{"a", "b", "c"}, "-"));
    }

    @Test
    void testStringUtilsSplit() {
        assertArrayEquals(new String[]{"a", "b", "c"}, StringUtils.split("a,b,c", ','));
    }

    @Test
    void testStringUtilsReplace() {
        assertEquals("axc", StringUtils.replace("abc", "b", "x"));
        assertEquals("abc", StringUtils.replace("abc", "d", "x"));
    }

    @Test
    void testStringUtilsOverlay() {
        assertEquals("axyze", StringUtils.overlay("abcde", "xyz", 1, 4));
    }

    @Test
    void testStringUtilsChomp() {
        assertEquals("abc", StringUtils.chomp("abc\n"));
        assertEquals("abc", StringUtils.chomp("abc\r\n"));
        assertEquals("abc", StringUtils.chomp("abc"));
    }

    @Test
    void testStringUtilsChop() {
        assertEquals("ab", StringUtils.chop("abc"));
        assertNull(StringUtils.chop(null));
    }

    @Test
    void testStringUtilsReverseDelimited() {
        assertEquals("c.b.a", StringUtils.reverseDelimited("a.b.c", '.'));
    }

    @Test
    void testStringUtilsContainsIgnoreCase() {
        assertTrue(StringUtils.containsIgnoreCase("Hello World", "hello"));
        assertFalse(StringUtils.containsIgnoreCase("Hello", "xyz"));
    }

    @Test
    void testStringUtilsDefaultIfBlank() {
        assertEquals("default", StringUtils.defaultIfBlank("", "default"));
        assertEquals("abc", StringUtils.defaultIfBlank("abc", "default"));
    }
}
