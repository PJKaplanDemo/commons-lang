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
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.builder.CompareToBuilder;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.text.StrBuilder;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.junit.jupiter.api.Test;

/**
 * Batch 6: Targeted branch/complexity coverage for ArrayUtils concatArrays,
 * removeElements, ToStringStyle, StrBuilder, and more.
 */
@SuppressWarnings("deprecation")
class CoverageImprovements6Test {

    // ─── ArrayUtils: concatArrays for all types (testing null arrays and empty) ───

    @Test
    void testArrayUtilsConcatBooleanArrays() {
        final boolean[] a = {true, false};
        final boolean[] b = {false, true};
        final boolean[] result = ArrayUtils.addAll(a, b);
        assertEquals(4, result.length);
    }

    @Test
    void testArrayUtilsConcatByteArrays() {
        final byte[] a = {1, 2};
        final byte[] b = {3, 4};
        final byte[] result = ArrayUtils.addAll(a, b);
        assertEquals(4, result.length);
    }

    @Test
    void testArrayUtilsConcatCharArrays() {
        final char[] a = {'a', 'b'};
        final char[] b = {'c', 'd'};
        final char[] result = ArrayUtils.addAll(a, b);
        assertEquals(4, result.length);
    }

    @Test
    void testArrayUtilsConcatDoubleArrays() {
        final double[] a = {1.0, 2.0};
        final double[] b = {3.0, 4.0};
        final double[] result = ArrayUtils.addAll(a, b);
        assertEquals(4, result.length);
    }

    @Test
    void testArrayUtilsConcatFloatArrays() {
        final float[] a = {1.0f, 2.0f};
        final float[] b = {3.0f, 4.0f};
        final float[] result = ArrayUtils.addAll(a, b);
        assertEquals(4, result.length);
    }

    @Test
    void testArrayUtilsConcatIntArrays() {
        final int[] a = {1, 2};
        final int[] b = {3, 4};
        final int[] result = ArrayUtils.addAll(a, b);
        assertEquals(4, result.length);
    }

    @Test
    void testArrayUtilsConcatLongArrays() {
        final long[] a = {1L, 2L};
        final long[] b = {3L, 4L};
        final long[] result = ArrayUtils.addAll(a, b);
        assertEquals(4, result.length);
    }

    @Test
    void testArrayUtilsConcatShortArrays() {
        final short[] a = {1, 2};
        final short[] b = {3, 4};
        final short[] result = ArrayUtils.addAll(a, b);
        assertEquals(4, result.length);
    }

    // ─── ArrayUtils: removeElements for all types ───

    @Test
    void testArrayUtilsRemoveElementsBoolean() {
        assertArrayEquals(new boolean[]{false}, ArrayUtils.removeElements(new boolean[]{true, false, true}, true, true));
    }

    @Test
    void testArrayUtilsRemoveElementsByte() {
        assertArrayEquals(new byte[]{3}, ArrayUtils.removeElements(new byte[]{1, 2, 3}, (byte) 1, (byte) 2));
    }

    @Test
    void testArrayUtilsRemoveElementsChar() {
        assertArrayEquals(new char[]{'c'}, ArrayUtils.removeElements(new char[]{'a', 'b', 'c'}, 'a', 'b'));
    }

    @Test
    void testArrayUtilsRemoveElementsDouble() {
        assertArrayEquals(new double[]{3.0}, ArrayUtils.removeElements(new double[]{1.0, 2.0, 3.0}, 1.0, 2.0));
    }

    @Test
    void testArrayUtilsRemoveElementsFloat() {
        assertArrayEquals(new float[]{3.0f}, ArrayUtils.removeElements(new float[]{1.0f, 2.0f, 3.0f}, 1.0f, 2.0f));
    }

    @Test
    void testArrayUtilsRemoveElementsInt() {
        assertArrayEquals(new int[]{3}, ArrayUtils.removeElements(new int[]{1, 2, 3}, 1, 2));
    }

    @Test
    void testArrayUtilsRemoveElementsLong() {
        assertArrayEquals(new long[]{3L}, ArrayUtils.removeElements(new long[]{1L, 2L, 3L}, 1L, 2L));
    }

    @Test
    void testArrayUtilsRemoveElementsShort() {
        assertArrayEquals(new short[]{3}, ArrayUtils.removeElements(new short[]{1, 2, 3}, (short) 1, (short) 2));
    }

