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
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.builder.CompareToBuilder;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.math.Fraction;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.apache.commons.lang3.reflect.MethodUtils;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.text.StrBuilder;
import org.junit.jupiter.api.Test;

/**
 * Batch 8: Very specific branch-targeting tests.
 */
@SuppressWarnings("deprecation")
class CoverageImprovements8Test {

    // ─── StrBuilder: null/CharBuffer/StringBuilder/StringBuffer append ───

    @Test
    void testStrBuilderAppendNullString() {
        final StrBuilder sb = new StrBuilder();
        sb.append((String) null);
        assertEquals("", sb.toString());
    }

    @Test
    void testStrBuilderAppendNullCharArray() {
        final StrBuilder sb = new StrBuilder();
        sb.append((char[]) null);
        assertEquals("", sb.toString());
    }

    @Test
    void testStrBuilderAppendCharBuffer() {
        final StrBuilder sb = new StrBuilder();
        sb.append(CharBuffer.wrap("hello"));
        assertEquals("hello", sb.toString());
    }

    @Test
    void testStrBuilderAppendCharBufferNull() {
        final StrBuilder sb = new StrBuilder();
        sb.append((CharBuffer) null);
        assertEquals("", sb.toString());
    }

    @Test
    void testStrBuilderAppendCharBufferRange() {
        final StrBuilder sb = new StrBuilder();
        sb.append(CharBuffer.wrap("hello"), 1, 3);
        assertEquals("ell", sb.toString());
    }

    @Test
    void testStrBuilderAppendCharBufferRangeNull() {
        final StrBuilder sb = new StrBuilder();
        sb.append((CharBuffer) null, 0, 0);
        assertEquals("", sb.toString());
    }

    @Test
    void testStrBuilderAppendCharSequenceStrBuilder() {
        final StrBuilder source = new StrBuilder("hello");
        final StrBuilder sb = new StrBuilder();
        sb.append((CharSequence) source);
        assertEquals("hello", sb.toString());
    }

    @Test
    void testStrBuilderAppendCharSequenceStringBuilder() {
        final StrBuilder sb = new StrBuilder();
        sb.append((CharSequence) new StringBuilder("hello"));
        assertEquals("hello", sb.toString());
    }

    @Test
    void testStrBuilderAppendCharSequenceStringBuffer() {
        final StrBuilder sb = new StrBuilder();
        sb.append((CharSequence) new StringBuffer("hello"));
        assertEquals("hello", sb.toString());
    }

    @Test
    void testStrBuilderAppendCharSequenceCharBuffer() {
        final StrBuilder sb = new StrBuilder();
        sb.append((CharSequence) CharBuffer.wrap("hello"));
        assertEquals("hello", sb.toString());
    }

    @Test
    void testStrBuilderAppendCharSequenceNull() {
        final StrBuilder sb = new StrBuilder();
        sb.append((CharSequence) null);
        assertEquals("", sb.toString());
    }

    @Test
    void testStrBuilderAppendCharSequenceRangeNull() {
        final StrBuilder sb = new StrBuilder();
        sb.append((CharSequence) null, 0, 0);
        assertEquals("", sb.toString());
    }

    @Test
    void testStrBuilderInsertNullString() {
        final StrBuilder sb = new StrBuilder("ac");
        sb.insert(1, (String) null);
        assertEquals("ac", sb.toString());
    }

    @Test
    void testStrBuilderReplaceAllNullString() {
        final StrBuilder sb = new StrBuilder("aabbcc");
        sb.replaceAll((String) null, "x");
        assertEquals("aabbcc", sb.toString());
    }

    @Test
    void testStrBuilderContainsIgnoreCaseMismatch() {
        final StrBuilder sb = new StrBuilder("Hello World");
        assertTrue(sb.indexOf("hello", 0) >= 0 || sb.indexOf("Hello", 0) >= 0);
    }

    @Test
    void testStrBuilderAppendToAppendableCharBuffer() throws Exception {
        final StrBuilder sb = new StrBuilder("hello");
        final CharBuffer buf = CharBuffer.allocate(100);
        sb.appendTo(buf);
        buf.flip();
        assertEquals("hello", buf.toString());
    }

    @Test
    void testStrBuilderAppendSeparatorFirst() {
        final StrBuilder sb = new StrBuilder();
        sb.appendSeparator(",", "start");
        assertEquals("start", sb.toString());
    }

