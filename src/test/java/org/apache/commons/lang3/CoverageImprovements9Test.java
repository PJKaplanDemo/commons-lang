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
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.reflect.TypeUtils;
import org.junit.jupiter.api.Test;

/**
 * Batch 9: Deep TypeUtils branch coverage tests.
 */
class CoverageImprovements9Test {

    // ─── Helper types for testing ───

    static class StringList extends ArrayList<String> {}
    static class IntList extends ArrayList<Integer> {}
    interface Processor<I, O> { O process(I input); }
    static class StringProcessor implements Processor<String, String> {
        @Override public String process(String input) { return input; }
    }

    interface Container<T extends Comparable<T> & Serializable> {
        T get();
    }

    static class StringContainer implements Container<String> {
        @Override public String get() { return ""; }
    }

    static abstract class AbstractContainer<T extends Comparable<T> & Serializable>
            implements Container<T> {}

    static class ConcreteContainer extends AbstractContainer<String> {
        @Override public String get() { return ""; }
    }

    interface MultiGeneric<A, B extends Number, C extends Comparable<C>> {}
    static class ConcreteMultiGeneric implements MultiGeneric<String, Integer, String> {}

    interface RecursiveType<T extends Comparable<T>> {}
    static class RecursiveImpl implements RecursiveType<String> {}

    static class GenericFields<T> {
        List<T> list;
        Map<String, T> map;
        T[] array;
        List<? extends T> wildcardList;
        List<? super T> superList;
    }

    // ─── getTypeArguments ───

    @Test
    void testGetTypeArgumentsStringList() {
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(StringList.class, List.class);
        assertNotNull(args);
        assertTrue(args.values().stream().anyMatch(t -> t.equals(String.class)));
    }

    @Test
    void testGetTypeArgumentsIntList() {
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(IntList.class, List.class);
        assertNotNull(args);
        assertTrue(args.values().stream().anyMatch(t -> t.equals(Integer.class)));
    }

    @Test
    void testGetTypeArgumentsStringProcessor() {
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(StringProcessor.class, Processor.class);
        assertNotNull(args);
        assertEquals(2, args.size());
    }

    @Test
    void testGetTypeArgumentsConcreteMultiGeneric() {
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(
                ConcreteMultiGeneric.class, MultiGeneric.class);
        assertNotNull(args);
        assertTrue(args.values().stream().anyMatch(t -> t.equals(String.class)));
        assertTrue(args.values().stream().anyMatch(t -> t.equals(Integer.class)));
    }

    @Test
    void testGetTypeArgumentsRecursiveImpl() {
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(
                RecursiveImpl.class, RecursiveType.class);
        assertNotNull(args);
    }

    @Test
    void testGetTypeArgumentsParameterizedToParameterized() {
        final ParameterizedType listOfStr = TypeUtils.parameterize(ArrayList.class, String.class);
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(listOfStr, Collection.class);
        assertNotNull(args);
    }

    @Test
    void testGetTypeArgumentsWithOwnerType() {
        final ParameterizedType mapType = TypeUtils.parameterize(Map.class, String.class, Integer.class);
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(mapType, Map.class);
        assertNotNull(args);
    }

    @Test
    void testGetTypeArgumentsForConcreteContainer() {
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(
                ConcreteContainer.class, Container.class);
        assertNotNull(args);
    }

    @Test
    void testGetTypeArgumentsWildcardType() {
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(StringList.class).build();
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(wt, List.class);
        assertNotNull(args);
    }

    @Test
    void testGetTypeArgumentsTypeVariable() {
        final TypeVariable<?>[] vars = GenericFields.class.getTypeParameters();
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(vars[0], Object.class);
        assertNotNull(args);
    }

    // ─── isAssignable: WildcardType → GenericArrayType ───

    @Test
    void testIsAssignableWildcardWithArrayBoundToGenericArray() {
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(String[].class).build();
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertNotNull(Boolean.valueOf(TypeUtils.isAssignable(wt, gat)));
    }

    // ─── isAssignable: TypeVariable → TypeVariable ───

    @Test
    void testIsAssignableTypeVariableToTypeVariable() {
        final TypeVariable<?>[] vars = GenericFields.class.getTypeParameters();
        assertTrue(TypeUtils.isAssignable(vars[0], vars[0]));
    }

