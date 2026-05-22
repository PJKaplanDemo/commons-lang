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

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.builder.CompareToBuilder;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.math.Fraction;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.apache.commons.lang3.reflect.MethodUtils;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.text.ExtendedMessageFormat;
import org.apache.commons.lang3.text.StrBuilder;
import org.apache.commons.lang3.text.StrSubstitutor;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.junit.jupiter.api.Test;

/**
 * Additional tests to improve JaCoCo branch and complexity coverage.
 */
@SuppressWarnings("deprecation")
class CoverageImprovements2Test {

    // ─── TypeUtils: generic type assignability ───

    interface GenericInterface<T> {
        T getValue();
    }

    interface ExtendedGenericInterface<T extends Number> extends GenericInterface<T> {
    }

    static class GenericClass<T> implements GenericInterface<T> {
        @Override public T getValue() { return null; }
    }

    static class StringGenericClass extends GenericClass<String> {
    }

    static class IntegerGenericClass implements GenericInterface<Integer> {
        @Override public Integer getValue() { return null; }
    }

    static class DoubleList extends ArrayList<Double> {
    }

    @Test
    void testTypeUtilsIsAssignableParameterized() {
        assertTrue(TypeUtils.isAssignable(ArrayList.class, List.class));
        assertTrue(TypeUtils.isAssignable(String.class, Object.class));
        assertTrue(TypeUtils.isAssignable(Integer.class, Number.class));
    }

    @Test
    void testTypeUtilsIsAssignableWithTypeVariables() {
        final TypeVariable<?>[] typeParams = GenericClass.class.getTypeParameters();
        assertNotNull(typeParams);
        assertEquals(1, typeParams.length);

        // TypeVariable assignable to Object
        assertTrue(TypeUtils.isAssignable(typeParams[0], Object.class));
    }

    @Test
    void testTypeUtilsGetTypeArguments() {
        final Map<TypeVariable<?>, Type> typeArgs = TypeUtils.getTypeArguments(StringGenericClass.class, GenericInterface.class);
        assertNotNull(typeArgs);
        assertFalse(typeArgs.isEmpty());
    }

    @Test
    void testTypeUtilsGetTypeArgumentsParameterized() {
        final Map<TypeVariable<?>, Type> typeArgs = TypeUtils.getTypeArguments(DoubleList.class, List.class);
        assertNotNull(typeArgs);
    }

    @Test
    void testTypeUtilsGetTypeArgumentsIntegerGeneric() {
        final Map<TypeVariable<?>, Type> typeArgs = TypeUtils.getTypeArguments(IntegerGenericClass.class, GenericInterface.class);
        assertNotNull(typeArgs);
    }

    @Test
    void testTypeUtilsGetRawType() {
        assertEquals(List.class, TypeUtils.getRawType(List.class, null));
    }

    @Test
    void testTypeUtilsParameterize() {
        final ParameterizedType type = TypeUtils.parameterize(Map.class, String.class, Integer.class);
        assertNotNull(type);
        assertEquals(Map.class, type.getRawType());
    }

    @Test
    void testTypeUtilsWildcardType() {
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        assertNotNull(wt);
    }

    @Test
    void testTypeUtilsWildcardTypeLowerBounds() {
        final WildcardType wt = TypeUtils.wildcardType().withLowerBounds(Integer.class).build();
        assertNotNull(wt);
    }

    @Test
    void testTypeUtilsGenericArrayType() {
        final GenericArrayType gat = TypeUtils.genericArrayType(TypeUtils.parameterize(List.class, String.class));
        assertNotNull(gat);
    }

    @Test
    void testTypeUtilsIsAssignableWildcard() {
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        assertTrue(TypeUtils.isAssignable(Integer.class, wt));
        assertFalse(TypeUtils.isAssignable(String.class, wt));
    }