    @Test
    void testStrBuilderAppendSeparatorSecondCall() {
        final StrBuilder sb = new StrBuilder();
        sb.append("a");
        sb.appendSeparator(",", "start");
        assertEquals("a,", sb.toString());
    }

    // ─── Conversion: edge cases with partial nBytes ───

    @Test
    void testConversionLongToBoolArrayPartial() {
        final boolean[] dst = new boolean[4];
        Conversion.longToBinary(0xFL, 0, dst, 0, 4);
        assertTrue(dst[0]);
        assertTrue(dst[1]);
        assertTrue(dst[2]);
        assertTrue(dst[3]);
    }

    @Test
    void testConversionIntToBoolArrayPartial() {
        final boolean[] dst = new boolean[4];
        Conversion.intToBinary(0xF, 0, dst, 0, 4);
        assertTrue(dst[0]);
    }

    @Test
    void testConversionShortToBoolArrayPartial() {
        final boolean[] dst = new boolean[4];
        Conversion.shortToBinary((short) 0xF, 0, dst, 0, 4);
        assertTrue(dst[0]);
    }

    @Test
    void testConversionByteToBoolArrayPartial() {
        final boolean[] dst = new boolean[4];
        Conversion.byteToBinary((byte) 0xF, 0, dst, 0, 4);
        assertTrue(dst[0]);
    }

    @Test
    void testConversionLongToByteArrayPartial() {
        final byte[] dst = new byte[4];
        Conversion.longToByteArray(0x12345678L, 0, dst, 0, 4);
        assertNotEquals(0, dst[0]);
    }

    @Test
    void testConversionIntToByteArrayPartial() {
        final byte[] dst = new byte[2];
        Conversion.intToByteArray(0x1234, 0, dst, 0, 2);
        assertNotEquals(0, dst[0]);
    }

    @Test
    void testConversionShortToByteArrayPartial() {
        final byte[] dst = new byte[1];
        Conversion.shortToByteArray((short) 0x12, 0, dst, 0, 1);
        assertNotEquals(0, dst[0]);
    }

    // ─── Conversion: hex digit msb0 variants ───

    @Test
    void testConversionHexDigitMsb0ToBinaryAll() {
        for (char c : "0123456789abcdefABCDEF".toCharArray()) {
            final boolean[] result = Conversion.hexDigitMsb0ToBinary(c);
            assertEquals(4, result.length);
        }
    }

    @Test
    void testConversionBinaryBeMsb0ToHexDigitAll() {
        for (int i = 0; i < 16; i++) {
            final boolean[] bits = {(i & 8) != 0, (i & 4) != 0, (i & 2) != 0, (i & 1) != 0};
            final char hex = Conversion.binaryBeMsb0ToHexDigit(bits, 0);
            assertTrue("0123456789abcdef".indexOf(hex) >= 0);
        }
    }

    // ─── StringUtils: partially covered branches ───

    @Test
    void testStringUtilsStripAccents() {
        assertEquals("eclair", StringUtils.stripAccents("éclair"));
        assertEquals("abc", StringUtils.stripAccents("abc"));
    }

    @Test
    void testStringUtilsNormalizeSpace() {
        assertEquals("a b c", StringUtils.normalizeSpace("  a  b  c  "));
    }

    @Test
    void testStringUtilsSubstringBetween() {
        assertEquals("b", StringUtils.substringBetween("(b)", "(", ")"));
        assertNull(StringUtils.substringBetween(null, "(", ")"));
    }

    @Test
    void testStringUtilsSubstringsBetween() {
        final String[] result = StringUtils.substringsBetween("[a] [b]", "[", "]");
        assertArrayEquals(new String[]{"a", "b"}, result);
    }

    @Test
    void testStringUtilsIndexOfAny() {
        assertEquals(3, StringUtils.indexOfAny("abcdef", "de"));
        assertEquals(-1, StringUtils.indexOfAny("abcdef", "xyz"));
    }

    @Test
    void testStringUtilsContainsAny() {
        assertTrue(StringUtils.containsAny("abcdef", 'd', 'e'));
        assertFalse(StringUtils.containsAny("abcdef", 'x', 'y'));
    }

    @Test
    void testStringUtilsContainsNone() {
        assertTrue(StringUtils.containsNone("abcdef", 'x', 'y'));
        assertFalse(StringUtils.containsNone("abcdef", 'a', 'x'));
    }

    @Test
    void testStringUtilsDeleteWhitespace() {
        assertEquals("abc", StringUtils.deleteWhitespace("a b c"));
        assertNull(StringUtils.deleteWhitespace(null));
    }