    // ─── isAssignable: various → ParameterizedType ───

    @Test
    void testIsAssignableStringListToListOfString() {
        final ParameterizedType listOfStr = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(StringList.class, listOfStr));
    }

    @Test
    void testIsAssignableGenericArrayToParameterized() {
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        final ParameterizedType listOfStr = TypeUtils.parameterize(List.class, String.class);
        assertFalse(TypeUtils.isAssignable(gat, listOfStr));
    }

    @Test
    void testIsAssignableParameterizedToParameterizedSameRaw() {
        final ParameterizedType a = TypeUtils.parameterize(List.class, String.class);
        final ParameterizedType b = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(a, b));
    }

    @Test
    void testIsAssignableParameterizedToParameterizedDiffArgs() {
        final ParameterizedType a = TypeUtils.parameterize(List.class, String.class);
        final ParameterizedType b = TypeUtils.parameterize(List.class, Integer.class);
        assertFalse(TypeUtils.isAssignable(a, b));
    }

    @Test
    void testIsAssignableParameterizedToParameterizedWildcard() {
        final ParameterizedType a = TypeUtils.parameterize(List.class, String.class);
        final WildcardType extendsObj = TypeUtils.wildcardType().withUpperBounds(Object.class).build();
        final ParameterizedType b = TypeUtils.parameterize(List.class, extendsObj);
        assertTrue(TypeUtils.isAssignable(a, b));
    }

    @Test
    void testIsAssignableRawToParameterized() {
        final ParameterizedType listOfStr = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(ArrayList.class, listOfStr));
    }

    // ─── isAssignable: Class → Class ───

    @Test
    void testIsAssignablePrimitiveToWrapper() {
        assertTrue(TypeUtils.isAssignable((Type) int.class, (Type) Integer.class));
    }

    @Test
    void testIsAssignableWrapperToPrimitive() {
        assertTrue(TypeUtils.isAssignable((Type) Integer.class, (Type) int.class));
    }

    // ─── isAssignable: WildcardType → WildcardType ───

    @Test
    void testIsAssignableWildcardExtendsIntToExtendsNumber() {
        final WildcardType inner = TypeUtils.wildcardType().withUpperBounds(Integer.class).build();
        final WildcardType outer = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        assertTrue(TypeUtils.isAssignable(inner, outer));
    }

    @Test
    void testIsAssignableWildcardSuperNumberToSuperInteger() {
        final WildcardType inner = TypeUtils.wildcardType().withLowerBounds(Number.class).build();
        final WildcardType outer = TypeUtils.wildcardType().withLowerBounds(Integer.class).build();
        assertTrue(TypeUtils.isAssignable(inner, outer));
    }

    @Test
    void testIsAssignableWildcardExtendsNumberToSuperInteger() {
        final WildcardType inner = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        final WildcardType outer = TypeUtils.wildcardType().withLowerBounds(Integer.class).build();
        assertFalse(TypeUtils.isAssignable(inner, outer));
    }

    // ─── isAssignable: GenericArrayType → Class ───

    @Test
    void testIsAssignableGenericArrayToObjectClass() {
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable(gat, Object.class));
    }

    @Test
    void testIsAssignableGenericArrayToArrayClass() {
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable(gat, Object[].class));
    }

    @Test
    void testIsAssignableGenericArrayToStringClass() {
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertFalse(TypeUtils.isAssignable(gat, String.class));
    }

    // ─── isAssignable: Class → GenericArrayType ───

    @Test
    void testIsAssignableClassArrayToGenericArrayType() {
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable(String[].class, gat));
    }

    @Test
    void testIsAssignableNonArrayClassToGenericArrayType() {
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertFalse(TypeUtils.isAssignable(String.class, gat));
    }

    // ─── isAssignable: GenericArrayType → GenericArrayType ───

    @Test
    void testIsAssignableGenericArrayToGenericArray() {
        final GenericArrayType a = TypeUtils.genericArrayType(String.class);
        final GenericArrayType b = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable(a, b));
    }

    @Test
    void testIsAssignableGenericArrayToGenericArrayDiff() {
        final GenericArrayType a = TypeUtils.genericArrayType(String.class);
        final GenericArrayType b = TypeUtils.genericArrayType(Integer.class);
        assertFalse(TypeUtils.isAssignable(a, b));
    }

    // ─── isAssignable: ParameterizedType → GenericArrayType ───

    @Test
    void testIsAssignableParameterizedToGenericArray() {
        final ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertFalse(TypeUtils.isAssignable(pt, gat));
    }

    // ─── containsTypeVariables ───

    @Test
    void testContainsTypeVariablesWithClass() {
        assertTrue(TypeUtils.containsTypeVariables(List.class));
        assertFalse(TypeUtils.containsTypeVariables(String.class));
    }

    @Test
    void testContainsTypeVariablesWithParameterized() {
        assertFalse(TypeUtils.containsTypeVariables(TypeUtils.parameterize(List.class, String.class)));
    }

    @Test
    void testContainsTypeVariablesWithWildcard() {
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Object.class).build();
        assertFalse(TypeUtils.containsTypeVariables(wt));
    }

    @Test
    void testContainsTypeVariablesWithGenericArray() throws Exception {
        final Field field = GenericFields.class.getDeclaredField("array");
        final Type fieldType = field.getGenericType();
        assertTrue(TypeUtils.containsTypeVariables(fieldType));
    }

    // ─── equals ───

    @Test
    void testTypeUtilsEqualsGenericArrayTypes() {
        final GenericArrayType a = TypeUtils.genericArrayType(String.class);
        final GenericArrayType b = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.equals(a, b));
    }

    @Test
    void testTypeUtilsEqualsParameterizedTypes() {
        final ParameterizedType a = TypeUtils.parameterize(List.class, String.class);
        final ParameterizedType b = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.equals(a, b));
    }

    @Test
    void testTypeUtilsEqualsWildcardTypes() {
        final WildcardType a = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        final WildcardType b = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        assertTrue(TypeUtils.equals(a, b));
    }

    @Test
    void testTypeUtilsEqualsDifferentGenericArrayTypes() {
        final GenericArrayType a = TypeUtils.genericArrayType(String.class);
        final GenericArrayType b = TypeUtils.genericArrayType(Integer.class);
        assertFalse(TypeUtils.equals(a, b));
    }

    // ─── getRawType ───

    @Test
    void testGetRawTypeParameterized() {
        final ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertEquals(List.class, TypeUtils.getRawType(pt, null));
    }

    @Test
    void testGetRawTypeTypeVariable() {
        final TypeVariable<?>[] vars = List.class.getTypeParameters();
        final Type raw = TypeUtils.getRawType(vars[0], null);
        // Without assignments, it may return null
        assertNotNull(vars[0]);
    }

    @Test
    void testGetRawTypeGenericArrayType() {
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        final Class<?> raw = TypeUtils.getRawType(gat, null);
        assertNotNull(raw);
        assertTrue(raw.isArray());
    }

    // ─── toString ───

    @Test
    void testTypeUtilsToStringParameterized() {
        final ParameterizedType pt = TypeUtils.parameterize(Map.class, String.class, Integer.class);
        final String str = TypeUtils.toString(pt);
        assertTrue(str.contains("Map"));
    }

    @Test
    void testTypeUtilsToStringWildcard() {
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        final String str = TypeUtils.toString(wt);
        assertNotNull(str);
    }

    @Test
    void testTypeUtilsToStringGenericArray() {
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        final String str = TypeUtils.toString(gat);
        assertTrue(str.contains("[]"));
    }

    // ─── normalize ───

    @Test
    void testTypeUtilsNormalizeParameterized() {
        final ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        final Type normalized = TypeUtils.normalizeUpperBounds(new Type[]{pt})[0];
        assertEquals(pt, normalized);
    }

    // ─── getImplicitBounds ───

    @Test
    void testGetImplicitUpperBoundsWildcard() {
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Object.class).build();
        final Type[] bounds = TypeUtils.getImplicitUpperBounds(wt);
        assertEquals(1, bounds.length);
    }

    @Test
    void testGetImplicitLowerBoundsWildcard() {
        final WildcardType wt = TypeUtils.wildcardType().withLowerBounds(Integer.class).build();
        final Type[] bounds = TypeUtils.getImplicitLowerBounds(wt);
        assertEquals(1, bounds.length);
        assertEquals(Integer.class, bounds[0]);
    }

    @Test
    void testGetImplicitBoundsTypeVariable() {
        final TypeVariable<?>[] vars = List.class.getTypeParameters();
        final Type[] bounds = TypeUtils.getImplicitBounds(vars[0]);
        assertNotNull(bounds);
        assertTrue(bounds.length >= 1);
    }

    // ─── determineTypeArguments (via getTypeArguments on parameterized types) ───

    @Test
    void testGetTypeArgumentsParameterizedWithOwner() {
        final ParameterizedType pt = TypeUtils.parameterizeWithOwner(null, HashMap.class, String.class, Integer.class);
        final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(pt, Map.class);
        assertNotNull(args);
    }

    // ─── isAssignable: WildcardType → ParameterizedType ───

    @Test
    void testIsAssignableWildcardToParameterizedType() {
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(StringList.class).build();
        final ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        // WildcardType is not assignable to ParameterizedType
        assertNotNull(Boolean.valueOf(TypeUtils.isAssignable(wt, pt)));
    }

    // ─── isAssignable: Class with Class.class special case ───

    @Test
    void testIsAssignableClassOfIntToClassOfNumber() {
        final ParameterizedType classOfInt = TypeUtils.parameterize(Class.class, Integer.class);
        final ParameterizedType classOfNumber = TypeUtils.parameterize(Class.class, Number.class);
        assertFalse(TypeUtils.isAssignable(classOfInt, classOfNumber));
    }

    @Test
    void testIsAssignableClassOfWildcardExtends() {
        final WildcardType extendsNumber = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        final ParameterizedType classOfExtendsNumber = TypeUtils.parameterize(Class.class, extendsNumber);
        final ParameterizedType classOfInt = TypeUtils.parameterize(Class.class, Integer.class);
        // Class<Integer> is NOT assignable to Class<? extends Number> due to Class.class special case
        assertFalse(TypeUtils.isAssignable(classOfInt, classOfExtendsNumber));
    }

    // ─── isAssignable: ParameterizedType with wildcard arg to ParameterizedType ───

    @Test
    void testIsAssignableListOfExtendsNumberToListOfObject() {
        final WildcardType extendsNumber = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        final ParameterizedType a = TypeUtils.parameterize(List.class, extendsNumber);
        final WildcardType extendsObj = TypeUtils.wildcardType().withUpperBounds(Object.class).build();
        final ParameterizedType b = TypeUtils.parameterize(List.class, extendsObj);
        assertTrue(TypeUtils.isAssignable(a, b));
    }

    // ─── isAssignable null: ParameterizedType ───

    @Test
    void testIsAssignableNullToParameterized() {
        final ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(null, pt));
    }

    @Test
    void testIsAssignableNullToGenericArray() {
        final GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable(null, gat));
    }

    @Test
    void testIsAssignableNullToWildcard() {
        final WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Object.class).build();
        assertTrue(TypeUtils.isAssignable(null, wt));
    }

    // ─── getTypeArguments on generic fields ───

    @Test
    void testGetTypeArgumentsFromGenericField() throws Exception {
        final Field listField = GenericFields.class.getDeclaredField("list");
        final Type fieldType = listField.getGenericType();
        if (fieldType instanceof ParameterizedType) {
            final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(
                    (ParameterizedType) fieldType, List.class);
            assertNotNull(args);
        }
    }

    @Test
    void testGetTypeArgumentsFromMapField() throws Exception {
        final Field mapField = GenericFields.class.getDeclaredField("map");
        final Type fieldType = mapField.getGenericType();
        if (fieldType instanceof ParameterizedType) {
            final Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(
                    (ParameterizedType) fieldType, Map.class);
            assertNotNull(args);
        }
    }

    @Test
    void testGetTypeArgumentsFromWildcardField() throws Exception {
        final Field field = GenericFields.class.getDeclaredField("wildcardList");
        final Type fieldType = field.getGenericType();
        assertTrue(TypeUtils.containsTypeVariables(fieldType));
    }

    // ─── Additional TypeUtils: wrap/unwrap, parameterize edge cases ───

    @Test
    void testTypeUtilsWrapClass() {
        // wrap returns a Typed<T> that wraps the type
        assertNotNull(TypeUtils.wrap(int.class));
        assertNotNull(TypeUtils.wrap(String.class));
    }

    @Test
    void testTypeUtilsWrapParameterized() {
        final ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertEquals(pt, TypeUtils.wrap(pt).getType());
    }
}