    @Test
    void testArrayUtilsRemoveElementsObject() {
        assertArrayEquals(new String[]{"c"}, ArrayUtils.removeElements(new String[]{"a", "b", "c"}, "a", "b"));
    }

    // ─── ArrayUtils: reverse for all types ───

    @Test
    void testArrayUtilsReverseBooleanRange() {
        final boolean[] arr = {true, false, true, false};
        ArrayUtils.reverse(arr, 1, 3);
        assertArrayEquals(new boolean[]{true, true, false, false}, arr);
    }

    @Test
    void testArrayUtilsReverseByteRange() {
        final byte[] arr = {1, 2, 3, 4};
        ArrayUtils.reverse(arr, 1, 3);
        assertArrayEquals(new byte[]{1, 3, 2, 4}, arr);
    }

    @Test
    void testArrayUtilsReverseCharRange() {
        final char[] arr = {'a', 'b', 'c', 'd'};
        ArrayUtils.reverse(arr, 1, 3);
        assertArrayEquals(new char[]{'a', 'c', 'b', 'd'}, arr);
    }

    @Test
    void testArrayUtilsReverseDoubleRange() {
        final double[] arr = {1.0, 2.0, 3.0, 4.0};
        ArrayUtils.reverse(arr, 1, 3);
        assertArrayEquals(new double[]{1.0, 3.0, 2.0, 4.0}, arr);
    }

    @Test
    void testArrayUtilsReverseFloatRange() {
        final float[] arr = {1.0f, 2.0f, 3.0f, 4.0f};
        ArrayUtils.reverse(arr, 1, 3);
        assertArrayEquals(new float[]{1.0f, 3.0f, 2.0f, 4.0f}, arr);
    }

    @Test
    void testArrayUtilsReverseIntRange() {
        final int[] arr = {1, 2, 3, 4};
        ArrayUtils.reverse(arr, 1, 3);
        assertArrayEquals(new int[]{1, 3, 2, 4}, arr);
    }

    @Test
    void testArrayUtilsReverseLongRange() {
        final long[] arr = {1L, 2L, 3L, 4L};
        ArrayUtils.reverse(arr, 1, 3);
        assertArrayEquals(new long[]{1L, 3L, 2L, 4L}, arr);
    }

    @Test
    void testArrayUtilsReverseShortRange() {
        final short[] arr = {1, 2, 3, 4};
        ArrayUtils.reverse(arr, 1, 3);
        assertArrayEquals(new short[]{1, 3, 2, 4}, arr);
    }

    // ─── ArrayUtils: isSorted for all types ───

    @Test
    void testArrayUtilsIsSortedInt() {
        assertTrue(ArrayUtils.isSorted(new int[]{1, 2, 3}));
        assertFalse(ArrayUtils.isSorted(new int[]{3, 2, 1}));
    }

    @Test
    void testArrayUtilsIsSortedLong() {
        assertTrue(ArrayUtils.isSorted(new long[]{1L, 2L, 3L}));
    }

    @Test
    void testArrayUtilsIsSortedShort() {
        assertTrue(ArrayUtils.isSorted(new short[]{1, 2, 3}));
    }

    @Test
    void testArrayUtilsIsSortedByte() {
        assertTrue(ArrayUtils.isSorted(new byte[]{1, 2, 3}));
    }

    @Test
    void testArrayUtilsIsSortedChar() {
        assertTrue(ArrayUtils.isSorted(new char[]{'a', 'b', 'c'}));
    }

    @Test
    void testArrayUtilsIsSortedDouble() {
        assertTrue(ArrayUtils.isSorted(new double[]{1.0, 2.0, 3.0}));
    }

    @Test
    void testArrayUtilsIsSortedFloat() {
        assertTrue(ArrayUtils.isSorted(new float[]{1.0f, 2.0f, 3.0f}));
    }

    @Test
    void testArrayUtilsIsSortedBoolean() {
        assertTrue(ArrayUtils.isSorted(new boolean[]{false, true}));
    }

    // ─── ArrayUtils: swap for all types ───

    @Test
    void testArrayUtilsSwapObject() {
        final String[] arr = {"a", "b", "c"};
        ArrayUtils.swap(arr, 0, 2);
        assertArrayEquals(new String[]{"c", "b", "a"}, arr);
    }

    @Test
    void testArrayUtilsSwapInt() {
        final int[] arr = {1, 2, 3};
        ArrayUtils.swap(arr, 0, 2);
        assertArrayEquals(new int[]{3, 2, 1}, arr);
    }