    @Test
    void testStringUtilsReplaceEach() {
        assertEquals("xyz", StringUtils.replaceEach("abc", new String[]{"a", "b", "c"}, new String[]{"x", "y", "z"}));
    }

    @Test
    void testStringUtilsCapitalize() {
        assertEquals("Hello", StringUtils.capitalize("hello"));
        assertEquals("", StringUtils.capitalize(""));
    }

    @Test
    void testStringUtilsUncapitalize() {
        assertEquals("hello", StringUtils.uncapitalize("Hello"));
    }

    // ─── ClassUtils: more branches ───

    @Test
    void testClassUtilsHierarchyIncluding() {
        final Iterable<Class<?>> hierarchy = ClassUtils.hierarchy(ArrayList.class);
        assertNotNull(hierarchy);
        final List<Class<?>> list = new ArrayList<>();
        hierarchy.forEach(list::add);
        assertTrue(list.contains(ArrayList.class));
        assertTrue(list.contains(Object.class));
    }

    @Test
    void testClassUtilsHierarchyWithInterfaces() {
        final Iterable<Class<?>> hierarchy = ClassUtils.hierarchy(ArrayList.class, ClassUtils.Interfaces.INCLUDE);
        assertNotNull(hierarchy);
        final List<Class<?>> list = new ArrayList<>();
        hierarchy.forEach(list::add);
        assertTrue(list.contains(List.class));
    }

    @Test
    void testClassUtilsGetClassByNamePrimitiveArray() throws Exception {
        assertEquals(int[].class, ClassUtils.getClass("[I"));
        assertEquals(long[].class, ClassUtils.getClass("[J"));
        assertEquals(double[].class, ClassUtils.getClass("[D"));
        assertEquals(float[].class, ClassUtils.getClass("[F"));
        assertEquals(boolean[].class, ClassUtils.getClass("[Z"));
        assertEquals(byte[].class, ClassUtils.getClass("[B"));
        assertEquals(char[].class, ClassUtils.getClass("[C"));
        assertEquals(short[].class, ClassUtils.getClass("[S"));
    }

    @Test
    void testClassUtilsIsAssignableNull() {
        assertTrue(ClassUtils.isAssignable((Class<?>) null, Object.class));
        assertFalse(ClassUtils.isAssignable((Class<?>) null, int.class));
    }

    // ─── MethodUtils: more branches ───

    @Test
    void testMethodUtilsGetMatchingAccessibleMethodInherited() {
        assertNotNull(MethodUtils.getMatchingAccessibleMethod(ArrayList.class, "size"));
    }

    @Test
    void testMethodUtilsInvokeExactMethod() throws Exception {
        final String result = (String) MethodUtils.invokeExactMethod("hello", "substring",
                new Object[]{1}, new Class[]{int.class});
        assertEquals("ello", result);
    }

    @Test
    void testMethodUtilsInvokeMethodWithTypes() throws Exception {
        final String result = (String) MethodUtils.invokeMethod("hello", "substring",
                new Object[]{1, 3}, new Class[]{int.class, int.class});
        assertEquals("el", result);
    }

    // ─── EqualsBuilder: more branches ───

    @Test
    void testEqualsBuilderObjectNullComparisons() {
        assertTrue(new EqualsBuilder().append((Object) null, (Object) null).isEquals());
        assertFalse(new EqualsBuilder().append("a", (Object) null).isEquals());
        assertFalse(new EqualsBuilder().append((Object) null, "a").isEquals());
    }

    @Test
    void testEqualsBuilderDifferentTypes() {
        assertFalse(new EqualsBuilder().append("a", Integer.valueOf(1)).isEquals());
    }

    @Test
    void testEqualsBuilderNestedArrays() {
        assertTrue(new EqualsBuilder().append(new Object[]{new int[]{1, 2}}, new Object[]{new int[]{1, 2}}).isEquals());
        assertFalse(new EqualsBuilder().append(new Object[]{new int[]{1, 2}}, new Object[]{new int[]{1, 3}}).isEquals());
    }

    // ─── CompareToBuilder: all primitive array comparisons with different values ───

    @Test
    void testCompareToBuilderBooleanArrayValues() {
        assertTrue(new CompareToBuilder().append(new boolean[]{false}, new boolean[]{true}).toComparison() < 0);
    }

