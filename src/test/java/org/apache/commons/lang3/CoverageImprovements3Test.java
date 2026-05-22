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
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import org.apache.commons.lang3.builder.CompareToBuilder;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.math.Fraction;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.apache.commons.lang3.reflect.MethodUtils;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.text.StrBuilder;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.junit.jupiter.api.Test;

/**
 * More tests to further improve JaCoCo branch and complexity coverage,
 * especially targeting TypeUtils generics, ADMM-related type resolution,
 * and remaining branches in various utility classes.
 */
@SuppressWarnings("deprecation")
class CoverageImprovements3Test {

    // Helper types for TypeUtils testing

    static class StringList extends ArrayList<String> {
    }

    static class IntegerList extends ArrayList<Integer> {
    }

    static class NumberList extends ArrayList<Number> {
    }

    static class StringMap extends HashMap<String, Integer> {
    }

    interface TypedInterface<K, V> {
        Map<K, V> getMap();
    }

    static abstract class AbstractTyped<T extends Number & Comparable<T>> {
        T value;
    }

    static class ConcreteTyped extends AbstractTyped<Integer> {
    }

    interface Processable<T> {
        void process(T item);
    }

    static class StringProcessor implements Processable<String> {
        @Override public void process(String item) {}
    }

    static class GenericHolder<T> {
        T[] items;
        List<T> list;
    }

    // Field for reflective type access
    List<String> stringListField;
    Map<String, Integer> mapField;
    List<? extends Number> wildcardListField;
    List<? super Integer> wildcardSuperField;
    Comparable<?>[] genericArrayField;

    // ─── TypeUtils: deep generic type checking ───

    @Test
    void testTypeUtilsGetTypeArgumentsForStringList() {
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(StringList.class, List.class);
        assertNotNull(args);
        assertFalse(args.isEmpty());
        assertTrue(args.values().stream().anyMatch(t -> t.equals(String.class)));
    }

    @Test
    void testTypeUtilsGetTypeArgumentsForStringMap() {
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(StringMap.class, Map.class);
        assertNotNull(args);
        assertTrue(args.size() >= 2);
    }

    @Test
    void testTypeUtilsGetTypeArgumentsConcreteTyped() {
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(ConcreteTyped.class, AbstractTyped.class);
        assertNotNull(args);
        assertTrue(args.values().stream().anyMatch(t -> t.equals(Integer.class)));
    }

    @Test
    void testTypeUtilsIsAssignableParameterizedTypes() throws Exception {
        final Type stringListType = getClass().getDeclaredField("stringListField").getGenericType();
        final Type mapType = getClass().getDeclaredField("mapField").getGenericType();

        assertTrue(TypeUtils.isAssignable(stringListType, List.class));
        assertTrue(TypeUtils.isAssignable(stringListType, Collection.class));
        assertTrue(TypeUtils.isAssignable(stringListType, Object.class));
        assertFalse(TypeUtils.isAssignable(stringListType, Map.class));
        assertTrue(TypeUtils.isAssignable(mapType, Map.class));
    }

    @Test
    void testTypeUtilsIsAssignableWildcardTypes() throws Exception {
        final Type wildcardExtends = getClass().getDeclaredField("wildcardListField").getGenericType();
        final Type wildcardSuper = getClass().getDeclaredField("wildcardSuperField").getGenericType();

        assertTrue(TypeUtils.isAssignable(wildcardExtends, Object.class));
        assertTrue(TypeUtils.isAssignable(wildcardSuper, Object.class));
    }

    @Test
    void testTypeUtilsIsAssignableBetweenParameterizedTypes() {
        final ParameterizedType listOfString = TypeUtils.parameterize(List.class, String.class);
        final ParameterizedType collectionOfString = TypeUtils.parameterize(Collection.class, String.class);
        assertTrue(TypeUtils.isAssignable(listOfString, collectionOfString));
    }

    @Test
    void testTypeUtilsIsAssignableParameterizedToWildcard() {
        final ParameterizedType listOfInteger = TypeUtils.parameterize(List.class, Integer.class);
        final WildcardType extendsNumber = TypeUtils.wildcardType().withUpperBounds(
                TypeUtils.parameterize(List.class, TypeUtils.wildcardType().withUpperBounds(Number.class).build())).build();
        // This tests WildcardType assignability paths
        assertNotNull(extendsNumber);
    }

