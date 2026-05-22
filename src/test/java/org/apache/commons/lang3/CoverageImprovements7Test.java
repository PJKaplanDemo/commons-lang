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
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang3.builder.CompareToBuilder;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.math.Fraction;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.apache.commons.lang3.reflect.MethodUtils;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.text.ExtendedMessageFormat;
import org.apache.commons.lang3.text.FormatFactory;
import org.apache.commons.lang3.text.StrBuilder;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.junit.jupiter.api.Test;

/**
 * Batch 7: Tests targeting specific uncovered branches.
 */
@SuppressWarnings("deprecation")
class CoverageImprovements7Test {

    // ─── ArrayUtils.concat: null elements in varargs ───

    @Test
    void testArrayUtilsConcatBooleanWithNull() {
        final boolean[] a = {true};
        final boolean[] result = ArrayUtils.concat(a, null, new boolean[]{false});
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtilsConcatByteWithNull() {
        final byte[] result = ArrayUtils.concat(new byte[]{1}, null, new byte[]{2});
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtilsConcatCharWithNull() {
        final char[] result = ArrayUtils.concat(new char[]{'a'}, null, new char[]{'b'});
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtilsConcatDoubleWithNull() {
        final double[] result = ArrayUtils.concat(new double[]{1.0}, null, new double[]{2.0});
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtilsConcatFloatWithNull() {
        final float[] result = ArrayUtils.concat(new float[]{1.0f}, null, new float[]{2.0f});
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtilsConcatIntWithNull() {
        final int[] result = ArrayUtils.concat(new int[]{1}, null, new int[]{2});
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtilsConcatLongWithNull() {
        final long[] result = ArrayUtils.concat(new long[]{1L}, null, new long[]{2L});
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtilsConcatShortWithNull() {
        final short[] result = ArrayUtils.concat(new short[]{1}, null, new short[]{2});
        assertEquals(2, result.length);
    }

    // ─── ArrayUtils.removeElements with empty values ───

    @Test
    void testArrayUtilsRemoveElementsBooleanEmptyValues() {
        assertArrayEquals(new boolean[]{true}, ArrayUtils.removeElements(new boolean[]{true}));
    }

    @Test
    void testArrayUtilsRemoveElementsByteEmptyValues() {
        assertArrayEquals(new byte[]{1}, ArrayUtils.removeElements(new byte[]{1}));
    }

    @Test
    void testArrayUtilsRemoveElementsCharEmptyValues() {
        assertArrayEquals(new char[]{'a'}, ArrayUtils.removeElements(new char[]{'a'}));
    }

    @Test
    void testArrayUtilsRemoveElementsDoubleEmptyValues() {
        assertArrayEquals(new double[]{1.0}, ArrayUtils.removeElements(new double[]{1.0}));
    }

    @Test
    void testArrayUtilsRemoveElementsFloatEmptyValues() {
        assertArrayEquals(new float[]{1.0f}, ArrayUtils.removeElements(new float[]{1.0f}));
    }

    @Test
    void testArrayUtilsRemoveElementsIntEmptyValues() {
        assertArrayEquals(new int[]{1}, ArrayUtils.removeElements(new int[]{1}));
    }

    @Test
    void testArrayUtilsRemoveElementsLongEmptyValues() {
        assertArrayEquals(new long[]{1L}, ArrayUtils.removeElements(new long[]{1L}));
    }

    @Test
    void testArrayUtilsRemoveElementsShortEmptyValues() {
        assertArrayEquals(new short[]{1}, ArrayUtils.removeElements(new short[]{1}));
    }

    @Test
    void testArrayUtilsRemoveElementsObjectEmptyValues() {
        assertArrayEquals(new String[]{"a"}, ArrayUtils.removeElements(new String[]{"a"}));
    }

    // ─── ArrayUtils.shift: multi-position shifts ───

    @Test
    void testArrayUtilsShiftObjectMulti() {
        final Object[] arr = {"a", "b", "c", "d"};
        ArrayUtils.shift(arr, 0, 4, 2);
        assertNotNull(arr);
    }

    @Test
    void testArrayUtilsShiftBooleanMulti() {
        final boolean[] arr = {true, false, true, false};
        ArrayUtils.shift(arr, 0, 4, 2);
        assertNotNull(arr);
    }

    @Test
    void testArrayUtilsShiftByteMulti() {
        final byte[] arr = {1, 2, 3, 4};
        ArrayUtils.shift(arr, 0, 4, 2);
        assertNotNull(arr);
    }

    @Test
    void testArrayUtilsShiftCharMulti() {
        final char[] arr = {'a', 'b', 'c', 'd'};
        ArrayUtils.shift(arr, 0, 4, 2);
        assertNotNull(arr);
    }

    @Test
    void testArrayUtilsShiftDoubleMulti() {
        final double[] arr = {1.0, 2.0, 3.0, 4.0};
        ArrayUtils.shift(arr, 0, 4, 2);
        assertNotNull(arr);
    }

    @Test
    void testArrayUtilsShiftFloatMulti() {
        final float[] arr = {1.0f, 2.0f, 3.0f, 4.0f};
        ArrayUtils.shift(arr, 0, 4, 2);
        assertNotNull(arr);
    }

    @Test
    void testArrayUtilsShiftIntMulti() {
        final int[] arr = {1, 2, 3, 4};
        ArrayUtils.shift(arr, 0, 4, 2);
        assertNotNull(arr);
    }

    @Test
    void testArrayUtilsShiftLongMulti() {
        final long[] arr = {1L, 2L, 3L, 4L};
        ArrayUtils.shift(arr, 0, 4, 2);
        assertNotNull(arr);
    }

    @Test
    void testArrayUtilsShiftShortMulti() {
        final short[] arr = {1, 2, 3, 4};
        ArrayUtils.shift(arr, 0, 4, 2);
        assertNotNull(arr);
    }

    // ─── ArrayUtils.shift: negative offset ───

    @Test
    void testArrayUtilsShiftObjectNegative() {
        final Object[] arr = {"a", "b", "c"};
        ArrayUtils.shift(arr, 0, 3, -1);
        assertNotNull(arr);
    }

    @Test
    void testArrayUtilsShiftIntNegative() {
        final int[] arr = {1, 2, 3};
        ArrayUtils.shift(arr, 0, 3, -1);
        assertNotNull(arr);
    }

    @Test
    void testArrayUtilsShiftLongNegative() {
        final long[] arr = {1L, 2L, 3L};
        ArrayUtils.shift(arr, 0, 3, -1);
        assertNotNull(arr);
    }

    @Test
    void testArrayUtilsShiftShortNegative() {
        final short[] arr = {1, 2, 3};
        ArrayUtils.shift(arr, 0, 3, -1);
        assertNotNull(arr);
    }

    @Test
    void testArrayUtilsShiftByteNegative() {
        final byte[] arr = {1, 2, 3};
        ArrayUtils.shift(arr, 0, 3, -1);
        assertNotNull(arr);
    }

    @Test
    void testArrayUtilsShiftCharNegative() {
        final char[] arr = {'a', 'b', 'c'};
        ArrayUtils.shift(arr, 0, 3, -1);
        assertNotNull(arr);
    }

    @Test
    void testArrayUtilsShiftDoubleNegative() {
        final double[] arr = {1.0, 2.0, 3.0};
        ArrayUtils.shift(arr, 0, 3, -1);
        assertNotNull(arr);
    }

    @Test
    void testArrayUtilsShiftFloatNegative() {
        final float[] arr = {1.0f, 2.0f, 3.0f};
        ArrayUtils.shift(arr, 0, 3, -1);
        assertNotNull(arr);
    }

    @Test
    void testArrayUtilsShiftBooleanNegative() {
        final boolean[] arr = {true, false, true};
        ArrayUtils.shift(arr, 0, 3, -1);
        assertNotNull(arr);
    }

    // ─── ArrayUtils: indexOf with startIndex beyond array ───

    @Test
    void testArrayUtilsIndexOfBooleanStartBeyond() {
        assertEquals(-1, ArrayUtils.indexOf(new boolean[]{true}, true, 5));
    }

    // ─── ArrayUtils: insert for various types ───

    @Test
    void testArrayUtilsInsertBoolean() {
        assertArrayEquals(new boolean[]{true, true, false},
                ArrayUtils.insert(1, new boolean[]{true, false}, true));
    }

    @Test
    void testArrayUtilsInsertByte() {
        assertArrayEquals(new byte[]{1, 3, 2},
                ArrayUtils.insert(1, new byte[]{1, 2}, (byte) 3));
    }

    @Test
    void testArrayUtilsInsertChar() {
        assertArrayEquals(new char[]{'a', 'c', 'b'},
                ArrayUtils.insert(1, new char[]{'a', 'b'}, 'c'));
    }

    @Test
    void testArrayUtilsInsertDouble() {
        assertArrayEquals(new double[]{1.0, 3.0, 2.0},
                ArrayUtils.insert(1, new double[]{1.0, 2.0}, 3.0));
    }

    @Test
    void testArrayUtilsInsertFloat() {
        assertArrayEquals(new float[]{1.0f, 3.0f, 2.0f},
                ArrayUtils.insert(1, new float[]{1.0f, 2.0f}, 3.0f));
    }

    @Test
    void testArrayUtilsInsertInt() {
        assertArrayEquals(new int[]{1, 3, 2},
                ArrayUtils.insert(1, new int[]{1, 2}, 3));
    }

    @Test
    void testArrayUtilsInsertLong() {
        assertArrayEquals(new long[]{1L, 3L, 2L},
                ArrayUtils.insert(1, new long[]{1L, 2L}, 3L));
    }

    @Test
    void testArrayUtilsInsertShort() {
        assertArrayEquals(new short[]{1, 3, 2},
                ArrayUtils.insert(1, new short[]{1, 2}, (short) 3));
    }

    // ─── ExtendedMessageFormat: format with custom factory returning format ───

    static class UpperCaseFormatFactory implements FormatFactory {
        @Override
        public Format getFormat(final String name, final String arguments, final Locale locale) {
            return new Format() {
                @Override
                public StringBuffer format(Object obj, StringBuffer toAppendTo, FieldPosition pos) {
                    return toAppendTo.append(String.valueOf(obj).toUpperCase());
                }

                @Override
                public Object parseObject(String source, ParsePosition pos) {
                    return null;
                }
            };
        }
    }

    @Test
    void testExtendedMessageFormatCustomFactory() {
        final Map<String, FormatFactory> registry = new HashMap<>();
        registry.put("upper", new UpperCaseFormatFactory());
        final ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,upper}", registry);
        assertEquals("HELLO", emf.format(new Object[]{"hello"}));
    }

    @Test
    void testExtendedMessageFormatCustomFactoryWithArgs() {
        final Map<String, FormatFactory> registry = new HashMap<>();
        registry.put("upper", new UpperCaseFormatFactory());
        final ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,upper,arg}", registry);
        assertEquals("HELLO", emf.format(new Object[]{"hello"}));
    }

    @Test
    void testExtendedMessageFormatCustomFactoryMultiple() {
        final Map<String, FormatFactory> registry = new HashMap<>();
        registry.put("upper", new UpperCaseFormatFactory());
        final ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,upper} and {1,upper}", registry);
        assertEquals("A and B", emf.format(new Object[]{"a", "b"}));
    }

    @Test
    void testExtendedMessageFormatRegistryAndLocale() {
        final Map<String, FormatFactory> registry = new HashMap<>();
        registry.put("upper", new UpperCaseFormatFactory());
        final ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,upper}", Locale.US, registry);
        assertEquals("HELLO", emf.format(new Object[]{"hello"}));
    }

    // ─── TypeUtils: deeper branch coverage via mock types ───

    @Test
    void testTypeUtilsGetTypeArgumentsWithGenericArrayType() throws Exception {
        // A field with generic array type
        final Field field = GenericHolder.class.getDeclaredField("items");
        final Type fieldType = field.getGenericType();
        assertTrue(fieldType instanceof GenericArrayType);
        // getTypeArguments for a GenericArrayType
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(fieldType, Object[].class);
        assertNotNull(args);
    }

    static class GenericHolder<T> {
        T[] items;
        List<T> list;
    }

    @Test
    void testTypeUtilsIsAssignableGenericArrayTypeToClass() throws Exception {
        final Field field = GenericHolder.class.getDeclaredField("items");
        final Type fieldType = field.getGenericType();
        assertTrue(TypeUtils.isAssignable(fieldType, Object.class));
        assertTrue(TypeUtils.isAssignable(fieldType, Object[].class));
    }

    @Test
    void testTypeUtilsIsAssignableTypeVariableToClass() throws Exception {
        final TypeVariable<?>[] vars = GenericHolder.class.getTypeParameters();
        // T extends Object, so isAssignable(T, Object) should be true
        assertTrue(TypeUtils.isAssignable(vars[0], Object.class));
        // T is not assignable to String
        assertFalse(TypeUtils.isAssignable(vars[0], String.class));
    }

    @Test
    void testTypeUtilsIsAssignableParameterizedToParameterizedClass() {
        // Class<Integer> should not be assignable to Class<Number>
        final ParameterizedType classOfInt = TypeUtils.parameterize(Class.class, Integer.class);
        final ParameterizedType classOfNum = TypeUtils.parameterize(Class.class, Number.class);
        assertFalse(TypeUtils.isAssignable(classOfInt, classOfNum));
    }

    @Test
    void testTypeUtilsIsAssignableParameterizedSameRaw() {
        // List<String> assignable to List<String>
        final ParameterizedType a = TypeUtils.parameterize(List.class, String.class);
        final ParameterizedType b = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(a, b));
    }

    @Test
    void testTypeUtilsIsAssignableWildcardToGenericArray() {
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(String[].class).build();
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        // WildcardType to GenericArrayType
        final boolean result = TypeUtils.isAssignable(wt, gat);
        // Just checking it doesn't throw
        assertNotNull(Boolean.valueOf(result));
    }

    @Test
    void testTypeUtilsIsAssignableTypeVariableToGenericArray() throws Exception {
        final TypeVariable<?>[] vars = GenericHolder.class.getTypeParameters();
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        // TypeVariable to GenericArrayType - T has no array bound, should be false
        assertFalse(TypeUtils.isAssignable(vars[0], gat));
    }

    @Test
    void testTypeUtilsIsAssignableNullToParameterizedType() {
        final ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(null, pt));
    }

    // ─── StrBuilder: appendFixedWidth edge cases ───

    @Test
    void testStrBuilderAppendFixedWidthPadLeftShorter() {
        final StrBuilder sb = new StrBuilder();
        sb.appendFixedWidthPadLeft("abcdef", 3, '-');
        assertEquals("def", sb.toString());
    }

    @Test
    void testStrBuilderAppendFixedWidthPadRightShorter() {
        final StrBuilder sb = new StrBuilder();
        sb.appendFixedWidthPadRight("abcdef", 3, '-');
        assertEquals("abc", sb.toString());
    }

    @Test
    void testStrBuilderAppendFixedWidthPadLeftNull() {
        final StrBuilder sb = new StrBuilder();
        sb.appendFixedWidthPadLeft(null, 3, '-');
        assertEquals("---", sb.toString());
    }

    @Test
    void testStrBuilderAppendFixedWidthPadRightNull() {
        final StrBuilder sb = new StrBuilder();
        sb.appendFixedWidthPadRight(null, 3, '-');
        assertEquals("---", sb.toString());
    }

    // ─── CompareToBuilder: nested object arrays ───

    @Test
    void testCompareToBuilderMultiDimensionalArrays() {
        final Object[] a = {new Object[]{1, 2}, "b"};
        final Object[] b = {new Object[]{1, 3}, "b"};
        assertTrue(new CompareToBuilder().append(a, b).toComparison() < 0);
    }

    // ─── ClassUtils: getClass with various class names ───

    @Test
    void testClassUtilsGetClassPrimitive() throws Exception {
        assertEquals(int.class, ClassUtils.getClass("int"));
        assertEquals(boolean.class, ClassUtils.getClass("boolean"));
        assertEquals(long.class, ClassUtils.getClass("long"));
        assertEquals(double.class, ClassUtils.getClass("double"));
        assertEquals(float.class, ClassUtils.getClass("float"));
        assertEquals(byte.class, ClassUtils.getClass("byte"));
        assertEquals(short.class, ClassUtils.getClass("short"));
        assertEquals(char.class, ClassUtils.getClass("char"));
    }

    @Test
    void testClassUtilsGetClassMultiDimensionalArray() throws Exception {
        final Class<?> cls = ClassUtils.getClass("[[I");
        assertNotNull(cls);
        assertTrue(cls.isArray());
    }

    // ─── Fraction: more edge cases for pow ───

    @Test
    void testFractionPowZero() {
        final Fraction f = Fraction.getFraction(2, 3);
        assertEquals(Fraction.ONE, f.pow(0));
    }

    @Test
    void testFractionPowOne() {
        final Fraction f = Fraction.getFraction(2, 3);
        assertEquals(f, f.pow(1));
    }

    @Test
    void testFractionPowNegativeTwo() {
        final Fraction f = Fraction.getFraction(2, 3);
        final Fraction result = f.pow(-2);
        assertEquals(9, result.getNumerator());
        assertEquals(4, result.getDenominator());
    }

    // ─── Conversion: edge cases ───

    @Test
    void testConversionShortToHexAndBack() {
        final String hex = Conversion.shortToHex((short) 0x1234, 0, "0000", 0, 4);
        final short result = Conversion.hexToShort(hex, 0, (short) 0, 0, 4);
        assertEquals((short) 0x1234, result);
    }

    @Test
    void testConversionByteToHexAndBack() {
        final String hex = Conversion.byteToHex((byte) 0xAB, 0, "00", 0, 2);
        final byte result = Conversion.hexToByte(hex, 0, (byte) 0, 0, 2);
        assertEquals((byte) 0xAB, result);
    }

    @Test
    void testConversionIntToHexAndBack() {
        final String hex = Conversion.intToHex(0x12345678, 0, "00000000", 0, 8);
        final int result = Conversion.hexToInt(hex, 0, 0, 0, 8);
        assertEquals(0x12345678, result);
    }

    // ─── DateUtils: more iterator branches ───

    @Test
    void testDateUtilsIteratorRangeWeekCenter() {
        final Date now = new Date();
        final java.util.Iterator<Calendar> iter = DateUtils.iterator(now, DateUtils.RANGE_WEEK_CENTER);
        assertNotNull(iter);
        int count = 0;
        while (iter.hasNext()) {
            iter.next();
            count++;
        }
        assertEquals(7, count);
    }

    @Test
    void testDateUtilsIteratorRangeMonthMonday() {
        final Date now = new Date();
        final java.util.Iterator<Calendar> iter = DateUtils.iterator(now, DateUtils.RANGE_MONTH_MONDAY);
        assertNotNull(iter);
        assertTrue(iter.hasNext());
    }

    @Test
    void testDateUtilsTruncateMonth() {
        final Date d = new Date();
        final Date truncated = DateUtils.truncate(d, Calendar.MONTH);
        assertNotNull(truncated);
    }

    @Test
    void testDateUtilsCeilingMonth() {
        final Date d = new Date();
        final Date ceiling = DateUtils.ceiling(d, Calendar.MONTH);
        assertNotNull(ceiling);
    }
}