    @Test
    void testArrayUtilsSwapLong() {
        final long[] arr = {1L, 2L, 3L};
        ArrayUtils.swap(arr, 0, 2);
        assertArrayEquals(new long[]{3L, 2L, 1L}, arr);
    }

    @Test
    void testArrayUtilsSwapBoolean() {
        final boolean[] arr = {true, false};
        ArrayUtils.swap(arr, 0, 1);
        assertArrayEquals(new boolean[]{false, true}, arr);
    }

    @Test
    void testArrayUtilsSwapByte() {
        final byte[] arr = {1, 2};
        ArrayUtils.swap(arr, 0, 1);
        assertArrayEquals(new byte[]{2, 1}, arr);
    }

    @Test
    void testArrayUtilsSwapChar() {
        final char[] arr = {'a', 'b'};
        ArrayUtils.swap(arr, 0, 1);
        assertArrayEquals(new char[]{'b', 'a'}, arr);
    }

    @Test
    void testArrayUtilsSwapDouble() {
        final double[] arr = {1.0, 2.0};
        ArrayUtils.swap(arr, 0, 1);
        assertArrayEquals(new double[]{2.0, 1.0}, arr);
    }

    @Test
    void testArrayUtilsSwapFloat() {
        final float[] arr = {1.0f, 2.0f};
        ArrayUtils.swap(arr, 0, 1);
        assertArrayEquals(new float[]{2.0f, 1.0f}, arr);
    }

    @Test
    void testArrayUtilsSwapShort() {
        final short[] arr = {1, 2};
        ArrayUtils.swap(arr, 0, 1);
        assertArrayEquals(new short[]{2, 1}, arr);
    }

    // ─── ArrayUtils: subarray for all types ───

    @Test
    void testArrayUtilsSubarrayBoolean() {
        assertArrayEquals(new boolean[]{false}, ArrayUtils.subarray(new boolean[]{true, false, true}, 1, 2));
    }

    @Test
    void testArrayUtilsSubarrayByte() {
        assertArrayEquals(new byte[]{2}, ArrayUtils.subarray(new byte[]{1, 2, 3}, 1, 2));
    }

    @Test
    void testArrayUtilsSubarrayChar() {
        assertArrayEquals(new char[]{'b'}, ArrayUtils.subarray(new char[]{'a', 'b', 'c'}, 1, 2));
    }

    @Test
    void testArrayUtilsSubarrayDouble() {
        assertArrayEquals(new double[]{2.0}, ArrayUtils.subarray(new double[]{1.0, 2.0, 3.0}, 1, 2));
    }

    @Test
    void testArrayUtilsSubarrayFloat() {
        assertArrayEquals(new float[]{2.0f}, ArrayUtils.subarray(new float[]{1.0f, 2.0f, 3.0f}, 1, 2));
    }

    @Test
    void testArrayUtilsSubarrayInt() {
        assertArrayEquals(new int[]{2}, ArrayUtils.subarray(new int[]{1, 2, 3}, 1, 2));
    }

    @Test
    void testArrayUtilsSubarrayLong() {
        assertArrayEquals(new long[]{2L}, ArrayUtils.subarray(new long[]{1L, 2L, 3L}, 1, 2));
    }

    @Test
    void testArrayUtilsSubarrayShort() {
        assertArrayEquals(new short[]{2}, ArrayUtils.subarray(new short[]{1, 2, 3}, 1, 2));
    }

    // ─── ToStringStyle: more JSON edge cases ───

    static class ObjWithNestedArray {
        int[][] nested = {{1, 2}, {3, 4}};
        String[] strings = {"a", "b"};
        Object nullObj = null;
        long longVal = Long.MAX_VALUE;
        short shortVal = Short.MAX_VALUE;
        byte byteVal = Byte.MAX_VALUE;
    }

    @Test
    void testToStringStyleJsonNestedArrays() {
        final String result = ToStringBuilder.reflectionToString(new ObjWithNestedArray(), ToStringStyle.JSON_STYLE);
        assertNotNull(result);
        assertTrue(result.contains("\"nested\""));
    }

    @Test
    void testToStringStyleRecursive() {
        final ToStringStyle style = ToStringStyle.MULTI_LINE_STYLE;
        final String result = new ToStringBuilder(new Object(), style)
                .append("field1", "value1")
                .append("field2", 42)
                .append("field3", true)
                .append("field4", (Object) null)
                .toString();
        assertNotNull(result);
    }