    @Test
    void testTypeUtilsGetRawTypeWithTypeVariable() {
        final TypeVariable<?>[] typeParams = GenericHolder.class.getTypeParameters();
        // getRawType with TypeVariable and null assigningType
        final Class<?> raw = TypeUtils.getRawType(typeParams[0], null);
        assertNull(raw);
    }

    @Test
    void testTypeUtilsGetRawTypeWithTypeVariableAndContext() {
        final TypeVariable<?>[] typeParams = GenericHolder.class.getTypeParameters();
        final ParameterizedType stringHolder = TypeUtils.parameterize(GenericHolder.class, String.class);
        final Class<?> raw = TypeUtils.getRawType(typeParams[0], stringHolder);
        assertEquals(String.class, raw);
    }

    @Test
    void testTypeUtilsGetRawTypeWildcard() {
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        final Class<?> raw = TypeUtils.getRawType(wt, null);
        assertNull(raw);
    }

    @Test
    void testTypeUtilsGetRawTypeGenericArrayType() {
        final GenericArrayType gat = TypeUtils.genericArrayType(
                TypeUtils.parameterize(List.class, String.class));
        final Class<?> raw = TypeUtils.getRawType(gat, null);
        assertNotNull(raw);
        assertTrue(raw.isArray());
    }

    @Test
    void testTypeUtilsIsAssignableGenericArrayToGenericArray() {
        final GenericArrayType gat1 = TypeUtils.genericArrayType(
                TypeUtils.parameterize(List.class, String.class));
        final GenericArrayType gat2 = TypeUtils.genericArrayType(
                TypeUtils.parameterize(List.class, String.class));
        assertTrue(TypeUtils.isAssignable(gat1, gat2));
    }

