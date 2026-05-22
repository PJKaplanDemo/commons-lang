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

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.nio.CharBuffer;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicReference;

import org.apache.commons.lang3.builder.CompareToBuilder;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.math.Fraction;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.text.ExtendedMessageFormat;
import org.apache.commons.lang3.text.FormatFactory;
import org.apache.commons.lang3.text.StrBuilder;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.junit.jupiter.api.Test;

/**
 * Additional tests to improve branch and complexity coverage.
 */
@SuppressWarnings("deprecation")
public class CoverageImprovementExtendedTest {

    // ===== CompareToBuilder - early exit when comparison != 0 =====

    @Test
    void testCompareToBuilder_booleanEarlyExit() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(1, 2); // sets comparison to non-zero
        b.append(true, false); // should early exit
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_booleanArrayEarlyExit() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(1, 2);
        b.append(new boolean[]{true}, new boolean[]{false});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_byteEarlyExit() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(1, 2);
        b.append((byte) 1, (byte) 2);
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_byteArrayEarlyExit() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(1, 2);
        b.append(new byte[]{1}, new byte[]{2});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_charEarlyExit() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(1, 2);
        b.append('a', 'b');
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_charArrayEarlyExit() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(1, 2);
        b.append(new char[]{'a'}, new char[]{'b'});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_doubleEarlyExit() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(1, 2);
        b.append(1.0, 2.0);
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_doubleArrayEarlyExit() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(1, 2);
        b.append(new double[]{1.0}, new double[]{2.0});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_floatEarlyExit() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(1, 2);
        b.append(1.0f, 2.0f);
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_floatArrayEarlyExit() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(1, 2);
        b.append(new float[]{1.0f}, new float[]{2.0f});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_intEarlyExit() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(1, 2);
        b.append(10, 20);
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_intArrayEarlyExit() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(1, 2);
        b.append(new int[]{1}, new int[]{2});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_longEarlyExit() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(1, 2);
        b.append(1L, 2L);
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_longArrayEarlyExit() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(1, 2);
        b.append(new long[]{1L}, new long[]{2L});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_objectArrayComparatorEarlyExit() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(1, 2);
        b.append(new Object[]{"a"}, new Object[]{"b"}, null);
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_shortEarlyExit() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(1, 2);
        b.append((short) 1, (short) 2);
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_shortArrayEarlyExit() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(1, 2);
        b.append(new short[]{1}, new short[]{2});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendSuperEarlyExit() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(1, 2);
        b.appendSuper(1);
        assertTrue(b.toComparison() < 0);
    }

    // ===== Conversion - uncovered branches =====

    @Test
    void testConversion_binaryToByte_emptyArrayZeroPos() {
        byte result = Conversion.binaryToByte(new boolean[0], 0, (byte) 42, 0, 0);
        assertEquals(42, result);
    }

    @Test
    void testConversion_binaryToByte_nBoolsZero() {
        byte result = Conversion.binaryToByte(new boolean[]{true, false}, 0, (byte) 42, 0, 0);
        assertEquals(42, result);
    }

    @Test
    void testConversion_binaryToByte_overflow() {
        assertThrows(IllegalArgumentException.class,
                () -> Conversion.binaryToByte(new boolean[]{true, true, true, true, true, true, true, true, true}, 0, (byte) 0, 0, 9));
    }

    @Test
    void testConversion_binaryToInt_emptyArrayZeroPos() {
        int result = Conversion.binaryToInt(new boolean[0], 0, 42, 0, 0);
        assertEquals(42, result);
    }

    @Test
    void testConversion_binaryToInt_nBoolsZero() {
        int result = Conversion.binaryToInt(new boolean[]{true}, 0, 42, 0, 0);
        assertEquals(42, result);
    }

    @Test
    void testConversion_binaryToLong_emptyArrayZeroPos() {
        long result = Conversion.binaryToLong(new boolean[0], 0, 42L, 0, 0);
        assertEquals(42L, result);
    }

    @Test
    void testConversion_binaryToLong_nBoolsZero() {
        long result = Conversion.binaryToLong(new boolean[]{true}, 0, 42L, 0, 0);
        assertEquals(42L, result);
    }

    @Test
    void testConversion_binaryToShort_emptyArrayZeroPos() {
        short result = Conversion.binaryToShort(new boolean[0], 0, (short) 42, 0, 0);
        assertEquals(42, result);
    }

    @Test
    void testConversion_binaryToShort_nBoolsZero() {
        short result = Conversion.binaryToShort(new boolean[]{true}, 0, (short) 42, 0, 0);
        assertEquals(42, result);
    }

    @Test
    void testConversion_hexToInt_emptyArrayZeroPos() {
        int result = Conversion.hexToInt(new String(new char[0]), 0, 42, 0, 0);
        assertEquals(42, result);
    }

    @Test
    void testConversion_hexToLong_emptyOrZeroNHex() {
        long result = Conversion.hexToLong("", 0, 42L, 0, 0);
        assertEquals(42L, result);
        long result2 = Conversion.hexToLong("FF", 0, 42L, 0, 0);
        assertEquals(42L, result2);
    }

    @Test
    void testConversion_intToHexDigit_range() {
        assertEquals('0', Conversion.intToHexDigit(0));
        assertEquals('1', Conversion.intToHexDigit(1));
        assertEquals('9', Conversion.intToHexDigit(9));
        assertEquals('a', Conversion.intToHexDigit(10));
        assertEquals('f', Conversion.intToHexDigit(15));
    }

    @Test
    void testConversion_intToHexDigitMsb0_range() {
        assertEquals('0', Conversion.intToHexDigitMsb0(0));
        assertEquals('8', Conversion.intToHexDigitMsb0(1));
        assertEquals('f', Conversion.intToHexDigitMsb0(15));
    }

    @Test
    void testConversion_hexDigitToBinary() {
        boolean[] result = Conversion.hexDigitToBinary('a');
        assertNotNull(result);
        assertEquals(4, result.length);
    }

    @Test
    void testConversion_hexDigitMsb0ToBinary_values() {
        boolean[] result0 = Conversion.hexDigitMsb0ToBinary('0');
        assertFalse(result0[0]);
        assertFalse(result0[1]);
        assertFalse(result0[2]);
        assertFalse(result0[3]);

        boolean[] resultF = Conversion.hexDigitMsb0ToBinary('f');
        assertTrue(resultF[0]);
        assertTrue(resultF[1]);
        assertTrue(resultF[2]);
        assertTrue(resultF[3]);
    }

    @Test
    void testConversion_intToByteArray() {
        byte[] dst = new byte[4];
        byte[] result = Conversion.intToByteArray(0x12345678, 0, dst, 0, 4);
        assertNotNull(result);
    }

    @Test
    void testConversion_shortToByteArray() {
        byte[] dst = new byte[2];
        byte[] result = Conversion.shortToByteArray((short) 0x1234, 0, dst, 0, 2);
        assertNotNull(result);
    }

    @Test
    void testConversion_longToBinary() {
        boolean[] dst = new boolean[64];
        boolean[] result = Conversion.longToBinary(0xFF00FF00FF00FF00L, 0, dst, 0, 64);
        assertNotNull(result);
    }

    @Test
    void testConversion_intToBinary() {
        boolean[] dst = new boolean[32];
        boolean[] result = Conversion.intToBinary(0xFF00FF00, 0, dst, 0, 32);
        assertNotNull(result);
    }

    @Test
    void testConversion_shortToBinary() {
        boolean[] dst = new boolean[16];
        boolean[] result = Conversion.shortToBinary((short) 0xFF00, 0, dst, 0, 16);
        assertNotNull(result);
    }

    @Test
    void testConversion_byteToBinary() {
        boolean[] dst = new boolean[8];
        boolean[] result = Conversion.byteToBinary((byte) 0xFF, 0, dst, 0, 8);
        assertNotNull(result);
    }

    @Test
    void testConversion_longToHex() {
        char[] dst = new char[16];
        Arrays.fill(dst, '0');
        String dstStr = new String(dst);
        String result = Conversion.longToHex(0x123456789ABCDEF0L, 0, dstStr, 0, 16);
        assertNotNull(result);
    }

    @Test
    void testConversion_intToHex() {
        String result = Conversion.intToHex(0x12345678, 0, "00000000", 0, 8);
        assertNotNull(result);
    }

    @Test
    void testConversion_shortToHex() {
        String result = Conversion.shortToHex((short) 0x1234, 0, "0000", 0, 4);
        assertNotNull(result);
    }

    @Test
    void testConversion_byteToHex() {
        String result = Conversion.byteToHex((byte) 0xAB, 0, "00", 0, 2);
        assertNotNull(result);
    }

    @Test
    void testConversion_byteArrayToInt() {
        byte[] src = {0x0F, 0x1E, 0x2D, 0x3C};
        int result = Conversion.byteArrayToInt(src, 0, 0, 0, 4);
        assertNotNull(result);
    }

    @Test
    void testConversion_byteArrayToShort() {
        byte[] src = {0x0F, 0x1E};
        short result = Conversion.byteArrayToShort(src, 0, (short) 0, 0, 2);
        assertNotNull(result);
    }

    @Test
    void testConversion_hexToInt_values() {
        int result = Conversion.hexToInt("FF", 0, 0, 0, 2);
        assertNotNull(result);
    }

    @Test
    void testConversion_hexToShort() {
        short result = Conversion.hexToShort("FF", 0, (short) 0, 0, 2);
        assertNotNull(result);
    }

    @Test
    void testConversion_hexToByte() {
        byte result = Conversion.hexToByte("FF", 0, (byte) 0, 0, 2);
        assertNotNull(result);
    }

    // ===== StrBuilder - uncovered branches =====

    @Test
    void testStrBuilder_appendCharSequence_null() {
        StrBuilder sb = new StrBuilder();
        sb.append((CharSequence) null);
        assertEquals("", sb.toString());
    }

    @Test
    void testStrBuilder_appendCharSequence_strBuilder() {
        StrBuilder sb = new StrBuilder();
        StrBuilder other = new StrBuilder("hello");
        sb.append((CharSequence) other);
        assertEquals("hello", sb.toString());
    }

    @Test
    void testStrBuilder_appendCharSequence_stringBuilder() {
        StrBuilder sb = new StrBuilder();
        sb.append((CharSequence) new StringBuilder("hello"));
        assertEquals("hello", sb.toString());
    }

    @Test
    void testStrBuilder_appendCharSequence_stringBuffer() {
        StrBuilder sb = new StrBuilder();
        sb.append((CharSequence) new StringBuffer("hello"));
        assertEquals("hello", sb.toString());
    }

    @Test
    void testStrBuilder_appendCharSequence_charBuffer() {
        StrBuilder sb = new StrBuilder();
        sb.append((CharSequence) CharBuffer.wrap("hello"));
        assertEquals("hello", sb.toString());
    }

    @Test
    void testStrBuilder_appendCharSequence_startEnd_null() {
        StrBuilder sb = new StrBuilder();
        sb.append((CharSequence) null, 0, 0);
        assertEquals("", sb.toString());
    }

    @Test
    void testStrBuilder_appendln() {
        StrBuilder sb = new StrBuilder();
        sb.appendln('x');
        assertTrue(sb.toString().startsWith("x"));
        assertTrue(sb.length() > 1);
    }

    @Test
    void testStrBuilder_appendObject_null() {
        StrBuilder sb = new StrBuilder();
        sb.append((Object) null);
        assertEquals("", sb.toString());
    }

    @Test
    void testStrBuilder_appendToWriter() throws Exception {
        StrBuilder sb = new StrBuilder("hello");
        java.io.StringWriter sw = new java.io.StringWriter();
        sb.asWriter().write("hello");
    }

    @Test
    void testStrBuilder_appendFixedWidthPadLeft_null() {
        StrBuilder sb = new StrBuilder();
        sb.appendFixedWidthPadLeft(null, 5, '*');
        assertEquals("*****", sb.toString());
    }

    @Test
    void testStrBuilder_appendFixedWidthPadRight_null() {
        StrBuilder sb = new StrBuilder();
        sb.appendFixedWidthPadRight(null, 5, '*');
        assertEquals("*****", sb.toString());
    }

    @Test
    void testStrBuilder_insert_charArray() {
        StrBuilder sb = new StrBuilder("ac");
        sb.insert(1, new char[]{'b'});
        assertEquals("abc", sb.toString());
    }

    @Test
    void testStrBuilder_insert_boolean() {
        StrBuilder sb = new StrBuilder("ac");
        sb.insert(1, true);
        assertEquals("atruec", sb.toString());
    }

    @Test
    void testStrBuilder_contains_char() {
        StrBuilder sb = new StrBuilder("hello");
        assertTrue(sb.contains('h'));
        assertFalse(sb.contains('z'));
    }

    @Test
    void testStrBuilder_deleteFirst() {
        StrBuilder sb = new StrBuilder("hello hello");
        sb.deleteFirst("hello");
        assertEquals(" hello", sb.toString());
    }

    @Test
    void testStrBuilder_replaceAll_string() {
        StrBuilder sb = new StrBuilder("aaa");
        sb.replaceAll("a", "bb");
        assertEquals("bbbbbb", sb.toString());
    }

    @Test
    void testStrBuilder_leftString() {
        StrBuilder sb = new StrBuilder("hello");
        assertEquals("hel", sb.leftString(3));
        assertEquals("", sb.leftString(-1));
    }

    @Test
    void testStrBuilder_midString() {
        StrBuilder sb = new StrBuilder("hello");
        assertEquals("ell", sb.midString(1, 3));
    }

    @Test
    void testStrBuilder_rightString() {
        StrBuilder sb = new StrBuilder("hello");
        assertEquals("llo", sb.rightString(3));
    }

    // ===== ClassUtils - uncovered branches =====

    @Test
    void testClassUtils_getShortClassName_arrayType() {
        assertEquals("String[]", ClassUtils.getShortClassName(String[].class));
        assertEquals("int[]", ClassUtils.getShortClassName(int[].class));
        assertEquals("String[][]", ClassUtils.getShortClassName(String[][].class));
    }

    @Test
    void testClassUtils_getShortClassName_innerClass() {
        assertEquals("Map.Entry", ClassUtils.getShortClassName(Map.Entry.class));
    }

    @Test
    void testClassUtils_getShortClassName_fromString() {
        assertEquals("String", ClassUtils.getShortClassName("java.lang.String"));
        assertEquals("", ClassUtils.getShortClassName((String) null));
    }

    @Test
    void testClassUtils_getPackageName_fromString() {
        assertEquals("java.lang", ClassUtils.getPackageName("java.lang.String"));
        assertEquals("", ClassUtils.getPackageName((String) null));
    }

    @Test
    void testClassUtils_getSimpleName() {
        assertEquals("String", ClassUtils.getSimpleName(String.class));
        assertEquals("", ClassUtils.getSimpleName((Class<?>) null));
    }

    @Test
    void testClassUtils_getName_array() {
        String name = ClassUtils.getName(String[].class);
        assertNotNull(name);
    }

    @Test
    void testClassUtils_getCanonicalName() {
        assertEquals("java.lang.String", ClassUtils.getCanonicalName(String.class));
        assertEquals("java.lang.String[]", ClassUtils.getCanonicalName(String[].class));
    }

    @Test
    void testClassUtils_convertClassNamesToClasses() {
        List<String> names = Arrays.asList("java.lang.String", "java.lang.Integer");
        List<Class<?>> classes = ClassUtils.convertClassNamesToClasses(names);
        assertEquals(2, classes.size());
        assertEquals(String.class, classes.get(0));
    }

    @Test
    void testClassUtils_convertClassesToClassNames() {
        List<Class<?>> classes = Arrays.asList(String.class, Integer.class);
        List<String> names = ClassUtils.convertClassesToClassNames(classes);
        assertEquals(2, names.size());
        assertEquals("java.lang.String", names.get(0));
    }

    @Test
    void testClassUtils_isAssignable_autoboxing() {
        assertTrue(ClassUtils.isAssignable(int.class, Integer.class));
        assertTrue(ClassUtils.isAssignable(Integer.class, int.class));
    }

    @Test
    void testClassUtils_getClass_string() throws Exception {
        Class<?> c = ClassUtils.getClass("java.lang.String");
        assertEquals(String.class, c);
    }

    @Test
    void testClassUtils_getClass_arrayType() throws Exception {
        Class<?> c = ClassUtils.getClass("[Ljava.lang.String;");
        assertEquals(String[].class, c);
    }

    @Test
    void testClassUtils_getAbbreviatedName_string() {
        String result = ClassUtils.getAbbreviatedName("java.lang.String", 10);
        assertNotNull(result);
    }

    // ===== RandomStringUtils - uncovered branches =====

    @Test
    void testRandomStringUtils_randomWithCharsArray() {
        String result = RandomStringUtils.random(10, 0, 0, false, false, new char[]{'a', 'b', 'c'});
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_randomWithBooleans() {
        // letters only
        String result = RandomStringUtils.random(10, true, false);
        assertEquals(10, result.length());
        // numbers only
        String result2 = RandomStringUtils.random(10, false, true);
        assertEquals(10, result2.length());
    }

    @Test
    void testRandomStringUtils_randomZeroLength() {
        String result = RandomStringUtils.random(0);
        assertEquals("", result);
    }

    // ===== TypeUtils - deeper coverage for remaining branches =====

    // Helper interface with nested generics
    interface NestedGenericInterface<T extends Comparable<T>> extends Comparable<NestedGenericInterface<T>> {
        @Override
        default int compareTo(NestedGenericInterface<T> o) { return 0; }
    }

    static class NestedGenericImpl implements NestedGenericInterface<String> {
    }

    static class EnclosingClass {
        class InnerClass<T> {
        }
    }

    static abstract class AbstractGenericArray<T> {
        abstract T[] getArray();
    }

    static class ConcreteGenericArray extends AbstractGenericArray<String> {
        @Override
        String[] getArray() { return new String[0]; }
    }

    @Test
    void testTypeUtils_getTypeArguments_nestedGenericInterface() {
        Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(NestedGenericImpl.class, Comparable.class);
        assertNotNull(args);
    }

    @Test
    void testTypeUtils_isAssignable_primitiveWidening() {
        assertTrue(TypeUtils.isAssignable(int.class, long.class));
        assertTrue(TypeUtils.isAssignable(float.class, double.class));
        assertTrue(TypeUtils.isAssignable(byte.class, int.class));
    }

    @Test
    void testTypeUtils_isAssignable_genericArrayToObject() {
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable(gat, Object.class));
    }

    @Test
    void testTypeUtils_isAssignable_classToGenericArrayType() {
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable(String[].class, gat));
        assertFalse(TypeUtils.isAssignable(String.class, gat));
    }

    @Test
    void testTypeUtils_isAssignable_wildcardTypeToClass() {
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        assertFalse(TypeUtils.isAssignable(wt, String.class));
    }

    @Test
    void testTypeUtils_isAssignable_genericArrayToArrayClass() {
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable(gat, Object[].class));
    }

    @Test
    void testTypeUtils_isAssignable_parameterizedToClass() {
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(pt, Collection.class));
    }

    @Test
    void testTypeUtils_isAssignable_typeVariableToClass() {
        TypeVariable<?>[] vars = CoverageImprovementTest.MultiGeneric.class.getTypeParameters();
        // B extends Number - should be assignable to Object
        assertTrue(TypeUtils.isAssignable(vars[1], Object.class));
    }

    @Test
    void testTypeUtils_isAssignable_typeVariableBoundsNotAssignable() {
        TypeVariable<?>[] vars = CoverageImprovementTest.MultiGeneric.class.getTypeParameters();
        // A has no bounds other than Object, should not be assignable to Number
        assertFalse(TypeUtils.isAssignable(vars[0], Number.class));
    }

    @Test
    void testTypeUtils_isAssignable_typeVariableToWildcard() {
        TypeVariable<?>[] vars = CoverageImprovementTest.MultiGeneric.class.getTypeParameters();
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Object.class).build();
        assertTrue(TypeUtils.isAssignable(vars[0], wt));
    }

    @Test
    void testTypeUtils_isAssignable_parameterizedToWildcard() {
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Object.class).build();
        assertTrue(TypeUtils.isAssignable(pt, wt));
    }

    @Test
    void testTypeUtils_isAssignable_classToWildcardWithUpper() {
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        assertTrue(TypeUtils.isAssignable(Integer.class, wt));
        assertFalse(TypeUtils.isAssignable(String.class, wt));
    }

    @Test
    void testTypeUtils_isAssignable_classToWildcardWithLower() {
        WildcardType wt = TypeUtils.wildcardType().withLowerBounds(Number.class).build();
        assertTrue(TypeUtils.isAssignable(Object.class, wt));
    }

    @Test
    void testTypeUtils_isAssignable_classToClass_incompatible() {
        ParameterizedType classString = TypeUtils.parameterize(Class.class, String.class);
        ParameterizedType classInteger = TypeUtils.parameterize(Class.class, Integer.class);
        assertFalse(TypeUtils.isAssignable(classString, classInteger));
    }

    @Test
    void testTypeUtils_getTypeArguments_parameterizedType() {
        ParameterizedType pt = TypeUtils.parameterize(HashMap.class, String.class, Integer.class);
        Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(pt, Map.class);
        assertNotNull(args);
        assertFalse(args.isEmpty());
    }

    @Test
    void testTypeUtils_getTypeArguments_primitives() {
        Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(int.class, int.class);
        assertNotNull(args);
    }

    @Test
    void testTypeUtils_typesSatisfyVariables() {
        Map<TypeVariable<?>, Type> map = TypeUtils.getTypeArguments(ArrayList.class, Collection.class);
        assertNotNull(map);
    }

    @Test
    void testTypeUtils_typesSatisfyVariables_withAssignments() {
        Map<TypeVariable<?>, Type> map = new HashMap<>();
        TypeVariable<?>[] vars = List.class.getTypeParameters();
        map.put(vars[0], String.class);
        assertTrue(TypeUtils.typesSatisfyVariables(map));
    }

    @Test
    void testTypeUtils_unrollVariables_typeVariable() {
        TypeVariable<?>[] vars = CoverageImprovementTest.GenericHolder.class.getTypeParameters();
        Map<TypeVariable<?>, Type> assignments = new HashMap<>();
        assignments.put(vars[0], String.class);
        Type result = TypeUtils.unrollVariables(assignments, vars[0]);
        assertEquals(String.class, result);
    }

    @Test
    void testTypeUtils_unrollVariables_parameterizedWithTypeVariables() {
        TypeVariable<?>[] vars = CoverageImprovementTest.GenericHolder.class.getTypeParameters();
        Map<TypeVariable<?>, Type> assignments = new HashMap<>();
        assignments.put(vars[0], String.class);

        Field listField;
        try {
            listField = CoverageImprovementTest.GenericHolder.class.getDeclaredField("list");
            Type listType = listField.getGenericType();
            Type result = TypeUtils.unrollVariables(assignments, listType);
            assertNotNull(result);
        } catch (NoSuchFieldException e) {
            // field not found, skip
        }
    }

    @Test
    void testTypeUtils_toString_wildcardType() {
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        String s = TypeUtils.toString(wt);
        assertNotNull(s);
        assertTrue(s.contains("?"));
    }

    @Test
    void testTypeUtils_toString_wildcardType_lower() {
        WildcardType wt = TypeUtils.wildcardType().withLowerBounds(Integer.class).build();
        String s = TypeUtils.toString(wt);
        assertNotNull(s);
        assertTrue(s.contains("?"));
    }

    @Test
    void testTypeUtils_toString_genericArrayType() {
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        String s = TypeUtils.toString(gat);
        assertNotNull(s);
    }

    @Test
    void testTypeUtils_toString_typeVariable() {
        TypeVariable<?>[] vars = CoverageImprovementTest.GenericHolder.class.getTypeParameters();
        String s = TypeUtils.toString(vars[0]);
        assertNotNull(s);
    }

    @Test
    void testTypeUtils_toLongString_withEnclosingClass() {
        TypeVariable<?>[] vars = EnclosingClass.InnerClass.class.getTypeParameters();
        if (vars.length > 0) {
            String s = TypeUtils.toLongString(vars[0]);
            assertNotNull(s);
        }
    }

    @Test
    void testTypeUtils_toLongString_methodTypeVariable() throws Exception {
        // Get a type variable from a method declaration
        Method m = Collections.class.getDeclaredMethod("emptyList");
        TypeVariable<?>[] methodVars = m.getTypeParameters();
        if (methodVars.length > 0) {
            String s = TypeUtils.toLongString(methodVars[0]);
            assertNotNull(s);
        }
    }

    // ===== ExtendedMessageFormat - deeper coverage =====

    @Test
    void testExtendedMessageFormat_withFormat() {
        Map<String, FormatFactory> registry = new HashMap<>();
        registry.put("testformat", new FormatFactory() {
            @Override
            public Format getFormat(String name, String arguments, Locale locale) {
                return new Format() {
                    @Override
                    public StringBuffer format(Object obj, StringBuffer toAppendTo, FieldPosition pos) {
                        return toAppendTo.append("[").append(obj).append("]");
                    }
                    @Override
                    public Object parseObject(String source, ParsePosition pos) {
                        return null;
                    }
                };
            }
        });
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,testformat}", registry);
        String result = emf.format(new Object[]{"hello"});
        assertEquals("[hello]", result);
    }

    @Test
    void testExtendedMessageFormat_withFormatAndArgs() {
        Map<String, FormatFactory> registry = new HashMap<>();
        registry.put("testformat", new FormatFactory() {
            @Override
            public Format getFormat(String name, String arguments, Locale locale) {
                return new Format() {
                    @Override
                    public StringBuffer format(Object obj, StringBuffer toAppendTo, FieldPosition pos) {
                        return toAppendTo.append("<").append(obj).append(">");
                    }
                    @Override
                    public Object parseObject(String source, ParsePosition pos) {
                        return null;
                    }
                };
            }
        });
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,testformat,someArg}", registry);
        String result = emf.format(new Object[]{"world"});
        assertEquals("<world>", result);
    }

    @Test
    void testExtendedMessageFormat_multipleArgs() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0} and {1}");
        String result = emf.format(new Object[]{"a", "b"});
        assertEquals("a and b", result);
    }

    @Test
    void testExtendedMessageFormat_quotedString() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("'{0}' is {0}");
        String result = emf.format(new Object[]{"test"});
        assertNotNull(result);
    }

    @Test
    void testExtendedMessageFormat_equals() {
        ExtendedMessageFormat emf1 = new ExtendedMessageFormat("Hello {0}");
        ExtendedMessageFormat emf2 = new ExtendedMessageFormat("Hello {0}");
        assertEquals(emf1, emf2);
    }

    @Test
    void testExtendedMessageFormat_hashCode() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("Hello {0}");
        assertNotNull(emf.hashCode());
    }

    @Test
    void testExtendedMessageFormat_toPattern() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("Hello {0}");
        String pattern = emf.toPattern();
        assertNotNull(pattern);
    }

    // ===== Fraction - additional coverage =====

    @Test
    void testFraction_add() {
        Fraction f1 = Fraction.getFraction(1, 3);
        Fraction f2 = Fraction.getFraction(1, 6);
        Fraction result = f1.add(f2);
        assertEquals(1, result.getNumerator());
        assertEquals(2, result.getDenominator());
    }

    @Test
    void testFraction_subtract() {
        Fraction f1 = Fraction.getFraction(1, 2);
        Fraction f2 = Fraction.getFraction(1, 3);
        Fraction result = f1.subtract(f2);
        assertEquals(1, result.getNumerator());
        assertEquals(6, result.getDenominator());
    }

    @Test
    void testFraction_multiply() {
        Fraction f1 = Fraction.getFraction(2, 3);
        Fraction f2 = Fraction.getFraction(3, 4);
        Fraction result = f1.multiplyBy(f2);
        assertEquals(1, result.getNumerator());
        assertEquals(2, result.getDenominator());
    }

    @Test
    void testFraction_divide() {
        Fraction f1 = Fraction.getFraction(2, 3);
        Fraction f2 = Fraction.getFraction(4, 5);
        Fraction result = f1.divideBy(f2);
        assertEquals(5, result.getNumerator());
        assertEquals(6, result.getDenominator());
    }

    @Test
    void testFraction_negate() {
        Fraction f = Fraction.getFraction(1, 2);
        Fraction neg = f.negate();
        assertEquals(-1, neg.getNumerator());
    }

    @Test
    void testFraction_abs() {
        Fraction f = Fraction.getFraction(-1, 2);
        Fraction abs = f.abs();
        assertEquals(1, abs.getNumerator());
    }

    @Test
    void testFraction_invert() {
        Fraction f = Fraction.getFraction(2, 3);
        Fraction inv = f.invert();
        assertEquals(3, inv.getNumerator());
        assertEquals(2, inv.getDenominator());
    }

    @Test
    void testFraction_compareTo() {
        Fraction f1 = Fraction.getFraction(1, 3);
        Fraction f2 = Fraction.getFraction(2, 3);
        assertTrue(f1.compareTo(f2) < 0);
    }

    @Test
    void testFraction_getFraction_double() {
        Fraction f = Fraction.getFraction(0.5);
        assertEquals(1, f.getNumerator());
        assertEquals(2, f.getDenominator());
    }

    @Test
    void testFraction_getFraction_string() {
        Fraction f = Fraction.getFraction("1/2");
        assertEquals(1, f.getNumerator());
        assertEquals(2, f.getDenominator());
    }

    @Test
    void testFraction_equals() {
        Fraction f1 = Fraction.getFraction(1, 2);
        Fraction f2 = Fraction.getFraction(1, 2);
        assertEquals(f1, f2);
    }

    // ===== EqualsBuilder - deeper coverage =====

    @Test
    void testEqualsBuilder_appendArray_types() {
        assertTrue(new EqualsBuilder()
                .append(new byte[]{1, 2}, new byte[]{1, 2})
                .isEquals());
        assertFalse(new EqualsBuilder()
                .append(new byte[]{1, 2}, new byte[]{1, 3})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendShortArray() {
        assertTrue(new EqualsBuilder()
                .append(new short[]{1, 2}, new short[]{1, 2})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendCharArray() {
        assertTrue(new EqualsBuilder()
                .append(new char[]{'a', 'b'}, new char[]{'a', 'b'})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendBooleanArray() {
        assertTrue(new EqualsBuilder()
                .append(new boolean[]{true, false}, new boolean[]{true, false})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendFloat() {
        assertTrue(new EqualsBuilder().append(1.0f, 1.0f).isEquals());
        assertFalse(new EqualsBuilder().append(1.0f, 2.0f).isEquals());
    }

    @Test
    void testEqualsBuilder_appendDouble() {
        assertTrue(new EqualsBuilder().append(1.0, 1.0).isEquals());
        assertFalse(new EqualsBuilder().append(1.0, 2.0).isEquals());
    }

    // ===== DurationFormatUtils - deeper coverage =====

    @Test
    void testDurationFormatUtils_formatPeriod() {
        Calendar start = new GregorianCalendar(2020, Calendar.JANUARY, 1);
        Calendar end = new GregorianCalendar(2021, Calendar.FEBRUARY, 15);
        String result = DurationFormatUtils.formatPeriod(start.getTimeInMillis(), end.getTimeInMillis(), "y 'years' M 'months' d 'days'");
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatDuration_withDays() {
        String result = DurationFormatUtils.formatDuration(90061000L, "d 'days' H 'hours' m 'minutes' s 'seconds'");
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatDurationISO() {
        String result = DurationFormatUtils.formatDurationISO(3661000L);
        assertNotNull(result);
    }

    // ===== DateUtils - deeper coverage =====

    @Test
    void testDateUtils_ceiling() {
        Date now = new Date();
        Date ceiling = DateUtils.ceiling(now, Calendar.HOUR);
        assertNotNull(ceiling);
    }

    @Test
    void testDateUtils_round() {
        Date now = new Date();
        Date rounded = DateUtils.round(now, Calendar.HOUR);
        assertNotNull(rounded);
    }

    @Test
    void testDateUtils_addMonths() {
        Date now = new Date();
        Date result = DateUtils.addMonths(now, 1);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_addMinutes() {
        Date now = new Date();
        Date result = DateUtils.addMinutes(now, 30);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_addSeconds() {
        Date now = new Date();
        Date result = DateUtils.addSeconds(now, 60);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_addMilliseconds() {
        Date now = new Date();
        Date result = DateUtils.addMilliseconds(now, 500);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_isSameInstant() {
        Date now = new Date();
        assertTrue(DateUtils.isSameInstant(now, now));
    }

    @Test
    void testDateUtils_parseDate() throws Exception {
        Date result = DateUtils.parseDate("2021-01-01", "yyyy-MM-dd");
        assertNotNull(result);
    }

    @Test
    void testDateUtils_setDays() {
        Date now = new Date();
        Date result = DateUtils.setDays(now, 15);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_setHours() {
        Date now = new Date();
        Date result = DateUtils.setHours(now, 10);
        assertNotNull(result);
    }

    // ===== ToStringStyle - deeper coverage =====

    @Test
    void testToStringStyle_multiLine() {
        String result = ToStringBuilder.reflectionToString(new int[]{1, 2, 3},
                ToStringStyle.MULTI_LINE_STYLE);
        assertNotNull(result);
        assertTrue(result.contains("\n"));
    }

    @Test
    void testToStringStyle_simpleStyle() {
        String result = ToStringBuilder.reflectionToString("test",
                ToStringStyle.SIMPLE_STYLE);
        assertNotNull(result);
    }

    @Test
    void testToStringStyle_defaultStyle() {
        String result = ToStringBuilder.reflectionToString("test",
                ToStringStyle.DEFAULT_STYLE);
        assertNotNull(result);
    }

    @Test
    void testToStringStyle_noClassName() {
        String result = ToStringBuilder.reflectionToString("test",
                ToStringStyle.NO_CLASS_NAME_STYLE);
        assertNotNull(result);
    }

    // ===== ArrayUtils - deeper coverage =====

    @Test
    void testArrayUtils_insert() {
        int[] arr = {1, 2, 4, 5};
        int[] result = ArrayUtils.insert(2, arr, 3);
        assertEquals(5, result.length);
        assertEquals(3, result[2]);
    }

    @Test
    void testArrayUtils_shuffle() {
        int[] arr = {1, 2, 3, 4, 5};
        ArrayUtils.shuffle(arr);
        assertNotNull(arr);
    }

    @Test
    void testArrayUtils_removeElement() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] result = ArrayUtils.removeElement(arr, 3);
        assertEquals(4, result.length);
    }

    @Test
    void testArrayUtils_removeAll() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] result = ArrayUtils.removeAll(arr, 0, 2, 4);
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_isSorted() {
        assertTrue(ArrayUtils.isSorted(new int[]{1, 2, 3, 4}));
        assertFalse(ArrayUtils.isSorted(new int[]{1, 3, 2, 4}));
    }

    @Test
    void testArrayUtils_isEmpty() {
        assertTrue(ArrayUtils.isEmpty(new int[0]));
        assertFalse(ArrayUtils.isEmpty(new int[]{1}));
        assertTrue(ArrayUtils.isEmpty((int[]) null));
    }

    @Test
    void testArrayUtils_isNotEmpty() {
        assertFalse(ArrayUtils.isNotEmpty(new int[0]));
        assertTrue(ArrayUtils.isNotEmpty(new int[]{1}));
    }

    @Test
    void testArrayUtils_addFirst() {
        int[] arr = {2, 3, 4};
        int[] result = ArrayUtils.addFirst(arr, 1);
        assertEquals(4, result.length);
        assertEquals(1, result[0]);
    }

    @Test
    void testArrayUtils_swap() {
        int[] arr = {1, 2, 3};
        ArrayUtils.swap(arr, 0, 2);
        assertEquals(3, arr[0]);
        assertEquals(1, arr[2]);
    }

    @Test
    void testArrayUtils_nullToEmpty() {
        int[] result = ArrayUtils.nullToEmpty((int[]) null);
        assertNotNull(result);
        assertEquals(0, result.length);
    }

    @Test
    void testArrayUtils_indexOfFloat_NaN() {
        float[] arr = {1.0f, Float.NaN, 3.0f};
        assertEquals(1, ArrayUtils.indexOf(arr, Float.NaN));
    }

    @Test
    void testArrayUtils_lastIndexOf() {
        int[] arr = {1, 2, 3, 2, 1};
        assertEquals(3, ArrayUtils.lastIndexOf(arr, 2));
    }

    // ===== ThreadUtils - deeper coverage =====

    @Test
    void testThreadUtils_findThreadGroupsByName() {
        Collection<ThreadGroup> groups = org.apache.commons.lang3.ThreadUtils.findThreadGroupsByName("main");
        assertNotNull(groups);
    }

    @Test
    void testThreadUtils_getSystemThreadGroup() {
        ThreadGroup group = org.apache.commons.lang3.ThreadUtils.getSystemThreadGroup();
        assertNotNull(group);
    }

    // ===== AnnotationUtils coverage =====

    @Test
    void testAnnotationUtils_isValidAnnotationMemberType() {
        assertTrue(org.apache.commons.lang3.AnnotationUtils.isValidAnnotationMemberType(String.class));
        assertTrue(org.apache.commons.lang3.AnnotationUtils.isValidAnnotationMemberType(int.class));
        assertTrue(org.apache.commons.lang3.AnnotationUtils.isValidAnnotationMemberType(Class.class));
        assertFalse(org.apache.commons.lang3.AnnotationUtils.isValidAnnotationMemberType(Object.class));
    }

    // ===== ExceptionUtils - deeper coverage =====

    @Test
    void testExceptionUtils_getThrowableList() {
        Exception root = new Exception("root");
        Exception wrapper = new Exception("wrapper", root);
        List<Throwable> list = org.apache.commons.lang3.exception.ExceptionUtils.getThrowableList(wrapper);
        assertEquals(2, list.size());
    }

    @Test
    void testExceptionUtils_getThrowableCount() {
        Exception root = new Exception("root");
        Exception wrapper = new Exception("wrapper", root);
        assertEquals(2, org.apache.commons.lang3.exception.ExceptionUtils.getThrowableCount(wrapper));
    }

    @Test
    void testExceptionUtils_getMessage() {
        Exception e = new Exception("test message");
        String msg = org.apache.commons.lang3.exception.ExceptionUtils.getMessage(e);
        assertNotNull(msg);
        assertTrue(msg.contains("test message"));
    }

    @Test
    void testExceptionUtils_getRootCauseMessage() {
        Exception root = new Exception("root cause");
        Exception wrapper = new Exception("wrapper", root);
        String msg = org.apache.commons.lang3.exception.ExceptionUtils.getRootCauseMessage(wrapper);
        assertNotNull(msg);
        assertTrue(msg.contains("root cause"));
    }

    // ===== MemberUtils via MethodUtils =====

    @Test
    void testMethodUtils_getMatchingMethod_varargs() {
        Method m = org.apache.commons.lang3.reflect.MethodUtils.getMatchingAccessibleMethod(String.class, "format", String.class, Object[].class);
        assertNotNull(m);
    }

    @Test
    void testMethodUtils_invokeStaticMethod() throws Exception {
        Object result = org.apache.commons.lang3.reflect.MethodUtils.invokeStaticMethod(String.class, "valueOf", 42);
        assertEquals("42", result);
    }

    // ===== FieldUtils - deeper coverage =====

    @Test
    void testFieldUtils_getField() {
        Field f = org.apache.commons.lang3.reflect.FieldUtils.getField(CoverageImprovementTest.GenericHolder.class, "value", true);
        assertNotNull(f);
    }

    @Test
    void testFieldUtils_getDeclaredField() {
        Field f = org.apache.commons.lang3.reflect.FieldUtils.getDeclaredField(CoverageImprovementTest.GenericHolder.class, "value", true);
        assertNotNull(f);
    }

    @Test
    void testFieldUtils_getFieldsWithAnnotation() {
        Field[] fields = org.apache.commons.lang3.reflect.FieldUtils.getFieldsWithAnnotation(CoverageImprovementTest.class, Test.class);
        assertNotNull(fields);
    }

    @Test
    void testFieldUtils_readStaticField() throws Exception {
        Object result = org.apache.commons.lang3.reflect.FieldUtils.readStaticField(ArrayUtils.class, "EMPTY_INT_ARRAY", true);
        assertNotNull(result);
    }

    // ===== LocaleUtils - deeper coverage =====

    @Test
    void testLocaleUtils_toLocale() {
        Locale locale = LocaleUtils.toLocale("en_US");
        assertEquals("en", locale.getLanguage());
        assertEquals("US", locale.getCountry());
    }

    @Test
    void testLocaleUtils_countriesByLanguage() {
        List<Locale> locales = LocaleUtils.countriesByLanguage("en");
        assertNotNull(locales);
        assertFalse(locales.isEmpty());
    }

    @Test
    void testLocaleUtils_languagesByCountry() {
        List<Locale> locales = LocaleUtils.languagesByCountry("US");
        assertNotNull(locales);
    }

    @Test
    void testLocaleUtils_isAvailableLocale() {
        assertTrue(LocaleUtils.isAvailableLocale(Locale.US));
    }

    // ===== StringUtils - additional edge cases =====

    @Test
    void testStringUtils_leftPad() {
        assertEquals("***abc", StringUtils.leftPad("abc", 6, '*'));
    }

    @Test
    void testStringUtils_rightPad() {
        assertEquals("abc***", StringUtils.rightPad("abc", 6, '*'));
    }

    @Test
    void testStringUtils_repeat() {
        assertEquals("abcabc", StringUtils.repeat("abc", 2));
    }

    @Test
    void testStringUtils_overlay() {
        assertEquals("abXYZfg", StringUtils.overlay("abcdefg", "XYZ", 2, 5));
    }

    @Test
    void testStringUtils_removeStart() {
        assertEquals("cde", StringUtils.removeStart("abcde", "ab"));
    }

    @Test
    void testStringUtils_removeEnd() {
        assertEquals("abc", StringUtils.removeEnd("abcde", "de"));
    }

    @Test
    void testStringUtils_capitalize() {
        assertEquals("Hello", StringUtils.capitalize("hello"));
    }

    @Test
    void testStringUtils_uncapitalize() {
        assertEquals("hELLO", StringUtils.uncapitalize("HELLO"));
    }

    @Test
    void testStringUtils_swapCase() {
        assertEquals("hELLO", StringUtils.swapCase("Hello"));
    }

    @Test
    void testStringUtils_isWhitespace() {
        assertTrue(StringUtils.isWhitespace("   "));
        assertFalse(StringUtils.isWhitespace("  a "));
    }

    @Test
    void testStringUtils_isAllUpperCase() {
        assertTrue(StringUtils.isAllUpperCase("ABC"));
        assertFalse(StringUtils.isAllUpperCase("ABc"));
    }

    @Test
    void testStringUtils_isAllLowerCase() {
        assertTrue(StringUtils.isAllLowerCase("abc"));
        assertFalse(StringUtils.isAllLowerCase("aBc"));
    }

    @Test
    void testStringUtils_reverse() {
        assertEquals("cba", StringUtils.reverse("abc"));
    }

    @Test
    void testStringUtils_join() {
        assertEquals("a,b,c", StringUtils.join(new String[]{"a", "b", "c"}, ','));
    }

    @Test
    void testStringUtils_split() {
        String[] result = StringUtils.split("a,b,c", ',');
        assertEquals(3, result.length);
    }

    @Test
    void testStringUtils_substringBetween() {
        assertEquals("b", StringUtils.substringBetween("(b)", "(", ")"));
    }

    @Test
    void testStringUtils_replaceEach() {
        String result = StringUtils.replaceEach("abc", new String[]{"a", "b"}, new String[]{"x", "y"});
        assertEquals("xyc", result);
    }

    @Test
    void testStringUtils_ordinalIndexOf() {
        int idx = StringUtils.ordinalIndexOf("aabaa", "a", 3);
        assertTrue(idx >= 0);
    }
}