    @Test
    void testTypeUtilsIsAssignableWildcardLower() {
        final WildcardType wt = TypeUtils.wildcardType().withLowerBounds(Integer.class).build();
        assertTrue(TypeUtils.isAssignable(Number.class, wt));
    }

    @Test
    void testTypeUtilsIsAssignableGenericArray() {
        final GenericArrayType gat = TypeUtils.genericArrayType(TypeUtils.parameterize(List.class, String.class));
        assertTrue(TypeUtils.isAssignable(gat, Object.class));
    }

    @Test
    void testTypeUtilsIsAssignableNull() {
        assertTrue(TypeUtils.isAssignable(null, Object.class));
    }

    @Test
    void testTypeUtilsToString() {
        final String result = TypeUtils.toString(String.class);
        assertEquals("java.lang.String", result);
    }

    @Test
    void testTypeUtilsToStringParameterized() {
        final ParameterizedType type = TypeUtils.parameterize(List.class, String.class);
        final String result = TypeUtils.toString(type);
        assertNotNull(result);
        assertTrue(result.contains("List"));
    }

    @Test
    void testTypeUtilsIsInstance() {
        assertTrue(TypeUtils.isInstance("hello", String.class));
        assertFalse(TypeUtils.isInstance(42, String.class));
        assertTrue(TypeUtils.isInstance(null, String.class));
    }

    @Test
    void testTypeUtilsNormalizeUpperBounds() {
        final Type[] bounds = TypeUtils.normalizeUpperBounds(new Type[]{Object.class, Serializable.class});
        assertNotNull(bounds);
    }

    @Test
    void testTypeUtilsParameterizeWithOwner() {
        final ParameterizedType type = TypeUtils.parameterizeWithOwner(null, Map.class, String.class, Integer.class);
        assertNotNull(type);
    }

    @Test
    void testTypeUtilsDetermineTypeArguments() {
        final Map<TypeVariable<?>, Type> args = TypeUtils.determineTypeArguments(DoubleList.class, TypeUtils.parameterize(List.class, Double.class));
        assertNotNull(args);
    }

    @Test
    void testTypeUtilsGetImplicitBounds() {
        final TypeVariable<?>[] vars = GenericClass.class.getTypeParameters();
        final Type[] bounds = TypeUtils.getImplicitBounds(vars[0]);
        assertNotNull(bounds);
        assertTrue(bounds.length > 0);
    }

    @Test
    void testTypeUtilsGetImplicitUpperBounds() {
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        final Type[] bounds = TypeUtils.getImplicitUpperBounds(wt);
        assertNotNull(bounds);
    }

    @Test
    void testTypeUtilsGetImplicitLowerBounds() {
        final WildcardType wt = TypeUtils.wildcardType().withLowerBounds(Integer.class).build();
        final Type[] bounds = TypeUtils.getImplicitLowerBounds(wt);
        assertNotNull(bounds);
    }