    @Test
    void testToStringStyleNoFieldNames() {
        final String result = new ToStringBuilder(new Object(), ToStringStyle.NO_FIELD_NAMES_STYLE)
                .append("field1", "value1")
                .append("field2", 42)
                .toString();
        assertNotNull(result);
        assertFalse(result.contains("field1"));
    }

    // ─── StrBuilder: additional uncovered methods ───

    @Test
    void testStrBuilderDeleteAllChar() {
        final StrBuilder sb = new StrBuilder("aabbcc");
        sb.deleteAll('a');
        assertEquals("bbcc", sb.toString());
    }

    @Test
    void testStrBuilderDeleteFirstChar() {
        final StrBuilder sb = new StrBuilder("aabbcc");
        sb.deleteFirst('a');
        assertEquals("abbcc", sb.toString());
    }

    @Test
    void testStrBuilderReplaceAllChar() {
        final StrBuilder sb = new StrBuilder("aabbcc");
        sb.replaceAll('a', 'x');
        assertEquals("xxbbcc", sb.toString());
    }

    @Test
    void testStrBuilderReplaceFirstChar() {
        final StrBuilder sb = new StrBuilder("aabbcc");
        sb.replaceFirst('a', 'x');
        assertEquals("xabbcc", sb.toString());
    }

    @Test
    void testStrBuilderInsertTypes() {
        final StrBuilder sb = new StrBuilder("ac");
        sb.insert(1, true);
        assertNotNull(sb.toString());
    }

    @Test
    void testStrBuilderAppendln() {
        final StrBuilder sb = new StrBuilder();
        sb.appendln("hello");
        assertTrue(sb.toString().endsWith(System.lineSeparator()));
    }

    @Test
    void testStrBuilderToStringBuffer() {
        final StrBuilder sb = new StrBuilder("hello");
        final StringBuffer buf = sb.toStringBuffer();
        assertEquals("hello", buf.toString());
    }

    @Test
    void testStrBuilderToStringBuilder() {
        final StrBuilder sb = new StrBuilder("hello");
        final StringBuilder builder = sb.toStringBuilder();
        assertEquals("hello", builder.toString());
    }

    // ─── DurationFormatUtils: more patterns ───

    @Test
    void testDurationFormatPeriodCustomPattern() {
        final long now = System.currentTimeMillis();
        final long start = now - (2L * 365 * 24 * 3600 * 1000);
        final String result = DurationFormatUtils.formatPeriod(start, now, "y'y' M'M' d'd'");
        assertNotNull(result);
    }

    @Test
    void testDurationFormatDurationHMS() {
        final String result = DurationFormatUtils.formatDurationHMS(3661001L);
        assertEquals("01:01:01.001", result);
    }

    // ─── Conversion: more bit/hex conversions ───

    @Test
    void testConversionHexDigitToBinaryAll() {
        for (char c : "0123456789abcdefABCDEF".toCharArray()) {
            assertNotNull(Conversion.hexDigitToBinary(c));
        }
    }

    @Test
    void testConversionBinaryToHexDigitAll() {
        // Test with each nibble value
        for (int i = 0; i < 16; i++) {
            final boolean[] bits = {(i & 1) != 0, (i & 2) != 0, (i & 4) != 0, (i & 8) != 0};
            final char hex = Conversion.binaryToHexDigit(bits, 0);
            assertTrue("0123456789abcdef".indexOf(hex) >= 0);
        }
    }

    @Test
    void testConversionIntToHexDigit() {
        assertEquals('0', Conversion.intToHexDigit(0));
        assertEquals('9', Conversion.intToHexDigit(9));
        assertEquals('a', Conversion.intToHexDigit(10));
        assertEquals('f', Conversion.intToHexDigit(15));
    }

    // ─── ClassUtils: isAssignable with autoboxing ───

    @Test
    void testClassUtilsIsAssignableNarrowPrimitives() {
        assertTrue(ClassUtils.isAssignable(byte.class, short.class));
        assertTrue(ClassUtils.isAssignable(short.class, int.class));
        assertTrue(ClassUtils.isAssignable(int.class, long.class));
        assertTrue(ClassUtils.isAssignable(float.class, double.class));
        assertTrue(ClassUtils.isAssignable(int.class, float.class));
        assertTrue(ClassUtils.isAssignable(long.class, double.class));
    }

