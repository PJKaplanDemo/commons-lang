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
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.Serializable;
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
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang3.builder.CompareToBuilder;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.text.ExtendedMessageFormat;
import org.apache.commons.lang3.text.FormatFactory;
import org.apache.commons.lang3.text.StrBuilder;
import org.junit.jupiter.api.Test;

/**
 * Deep branch coverage test targeting partially covered lines across major classes.
 */
@SuppressWarnings("deprecation")
public class CoverageDeepBranchTest {

    // ===== CompareToBuilder - remaining partially covered array comparisons =====
    // Cover the lhs.length > rhs.length branch (previous tests only covered < case)

    @Test
    void testCompareToBuilder_booleanArrayLongerLhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new boolean[]{true, false}, new boolean[]{true});
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_byteArrayLongerLhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new byte[]{1, 2}, new byte[]{1});
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_charArrayLongerLhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new char[]{'a', 'b'}, new char[]{'a'});
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_doubleArrayLongerLhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new double[]{1.0, 2.0}, new double[]{1.0});
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_floatArrayLongerLhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new float[]{1.0f, 2.0f}, new float[]{1.0f});
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_intArrayLongerLhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new int[]{1, 2}, new int[]{1});
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_longArrayLongerLhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new long[]{1L, 2L}, new long[]{1L});
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_shortArrayLongerLhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new short[]{1, 2}, new short[]{1});
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_objectArrayLongerLhs() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new Object[]{"a", "b"}, new Object[]{"a"}, null);
        assertTrue(b.toComparison() > 0);
    }

    // ===== ArrayUtils - concatAll for different types with null/empty =====

    @Test
    void testArrayUtils_concatAll_boolean_withNulls() {
        boolean[] result = ArrayUtils.addAll(new boolean[]{true}, new boolean[0]);
        assertEquals(1, result.length);
    }

    @Test
    void testArrayUtils_concatAll_byte_withNulls() {
        byte[] result = ArrayUtils.addAll(new byte[]{1}, new byte[0]);
        assertEquals(1, result.length);
    }

    @Test
    void testArrayUtils_concatAll_char_withNulls() {
        char[] result = ArrayUtils.addAll(new char[]{'a'}, new char[0]);
        assertEquals(1, result.length);
    }

    @Test
    void testArrayUtils_concatAll_double_withNulls() {
        double[] result = ArrayUtils.addAll(new double[]{1.0}, new double[0]);
        assertEquals(1, result.length);
    }

    @Test
    void testArrayUtils_concatAll_float_withNulls() {
        float[] result = ArrayUtils.addAll(new float[]{1.0f}, new float[0]);
        assertEquals(1, result.length);
    }

    @Test
    void testArrayUtils_concatAll_int_withNulls() {
        int[] result = ArrayUtils.addAll(new int[]{1}, new int[0]);
        assertEquals(1, result.length);
    }

    @Test
    void testArrayUtils_concatAll_long_withNulls() {
        long[] result = ArrayUtils.addAll(new long[]{1L}, new long[0]);
        assertEquals(1, result.length);
    }

    @Test
    void testArrayUtils_concatAll_short_withNulls() {
        short[] result = ArrayUtils.addAll(new short[]{1}, new short[0]);
        assertEquals(1, result.length);
    }

    // ===== ArrayUtils - indexOf for types not covered =====

    @Test
    void testArrayUtils_indexOf_boolean() {
        assertEquals(1, ArrayUtils.indexOf(new boolean[]{false, true, false}, true));
        assertEquals(-1, ArrayUtils.indexOf(new boolean[]{false, false}, true));
        assertEquals(-1, ArrayUtils.indexOf((boolean[]) null, true));
    }

    @Test
    void testArrayUtils_indexOf_byte() {
        assertEquals(1, ArrayUtils.indexOf(new byte[]{1, 2, 3}, (byte) 2));
        assertEquals(-1, ArrayUtils.indexOf(new byte[]{1, 2, 3}, (byte) 4));
    }

    @Test
    void testArrayUtils_indexOf_char() {
        assertEquals(1, ArrayUtils.indexOf(new char[]{'a', 'b', 'c'}, 'b'));
        assertEquals(-1, ArrayUtils.indexOf(new char[]{'a', 'b', 'c'}, 'z'));
    }

    @Test
    void testArrayUtils_indexOf_short() {
        assertEquals(1, ArrayUtils.indexOf(new short[]{1, 2, 3}, (short) 2));
        assertEquals(-1, ArrayUtils.indexOf(new short[]{1, 2, 3}, (short) 4));
    }

    @Test
    void testArrayUtils_indexOf_long() {
        assertEquals(1, ArrayUtils.indexOf(new long[]{1L, 2L, 3L}, 2L));
        assertEquals(-1, ArrayUtils.indexOf(new long[]{1L, 2L, 3L}, 4L));
    }

    @Test
    void testArrayUtils_indexOf_float() {
        assertEquals(1, ArrayUtils.indexOf(new float[]{1.0f, 2.0f, 3.0f}, 2.0f));
        assertEquals(-1, ArrayUtils.indexOf(new float[]{1.0f, 2.0f, 3.0f}, 4.0f));
    }

    @Test
    void testArrayUtils_indexOf_float_NaN() {
        assertEquals(1, ArrayUtils.indexOf(new float[]{1.0f, Float.NaN, 3.0f}, Float.NaN));
    }

    @Test
    void testArrayUtils_indexOf_double() {
        assertEquals(1, ArrayUtils.indexOf(new double[]{1.0, 2.0, 3.0}, 2.0));
        assertEquals(-1, ArrayUtils.indexOf(new double[]{1.0, 2.0, 3.0}, 4.0));
    }

    @Test
    void testArrayUtils_indexOf_object() {
        assertEquals(1, ArrayUtils.indexOf(new Object[]{"a", "b", "c"}, "b"));
        assertEquals(-1, ArrayUtils.indexOf(new Object[]{"a", "b", "c"}, "z"));
    }

    // ===== ArrayUtils - lastIndexOf for types =====

    @Test
    void testArrayUtils_lastIndexOf_boolean() {
        assertEquals(2, ArrayUtils.lastIndexOf(new boolean[]{true, false, true}, true));
    }

    @Test
    void testArrayUtils_lastIndexOf_byte() {
        assertEquals(3, ArrayUtils.lastIndexOf(new byte[]{1, 2, 1, 2}, (byte) 2));
    }

    @Test
    void testArrayUtils_lastIndexOf_char() {
        assertEquals(3, ArrayUtils.lastIndexOf(new char[]{'a', 'b', 'a', 'b'}, 'b'));
    }

    @Test
    void testArrayUtils_lastIndexOf_short() {
        assertEquals(3, ArrayUtils.lastIndexOf(new short[]{1, 2, 1, 2}, (short) 2));
    }

    @Test
    void testArrayUtils_lastIndexOf_long() {
        assertEquals(3, ArrayUtils.lastIndexOf(new long[]{1L, 2L, 1L, 2L}, 2L));
    }

    @Test
    void testArrayUtils_lastIndexOf_float() {
        assertEquals(3, ArrayUtils.lastIndexOf(new float[]{1.0f, 2.0f, 1.0f, 2.0f}, 2.0f));
    }

    @Test
    void testArrayUtils_lastIndexOf_double() {
        assertEquals(3, ArrayUtils.lastIndexOf(new double[]{1.0, 2.0, 1.0, 2.0}, 2.0));
    }

    @Test
    void testArrayUtils_lastIndexOf_double_withTolerance() {
        assertEquals(2, ArrayUtils.lastIndexOf(new double[]{1.0, 2.0, 3.0}, 3.0));
    }

    @Test
    void testArrayUtils_lastIndexOf_float_basic() {
        assertEquals(2, ArrayUtils.lastIndexOf(new float[]{1.0f, 2.0f, 3.0f}, 3.0f));
    }

    @Test
    void testArrayUtils_lastIndexOf_object() {
        assertEquals(3, ArrayUtils.lastIndexOf(new Object[]{"a", "b", "a", "b"}, "b"));
    }

    // ===== ArrayUtils - contains for types =====

    @Test
    void testArrayUtils_contains_boolean() {
        assertTrue(ArrayUtils.contains(new boolean[]{true, false}, true));
        assertFalse(ArrayUtils.contains(new boolean[]{false, false}, true));
    }

    @Test
    void testArrayUtils_contains_byte() {
        assertTrue(ArrayUtils.contains(new byte[]{1, 2}, (byte) 2));
        assertFalse(ArrayUtils.contains(new byte[]{1, 2}, (byte) 3));
    }

    @Test
    void testArrayUtils_contains_char() {
        assertTrue(ArrayUtils.contains(new char[]{'a', 'b'}, 'b'));
        assertFalse(ArrayUtils.contains(new char[]{'a', 'b'}, 'c'));
    }

    @Test
    void testArrayUtils_contains_short() {
        assertTrue(ArrayUtils.contains(new short[]{1, 2}, (short) 2));
        assertFalse(ArrayUtils.contains(new short[]{1, 2}, (short) 3));
    }

    @Test
    void testArrayUtils_contains_long() {
        assertTrue(ArrayUtils.contains(new long[]{1L, 2L}, 2L));
        assertFalse(ArrayUtils.contains(new long[]{1L, 2L}, 3L));
    }

    @Test
    void testArrayUtils_contains_float() {
        assertTrue(ArrayUtils.contains(new float[]{1.0f, 2.0f}, 2.0f));
        assertFalse(ArrayUtils.contains(new float[]{1.0f, 2.0f}, 3.0f));
    }

    @Test
    void testArrayUtils_contains_double() {
        assertTrue(ArrayUtils.contains(new double[]{1.0, 2.0}, 2.0));
        assertFalse(ArrayUtils.contains(new double[]{1.0, 2.0}, 3.0));
    }

    // ===== ArrayUtils - swap for different types =====

    @Test
    void testArrayUtils_swap_boolean() {
        boolean[] arr = {true, false, true};
        ArrayUtils.swap(arr, 0, 2);
        assertTrue(arr[0]);
        assertTrue(arr[2]);
    }

    @Test
    void testArrayUtils_swap_byte() {
        byte[] arr = {1, 2, 3};
        ArrayUtils.swap(arr, 0, 2);
        assertEquals(3, arr[0]);
        assertEquals(1, arr[2]);
    }

    @Test
    void testArrayUtils_swap_char() {
        char[] arr = {'a', 'b', 'c'};
        ArrayUtils.swap(arr, 0, 2);
        assertEquals('c', arr[0]);
        assertEquals('a', arr[2]);
    }

    @Test
    void testArrayUtils_swap_short() {
        short[] arr = {1, 2, 3};
        ArrayUtils.swap(arr, 0, 2);
        assertEquals(3, arr[0]);
        assertEquals(1, arr[2]);
    }

    @Test
    void testArrayUtils_swap_long() {
        long[] arr = {1L, 2L, 3L};
        ArrayUtils.swap(arr, 0, 2);
        assertEquals(3L, arr[0]);
        assertEquals(1L, arr[2]);
    }

    @Test
    void testArrayUtils_swap_float() {
        float[] arr = {1.0f, 2.0f, 3.0f};
        ArrayUtils.swap(arr, 0, 2);
        assertEquals(3.0f, arr[0], 0.001f);
        assertEquals(1.0f, arr[2], 0.001f);
    }

    @Test
    void testArrayUtils_swap_double() {
        double[] arr = {1.0, 2.0, 3.0};
        ArrayUtils.swap(arr, 0, 2);
        assertEquals(3.0, arr[0], 0.001);
        assertEquals(1.0, arr[2], 0.001);
    }

    @Test
    void testArrayUtils_swap_object() {
        Object[] arr = {"a", "b", "c"};
        ArrayUtils.swap(arr, 0, 2);
        assertEquals("c", arr[0]);
        assertEquals("a", arr[2]);
    }

    // ===== ArrayUtils - removeAllOccurrences for different types =====

    @Test
    void testArrayUtils_removeAllOccurrences_boolean() {
        boolean[] result = ArrayUtils.removeAllOccurrences(new boolean[]{true, false, true}, true);
        assertEquals(1, result.length);
        assertFalse(result[0]);
    }

    @Test
    void testArrayUtils_removeAllOccurrences_byte() {
        byte[] result = ArrayUtils.removeAllOccurrences(new byte[]{1, 2, 1}, (byte) 1);
        assertEquals(1, result.length);
    }

    @Test
    void testArrayUtils_removeAllOccurrences_char() {
        char[] result = ArrayUtils.removeAllOccurrences(new char[]{'a', 'b', 'a'}, 'a');
        assertEquals(1, result.length);
    }

    @Test
    void testArrayUtils_removeAllOccurrences_short() {
        short[] result = ArrayUtils.removeAllOccurrences(new short[]{1, 2, 1}, (short) 1);
        assertEquals(1, result.length);
    }

    @Test
    void testArrayUtils_removeAllOccurrences_int() {
        int[] result = ArrayUtils.removeAllOccurrences(new int[]{1, 2, 1}, 1);
        assertEquals(1, result.length);
    }

    @Test
    void testArrayUtils_removeAllOccurrences_long() {
        long[] result = ArrayUtils.removeAllOccurrences(new long[]{1L, 2L, 1L}, 1L);
        assertEquals(1, result.length);
    }

    @Test
    void testArrayUtils_removeAllOccurrences_float() {
        float[] result = ArrayUtils.removeAllOccurrences(new float[]{1.0f, 2.0f, 1.0f}, 1.0f);
        assertEquals(1, result.length);
    }

    @Test
    void testArrayUtils_removeAllOccurrences_double() {
        double[] result = ArrayUtils.removeAllOccurrences(new double[]{1.0, 2.0, 1.0}, 1.0);
        assertEquals(1, result.length);
    }

    // ===== ArrayUtils - toPrimitive/toObject for different types =====

    @Test
    void testArrayUtils_toPrimitive_byte() {
        Byte[] arr = {1, 2, 3};
        byte[] result = ArrayUtils.toPrimitive(arr);
        assertEquals(3, result.length);
    }

    @Test
    void testArrayUtils_toPrimitive_char() {
        Character[] arr = {'a', 'b', 'c'};
        char[] result = ArrayUtils.toPrimitive(arr);
        assertEquals(3, result.length);
    }

    @Test
    void testArrayUtils_toPrimitive_short() {
        Short[] arr = {1, 2, 3};
        short[] result = ArrayUtils.toPrimitive(arr);
        assertEquals(3, result.length);
    }

    @Test
    void testArrayUtils_toPrimitive_long() {
        Long[] arr = {1L, 2L, 3L};
        long[] result = ArrayUtils.toPrimitive(arr);
        assertEquals(3, result.length);
    }

    @Test
    void testArrayUtils_toPrimitive_float() {
        Float[] arr = {1.0f, 2.0f, 3.0f};
        float[] result = ArrayUtils.toPrimitive(arr);
        assertEquals(3, result.length);
    }

    @Test
    void testArrayUtils_toPrimitive_double() {
        Double[] arr = {1.0, 2.0, 3.0};
        double[] result = ArrayUtils.toPrimitive(arr);
        assertEquals(3, result.length);
    }

    @Test
    void testArrayUtils_toObject_boolean() {
        boolean[] arr = {true, false};
        Boolean[] result = ArrayUtils.toObject(arr);
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_toObject_byte() {
        byte[] arr = {1, 2, 3};
        Byte[] result = ArrayUtils.toObject(arr);
        assertEquals(3, result.length);
    }

    @Test
    void testArrayUtils_toObject_char() {
        char[] arr = {'a', 'b'};
        Character[] result = ArrayUtils.toObject(arr);
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_toObject_short() {
        short[] arr = {1, 2};
        Short[] result = ArrayUtils.toObject(arr);
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_toObject_long() {
        long[] arr = {1L, 2L};
        Long[] result = ArrayUtils.toObject(arr);
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_toObject_float() {
        float[] arr = {1.0f, 2.0f};
        Float[] result = ArrayUtils.toObject(arr);
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_toObject_double() {
        double[] arr = {1.0, 2.0};
        Double[] result = ArrayUtils.toObject(arr);
        assertEquals(2, result.length);
    }

    // ===== ArrayUtils - reverse for different types =====

    @Test
    void testArrayUtils_reverse_boolean() {
        boolean[] arr = {true, false, true};
        ArrayUtils.reverse(arr);
        assertTrue(arr[0]);
        assertFalse(arr[1]);
    }

    @Test
    void testArrayUtils_reverse_byte() {
        byte[] arr = {1, 2, 3};
        ArrayUtils.reverse(arr);
        assertEquals(3, arr[0]);
    }

    @Test
    void testArrayUtils_reverse_char() {
        char[] arr = {'a', 'b', 'c'};
        ArrayUtils.reverse(arr);
        assertEquals('c', arr[0]);
    }

    @Test
    void testArrayUtils_reverse_short() {
        short[] arr = {1, 2, 3};
        ArrayUtils.reverse(arr);
        assertEquals(3, arr[0]);
    }

    @Test
    void testArrayUtils_reverse_long() {
        long[] arr = {1L, 2L, 3L};
        ArrayUtils.reverse(arr);
        assertEquals(3L, arr[0]);
    }

    @Test
    void testArrayUtils_reverse_float() {
        float[] arr = {1.0f, 2.0f, 3.0f};
        ArrayUtils.reverse(arr);
        assertEquals(3.0f, arr[0], 0.001f);
    }

    @Test
    void testArrayUtils_reverse_double() {
        double[] arr = {1.0, 2.0, 3.0};
        ArrayUtils.reverse(arr);
        assertEquals(3.0, arr[0], 0.001);
    }

    @Test
    void testArrayUtils_reverse_object() {
        Object[] arr = {"a", "b", "c"};
        ArrayUtils.reverse(arr);
        assertEquals("c", arr[0]);
    }

    // ===== ArrayUtils - subarray for different types =====

    @Test
    void testArrayUtils_subarray_boolean() {
        boolean[] arr = {true, false, true, false};
        boolean[] result = ArrayUtils.subarray(arr, 1, 3);
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_subarray_byte() {
        byte[] arr = {1, 2, 3, 4};
        byte[] result = ArrayUtils.subarray(arr, 1, 3);
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_subarray_char() {
        char[] arr = {'a', 'b', 'c', 'd'};
        char[] result = ArrayUtils.subarray(arr, 1, 3);
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_subarray_short() {
        short[] arr = {1, 2, 3, 4};
        short[] result = ArrayUtils.subarray(arr, 1, 3);
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_subarray_long() {
        long[] arr = {1L, 2L, 3L, 4L};
        long[] result = ArrayUtils.subarray(arr, 1, 3);
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_subarray_float() {
        float[] arr = {1.0f, 2.0f, 3.0f, 4.0f};
        float[] result = ArrayUtils.subarray(arr, 1, 3);
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_subarray_double() {
        double[] arr = {1.0, 2.0, 3.0, 4.0};
        double[] result = ArrayUtils.subarray(arr, 1, 3);
        assertEquals(2, result.length);
    }

    // ===== ExtendedMessageFormat - deeper branch coverage =====

    @Test
    void testExtendedMessageFormat_nestedBraces() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("test {0,number,#.##}");
        String result = emf.format(new Object[]{3.14159});
        assertNotNull(result);
    }

    @Test
    void testExtendedMessageFormat_withRegistry_unknownFormat() {
        Map<String, FormatFactory> registry = new HashMap<>();
        // Using empty registry - standard formats should still work
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,number}", registry);
        String result = emf.format(new Object[]{42});
        assertNotNull(result);
    }

    @Test
    void testExtendedMessageFormat_withRegistryLocale() {
        Map<String, FormatFactory> registry = new HashMap<>();
        registry.put("upper", new FormatFactory() {
            @Override
            public Format getFormat(String name, String arguments, Locale locale) {
                return new Format() {
                    @Override
                    public StringBuffer format(Object obj, StringBuffer toAppendTo, FieldPosition pos) {
                        return toAppendTo.append(obj.toString().toUpperCase());
                    }
                    @Override
                    public Object parseObject(String source, ParsePosition pos) { return null; }
                };
            }
        });
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,upper}", Locale.US, registry);
        String result = emf.format(new Object[]{"hello"});
        assertEquals("HELLO", result);
    }

    @Test
    void testExtendedMessageFormat_setFormatByArgumentIndex() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0}");
        assertThrows(UnsupportedOperationException.class, () -> emf.setFormatByArgumentIndex(0, null));
    }

    @Test
    void testExtendedMessageFormat_setFormatsByArgumentIndex() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0}");
        assertThrows(UnsupportedOperationException.class, () -> emf.setFormatsByArgumentIndex(null));
    }

    // ===== StrBuilder - more uncovered branches =====

    @Test
    void testStrBuilder_appendAll_collection() {
        StrBuilder sb = new StrBuilder();
        sb.appendAll(Arrays.asList("a", "b", "c"));
        assertEquals("abc", sb.toString());
    }

    @Test
    void testStrBuilder_appendAll_iterator() {
        StrBuilder sb = new StrBuilder();
        sb.appendAll(Arrays.asList("a", "b", "c").iterator());
        assertEquals("abc", sb.toString());
    }

    @Test
    void testStrBuilder_appendWithSeparators_collection() {
        StrBuilder sb = new StrBuilder();
        sb.appendWithSeparators(Arrays.asList("a", "b", "c"), ",");
        assertEquals("a,b,c", sb.toString());
    }

    @Test
    void testStrBuilder_appendWithSeparators_array() {
        StrBuilder sb = new StrBuilder();
        sb.appendWithSeparators(new Object[]{"a", "b", "c"}, ",");
        assertEquals("a,b,c", sb.toString());
    }

    @Test
    void testStrBuilder_appendWithSeparators_iterator() {
        StrBuilder sb = new StrBuilder();
        sb.appendWithSeparators(Arrays.asList("a", "b", "c").iterator(), ",");
        assertEquals("a,b,c", sb.toString());
    }

    @Test
    void testStrBuilder_asTokenizer() {
        StrBuilder sb = new StrBuilder("a b c");
        org.apache.commons.lang3.text.StrTokenizer tokenizer = sb.asTokenizer();
        assertNotNull(tokenizer);
        assertEquals("a", tokenizer.next());
    }

    @Test
    void testStrBuilder_readFrom() throws Exception {
        StrBuilder sb = new StrBuilder();
        java.io.Reader reader = new java.io.StringReader("hello");
        sb.readFrom(reader);
        assertEquals("hello", sb.toString());
    }

    @Test
    void testStrBuilder_toStringBuffer() {
        StrBuilder sb = new StrBuilder("hello");
        StringBuffer buf = sb.toStringBuffer();
        assertEquals("hello", buf.toString());
    }

    @Test
    void testStrBuilder_toStringBuilder() {
        StrBuilder sb = new StrBuilder("hello");
        StringBuilder builder = sb.toStringBuilder();
        assertEquals("hello", builder.toString());
    }

    @Test
    void testStrBuilder_toCharArray_range() {
        StrBuilder sb = new StrBuilder("hello");
        char[] arr = sb.toCharArray(1, 3);
        assertEquals(2, arr.length);
        assertEquals('e', arr[0]);
    }

    @Test
    void testStrBuilder_equals() {
        StrBuilder sb1 = new StrBuilder("hello");
        StrBuilder sb2 = new StrBuilder("hello");
        assertTrue(sb1.equals(sb2));
        assertFalse(sb1.equals(new StrBuilder("world")));
        assertFalse(sb1.equals(null));
    }

    @Test
    void testStrBuilder_hashCode() {
        StrBuilder sb = new StrBuilder("hello");
        assertNotEquals(0, sb.hashCode());
    }

    @Test
    void testStrBuilder_isEmpty() {
        StrBuilder sb = new StrBuilder();
        assertTrue(sb.isEmpty());
        sb.append("x");
        assertFalse(sb.isEmpty());
    }

    @Test
    void testStrBuilder_clear() {
        StrBuilder sb = new StrBuilder("hello");
        sb.clear();
        assertEquals(0, sb.length());
    }

    @Test
    void testStrBuilder_setLength() {
        StrBuilder sb = new StrBuilder("hello");
        sb.setLength(3);
        assertEquals("hel", sb.toString());
    }

    @Test
    void testStrBuilder_charAt() {
        StrBuilder sb = new StrBuilder("hello");
        assertEquals('h', sb.charAt(0));
        assertEquals('o', sb.charAt(4));
    }

    @Test
    void testStrBuilder_deleteCharAt() {
        StrBuilder sb = new StrBuilder("hello");
        sb.deleteCharAt(0);
        assertEquals("ello", sb.toString());
    }

    @Test
    void testStrBuilder_replaceFirst() {
        StrBuilder sb = new StrBuilder("hello hello");
        sb.replaceFirst("hello", "world");
        assertEquals("world hello", sb.toString());
    }

    // ===== TypeUtils - remaining deep branch coverage =====

    @Test
    void testTypeUtils_isAssignable_parameterizedTypeToNull() {
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertFalse(TypeUtils.isAssignable(pt, (Type) null));
    }

    @Test
    void testTypeUtils_isAssignable_typeVariable_nullToNull() {
        assertTrue(TypeUtils.isAssignable((Type) null, (Type) null));
    }

    @Test
    void testTypeUtils_getTypeArguments_notAssignable() {
        Map<TypeVariable<?>, Type> result = TypeUtils.getTypeArguments(String.class, Number.class);
        assertNull(result);
    }

    @Test
    void testTypeUtils_getTypeArguments_classNotAssignable() {
        Map<TypeVariable<?>, Type> result = TypeUtils.getTypeArguments(String.class, Number.class);
        assertNull(result);
    }

    @Test
    void testTypeUtils_isAssignable_wildcardWithLowerToNonWildcard() {
        WildcardType wtLower = TypeUtils.wildcardType().withLowerBounds(String.class).build();
        // wildcardType with lower bound should not be assignable to String class
        assertFalse(TypeUtils.isAssignable(wtLower, String.class));
    }

    @Test
    void testTypeUtils_toString_class_array() {
        String s = TypeUtils.toString(String[].class);
        assertNotNull(s);
    }

    @Test
    void testTypeUtils_toString_class_withTypeParams() {
        String s = TypeUtils.toString(List.class);
        assertNotNull(s);
    }

    // ===== BooleanUtils - deeper branches =====

    @Test
    void testBooleanUtils_toBooleanDefaultIfNull() {
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanDefaultIfNull(null, true));
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanDefaultIfNull(true, false));
    }

    @Test
    void testBooleanUtils_toBoolean_intValues() {
        assertTrue(BooleanUtils.toBoolean(1, 1, 0));
        assertFalse(BooleanUtils.toBoolean(0, 1, 0));
    }

    @Test
    void testBooleanUtils_toBooleanObject_intValues() {
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject(1, 1, 0, 2));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject(0, 1, 0, 2));
        assertNull(BooleanUtils.toBooleanObject(2, 1, 0, 2));
    }

    @Test
    void testBooleanUtils_toIntegerObject() {
        assertEquals(Integer.valueOf(1), BooleanUtils.toIntegerObject(true));
        assertEquals(Integer.valueOf(0), BooleanUtils.toIntegerObject(false));
    }

    @Test
    void testBooleanUtils_toStringTrueFalse() {
        assertEquals("true", BooleanUtils.toStringTrueFalse(true));
        assertEquals("false", BooleanUtils.toStringTrueFalse(false));
    }

    @Test
    void testBooleanUtils_negate() {
        assertEquals(Boolean.FALSE, BooleanUtils.negate(Boolean.TRUE));
        assertEquals(Boolean.TRUE, BooleanUtils.negate(Boolean.FALSE));
        assertNull(BooleanUtils.negate(null));
    }

    // ===== CharSequenceUtils - deeper branches =====

    @Test
    void testCharSequenceUtils_indexOf_charSequence() {
        assertEquals(2, CharSequenceUtils.indexOf("hello", "ll", 0));
        assertEquals(-1, CharSequenceUtils.indexOf("hello", "zz", 0));
    }

    @Test
    void testCharSequenceUtils_lastIndexOf_charSequence() {
        assertEquals(6, CharSequenceUtils.lastIndexOf("hello hello", "hello", 10));
    }

    @Test
    void testCharSequenceUtils_regionMatches() {
        assertTrue(CharSequenceUtils.regionMatches("hello", false, 0, "hello", 0, 5));
        assertFalse(CharSequenceUtils.regionMatches("hello", false, 0, "world", 0, 5));
    }

    @Test
    void testCharSequenceUtils_regionMatches_caseInsensitive() {
        assertTrue(CharSequenceUtils.regionMatches("HELLO", true, 0, "hello", 0, 5));
    }

    // ===== EqualsBuilder - more branches =====

    @Test
    void testEqualsBuilder_reflectionEquals_withExclude() {
        String s1 = "test";
        String s2 = "test";
        assertTrue(EqualsBuilder.reflectionEquals(s1, s2, "hash"));
    }

    @Test
    void testEqualsBuilder_appendSuper() {
        assertTrue(new EqualsBuilder().appendSuper(true).isEquals());
        assertFalse(new EqualsBuilder().appendSuper(false).isEquals());
    }

    @Test
    void testEqualsBuilder_appendObject() {
        assertTrue(new EqualsBuilder().append((Object) "a", (Object) "a").isEquals());
        assertFalse(new EqualsBuilder().append((Object) "a", (Object) "b").isEquals());
    }

    @Test
    void testEqualsBuilder_appendObjectArray() {
        assertTrue(new EqualsBuilder()
                .append(new Object[]{"a", "b"}, new Object[]{"a", "b"})
                .isEquals());
        assertFalse(new EqualsBuilder()
                .append(new Object[]{"a"}, new Object[]{"a", "b"})
                .isEquals());
    }

    // ===== Conversion - more branches for binary/hex conversions =====

    @Test
    void testConversion_hexDigitToBinary_allValues() {
        for (char c : "0123456789abcdefABCDEF".toCharArray()) {
            boolean[] result = Conversion.hexDigitToBinary(c);
            assertNotNull(result);
            assertEquals(4, result.length);
        }
    }

    @Test
    void testConversion_hexDigitMsb0ToBinary_allValues() {
        for (char c : "0123456789abcdefABCDEF".toCharArray()) {
            boolean[] result = Conversion.hexDigitMsb0ToBinary(c);
            assertNotNull(result);
            assertEquals(4, result.length);
        }
    }

    @Test
    void testConversion_binaryToHexDigit() {
        boolean[] zero = {false, false, false, false};
        assertEquals('0', Conversion.binaryToHexDigit(zero));
        boolean[] one = {true, false, false, false};
        assertEquals('1', Conversion.binaryToHexDigit(one));
        boolean[] fifteen = {true, true, true, true};
        assertEquals('f', Conversion.binaryToHexDigit(fifteen));
    }

    @Test
    void testConversion_binaryToHexDigitMsb0_4bits_allValues() {
        assertEquals('0', Conversion.binaryToHexDigitMsb0_4bits(new boolean[]{false, false, false, false}));
        assertEquals('f', Conversion.binaryToHexDigitMsb0_4bits(new boolean[]{true, true, true, true}));
        assertEquals('8', Conversion.binaryToHexDigitMsb0_4bits(new boolean[]{true, false, false, false}));
        assertEquals('1', Conversion.binaryToHexDigitMsb0_4bits(new boolean[]{false, false, false, true}));
    }

    @Test
    void testConversion_hexToLong_values() {
        long result = Conversion.hexToLong("FF", 0, 0L, 0, 2);
        assertNotEquals(0L, result);
    }

    @Test
    void testConversion_binaryToInt_overflow() {
        assertThrows(IllegalArgumentException.class,
                () -> Conversion.binaryToInt(new boolean[33], 0, 0, 0, 33));
    }

    @Test
    void testConversion_binaryToLong_overflow() {
        assertThrows(IllegalArgumentException.class,
                () -> Conversion.binaryToLong(new boolean[65], 0, 0L, 0, 65));
    }

    @Test
    void testConversion_binaryToShort_overflow() {
        assertThrows(IllegalArgumentException.class,
                () -> Conversion.binaryToShort(new boolean[17], 0, (short) 0, 0, 17));
    }

    // ===== RandomStringUtils - deeper branches =====

    @Test
    void testRandomStringUtils_random_withSpecificChars() {
        char[] chars = "abcdef".toCharArray();
        String result = RandomStringUtils.random(10, 0, chars.length, false, false, chars);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_random_fullRange() {
        String result = RandomStringUtils.random(10, 0, 0, true, true);
        assertEquals(10, result.length());
    }

    // ===== ThreadUtils - NamePredicate and ThreadIdPredicate =====

    @Test
    void testThreadUtils_findThreadById() {
        Thread current = Thread.currentThread();
        Thread thread = ThreadUtils.findThreadById(current.getId());
        assertNotNull(thread);
    }

    @Test
    void testThreadUtils_findThreadsByName_withGroupName() {
        Collection<Thread> threads = ThreadUtils.findThreadsByName("main", "main");
        assertNotNull(threads);
    }

    @Test
    void testThreadUtils_findThreadById_groupName() {
        Thread current = Thread.currentThread();
        Thread thread = ThreadUtils.findThreadById(current.getId(), current.getThreadGroup().getName());
        assertNotNull(thread);
    }

    // ===== AnnotationUtils - deeper branches =====

    @Test
    void testAnnotationUtils_isValidAnnotationMemberType_annotationType() {
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(Override.class));
    }

    @Test
    void testAnnotationUtils_isValidAnnotationMemberType_enumType() {
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(Thread.State.class));
    }

    @Test
    void testAnnotationUtils_isValidAnnotationMemberType_arrayOfPrimitives() {
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(int[].class));
        assertTrue(AnnotationUtils.isValidAnnotationMemberType(String[].class));
    }

    // ===== FastDatePrinter - exercised via DateFormatUtils =====

    @Test
    void testDateFormatUtils_format() {
        String result = org.apache.commons.lang3.time.DateFormatUtils.format(System.currentTimeMillis(), "yyyy-MM-dd HH:mm:ss");
        assertNotNull(result);
    }

    @Test
    void testDateFormatUtils_formatUTC() {
        String result = org.apache.commons.lang3.time.DateFormatUtils.formatUTC(System.currentTimeMillis(), "yyyy-MM-dd");
        assertNotNull(result);
    }
}