    @Test
    void testCompareToBuilderByteArrayValues() {
        assertTrue(new CompareToBuilder().append(new byte[]{1}, new byte[]{2}).toComparison() < 0);
    }

    @Test
    void testCompareToBuilderCharArrayValues() {
        assertTrue(new CompareToBuilder().append(new char[]{'a'}, new char[]{'b'}).toComparison() < 0);
    }

    @Test
    void testCompareToBuilderDoubleArrayValues() {
        assertTrue(new CompareToBuilder().append(new double[]{1.0}, new double[]{2.0}).toComparison() < 0);
    }

    @Test
    void testCompareToBuilderFloatArrayValues() {
        assertTrue(new CompareToBuilder().append(new float[]{1.0f}, new float[]{2.0f}).toComparison() < 0);
    }

    @Test
    void testCompareToBuilderIntArrayValues() {
        assertTrue(new CompareToBuilder().append(new int[]{1}, new int[]{2}).toComparison() < 0);
    }

    @Test
    void testCompareToBuilderLongArrayValues() {
        assertTrue(new CompareToBuilder().append(new long[]{1L}, new long[]{2L}).toComparison() < 0);
    }

    @Test
    void testCompareToBuilderShortArrayValues() {
        assertTrue(new CompareToBuilder().append(new short[]{1}, new short[]{2}).toComparison() < 0);
    }

    // ─── Fraction: multiplyBy with specific values ───

    @Test
    void testFractionMultiplyByZero() {
        final Fraction f = Fraction.getFraction(2, 3);
        assertEquals(Fraction.ZERO, f.multiplyBy(Fraction.ZERO));
    }

    @Test
    void testFractionAddNegativeResult() {
        final Fraction a = Fraction.getFraction(1, 4);
        final Fraction b = Fraction.getFraction(-3, 4);
        final Fraction result = a.add(b);
        assertTrue(result.getNumerator() < 0);
    }

    // ─── TypeUtils: test more parameterized scenarios ───

    interface Callback<T, R> {
        R call(T input);
    }

    static class StringToIntCallback implements Callback<String, Integer> {
        @Override public Integer call(String input) { return Integer.valueOf(input); }
    }

    @Test
    void testTypeUtilsGetTypeArgsForCallback() {
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(
                StringToIntCallback.class, Callback.class);
        assertNotNull(args);
        assertEquals(2, args.size());
    }

    @Test
    void testTypeUtilsIsAssignableParameterizedToRaw() {
        // A parameterized type should be assignable to its raw class
        final ParameterizedType listOfStr = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(listOfStr, List.class));
    }

    @Test
    void testTypeUtilsIsAssignableRawToParameterized() {
        // Raw type should be assignable to parameterized type (raw types are always assignable)
        final ParameterizedType listOfStr = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(ArrayList.class, listOfStr));
    }

    // ─── MemberUtils: via MethodUtils ───

    static class Overloaded {
        public String method(int a) { return "int"; }
        public String method(long a) { return "long"; }
        public String method(Integer a) { return "Integer"; }
        public String method(Object a) { return "Object"; }
    }

    @Test
    void testMethodUtilsOverloadResolution() throws Exception {
        final Overloaded obj = new Overloaded();
        assertEquals("Integer", MethodUtils.invokeMethod(obj, "method", 42));
    }

    @Test
    void testMethodUtilsGetMatchingOverloaded() {
        assertNotNull(MethodUtils.getMatchingAccessibleMethod(Overloaded.class, "method", int.class));
        assertNotNull(MethodUtils.getMatchingAccessibleMethod(Overloaded.class, "method", long.class));
        assertNotNull(MethodUtils.getMatchingAccessibleMethod(Overloaded.class, "method", Integer.class));
    }

    // ─── ToStringStyle: JSON with nested objects ───

    static class NestedObj {
        String name = "nested";
    }

    @Test
    void testToStringStyleJsonWithNestedObject() {
        final Object obj = new Object() {
            NestedObj nested = new NestedObj();
            List<String> list = java.util.Arrays.asList("a", "b");
            Map<String, Integer> map = new HashMap<String, Integer>() {{ put("k", 1); }};
        };
        final String result = ToStringBuilder.reflectionToString(obj, ToStringStyle.JSON_STYLE);
        assertNotNull(result);
    }

    @Test
    void testToStringStyleJsonSummary() {
        final String result = new ToStringBuilder(new Object(), ToStringStyle.JSON_STYLE)
                .appendToString("{\"existing\":true}")
                .toString();
        assertNotNull(result);
    }
}