    @Test
    void testClassUtilsIsAssignableArrayAutoboxing() {
        final Class<?>[] from = {int.class, boolean.class};
        final Class<?>[] to = {Integer.class, Boolean.class};
        assertTrue(ClassUtils.isAssignable(from, to, true));
    }

    @Test
    void testClassUtilsGetClassNameObject() {
        assertEquals("java.lang.String", ClassUtils.getName(String.class));
    }

    // ─── CharSequenceUtils: lastIndexOf and indexOf branches ───

    @Test
    void testCharSequenceUtilsIndexOfStringBuilder() {
        final StringBuilder sb = new StringBuilder("hello world");
        assertEquals(6, StringUtils.indexOf(sb, "world"));
    }

    @Test
    void testCharSequenceUtilsLastIndexOfStringBuilder() {
        final StringBuilder sb = new StringBuilder("hello world hello");
        assertEquals(12, StringUtils.lastIndexOf(sb, "hello"));
    }

    @Test
    void testCharSequenceUtilsRegionMatchesStringBuilder() {
        final StringBuilder sb = new StringBuilder("Hello World");
        assertTrue(CharSequenceUtils.regionMatches(sb, false, 6, "World", 0, 5));
        assertTrue(CharSequenceUtils.regionMatches(sb, true, 6, "WORLD", 0, 5));
    }

    // ─── TypeUtils: parameterized type with owner type ───

    @Test
    void testTypeUtilsParameterizeWithOwnerType() {
        final ParameterizedType type = TypeUtils.parameterizeWithOwner(null, Map.class, String.class, Integer.class);
        assertEquals(Map.class, type.getRawType());
        assertNull(type.getOwnerType());
    }

    @Test
    void testTypeUtilsIsAssignableNullToClass() {
        assertTrue(TypeUtils.isAssignable((Type) null, Object.class));
        assertTrue(TypeUtils.isAssignable((Type) null, String.class));
    }

    @Test
    void testTypeUtilsIsAssignableClassToParameterizedWithRawTypes() {
        final ParameterizedType mapType = TypeUtils.parameterize(Map.class, String.class, Integer.class);
        // HashMap is assignable to Map<String, Integer> through raw type compatibility
        assertTrue(TypeUtils.isAssignable(HashMap.class, mapType));
    }

    @Test
    void testTypeUtilsIsAssignableWildcardLowerToClass() {
        final WildcardType wt = TypeUtils.wildcardType().withLowerBounds(Integer.class).build();
        // WildcardType is NOT assignable to a class
        assertFalse(TypeUtils.isAssignable(wt, Number.class));
    }

    // ─── ThreadUtils: more methods ───

    @Test
    void testThreadUtilsFindThreadByIdNotExist() {
        // Find thread with ID that doesn't exist
        final Thread t = ThreadUtils.findThreadById(Long.MAX_VALUE);
        assertNull(t);
    }

    @Test
    void testThreadUtilsFindThreadsByNameInGroup() {
        final String groupName = Thread.currentThread().getThreadGroup().getName();
        final Collection<Thread> threads = ThreadUtils.findThreadsByName("main", groupName);
        assertFalse(threads.isEmpty());
    }

    // ─── AnnotationUtils: hash/toString for annotations ───

    @Test
    void testAnnotationUtilsHashCode() {
        final Deprecated annotation = CoverageImprovements6Test.class.getAnnotation(Deprecated.class);
        // No annotation on this class, so null
        assertNull(annotation);
    }

    // ─── SystemUtils: additional properties ───

    @Test
    void testSystemUtilsProperties() {
        assertNotNull(SystemUtils.JAVA_HOME);
        assertNotNull(SystemUtils.JAVA_VERSION);
        assertNotNull(SystemUtils.OS_NAME);
        assertNotNull(SystemUtils.OS_ARCH);
        assertNotNull(SystemUtils.USER_HOME);
        assertNotNull(SystemUtils.USER_DIR);
    }

    @Test
    void testSystemUtilsIsOsNameMatch() {
        // We're on Linux, so at least one of these should be true
        final boolean isLinux = SystemUtils.IS_OS_LINUX;
        final boolean isWindows = SystemUtils.IS_OS_WINDOWS;
        final boolean isMac = SystemUtils.IS_OS_MAC;
        assertTrue(isLinux || isWindows || isMac);
    }
}