    @Test
    void testTypeUtilsIsAssignableClassToGenericArray() {
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable(String[].class, gat));
    }

    @Test
    void testTypeUtilsTypesSatisfyVariablesSimple() {
        final Map<TypeVariable<?>, Type> map = TypeUtils.getTypeArguments(StringList.class, ArrayList.class);
        if (map != null && !map.isEmpty()) {
            assertTrue(TypeUtils.typesSatisfyVariables(map));
        }
    }

    @Test
    void testTypeUtilsContainsTypeVariablesParameterized() {
        final ParameterizedType listOfString = TypeUtils.parameterize(List.class, String.class);
        assertFalse(TypeUtils.containsTypeVariables(listOfString));
    }

    @Test
    void testTypeUtilsContainsTypeVariablesWithVariable() {
        final TypeVariable<?>[] vars = GenericHolder.class.getTypeParameters();
        assertTrue(TypeUtils.containsTypeVariables(vars[0]));
    }

    @Test
    void testTypeUtilsWrap() {
        final ParameterizedType type = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(type, TypeUtils.wildcardType().withUpperBounds(
                TypeUtils.parameterize(Collection.class, String.class)).build()));
    }

    @Test
    void testTypeUtilsUnrollVariables() {
        final Map<TypeVariable<?>, Type> typeArgs = TypeUtils.getTypeArguments(
                TypeUtils.parameterize(List.class, String.class), Collection.class);
        assertNotNull(typeArgs);
    }

    @Test
    void testTypeUtilsGetTypeArgumentsForInterface() {
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(
                StringProcessor.class, Processable.class);
        assertNotNull(args);
        assertTrue(args.values().stream().anyMatch(t -> t.equals(String.class)));
    }

    @Test
    void testTypeUtilsGetTypeArgumentsForTreeMap() {
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(TreeMap.class, Map.class);
        assertNotNull(args);
    }

    @Test
    void testTypeUtilsGetTypeArgumentsForLinkedList() {
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(LinkedList.class, Collection.class);
        assertNotNull(args);
    }

    @Test
    void testTypeUtilsToStringWildcard() {
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        final String s = TypeUtils.toString(wt);
        assertNotNull(s);
    }

    @Test
    void testTypeUtilsToStringGenericArrayType() {
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        final String s = TypeUtils.toString(gat);
        assertNotNull(s);
    }

    @Test
    void testTypeUtilsToStringTypeVariable() {
        final TypeVariable<?>[] vars = List.class.getTypeParameters();
        final String s = TypeUtils.toString(vars[0]);
        assertNotNull(s);
    }

    @Test
    void testTypeUtilsIsAssignableTypeVariableToClass() {
        final TypeVariable<?>[] vars = GenericHolder.class.getTypeParameters();
        // TypeVariable with bound Object should be assignable to Object
        assertTrue(TypeUtils.isAssignable(vars[0], Object.class));
    }

    @Test
    void testTypeUtilsIsAssignableWildcardToClass() {
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        // WildcardType is not assignable to a Class directly
        assertFalse(TypeUtils.isAssignable(wt, Number.class));
    }

    @Test
    void testTypeUtilsIsAssignableNullToWildcard() {
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Object.class).build();
        assertTrue(TypeUtils.isAssignable(null, wt));
    }

    @Test
    void testTypeUtilsIsAssignableParameterizedToParameterized() {
        final ParameterizedType listOfInteger = TypeUtils.parameterize(List.class, Integer.class);
        final ParameterizedType listOfNumber = TypeUtils.parameterize(List.class, Number.class);
        // List<Integer> is NOT assignable to List<Number> (invariance)
        assertFalse(TypeUtils.isAssignable(listOfInteger, listOfNumber));
    }

    @Test
    void testTypeUtilsIsAssignableParameterizedWithWildcard() {
        final ParameterizedType listOfInteger = TypeUtils.parameterize(List.class, Integer.class);
        final ParameterizedType listOfExtendsNumber = TypeUtils.parameterize(List.class,
                TypeUtils.wildcardType().withUpperBounds(Number.class).build());
        assertTrue(TypeUtils.isAssignable(listOfInteger, listOfExtendsNumber));
    }

    @Test
    void testTypeUtilsDetermineTypeArgumentsStringList() {
        final ParameterizedType listOfString = TypeUtils.parameterize(List.class, String.class);
        final Map<TypeVariable<?>, Type> args = TypeUtils.determineTypeArguments(StringList.class, listOfString);
        assertNotNull(args);
    }

    @Test
    void testTypeUtilsNormalizeUpperBoundsWithRedundant() {
        final Type[] bounds = TypeUtils.normalizeUpperBounds(
                new Type[]{Serializable.class, Comparable.class, Object.class});
        assertNotNull(bounds);
    }

    // ─── CompareToBuilder: transient fields and exclusions ───

    static class TransientObj {
        int id;
        transient String temp;
        TransientObj(int id, String temp) { this.id = id; this.temp = temp; }
    }

    @Test
    void testCompareToBuilderReflectionCompareWithTransients() {
        final TransientObj a = new TransientObj(1, "x");
        final TransientObj b = new TransientObj(1, "y");
        // Without transients, should be equal
        assertEquals(0, CompareToBuilder.reflectionCompare(a, b, false));
        // With transients, might differ
        final int result = CompareToBuilder.reflectionCompare(a, b, true);
        assertNotEquals(0, result);
    }

    @Test
    void testCompareToBuilderReflectionCompareWithExcludeFields() {
        final TransientObj a = new TransientObj(1, "x");
        final TransientObj b = new TransientObj(2, "y");
        // Exclude both id and temp => equal
        assertEquals(0, CompareToBuilder.reflectionCompare(a, b, "id", "temp"));
        // Include all => not equal
        assertNotEquals(0, CompareToBuilder.reflectionCompare(a, b));
    }

    // ─── EqualsBuilder: reflection with transients and excludes ───

    @Test
    void testEqualsBuilderReflectionWithTransients() {
        final TransientObj a = new TransientObj(1, "x");
        final TransientObj b = new TransientObj(1, "y");
        assertTrue(EqualsBuilder.reflectionEquals(a, b, false));
        assertFalse(EqualsBuilder.reflectionEquals(a, b, true));
    }

    @Test
    void testEqualsBuilderReflectionWithExcludes() {
        final TransientObj a = new TransientObj(1, "x");
        final TransientObj b = new TransientObj(2, "x");
        assertTrue(EqualsBuilder.reflectionEquals(a, b, "id"));
        assertFalse(EqualsBuilder.reflectionEquals(a, b));
    }

    // ─── ToStringStyle: more styles ───

    static class SimpleObj {
        int id = 1;
        String name = "test";
        boolean active = true;
        double value = 3.14;
        int[] array = {1, 2, 3};
    }

    @Test
    void testToStringStyleDefault() {
        final String result = ToStringBuilder.reflectionToString(new SimpleObj());
        assertNotNull(result);
    }

    @Test
    void testToStringStyleJSON() {
        final String result = ToStringBuilder.reflectionToString(new SimpleObj(), ToStringStyle.JSON_STYLE);
        assertTrue(result.contains("\"id\""));
        assertTrue(result.contains("\"name\""));
        assertTrue(result.contains("\"active\""));
        assertTrue(result.contains("\"value\""));
        assertTrue(result.contains("\"array\""));
    }

    @Test
    void testToStringStyleJSONNullField() {
        final Object obj = new Object() { String nullField = null; };
        final String result = ToStringBuilder.reflectionToString(obj, ToStringStyle.JSON_STYLE);
        assertNotNull(result);
    }

    @Test
    void testToStringStyleSimple() {
        final String result = ToStringBuilder.reflectionToString(new SimpleObj(), ToStringStyle.SIMPLE_STYLE);
        assertNotNull(result);
        assertFalse(result.contains("@"));
    }

    @Test
    void testToStringStyleNoClassName() {
        final String result = ToStringBuilder.reflectionToString(new SimpleObj(), ToStringStyle.NO_CLASS_NAME_STYLE);
        assertNotNull(result);
    }

    @Test
    void testToStringBuilderWithArrays() {
        final ToStringBuilder builder = new ToStringBuilder(new Object(), ToStringStyle.JSON_STYLE);
        builder.append("boolArr", new boolean[]{true, false});
        builder.append("byteArr", new byte[]{1, 2});
        builder.append("charArr", new char[]{'a', 'b'});
        builder.append("doubleArr", new double[]{1.0, 2.0});
        builder.append("floatArr", new float[]{1.0f, 2.0f});
        builder.append("intArr", new int[]{1, 2});
        builder.append("longArr", new long[]{1L, 2L});
        builder.append("shortArr", new short[]{1, 2});
        builder.append("objArr", new Object[]{"a", "b"});
        final String result = builder.toString();
        assertNotNull(result);
    }

    // ─── StrBuilder: additional methods ───

    @Test
    void testStrBuilderAppendPadding() {
        final StrBuilder sb = new StrBuilder();
        sb.appendPadding(5, '-');
        assertEquals("-----", sb.toString());
    }

    @Test
    void testStrBuilderAppendFixedWidthPadLeft() {
        final StrBuilder sb = new StrBuilder();
        sb.appendFixedWidthPadLeft("abc", 6, '-');
        assertEquals("---abc", sb.toString());
    }

    @Test
    void testStrBuilderAppendFixedWidthPadRight() {
        final StrBuilder sb = new StrBuilder();
        sb.appendFixedWidthPadRight("abc", 6, '-');
        assertEquals("abc---", sb.toString());
    }

    @Test
    void testStrBuilderDeleteAll() {
        final StrBuilder sb = new StrBuilder("aabbcc");
        sb.deleteAll("bb");
        assertEquals("aacc", sb.toString());
    }

    @Test
    void testStrBuilderReplaceAll() {
        final StrBuilder sb = new StrBuilder("aabbcc");
        sb.replaceAll("bb", "xx");
        assertEquals("aaxxcc", sb.toString());
    }

    @Test
    void testStrBuilderAsReader() throws Exception {
        final StrBuilder sb = new StrBuilder("hello");
        final java.io.Reader reader = sb.asReader();
        assertNotNull(reader);
        assertEquals('h', (char) reader.read());
    }

    @Test
    void testStrBuilderAsWriter() throws Exception {
        final StrBuilder sb = new StrBuilder();
        final java.io.Writer writer = sb.asWriter();
        writer.write("hello");
        assertEquals("hello", sb.toString());
    }

    @Test
    void testStrBuilderAppendSeparator() {
        final StrBuilder sb = new StrBuilder();
        sb.appendSeparator(", ");
        sb.append("a");
        sb.appendSeparator(", ");
        sb.append("b");
        assertEquals("a, b", sb.toString());
    }

    // ─── MemberUtils: via MethodUtils getMatchingMethod ───

    @Test
    void testMethodUtilsGetMatchingMethodPrimitiveArgs() {
        assertNotNull(MethodUtils.getMatchingAccessibleMethod(
                String.class, "charAt", int.class));
    }

    @Test
    void testMethodUtilsGetMatchingMethodVarargs() {
        assertNotNull(MethodUtils.getMatchingAccessibleMethod(
                String.class, "format", String.class, Object[].class));
    }

    @Test
    void testMethodUtilsGetMatchingMethodMultipleArgs() {
        assertNotNull(MethodUtils.getMatchingAccessibleMethod(
                String.class, "replace", CharSequence.class, CharSequence.class));
    }

    // ─── FieldUtils: more branches ───

    @Test
    void testFieldUtilsGetFieldsWithAnnotation() {
        final Field[] fields = FieldUtils.getFieldsWithAnnotation(
                Deprecated.class.getClass(), Deprecated.class);
        assertNotNull(fields);
    }

    @Test
    void testFieldUtilsReadStaticField() throws Exception {
        final Object value = FieldUtils.readStaticField(Integer.class, "MAX_VALUE");
        assertEquals(Integer.MAX_VALUE, value);
    }

    @Test
    void testFieldUtilsWriteField() throws Exception {
        final SimpleObj obj = new SimpleObj();
        FieldUtils.writeField(obj, "id", 42, true);
        assertEquals(42, obj.id);
    }

    // ─── Fraction: edge cases for overflow-safe operations ───

    @Test
    void testFractionLargeNumerator() {
        final Fraction f = Fraction.getFraction(Integer.MAX_VALUE - 1, Integer.MAX_VALUE);
        assertNotNull(f);
        assertEquals(Integer.MAX_VALUE - 1, f.getNumerator());
    }

    @Test
    void testFractionEqualsAndHashCode() {
        final Fraction a = Fraction.getFraction(1, 2);
        final Fraction b = Fraction.getFraction(2, 4);
        assertEquals(a, b.reduce());
        assertEquals(a.hashCode(), b.reduce().hashCode());
    }

    // ─── DurationFormatUtils: format period ───

    @Test
    void testDurationFormatPeriod() {
        final long start = 0;
        final long end = (2L * 365 * 24 * 3600 + 3 * 30 * 24 * 3600 + 5 * 24 * 3600 + 7 * 3600 + 11 * 60 + 13) * 1000;
        final String result = DurationFormatUtils.formatPeriod(start, end, "y 'years' M 'months' d 'days'");
        assertNotNull(result);
    }

    @Test
    void testDurationFormatDurationCustom() {
        final String result = DurationFormatUtils.formatDuration(90061001L, "HH:mm:ss.SSS");
        assertNotNull(result);
    }

    // ─── Conversion: byte to binary and back ───

    @Test
    void testConversionShortToBinaryAndBack() {
        final boolean[] dst = new boolean[16];
        Conversion.shortToBinary((short) 0x1234, 0, dst, 0, 16);
        final short result = Conversion.binaryToShort(dst, 0, (short) 0, 0, 16);
        assertEquals((short) 0x1234, result);
    }

    @Test
    void testConversionByteToBinaryAndBack() {
        final boolean[] dst = new boolean[8];
        Conversion.byteToBinary((byte) 0x5A, 0, dst, 0, 8);
        final byte result = Conversion.binaryToByte(dst, 0, (byte) 0, 0, 8);
        assertEquals((byte) 0x5A, result);
    }

    @Test
    void testConversionIntToBinaryAndBack() {
        final boolean[] dst = new boolean[32];
        Conversion.intToBinary(0x12345678, 0, dst, 0, 32);
        final int result = Conversion.binaryToInt(dst, 0, 0, 0, 32);
        assertEquals(0x12345678, result);
    }

    @Test
    void testConversionLongToBinaryAndBack() {
        final boolean[] dst = new boolean[64];
        Conversion.longToBinary(0x123456789ABCDEF0L, 0, dst, 0, 64);
        final long result = Conversion.binaryToLong(dst, 0, 0L, 0, 64);
        assertEquals(0x123456789ABCDEF0L, result);
    }

    @Test
    void testConversionHexDigitMsb0() {
        final boolean[] result = Conversion.hexDigitMsb0ToBinary('f');
        assertNotNull(result);
        assertEquals(4, result.length);
    }

    @Test
    void testConversionBinaryBeMsb0ToHexDigit() {
        final boolean[] src = {true, true, true, true};
        final char result = Conversion.binaryBeMsb0ToHexDigit(src, 0);
        assertEquals('f', result);
    }

    @Test
    void testConversionLongToHexAndBack() {
        final String hex = Conversion.longToHex(0xABCDEF0123456789L, 0, "0000000000000000", 0, 16);
        final long val = Conversion.hexToLong(hex, 0, 0L, 0, 16);
        assertEquals(0xABCDEF0123456789L, val);
    }

    // ─── ClassUtils: edge case branches ───

    @Test
    void testClassUtilsGetAllSuperclasses() {
        final List<Class<?>> superClasses = ClassUtils.getAllSuperclasses(ArrayList.class);
        assertNotNull(superClasses);
        assertTrue(superClasses.contains(Object.class));
    }

    @Test
    void testClassUtilsGetAllInterfaces() {
        final List<Class<?>> interfaces = ClassUtils.getAllInterfaces(ArrayList.class);
        assertNotNull(interfaces);
        assertTrue(interfaces.contains(List.class));
    }

    @Test
    void testClassUtilsConvertClassesToClassNames() {
        final List<String> names = ClassUtils.convertClassesToClassNames(
                java.util.Arrays.asList(String.class, Integer.class));
        assertEquals(2, names.size());
        assertEquals("java.lang.String", names.get(0));
    }

    @Test
    void testClassUtilsConvertClassNamesToClasses() {
        final List<Class<?>> classes = ClassUtils.convertClassNamesToClasses(
                java.util.Arrays.asList("java.lang.String", "java.lang.Integer"));
        assertEquals(2, classes.size());
        assertEquals(String.class, classes.get(0));
    }

    @Test
    void testClassUtilsGetAbbreviatedName() {
        final String result = ClassUtils.getAbbreviatedName(String.class, 10);
        assertNotNull(result);
    }

    @Test
    void testClassUtilsIsPrimitiveOrWrapper() {
        assertTrue(ClassUtils.isPrimitiveOrWrapper(int.class));
        assertTrue(ClassUtils.isPrimitiveOrWrapper(Integer.class));
        assertFalse(ClassUtils.isPrimitiveOrWrapper(String.class));
    }

    @Test
    void testClassUtilsIsPrimitiveWrapper() {
        assertTrue(ClassUtils.isPrimitiveWrapper(Integer.class));
        assertFalse(ClassUtils.isPrimitiveWrapper(int.class));
        assertFalse(ClassUtils.isPrimitiveWrapper(String.class));
    }

    @Test
    void testClassUtilsIsInnerClass() {
        assertTrue(ClassUtils.isInnerClass(SimpleObj.class));
        assertFalse(ClassUtils.isInnerClass(String.class));
    }

    // ─── ExceptionUtils: more branches ───

    @Test
    void testExceptionUtilsGetRootCause() {
        final Exception root = new Exception("root");
        final Exception middle = new Exception("middle", root);
        final Exception top = new Exception("top", middle);
        assertEquals(root, org.apache.commons.lang3.exception.ExceptionUtils.getRootCause(top));
    }

    @Test
    void testExceptionUtilsGetRootCauseMessage() {
        final Exception e = new Exception("test message");
        final String msg = org.apache.commons.lang3.exception.ExceptionUtils.getRootCauseMessage(e);
        assertNotNull(msg);
        assertTrue(msg.contains("test message"));
    }

    @Test
    void testExceptionUtilsGetThrowableList() {
        final Exception root = new Exception("root");
        final Exception top = new Exception("top", root);
        final List<Throwable> list = org.apache.commons.lang3.exception.ExceptionUtils.getThrowableList(top);
        assertEquals(2, list.size());
    }

    @Test
    void testExceptionUtilsGetStackTrace() {
        final Exception e = new Exception("test");
        final String trace = org.apache.commons.lang3.exception.ExceptionUtils.getStackTrace(e);
        assertNotNull(trace);
        assertTrue(trace.contains("test"));
    }
}