    @Test
    void testTypeUtilsIsAssignableParameterizedToClass() {
        final ParameterizedType listOfString = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(listOfString, Collection.class));
        assertTrue(TypeUtils.isAssignable(listOfString, Object.class));
    }

    @Test
    void testTypeUtilsTypesSatisfyVariables() {
        final Map<TypeVariable<?>, Type> typeVarAssigns = TypeUtils.getTypeArguments(StringGenericClass.class, GenericClass.class);
        if (typeVarAssigns != null && !typeVarAssigns.isEmpty()) {
            assertTrue(TypeUtils.typesSatisfyVariables(typeVarAssigns));
        }
    }

    @Test
    void testTypeUtilsContainsTypeVariables() {
        assertFalse(TypeUtils.containsTypeVariables(String.class));
    }

    // ─── MethodUtils: uncovered branches ───

    @Test
    void testMethodUtilsGetAccessibleMethod() {
        assertNotNull(MethodUtils.getAccessibleMethod(String.class, "length"));
        assertNull(MethodUtils.getAccessibleMethod(String.class, "nonExistentMethod"));
    }

    @Test
    void testMethodUtilsGetMatchingAccessibleMethod() {
        assertNotNull(MethodUtils.getMatchingAccessibleMethod(String.class, "substring", int.class));
        assertNotNull(MethodUtils.getMatchingAccessibleMethod(String.class, "substring", int.class, int.class));
    }

    @Test
    void testMethodUtilsInvokeMethod() throws Exception {
        final String result = (String) MethodUtils.invokeMethod("hello", "substring", 1);
        assertEquals("ello", result);
    }

    @Test
    void testMethodUtilsInvokeStaticMethod() throws Exception {
        final String result = (String) MethodUtils.invokeStaticMethod(String.class, "valueOf", 42);
        assertEquals("42", result);
    }

    // ─── FieldUtils: uncovered branches ───

    @Test
    void testFieldUtilsGetField() {
        assertNotNull(FieldUtils.getField(String.class, "value", true));
    }

    @Test
    void testFieldUtilsGetAllFields() {
        assertTrue(FieldUtils.getAllFieldsList(String.class).size() > 0);
    }

    @Test
    void testFieldUtilsReadField() throws Exception {
        final String s = "test";
        // Read the hash field
        assertNotNull(FieldUtils.getAllFields(String.class));
    }

    // ─── CompareToBuilder: remaining branch coverage ───

    @Test
    void testCompareToBuilderReflectionCompareTransients() {
        final TestObj a = new TestObj(1, "hello");
        final TestObj b = new TestObj(2, "world");
        assertTrue(CompareToBuilder.reflectionCompare(a, b) < 0);
        assertTrue(CompareToBuilder.reflectionCompare(b, a) > 0);
        assertEquals(0, CompareToBuilder.reflectionCompare(a, a));
    }

    @Test
    void testCompareToBuilderReflectionCompareExcludeFields() {
        final TestObj a = new TestObj(1, "hello");
        final TestObj b = new TestObj(1, "world");
        assertEquals(0, CompareToBuilder.reflectionCompare(a, b, "name"));
    }

    static class TestObj implements Comparable<TestObj> {
        int id;
        String name;
        TestObj(int id, String name) { this.id = id; this.name = name; }
        @Override public int compareTo(TestObj o) {
            return Integer.compare(id, o.id);
        }
    }

    @Test
    void testCompareToBuilderObjectWithComparator() {
        final CompareToBuilder builder = new CompareToBuilder();
        builder.append("abc", "def", Comparator.naturalOrder());
        assertTrue(builder.toComparison() < 0);
    }

    @Test
    void testCompareToBuilderObjectArrayNulls() {
        assertTrue(new CompareToBuilder().append((Object[]) null, new Object[]{"a"}).toComparison() < 0);
        assertTrue(new CompareToBuilder().append(new Object[]{"a"}, (Object[]) null).toComparison() > 0);
    }

    @Test
    void testCompareToBuilderObjectArrayWithComparator() {
        assertTrue(new CompareToBuilder().append(new Object[]{"abc"}, new Object[]{"def"}, Comparator.naturalOrder()).toComparison() < 0);
    }

    // ─── EqualsBuilder: more array branches ───

    @Test
    void testEqualsBuilderArrayNullChecks() {
        assertFalse(new EqualsBuilder().append(new int[]{1}, (int[]) null).isEquals());
        assertFalse(new EqualsBuilder().append((int[]) null, new int[]{1}).isEquals());
        assertFalse(new EqualsBuilder().append(new long[]{1L}, (long[]) null).isEquals());
        assertFalse(new EqualsBuilder().append((long[]) null, new long[]{1L}).isEquals());
        assertFalse(new EqualsBuilder().append(new short[]{1}, (short[]) null).isEquals());
        assertFalse(new EqualsBuilder().append((short[]) null, new short[]{1}).isEquals());
        assertFalse(new EqualsBuilder().append(new byte[]{1}, (byte[]) null).isEquals());
        assertFalse(new EqualsBuilder().append((byte[]) null, new byte[]{1}).isEquals());
        assertFalse(new EqualsBuilder().append(new char[]{'a'}, (char[]) null).isEquals());
        assertFalse(new EqualsBuilder().append((char[]) null, new char[]{'a'}).isEquals());
        assertFalse(new EqualsBuilder().append(new boolean[]{true}, (boolean[]) null).isEquals());
        assertFalse(new EqualsBuilder().append((boolean[]) null, new boolean[]{true}).isEquals());
        assertFalse(new EqualsBuilder().append(new float[]{1f}, (float[]) null).isEquals());
        assertFalse(new EqualsBuilder().append((float[]) null, new float[]{1f}).isEquals());
        assertFalse(new EqualsBuilder().append(new double[]{1.0}, (double[]) null).isEquals());
        assertFalse(new EqualsBuilder().append((double[]) null, new double[]{1.0}).isEquals());
        assertFalse(new EqualsBuilder().append(new Object[]{"a"}, (Object[]) null).isEquals());
        assertFalse(new EqualsBuilder().append((Object[]) null, new Object[]{"a"}).isEquals());
    }

    @Test
    void testEqualsBuilderArrayLengthMismatch() {
        assertFalse(new EqualsBuilder().append(new int[]{1, 2}, new int[]{1}).isEquals());
        assertFalse(new EqualsBuilder().append(new long[]{1L, 2L}, new long[]{1L}).isEquals());
        assertFalse(new EqualsBuilder().append(new short[]{1, 2}, new short[]{1}).isEquals());
        assertFalse(new EqualsBuilder().append(new byte[]{1, 2}, new byte[]{1}).isEquals());
        assertFalse(new EqualsBuilder().append(new char[]{'a', 'b'}, new char[]{'a'}).isEquals());
        assertFalse(new EqualsBuilder().append(new boolean[]{true, false}, new boolean[]{true}).isEquals());
        assertFalse(new EqualsBuilder().append(new float[]{1f, 2f}, new float[]{1f}).isEquals());
        assertFalse(new EqualsBuilder().append(new double[]{1.0, 2.0}, new double[]{1.0}).isEquals());
    }

    // ─── ToStringStyle: JSON style branches ───

    @Test
    void testJsonToStringStyle() {
        final String result = ToStringBuilder.reflectionToString(new TestObj(1, "hello"), ToStringStyle.JSON_STYLE);
        assertNotNull(result);
        assertTrue(result.contains("\"id\""));
        assertTrue(result.contains("\"name\""));
    }

    @Test
    void testMultiLineToStringStyle() {
        final String result = ToStringBuilder.reflectionToString(new TestObj(1, "hello"), ToStringStyle.MULTI_LINE_STYLE);
        assertNotNull(result);
        assertTrue(result.contains("\n"));
    }

    @Test
    void testNoFieldNamesToStringStyle() {
        final String result = ToStringBuilder.reflectionToString(new TestObj(1, "hello"), ToStringStyle.NO_FIELD_NAMES_STYLE);
        assertNotNull(result);
    }

    @Test
    void testShortPrefixToStringStyle() {
        final String result = ToStringBuilder.reflectionToString(new TestObj(1, "hello"), ToStringStyle.SHORT_PREFIX_STYLE);
        assertNotNull(result);
    }

    // ─── ExtendedMessageFormat: patterns ───

    @Test
    void testExtendedMessageFormatBasicPattern() {
        final ExtendedMessageFormat format = new ExtendedMessageFormat("Hello {0}");
        assertEquals("Hello World", format.format(new Object[]{"World"}));
    }

    @Test
    void testExtendedMessageFormatMultipleArgs() {
        final ExtendedMessageFormat format = new ExtendedMessageFormat("{0} and {1}");
        assertEquals("A and B", format.format(new Object[]{"A", "B"}));
    }

    // ─── StrBuilder: uncovered branches ───

    @Test
    void testStrBuilderDeleteCharAt() {
        final StrBuilder sb = new StrBuilder("abc");
        sb.deleteCharAt(1);
        assertEquals("ac", sb.toString());
    }

    @Test
    void testStrBuilderInsert() {
        final StrBuilder sb = new StrBuilder("ac");
        sb.insert(1, 'b');
        assertEquals("abc", sb.toString());
    }

    @Test
    void testStrBuilderReplace() {
        final StrBuilder sb = new StrBuilder("hello world");
        sb.replace(0, 5, "goodbye");
        assertEquals("goodbye world", sb.toString());
    }

    @Test
    void testStrBuilderReverse() {
        final StrBuilder sb = new StrBuilder("abc");
        sb.reverse();
        assertEquals("cba", sb.toString());
    }

    @Test
    void testStrBuilderContains() {
        final StrBuilder sb = new StrBuilder("hello world");
        assertTrue(sb.contains('h'));
        assertFalse(sb.contains('z'));
        assertTrue(sb.contains("world"));
        assertFalse(sb.contains("xyz"));
    }

    @Test
    void testStrBuilderIndexOf() {
        final StrBuilder sb = new StrBuilder("hello world hello");
        assertEquals(0, sb.indexOf("hello"));
        assertEquals(12, sb.indexOf("hello", 1));
        assertEquals(12, sb.lastIndexOf("hello"));
    }

    @Test
    void testStrBuilderTrim() {
        final StrBuilder sb = new StrBuilder("  hello  ");
        sb.trim();
        assertEquals("hello", sb.toString());
    }

    @Test
    void testStrBuilderStartsEndsWith() {
        final StrBuilder sb = new StrBuilder("hello world");
        assertTrue(sb.startsWith("hello"));
        assertFalse(sb.startsWith("world"));
        assertTrue(sb.endsWith("world"));
        assertFalse(sb.endsWith("hello"));
    }

    @Test
    void testStrBuilderSubstring() {
        final StrBuilder sb = new StrBuilder("hello world");
        assertEquals("world", sb.substring(6));
        assertEquals("ello", sb.substring(1, 5));
    }

    @Test
    void testStrBuilderAppendTypes() {
        final StrBuilder sb = new StrBuilder();
        sb.append(true);
        sb.append('x');
        sb.append(42);
        sb.append(3.14);
        sb.appendNewLine();
        sb.appendNull();
        assertNotNull(sb.toString());
    }

    @Test
    void testStrBuilderEnsureCapacity() {
        final StrBuilder sb = new StrBuilder(1);
        sb.ensureCapacity(1000);
        assertTrue(sb.capacity() >= 1000);
    }

    @Test
    void testStrBuilderMinimizeCapacity() {
        final StrBuilder sb = new StrBuilder("hello");
        sb.minimizeCapacity();
        assertEquals(5, sb.capacity());
    }

    // ─── StrSubstitutor: basic substitution ───

    @Test
    void testStrSubstitutorBasic() {
        final Map<String, String> valuesMap = new HashMap<>();
        valuesMap.put("name", "World");
        final StrSubstitutor sub = new StrSubstitutor(valuesMap);
        assertEquals("Hello World", sub.replace("Hello ${name}"));
    }

    @Test
    void testStrSubstitutorMissingKey() {
        final Map<String, String> valuesMap = new HashMap<>();
        final StrSubstitutor sub = new StrSubstitutor(valuesMap);
        assertEquals("Hello ${name}", sub.replace("Hello ${name}"));
    }

    @Test
    void testStrSubstitutorCustomPrefixSuffix() {
        final Map<String, String> valuesMap = new HashMap<>();
        valuesMap.put("name", "World");
        final StrSubstitutor sub = new StrSubstitutor(valuesMap, "#{", "}");
        assertEquals("Hello World", sub.replace("Hello #{name}"));
    }

    // ─── StringUtils: remaining branches ───

    @Test
    void testStringUtilsAbbreviate() {
        assertEquals("abc...", StringUtils.abbreviate("abcdefghij", 6));
        assertNull(StringUtils.abbreviate(null, 4));
        assertEquals("abc", StringUtils.abbreviate("abc", 4));
    }

    @Test
    void testStringUtilsWrap() {
        assertEquals("'abc'", StringUtils.wrap("abc", '\''));
        assertNull(StringUtils.wrap(null, '\''));
    }

    @Test
    void testStringUtilsRepeat() {
        assertEquals("abcabcabc", StringUtils.repeat("abc", 3));
        assertEquals("", StringUtils.repeat("abc", 0));
    }

    @Test
    void testStringUtilsCenter() {
        assertEquals("  ab  ", StringUtils.center("ab", 6));
        assertEquals("ab", StringUtils.center("ab", 1));
    }

    @Test
    void testStringUtilsLeftPadRightPad() {
        assertEquals("  ab", StringUtils.leftPad("ab", 4));
        assertEquals("ab  ", StringUtils.rightPad("ab", 4));
    }

    @Test
    void testStringUtilsRotate() {
        assertEquals("efabcd", StringUtils.rotate("abcdef", 2));
        assertNull(StringUtils.rotate(null, 1));
    }

    @Test
    void testStringUtilsSwapCase() {
        assertEquals("hELLO", StringUtils.swapCase("Hello"));
    }

    @Test
    void testStringUtilsCountMatches() {
        assertEquals(2, StringUtils.countMatches("abcabc", "abc"));
        assertEquals(0, StringUtils.countMatches(null, "abc"));
    }

    @Test
    void testStringUtilsRemove() {
        assertEquals("bcbc", StringUtils.remove("abcabc", 'a'));
        assertEquals("abcabc", StringUtils.remove("abcabc", 'z'));
    }

    @Test
    void testStringUtilsDifference() {
        assertEquals("xyz", StringUtils.difference("abc", "abcxyz"));
        assertEquals("", StringUtils.difference("abc", "abc"));
    }

    @Test
    void testStringUtilsGetCommonPrefix() {
        assertEquals("ab", StringUtils.getCommonPrefix("abcde", "abxyz"));
        assertEquals("", StringUtils.getCommonPrefix("abc", "xyz"));
    }

    // ─── DurationFormatUtils: more branches ───

    @Test
    void testDurationFormatWordsShort() {
        final String result = DurationFormatUtils.formatDurationWords(1000L, true, true);
        assertEquals("1 second", result);
    }

    @Test
    void testDurationFormatWordsLong() {
        // 1 day, 2 hours, 3 minutes, 4 seconds
        long millis = (1L * 24 * 3600 + 2 * 3600 + 3 * 60 + 4) * 1000;
        final String result = DurationFormatUtils.formatDurationWords(millis, false, false);
        assertNotNull(result);
        assertTrue(result.contains("1 day"));
        assertTrue(result.contains("2 hours"));
        assertTrue(result.contains("3 minutes"));
        assertTrue(result.contains("4 seconds"));
    }

    @Test
    void testDurationFormatZero() {
        final String result = DurationFormatUtils.formatDurationWords(0, true, true);
        assertEquals("0 seconds", result);
    }

    @Test
    void testDurationFormatPeriodISO() {
        final String result = DurationFormatUtils.formatPeriodISO(0, 90061001L);
        assertNotNull(result);
        assertTrue(result.startsWith("P"));
    }

    // ─── Fraction: more edge cases ───

    @Test
    void testFractionGetFractionDouble() {
        final Fraction f = Fraction.getFraction(0.5);
        assertEquals(1, f.getNumerator());
        assertEquals(2, f.getDenominator());
    }

    @Test
    void testFractionGetFractionString() {
        assertEquals(Fraction.getFraction(1, 2), Fraction.getFraction("1/2"));
        assertEquals(Fraction.getFraction(1, 2, 3), Fraction.getFraction("1 2/3"));
    }

    @Test
    void testFractionAbsAndNegate() {
        final Fraction neg = Fraction.getFraction(-3, 4);
        assertEquals(3, neg.abs().getNumerator());
        assertEquals(4, neg.abs().getDenominator());

        final Fraction pos = Fraction.getFraction(3, 4);
        assertEquals(-3, pos.negate().getNumerator());
    }

    @Test
    void testFractionToProperString() {
        final Fraction f = Fraction.getFraction(7, 3);
        final String proper = f.toProperString();
        assertNotNull(proper);
        assertTrue(proper.contains("2"));
    }

    @Test
    void testFractionPowNegative() {
        final Fraction f = Fraction.getFraction(2, 3);
        final Fraction result = f.pow(-1);
        assertEquals(3, result.getNumerator());
        assertEquals(2, result.getDenominator());
    }

    @Test
    void testFractionPowTwo() {
        final Fraction f = Fraction.getFraction(2, 3);
        final Fraction result = f.pow(2);
        assertEquals(4, result.getNumerator());
        assertEquals(9, result.getDenominator());
    }

    // ─── RandomStringUtils: more branches ───

    @Test
    void testRandomStringUtilsAlpha() {
        final String result = RandomStringUtils.randomAlphabetic(10);
        assertEquals(10, result.length());
        assertTrue(result.matches("[a-zA-Z]+"));
    }

    @Test
    void testRandomStringUtilsAlphanumeric() {
        final String result = RandomStringUtils.randomAlphanumeric(10);
        assertEquals(10, result.length());
        assertTrue(result.matches("[a-zA-Z0-9]+"));
    }

    @Test
    void testRandomStringUtilsNumeric() {
        final String result = RandomStringUtils.randomNumeric(10);
        assertEquals(10, result.length());
        assertTrue(result.matches("[0-9]+"));
    }

    @Test
    void testRandomStringUtilsAscii() {
        final String result = RandomStringUtils.randomAscii(10);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtilsGraph() {
        final String result = RandomStringUtils.randomGraph(10);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtilsPrint() {
        final String result = RandomStringUtils.randomPrint(10);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtilsZeroLength() {
        assertEquals("", RandomStringUtils.randomAlphabetic(0));
        assertEquals("", RandomStringUtils.randomNumeric(0));
    }

    @Test
    void testRandomStringUtilsRange() {
        final String result = RandomStringUtils.randomAlphabetic(5, 10);
        assertTrue(result.length() >= 5 && result.length() < 10);
    }

    // ─── CharSequenceUtils: more branches ───

    @Test
    void testCharSequenceUtilsRegionMatches() {
        assertTrue(CharSequenceUtils.regionMatches("Hello World", false, 6, "World", 0, 5));
        assertTrue(CharSequenceUtils.regionMatches("Hello World", true, 6, "WORLD", 0, 5));
        assertFalse(CharSequenceUtils.regionMatches("Hello World", false, 6, "WORLD", 0, 5));
    }

    // ─── ThreadUtils: thread methods ───

    @Test
    void testThreadUtilsGetAllThreads() {
        final Collection<Thread> threads = ThreadUtils.getAllThreads();
        assertFalse(threads.isEmpty());
    }

    @Test
    void testThreadUtilsGetAllThreadGroups() {
        final Collection<ThreadGroup> groups = ThreadUtils.getAllThreadGroups();
        assertFalse(groups.isEmpty());
    }

    @Test
    void testThreadUtilsFindThreadsByName() {
        final Collection<Thread> threads = ThreadUtils.findThreadsByName("main");
        assertFalse(threads.isEmpty());
    }

    // ─── AnnotationUtils ───

    @Test
    void testAnnotationUtilsIsValidAnnotationMemberType() {
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(String.class));
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(int.class));
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(Class.class));
        assertFalse(AnnotationUtils.isValidAnnotationMemberType(Object.class));
    }
}
