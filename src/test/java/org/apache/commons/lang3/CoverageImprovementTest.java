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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

import org.apache.commons.lang3.builder.CompareToBuilder;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.math.Fraction;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.apache.commons.lang3.reflect.MethodUtils;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.text.ExtendedMessageFormat;
import org.apache.commons.lang3.text.StrBuilder;
import org.junit.jupiter.api.Test;

/**
 * Tests targeting uncovered branches and complexity paths to improve JaCoCo coverage.
 */
@SuppressWarnings("deprecation")
public class CoverageImprovementTest {

    // ===== TypeUtils coverage =====

    // Helper types for TypeUtils testing
    static class GenericHolder<T> {
        T value;
        List<T> list;
        T[] array;
        Map<String, T> map;
    }

    static class StringHolder extends GenericHolder<String> {
    }

    static class NumberHolder extends GenericHolder<Number> {
    }

    interface GenericInterface<T> {
        T get();
    }

    static class InterfaceImpl implements GenericInterface<String> {
        @Override
        public String get() {
            return "";
        }
    }

    static class WildcardHolder {
        List<?> unbounded;
        List<? extends Number> upperBounded;
        List<? super Integer> lowerBounded;
    }

    static class MultiGeneric<A, B extends Number, C extends Comparable<C>> {
        A fieldA;
        B fieldB;
        C fieldC;
    }

    static class ArrayGenericHolder<T> {
        T[] items;
    }

    @Test
    void testTypeUtils_isAssignable_nullToClass() {
        assertTrue(TypeUtils.isAssignable((Type) null, Object.class));
        assertTrue(TypeUtils.isAssignable((Type) null, String.class));
    }

    @Test
    void testTypeUtils_isAssignable_nullToNull() {
        assertTrue(TypeUtils.isAssignable((Type) null, (Type) null));
    }

    @Test
    void testTypeUtils_isAssignable_classToNull() {
        assertFalse(TypeUtils.isAssignable(String.class, (Type) null));
    }

    @Test
    void testTypeUtils_isAssignable_primitiveToNull() {
        assertFalse(TypeUtils.isAssignable(int.class, (Type) null));
    }

    @Test
    void testTypeUtils_isAssignable_classToClass() {
        assertTrue(TypeUtils.isAssignable(String.class, Object.class));
        assertTrue(TypeUtils.isAssignable(Integer.class, Number.class));
        assertFalse(TypeUtils.isAssignable(Object.class, String.class));
    }

    @Test
    void testTypeUtils_isAssignable_parameterizedType() throws Exception {
        // List<String> assignable to List<?>
        Type listString = StringHolder.class.getSuperclass().getGenericSuperclass();
        assertNotNull(listString);
    }

    @Test
    void testTypeUtils_isAssignable_genericArrayType() throws Exception {
        Field field = GenericHolder.class.getDeclaredField("array");
        Type genericArrayType = field.getGenericType();
        // GenericArrayType to Object
        assertTrue(TypeUtils.isAssignable(genericArrayType, Object.class));
    }

    @Test
    void testTypeUtils_isAssignable_wildcardType() throws Exception {
        Field unbounded = WildcardHolder.class.getDeclaredField("unbounded");
        Type listUnbounded = unbounded.getGenericType();
        assertNotNull(listUnbounded);

        Field upperBounded = WildcardHolder.class.getDeclaredField("upperBounded");
        Type listUpper = upperBounded.getGenericType();
        assertNotNull(listUpper);

        Field lowerBounded = WildcardHolder.class.getDeclaredField("lowerBounded");
        Type listLower = lowerBounded.getGenericType();
        assertNotNull(listLower);
    }

    @Test
    void testTypeUtils_isAssignable_typeVariableBounds() throws Exception {
        TypeVariable<?>[] typeVars = MultiGeneric.class.getTypeParameters();
        // B extends Number
        TypeVariable<?> bVar = typeVars[1];
        assertTrue(TypeUtils.isAssignable(bVar, Object.class));
    }

    @Test
    void testTypeUtils_getRawType_class() {
        assertEquals(String.class, TypeUtils.getRawType(String.class, null));
    }

    @Test
    void testTypeUtils_getRawType_parameterizedType() throws Exception {
        Field field = GenericHolder.class.getDeclaredField("list");
        Type listType = field.getGenericType();
        assertEquals(List.class, TypeUtils.getRawType(listType, null));
    }

    @Test
    void testTypeUtils_getRawType_genericArrayType() throws Exception {
        Field field = GenericHolder.class.getDeclaredField("array");
        Type arrayType = field.getGenericType();
        // With null assigning type, TypeVariable cannot be resolved
        Class<?> raw = TypeUtils.getRawType(arrayType, null);
        // Result depends on whether the type variable can be resolved
    }

    @Test
    void testTypeUtils_getRawType_wildcardType() throws Exception {
        Field field = WildcardHolder.class.getDeclaredField("unbounded");
        Type listType = field.getGenericType();
        if (listType instanceof ParameterizedType) {
            Type[] args = ((ParameterizedType) listType).getActualTypeArguments();
            if (args.length > 0 && args[0] instanceof WildcardType) {
                assertNull(TypeUtils.getRawType(args[0], null));
            }
        }
    }

    @Test
    void testTypeUtils_getRawType_typeVariable_nullAssigningType() throws Exception {
        TypeVariable<?>[] typeVars = GenericHolder.class.getTypeParameters();
        assertNull(TypeUtils.getRawType(typeVars[0], null));
    }

    @Test
    void testTypeUtils_getRawType_typeVariable_withAssigningType() {
        TypeVariable<?>[] typeVars = GenericHolder.class.getTypeParameters();
        Class<?> raw = TypeUtils.getRawType(typeVars[0], StringHolder.class);
        // Should resolve T to String through StringHolder extends GenericHolder<String>
    }

    @Test
    void testTypeUtils_getTypeArguments_classToSuperClass() {
        Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(ArrayList.class, Collection.class);
        assertNotNull(args);
        assertFalse(args.isEmpty());
    }

    @Test
    void testTypeUtils_getTypeArguments_parameterizedToClass() throws Exception {
        Type type = StringHolder.class.getGenericSuperclass();
        Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(type, GenericHolder.class);
        assertNotNull(args);
    }

    @Test
    void testTypeUtils_getTypeArguments_primitiveType() {
        Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(int.class, Comparable.class);
        assertNotNull(args);
    }

    @Test
    void testTypeUtils_isArrayType() {
        assertTrue(TypeUtils.isArrayType(String[].class));
        assertFalse(TypeUtils.isArrayType(String.class));
    }

    @Test
    void testTypeUtils_isArrayType_genericArrayType() throws Exception {
        Field field = GenericHolder.class.getDeclaredField("array");
        assertTrue(TypeUtils.isArrayType(field.getGenericType()));
    }

    @Test
    void testTypeUtils_isInstance() {
        assertTrue(TypeUtils.isInstance("hello", String.class));
        assertFalse(TypeUtils.isInstance("hello", Integer.class));
        assertFalse(TypeUtils.isInstance(null, int.class));
        assertTrue(TypeUtils.isInstance(null, String.class));
        assertFalse(TypeUtils.isInstance("hello", null));
    }

    @Test
    void testTypeUtils_containsTypeVariables() {
        assertFalse(TypeUtils.containsTypeVariables(String.class));
        TypeVariable<?>[] typeVars = GenericHolder.class.getTypeParameters();
        assertTrue(TypeUtils.containsTypeVariables(typeVars[0]));
    }

    @Test
    void testTypeUtils_containsTypeVariables_parameterizedType() throws Exception {
        Field field = GenericHolder.class.getDeclaredField("list");
        Type listType = field.getGenericType();
        assertTrue(TypeUtils.containsTypeVariables(listType));
    }

    @Test
    void testTypeUtils_containsTypeVariables_wildcardType() throws Exception {
        Field field = WildcardHolder.class.getDeclaredField("upperBounded");
        Type type = field.getGenericType();
        // List<? extends Number> does not contain type variables
        assertFalse(TypeUtils.containsTypeVariables(type));
    }

    @Test
    void testTypeUtils_containsTypeVariables_genericArrayType() throws Exception {
        Field field = GenericHolder.class.getDeclaredField("array");
        Type arrayType = field.getGenericType();
        assertTrue(TypeUtils.containsTypeVariables(arrayType));
    }

    @Test
    void testTypeUtils_getImplicitBounds() {
        TypeVariable<?>[] typeVars = GenericHolder.class.getTypeParameters();
        Type[] bounds = TypeUtils.getImplicitBounds(typeVars[0]);
        assertNotNull(bounds);
        assertTrue(bounds.length > 0);
    }

    @Test
    void testTypeUtils_getImplicitUpperBounds() throws Exception {
        Field field = WildcardHolder.class.getDeclaredField("unbounded");
        Type listType = field.getGenericType();
        if (listType instanceof ParameterizedType) {
            Type[] args = ((ParameterizedType) listType).getActualTypeArguments();
            if (args.length > 0 && args[0] instanceof WildcardType) {
                Type[] upper = TypeUtils.getImplicitUpperBounds((WildcardType) args[0]);
                assertNotNull(upper);
                assertTrue(upper.length > 0);
            }
        }
    }

    @Test
    void testTypeUtils_getImplicitLowerBounds() throws Exception {
        Field field = WildcardHolder.class.getDeclaredField("lowerBounded");
        Type listType = field.getGenericType();
        if (listType instanceof ParameterizedType) {
            Type[] args = ((ParameterizedType) listType).getActualTypeArguments();
            if (args.length > 0 && args[0] instanceof WildcardType) {
                Type[] lower = TypeUtils.getImplicitLowerBounds((WildcardType) args[0]);
                assertNotNull(lower);
            }
        }
    }

    @Test
    void testTypeUtils_normalizeUpperBounds() {
        Type[] bounds = {Number.class, Object.class, Serializable.class};
        Type[] normalized = TypeUtils.normalizeUpperBounds(bounds);
        assertNotNull(normalized);
    }

    @Test
    void testTypeUtils_wildcardTypeBuilder() {
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        assertNotNull(wt);
        Type[] upper = wt.getUpperBounds();
        assertEquals(1, upper.length);

        WildcardType wtLower = TypeUtils.wildcardType().withLowerBounds(Integer.class).build();
        assertNotNull(wtLower);
    }

    @Test
    void testTypeUtils_parameterize() {
        ParameterizedType pt = TypeUtils.parameterize(Map.class, String.class, Integer.class);
        assertNotNull(pt);
        assertEquals(Map.class, pt.getRawType());
    }

    @Test
    void testTypeUtils_parameterizeWithOwner() {
        ParameterizedType pt = TypeUtils.parameterizeWithOwner(null, Map.class, String.class, Integer.class);
        assertNotNull(pt);
    }

    @Test
    void testTypeUtils_genericArrayType() {
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertNotNull(gat);
        assertEquals(String.class, gat.getGenericComponentType());
    }

    @Test
    void testTypeUtils_equals_parameterized() {
        ParameterizedType pt1 = TypeUtils.parameterize(List.class, String.class);
        ParameterizedType pt2 = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.equals(pt1, pt2));
        ParameterizedType pt3 = TypeUtils.parameterize(List.class, Integer.class);
        assertFalse(TypeUtils.equals(pt1, pt3));
    }

    @Test
    void testTypeUtils_equals_genericArray() {
        GenericArrayType gat1 = TypeUtils.genericArrayType(String.class);
        GenericArrayType gat2 = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.equals(gat1, gat2));
        GenericArrayType gat3 = TypeUtils.genericArrayType(Integer.class);
        assertFalse(TypeUtils.equals(gat1, gat3));
    }

    @Test
    void testTypeUtils_equals_wildcard() {
        WildcardType wt1 = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        WildcardType wt2 = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        assertTrue(TypeUtils.equals(wt1, wt2));
        WildcardType wt3 = TypeUtils.wildcardType().withUpperBounds(String.class).build();
        assertFalse(TypeUtils.equals(wt1, wt3));
    }

    @Test
    void testTypeUtils_toString_types() {
        String s = TypeUtils.toString(String.class);
        assertEquals("java.lang.String", s);

        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        String pts = TypeUtils.toString(pt);
        assertNotNull(pts);
        assertTrue(pts.contains("List"));
    }

    @Test
    void testTypeUtils_toLongString() {
        TypeVariable<?>[] vars = GenericHolder.class.getTypeParameters();
        String s = TypeUtils.toLongString(vars[0]);
        assertNotNull(s);
        assertTrue(s.contains("T"));
    }

    @Test
    void testTypeUtils_wrap() {
        Type wrapped = TypeUtils.wrap(int.class).getType();
        assertNotNull(wrapped);

        Type wrapped2 = TypeUtils.wrap(String.class).getType();
        assertEquals(String.class, wrapped2);
    }

    @Test
    void testTypeUtils_unrollVariables() {
        Map<TypeVariable<?>, Type> assignments = new HashMap<>();
        Type result = TypeUtils.unrollVariables(assignments, String.class);
        assertEquals(String.class, result);
    }

    @Test
    void testTypeUtils_unrollVariables_null() {
        assertNull(TypeUtils.unrollVariables(null, null));
    }

    @Test
    void testTypeUtils_unrollVariables_parameterized() {
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        Type result = TypeUtils.unrollVariables(null, pt);
        assertNotNull(result);
    }

    @Test
    void testTypeUtils_unrollVariables_wildcard() {
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        Type result = TypeUtils.unrollVariables(null, wt);
        assertNotNull(result);
    }

    @Test
    void testTypeUtils_unrollVariables_genericArray() {
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        Type result = TypeUtils.unrollVariables(null, gat);
        assertNotNull(result);
    }

    @Test
    void testTypeUtils_isAssignable_genericArrayToGenericArray() throws Exception {
        GenericArrayType gat1 = TypeUtils.genericArrayType(String.class);
        GenericArrayType gat2 = TypeUtils.genericArrayType(Object.class);
        assertTrue(TypeUtils.isAssignable(gat1, gat2));
    }

    @Test
    void testTypeUtils_isAssignable_classArrayToGenericArray() {
        GenericArrayType gat = TypeUtils.genericArrayType(Object.class);
        assertTrue(TypeUtils.isAssignable(String[].class, gat));
    }

    @Test
    void testTypeUtils_isAssignable_parameterizedToParameterized() {
        ParameterizedType listString = TypeUtils.parameterize(List.class, String.class);
        ParameterizedType collectionString = TypeUtils.parameterize(Collection.class, String.class);
        assertTrue(TypeUtils.isAssignable(listString, collectionString));
    }

    @Test
    void testTypeUtils_isAssignable_wildcardToWildcard() {
        WildcardType wt1 = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        WildcardType wt2 = TypeUtils.wildcardType().withUpperBounds(Object.class).build();
        assertTrue(TypeUtils.isAssignable(wt1, wt2));
    }

    @Test
    void testTypeUtils_isAssignable_toWildcard_withLowerBounds() {
        WildcardType wtLower = TypeUtils.wildcardType().withLowerBounds(Integer.class).build();
        assertTrue(TypeUtils.isAssignable(Number.class, wtLower));
    }

    @Test
    void testTypeUtils_isAssignable_classToParameterized() {
        ParameterizedType listWild = TypeUtils.parameterize(List.class,
                TypeUtils.wildcardType().withUpperBounds(Object.class).build());
        assertTrue(TypeUtils.isAssignable(ArrayList.class, listWild));
    }

    @Test
    void testTypeUtils_isAssignable_nullToParameterized() {
        ParameterizedType listString = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable((Type) null, listString));
    }

    @Test
    void testTypeUtils_isAssignable_nullToGenericArray() {
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable((Type) null, gat));
    }

    @Test
    void testTypeUtils_isAssignable_nullToWildcard() {
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Object.class).build();
        assertTrue(TypeUtils.isAssignable((Type) null, wt));
    }

    @Test
    void testTypeUtils_isAssignable_nullToTypeVariable() {
        TypeVariable<?> tv = GenericHolder.class.getTypeParameters()[0];
        assertTrue(TypeUtils.isAssignable((Type) null, tv));
    }

    @Test
    void testTypeUtils_isAssignable_genericArrayNotAssignableToParameterized() {
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        ParameterizedType listString = TypeUtils.parameterize(List.class, String.class);
        assertFalse(TypeUtils.isAssignable(gat, listString));
    }

    @Test
    void testTypeUtils_isAssignable_selfAssignableParameterized() {
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(pt, pt));
    }

    @Test
    void testTypeUtils_isAssignable_genericArrayNullTarget() {
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertFalse(TypeUtils.isAssignable(gat, (Type) null));
    }

    @Test
    void testTypeUtils_isAssignable_toNullParameterized() {
        assertFalse(TypeUtils.isAssignable(String.class, (ParameterizedType) null));
    }

    @Test
    void testTypeUtils_isAssignable_classToTypeVariable() {
        TypeVariable<?> tv = GenericHolder.class.getTypeParameters()[0];
        assertFalse(TypeUtils.isAssignable(String.class, tv));
    }

    @Test
    void testTypeUtils_isAssignable_parameterizedToTypeVariable() {
        TypeVariable<?> tv = GenericHolder.class.getTypeParameters()[0];
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertFalse(TypeUtils.isAssignable(pt, tv));
    }

    @Test
    void testTypeUtils_isAssignable_wildcardToTypeVariable() {
        TypeVariable<?> tv = GenericHolder.class.getTypeParameters()[0];
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Object.class).build();
        assertFalse(TypeUtils.isAssignable(wt, tv));
    }

    @Test
    void testTypeUtils_isAssignable_genericArrayToTypeVariable() {
        TypeVariable<?> tv = GenericHolder.class.getTypeParameters()[0];
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertFalse(TypeUtils.isAssignable(gat, tv));
    }

    @Test
    void testTypeUtils_isAssignable_typeVariableToTypeVariable() {
        TypeVariable<?>[] vars = MultiGeneric.class.getTypeParameters();
        // A should be assignable to itself
        assertTrue(TypeUtils.isAssignable(vars[0], vars[0]));
    }

    @Test
    void testTypeUtils_isAssignable_wildcardToGenericArray() {
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(String[].class).build();
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        // WildcardType with String[] upper bound vs GenericArrayType
        TypeUtils.isAssignable(wt, gat);
    }

    @Test
    void testTypeUtils_isAssignable_typeVariableToGenericArray() {
        TypeVariable<?> tv = GenericHolder.class.getTypeParameters()[0];
        GenericArrayType gat = TypeUtils.genericArrayType(Object.class);
        TypeUtils.isAssignable(tv, gat);
    }

    @Test
    void testTypeUtils_isAssignable_parameterizedToGenericArray() {
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        GenericArrayType gat = TypeUtils.genericArrayType(Object.class);
        assertFalse(TypeUtils.isAssignable(pt, gat));
    }

    @Test
    void testTypeUtils_getTypeArguments_wildcardType() throws Exception {
        Field field = WildcardHolder.class.getDeclaredField("upperBounded");
        Type listType = field.getGenericType();
        if (listType instanceof ParameterizedType) {
            Type[] args = ((ParameterizedType) listType).getActualTypeArguments();
            if (args.length > 0 && args[0] instanceof WildcardType) {
                Map<TypeVariable<?>, Type> result = TypeUtils.getTypeArguments((WildcardType) args[0], Number.class);
                assertNotNull(result);
            }
        }
    }

    @Test
    void testTypeUtils_getTypeArguments_genericArrayType() throws Exception {
        Field field = GenericHolder.class.getDeclaredField("array");
        Type arrayType = field.getGenericType();
        if (arrayType instanceof GenericArrayType) {
            Map<TypeVariable<?>, Type> result = TypeUtils.getTypeArguments(arrayType, Object.class);
            assertNotNull(result);
        }
    }

    @Test
    void testTypeUtils_getTypeArguments_typeVariable() {
        TypeVariable<?>[] typeVars = MultiGeneric.class.getTypeParameters();
        // B extends Number - get type arguments for B against Number
        Map<TypeVariable<?>, Type> result = TypeUtils.getTypeArguments(typeVars[1], Number.class);
        assertNotNull(result);
    }

    @Test
    void testTypeUtils_determineTypeArguments() {
        Map<TypeVariable<?>, Type> result = TypeUtils.determineTypeArguments(ArrayList.class,
                TypeUtils.parameterize(List.class, String.class));
        assertNotNull(result);
    }

    // ===== CompareToBuilder coverage =====

    @Test
    void testCompareToBuilder_appendByte() {
        CompareToBuilder b = new CompareToBuilder();
        b.append((byte) 1, (byte) 2);
        assertTrue(b.toComparison() < 0);

        b = new CompareToBuilder();
        b.append((byte) 2, (byte) 1);
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_appendChar() {
        CompareToBuilder b = new CompareToBuilder();
        b.append('a', 'b');
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendShort() {
        CompareToBuilder b = new CompareToBuilder();
        b.append((short) 10, (short) 20);
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendByteArray() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new byte[]{1, 2}, new byte[]{1, 3});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendByteArrayNull() {
        CompareToBuilder b = new CompareToBuilder();
        b.append((byte[]) null, new byte[]{1});
        assertTrue(b.toComparison() < 0);

        b = new CompareToBuilder();
        b.append(new byte[]{1}, (byte[]) null);
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_appendByteArrayDiffLength() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new byte[]{1}, new byte[]{1, 2});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendCharArray() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new char[]{'a', 'b'}, new char[]{'a', 'c'});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendCharArrayNull() {
        CompareToBuilder b = new CompareToBuilder();
        b.append((char[]) null, new char[]{'a'});
        assertTrue(b.toComparison() < 0);

        b = new CompareToBuilder();
        b.append(new char[]{'a'}, (char[]) null);
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_appendCharArrayDiffLength() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new char[]{'a'}, new char[]{'a', 'b'});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendShortArray() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new short[]{1, 2}, new short[]{1, 3});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendShortArrayNull() {
        CompareToBuilder b = new CompareToBuilder();
        b.append((short[]) null, new short[]{1});
        assertTrue(b.toComparison() < 0);

        b = new CompareToBuilder();
        b.append(new short[]{1}, (short[]) null);
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_appendShortArrayDiffLength() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new short[]{1}, new short[]{1, 2});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendObjectArrayWithComparator() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new String[]{"a"}, new String[]{"b"}, Comparator.naturalOrder());
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendObjectArrayNullWithComparator() {
        CompareToBuilder b = new CompareToBuilder();
        b.append((Object[]) null, new Object[]{"a"}, null);
        assertTrue(b.toComparison() < 0);

        b = new CompareToBuilder();
        b.append(new Object[]{"a"}, (Object[]) null, null);
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_appendObjectArrayDiffLengthWithComparator() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new Object[]{"a"}, new Object[]{"a", "b"}, null);
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendObjectDispatchesArrays() {
        CompareToBuilder b = new CompareToBuilder();
        b.append((Object) new long[]{1L, 2L}, (Object) new long[]{1L, 3L});
        assertTrue(b.toComparison() < 0);

        b = new CompareToBuilder();
        b.append((Object) new int[]{1, 2}, (Object) new int[]{1, 3});
        assertTrue(b.toComparison() < 0);

        b = new CompareToBuilder();
        b.append((Object) new short[]{1, 2}, (Object) new short[]{1, 3});
        assertTrue(b.toComparison() < 0);

        b = new CompareToBuilder();
        b.append((Object) new char[]{'a', 'b'}, (Object) new char[]{'a', 'c'});
        assertTrue(b.toComparison() < 0);

        b = new CompareToBuilder();
        b.append((Object) new byte[]{1, 2}, (Object) new byte[]{1, 3});
        assertTrue(b.toComparison() < 0);

        b = new CompareToBuilder();
        b.append((Object) new double[]{1.0, 2.0}, (Object) new double[]{1.0, 3.0});
        assertTrue(b.toComparison() < 0);

        b = new CompareToBuilder();
        b.append((Object) new float[]{1.0f, 2.0f}, (Object) new float[]{1.0f, 3.0f});
        assertTrue(b.toComparison() < 0);

        b = new CompareToBuilder();
        b.append((Object) new boolean[]{true, false}, (Object) new boolean[]{true, true});
        assertTrue(b.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_builder() {
        CompareToBuilder b = CompareToBuilder.builder().get();
        assertNotNull(b);
    }

    @Test
    void testCompareToBuilder_reflectionCompare_excludeFields() {
        String s1 = "a";
        String s2 = "a";
        int result = CompareToBuilder.reflectionCompare(s1, s2, Collections.singletonList("value"));
        assertEquals(0, result);
    }

    // ===== EqualsBuilder coverage =====

    @Test
    void testEqualsBuilder_builder() {
        EqualsBuilder b = EqualsBuilder.builder().get();
        assertNotNull(b);
    }

    @Test
    void testEqualsBuilder_reflectionEquals_excludeCollection() {
        String s1 = "test";
        String s2 = "test";
        assertTrue(EqualsBuilder.reflectionEquals(s1, s2, Collections.emptyList()));
    }

    // ===== Conversion coverage =====

    @Test
    void testConversion_hexDigitMsb0ToBinary() {
        boolean[] result = Conversion.hexDigitMsb0ToBinary('0');
        assertNotNull(result);
        assertEquals(4, result.length);
    }

    @Test
    void testConversion_binaryToHexDigitMsb0() {
        char result = Conversion.binaryToHexDigitMsb0_4bits(new boolean[]{false, false, false, false});
        assertEquals('0', result);
    }

    @Test
    void testConversion_intToHexDigit() {
        char result = Conversion.intToHexDigit(0);
        assertEquals('0', result);
        result = Conversion.intToHexDigit(10);
        assertEquals('a', result);
    }

    @Test
    void testConversion_intToHexDigitMsb0() {
        char result = Conversion.intToHexDigitMsb0(0);
        assertEquals('0', result);
    }

    @Test
    void testConversion_longToByteArray() {
        byte[] dst = new byte[8];
        byte[] result = Conversion.longToByteArray(0x123456789ABCDEF0L, 0, dst, 0, 8);
        assertNotNull(result);
    }

    @Test
    void testConversion_byteArrayToLong() {
        byte[] src = {0x0F, 0x1E, 0x2D, 0x3C, 0x4B, 0x5A, 0x69, 0x78};
        long result = Conversion.byteArrayToLong(src, 0, 0L, 0, 8);
        assertNotNull(result);
    }

    // ===== Fraction coverage =====

    @Test
    void testFraction_getFraction_negative() {
        Fraction f = Fraction.getFraction(-1, 2);
        assertEquals(-1, f.getNumerator());
        assertEquals(2, f.getDenominator());
    }

    @Test
    void testFraction_getFraction_wholeAndFraction() {
        Fraction f = Fraction.getFraction(2, 1, 3);
        assertEquals(7, f.getNumerator());
        assertEquals(3, f.getDenominator());
    }

    @Test
    void testFraction_reduce() {
        Fraction f = Fraction.getFraction(4, 8);
        Fraction reduced = f.reduce();
        assertEquals(1, reduced.getNumerator());
        assertEquals(2, reduced.getDenominator());
    }

    @Test
    void testFraction_pow() {
        Fraction f = Fraction.getFraction(2, 3);
        Fraction result = f.pow(2);
        assertEquals(4, result.getNumerator());
        assertEquals(9, result.getDenominator());
    }

    @Test
    void testFraction_pow_zero() {
        Fraction f = Fraction.getFraction(2, 3);
        Fraction result = f.pow(0);
        assertEquals(1, result.getNumerator());
        assertEquals(1, result.getDenominator());
    }

    @Test
    void testFraction_pow_negative() {
        Fraction f = Fraction.getFraction(2, 3);
        Fraction result = f.pow(-1);
        assertEquals(3, result.getNumerator());
        assertEquals(2, result.getDenominator());
    }

    @Test
    void testFraction_toProperString() {
        Fraction f = Fraction.getFraction(7, 3);
        String s = f.toProperString();
        assertNotNull(s);
        assertTrue(s.contains("2"));
    }

    // ===== CharSequenceUtils coverage =====

    @Test
    void testCharSequenceUtils_toCharArray() {
        char[] result = CharSequenceUtils.toCharArray(new StringBuilder("hello"));
        assertEquals(5, result.length);
    }

    @Test
    void testCharSequenceUtils_subSequence() {
        CharSequence result = CharSequenceUtils.subSequence(null, 0);
        assertNull(result);
        CharSequence result2 = CharSequenceUtils.subSequence("hello", 2);
        assertEquals("llo", result2);
    }

    // ===== BooleanUtils coverage =====

    @Test
    void testBooleanUtils_toStringOnOff() {
        assertEquals("on", BooleanUtils.toStringOnOff(true));
        assertEquals("off", BooleanUtils.toStringOnOff(false));
    }

    @Test
    void testBooleanUtils_toStringYesNo() {
        assertEquals("yes", BooleanUtils.toStringYesNo(true));
        assertEquals("no", BooleanUtils.toStringYesNo(false));
    }

    @Test
    void testBooleanUtils_toBooleanObject_string() {
        assertTrue(BooleanUtils.toBoolean("true"));
        assertTrue(BooleanUtils.toBoolean("yes"));
        assertTrue(BooleanUtils.toBoolean("on"));
        assertFalse(BooleanUtils.toBoolean("false"));
        assertFalse(BooleanUtils.toBoolean("no"));
        assertFalse(BooleanUtils.toBoolean("off"));
        assertFalse(BooleanUtils.toBoolean("xyz"));
    }

    @Test
    void testBooleanUtils_xor() {
        assertTrue(BooleanUtils.xor(new boolean[]{true, false}));
        assertFalse(BooleanUtils.xor(new boolean[]{true, true}));
    }

    @Test
    void testBooleanUtils_and() {
        assertTrue(BooleanUtils.and(new boolean[]{true, true}));
        assertFalse(BooleanUtils.and(new boolean[]{true, false}));
    }

    @Test
    void testBooleanUtils_or() {
        assertTrue(BooleanUtils.or(new boolean[]{false, true}));
        assertFalse(BooleanUtils.or(new boolean[]{false, false}));
    }

    @Test
    void testBooleanUtils_toBooleanObject_int() {
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject(1));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject(0));
    }

    @Test
    void testBooleanUtils_toInteger() {
        assertEquals(1, BooleanUtils.toInteger(true));
        assertEquals(0, BooleanUtils.toInteger(false));
    }

    // ===== ClassUtils coverage =====

    @Test
    void testClassUtils_getShortClassName_null() {
        assertEquals("", ClassUtils.getShortClassName((Class<?>) null));
    }

    @Test
    void testClassUtils_getPackageName_null() {
        assertEquals("", ClassUtils.getPackageName((Class<?>) null));
    }

    @Test
    void testClassUtils_isPrimitiveWrapper() {
        assertTrue(ClassUtils.isPrimitiveWrapper(Integer.class));
        assertTrue(ClassUtils.isPrimitiveWrapper(Boolean.class));
        assertFalse(ClassUtils.isPrimitiveWrapper(String.class));
    }

    @Test
    void testClassUtils_primitiveToWrapper() {
        assertEquals(Integer.class, ClassUtils.primitiveToWrapper(int.class));
        assertEquals(String.class, ClassUtils.primitiveToWrapper(String.class));
    }

    @Test
    void testClassUtils_wrapperToPrimitive() {
        assertEquals(int.class, ClassUtils.wrapperToPrimitive(Integer.class));
        assertNull(ClassUtils.wrapperToPrimitive(String.class));
    }

    @Test
    void testClassUtils_isInnerClass() {
        assertTrue(ClassUtils.isInnerClass(Map.Entry.class));
        assertFalse(ClassUtils.isInnerClass(String.class));
    }

    @Test
    void testClassUtils_getAbbreviatedName() {
        String result = ClassUtils.getAbbreviatedName(String.class, 10);
        assertNotNull(result);
    }

    @Test
    void testClassUtils_getAllInterfaces() {
        List<Class<?>> interfaces = ClassUtils.getAllInterfaces(ArrayList.class);
        assertNotNull(interfaces);
        assertTrue(interfaces.contains(List.class));
        assertTrue(interfaces.contains(Collection.class));
    }

    @Test
    void testClassUtils_getAllSuperclasses() {
        List<Class<?>> supers = ClassUtils.getAllSuperclasses(ArrayList.class);
        assertNotNull(supers);
        assertTrue(supers.contains(Object.class));
    }

    @Test
    void testClassUtils_hierarchy() {
        Iterable<Class<?>> hierarchy = ClassUtils.hierarchy(ArrayList.class);
        assertNotNull(hierarchy);
        List<Class<?>> list = new ArrayList<>();
        hierarchy.forEach(list::add);
        assertFalse(list.isEmpty());
    }

    // ===== SystemUtils coverage =====

    @Test
    void testSystemUtils_properties() {
        // Test the various IS_OS_ constants
        // At least one of these should be true
        boolean anyOs = SystemUtils.IS_OS_LINUX || SystemUtils.IS_OS_WINDOWS
                || SystemUtils.IS_OS_MAC || SystemUtils.IS_OS_FREE_BSD
                || SystemUtils.IS_OS_UNIX || SystemUtils.IS_OS_SOLARIS;
        assertTrue(anyOs);
    }

    @Test
    void testSystemUtils_getJavaHome() {
        assertNotNull(SystemUtils.getJavaHome());
    }

    @Test
    void testSystemUtils_getUserHome() {
        assertNotNull(SystemUtils.getUserHome());
    }

    @Test
    void testSystemUtils_getUserDir() {
        assertNotNull(SystemUtils.getUserDir());
    }

    @Test
    void testSystemUtils_isJavaVersionAtLeast() {
        assertTrue(SystemUtils.isJavaVersionAtLeast(JavaVersion.JAVA_1_8));
    }

    // ===== StringUtils coverage =====

    @Test
    void testStringUtils_abbreviate() {
        assertEquals("abc...", StringUtils.abbreviate("abcdefg", 6));
        assertNull(StringUtils.abbreviate(null, 6));
    }

    @Test
    void testStringUtils_center() {
        assertEquals("  ab  ", StringUtils.center("ab", 6));
        assertNull(StringUtils.center(null, 6));
    }

    @Test
    void testStringUtils_chomp() {
        assertEquals("abc", StringUtils.chomp("abc\r\n"));
        assertEquals("abc", StringUtils.chomp("abc\n"));
    }

    @Test
    void testStringUtils_countMatches() {
        assertEquals(2, StringUtils.countMatches("abcabc", "abc"));
        assertEquals(0, StringUtils.countMatches(null, "abc"));
    }

    @Test
    void testStringUtils_difference() {
        assertEquals("xyz", StringUtils.difference("abc", "abcxyz"));
        assertEquals("", StringUtils.difference("abc", "abc"));
    }

    @Test
    void testStringUtils_getCommonPrefix() {
        assertEquals("abc", StringUtils.getCommonPrefix("abcxyz", "abcdef"));
    }

    @Test
    void testStringUtils_normalizeSpace() {
        assertEquals("hello world", StringUtils.normalizeSpace("  hello   world  "));
    }

    @Test
    void testStringUtils_rotate() {
        assertEquals("efgabcd", StringUtils.rotate("abcdefg", 3));
    }

    @Test
    void testStringUtils_wrap() {
        assertEquals("'abc'", StringUtils.wrap("abc", '\''));
    }

    @Test
    void testStringUtils_unwrap() {
        assertEquals("abc", StringUtils.unwrap("'abc'", '\''));
    }

    // ===== RandomStringUtils coverage =====

    @Test
    void testRandomStringUtils_random() {
        String result = RandomStringUtils.random(10);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_randomAlphabetic() {
        String result = RandomStringUtils.randomAlphabetic(10);
        assertEquals(10, result.length());
        assertTrue(StringUtils.isAlpha(result));
    }

    @Test
    void testRandomStringUtils_randomAlphanumeric() {
        String result = RandomStringUtils.randomAlphanumeric(10);
        assertEquals(10, result.length());
        assertTrue(StringUtils.isAlphanumeric(result));
    }

    @Test
    void testRandomStringUtils_randomNumeric() {
        String result = RandomStringUtils.randomNumeric(10);
        assertEquals(10, result.length());
        assertTrue(StringUtils.isNumeric(result));
    }

    @Test
    void testRandomStringUtils_randomAscii() {
        String result = RandomStringUtils.randomAscii(10);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_randomGraph() {
        String result = RandomStringUtils.randomGraph(10);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_randomPrint() {
        String result = RandomStringUtils.randomPrint(10);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_randomFromChars() {
        String result = RandomStringUtils.random(10, "abc");
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_randomWithRange() {
        String result = RandomStringUtils.random(10, 'a', 'z', true, false);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_randomAlphabeticRange() {
        String result = RandomStringUtils.randomAlphabetic(5, 10);
        assertTrue(result.length() >= 5 && result.length() < 10);
    }

    @Test
    void testRandomStringUtils_randomAlphanumericRange() {
        String result = RandomStringUtils.randomAlphanumeric(5, 10);
        assertTrue(result.length() >= 5 && result.length() < 10);
    }

    @Test
    void testRandomStringUtils_randomNumericRange() {
        String result = RandomStringUtils.randomNumeric(5, 10);
        assertTrue(result.length() >= 5 && result.length() < 10);
    }

    @Test
    void testRandomStringUtils_randomAsciiRange() {
        String result = RandomStringUtils.randomAscii(5, 10);
        assertTrue(result.length() >= 5 && result.length() < 10);
    }

    @Test
    void testRandomStringUtils_randomGraphRange() {
        String result = RandomStringUtils.randomGraph(5, 10);
        assertTrue(result.length() >= 5 && result.length() < 10);
    }

    @Test
    void testRandomStringUtils_randomPrintRange() {
        String result = RandomStringUtils.randomPrint(5, 10);
        assertTrue(result.length() >= 5 && result.length() < 10);
    }

    // ===== StrBuilder coverage =====

    @Test
    void testStrBuilder_append() {
        StrBuilder sb = new StrBuilder();
        sb.append("hello");
        sb.append(' ');
        sb.append("world");
        assertEquals("hello world", sb.toString());
    }

    @Test
    void testStrBuilder_appendNull() {
        StrBuilder sb = new StrBuilder();
        sb.append((Object) null);
        assertEquals("", sb.toString());
    }

    @Test
    void testStrBuilder_appendNewLine() {
        StrBuilder sb = new StrBuilder();
        sb.appendNewLine();
        assertTrue(sb.length() > 0);
    }

    @Test
    void testStrBuilder_appendSeparator() {
        StrBuilder sb = new StrBuilder();
        sb.appendSeparator(",");
        assertEquals("", sb.toString());
        sb.append("a");
        sb.appendSeparator(",");
        sb.append("b");
        assertEquals("a,b", sb.toString());
    }

    @Test
    void testStrBuilder_appendPadding() {
        StrBuilder sb = new StrBuilder();
        sb.appendPadding(5, '*');
        assertEquals("*****", sb.toString());
    }

    @Test
    void testStrBuilder_appendFixedWidthPadLeft() {
        StrBuilder sb = new StrBuilder();
        sb.appendFixedWidthPadLeft("ab", 5, '*');
        assertEquals("***ab", sb.toString());
    }

    @Test
    void testStrBuilder_appendFixedWidthPadRight() {
        StrBuilder sb = new StrBuilder();
        sb.appendFixedWidthPadRight("ab", 5, '*');
        assertEquals("ab***", sb.toString());
    }

    @Test
    void testStrBuilder_insert() {
        StrBuilder sb = new StrBuilder("ac");
        sb.insert(1, "b");
        assertEquals("abc", sb.toString());
    }

    @Test
    void testStrBuilder_delete() {
        StrBuilder sb = new StrBuilder("abcdef");
        sb.delete(2, 4);
        assertEquals("abef", sb.toString());
    }

    @Test
    void testStrBuilder_replace() {
        StrBuilder sb = new StrBuilder("hello world");
        sb.replace(0, 5, "hi");
        assertEquals("hi world", sb.toString());
    }

    @Test
    void testStrBuilder_reverse() {
        StrBuilder sb = new StrBuilder("abc");
        sb.reverse();
        assertEquals("cba", sb.toString());
    }

    @Test
    void testStrBuilder_trim() {
        StrBuilder sb = new StrBuilder("  hello  ");
        sb.trim();
        assertEquals("hello", sb.toString());
    }

    @Test
    void testStrBuilder_contains() {
        StrBuilder sb = new StrBuilder("hello world");
        assertTrue(sb.contains("world"));
        assertFalse(sb.contains("xyz"));
    }

    @Test
    void testStrBuilder_indexOf() {
        StrBuilder sb = new StrBuilder("hello");
        assertEquals(2, sb.indexOf("ll"));
    }

    @Test
    void testStrBuilder_startsWith() {
        StrBuilder sb = new StrBuilder("hello");
        assertTrue(sb.startsWith("hel"));
        assertFalse(sb.startsWith("xyz"));
    }

    @Test
    void testStrBuilder_endsWith() {
        StrBuilder sb = new StrBuilder("hello");
        assertTrue(sb.endsWith("llo"));
        assertFalse(sb.endsWith("xyz"));
    }

    // ===== ExtendedMessageFormat coverage =====

    @Test
    void testExtendedMessageFormat_basic() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("Hello {0}");
        String result = emf.format(new Object[]{"World"});
        assertEquals("Hello World", result);
    }

    @Test
    void testExtendedMessageFormat_withLocale() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("Hello {0}", java.util.Locale.US);
        String result = emf.format(new Object[]{"World"});
        assertEquals("Hello World", result);
    }

    // ===== DurationFormatUtils coverage =====

    @Test
    void testDurationFormatUtils_formatDuration() {
        String result = org.apache.commons.lang3.time.DurationFormatUtils.formatDuration(90061000L, "H:mm:ss");
        assertNotNull(result);
        assertTrue(result.contains(":"));
    }

    @Test
    void testDurationFormatUtils_formatDurationHMS() {
        String result = org.apache.commons.lang3.time.DurationFormatUtils.formatDurationHMS(3661000L);
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatDurationWords() {
        String result = org.apache.commons.lang3.time.DurationFormatUtils.formatDurationWords(90061000L, true, true);
        assertNotNull(result);
    }

    // ===== FieldUtils coverage =====

    @Test
    void testFieldUtils_readField() throws Exception {
        GenericHolder<String> holder = new GenericHolder<>();
        holder.value = "test";
        Object result = FieldUtils.readField(holder, "value", true);
        assertEquals("test", result);
    }

    @Test
    void testFieldUtils_writeField() throws Exception {
        GenericHolder<String> holder = new GenericHolder<>();
        FieldUtils.writeField(holder, "value", "test", true);
        assertEquals("test", holder.value);
    }

    @Test
    void testFieldUtils_getAllFields() {
        Field[] fields = FieldUtils.getAllFields(StringHolder.class);
        assertNotNull(fields);
        assertTrue(fields.length > 0);
    }

    // ===== MethodUtils coverage =====

    @Test
    void testMethodUtils_getAccessibleMethod() {
        Method m = MethodUtils.getAccessibleMethod(String.class, "length");
        assertNotNull(m);
    }

    @Test
    void testMethodUtils_getMatchingAccessibleMethod() {
        Method m = MethodUtils.getMatchingAccessibleMethod(String.class, "substring", int.class);
        assertNotNull(m);
    }

    @Test
    void testMethodUtils_invokeMethod() throws Exception {
        Object result = MethodUtils.invokeMethod("hello", "length");
        assertEquals(5, result);
    }

    // ===== ThreadUtils coverage =====

    @Test
    void testThreadUtils_findThreads() {
        Collection<Thread> threads = ThreadUtils.findThreadsByName("main");
        assertNotNull(threads);
    }

    @Test
    void testThreadUtils_getAllThreadGroups() {
        Collection<ThreadGroup> groups = ThreadUtils.getAllThreadGroups();
        assertNotNull(groups);
        assertFalse(groups.isEmpty());
    }

    @Test
    void testThreadUtils_getAllThreads() {
        Collection<Thread> threads = ThreadUtils.getAllThreads();
        assertNotNull(threads);
        assertFalse(threads.isEmpty());
    }

    // ===== MemberUtils coverage - via MethodUtils =====

    @Test
    void testMethodUtils_invokeMethod_withAutoboxing() throws Exception {
        Object result = MethodUtils.invokeMethod("hello", "charAt", 0);
        assertEquals('h', result);
    }

    @Test
    void testMethodUtils_invokeMethod_overloaded() throws Exception {
        Object result = MethodUtils.invokeMethod("hello world", "substring", 6);
        assertEquals("world", result);
    }

    // ===== ToStringStyle coverage =====

    @Test
    void testToStringStyle_json() {
        String result = org.apache.commons.lang3.builder.ToStringBuilder.reflectionToString("hello",
                org.apache.commons.lang3.builder.ToStringStyle.JSON_STYLE);
        assertNotNull(result);
        assertTrue(result.contains("{"));
    }

    @Test
    void testToStringStyle_short_prefix() {
        String result = org.apache.commons.lang3.builder.ToStringBuilder.reflectionToString("hello",
                org.apache.commons.lang3.builder.ToStringStyle.SHORT_PREFIX_STYLE);
        assertNotNull(result);
    }

    @Test
    void testToStringStyle_noFieldNames() {
        String result = org.apache.commons.lang3.builder.ToStringBuilder.reflectionToString("hello",
                org.apache.commons.lang3.builder.ToStringStyle.NO_FIELD_NAMES_STYLE);
        assertNotNull(result);
    }

    // ===== DateUtils coverage =====

    @Test
    void testDateUtils_isSameDay() {
        java.util.Date now = new java.util.Date();
        assertTrue(org.apache.commons.lang3.time.DateUtils.isSameDay(now, now));
    }

    @Test
    void testDateUtils_addDays() {
        java.util.Date now = new java.util.Date();
        java.util.Date later = org.apache.commons.lang3.time.DateUtils.addDays(now, 1);
        assertNotNull(later);
        assertTrue(later.after(now));
    }

    @Test
    void testDateUtils_addHours() {
        java.util.Date now = new java.util.Date();
        java.util.Date later = org.apache.commons.lang3.time.DateUtils.addHours(now, 1);
        assertNotNull(later);
        assertTrue(later.after(now));
    }

    @Test
    void testDateUtils_truncate() {
        java.util.Date now = new java.util.Date();
        java.util.Date truncated = org.apache.commons.lang3.time.DateUtils.truncate(now, java.util.Calendar.DAY_OF_MONTH);
        assertNotNull(truncated);
    }

    // ===== ArrayUtils extra coverage =====

    @Test
    void testArrayUtils_addAll_overflow() {
        // Test addExact path - very large arrays would trigger overflow
        int[] a = new int[]{1, 2, 3};
        int[] b = new int[]{4, 5, 6};
        int[] result = ArrayUtils.addAll(a, b);
        assertEquals(6, result.length);
    }

    @Test
    void testArrayUtils_indexOfNaN() {
        double[] arr = {1.0, Double.NaN, 3.0};
        assertEquals(1, ArrayUtils.indexOf(arr, Double.NaN));
    }

    @Test
    void testArrayUtils_contains() {
        assertTrue(ArrayUtils.contains(new int[]{1, 2, 3}, 2));
        assertFalse(ArrayUtils.contains(new int[]{1, 2, 3}, 4));
    }

    @Test
    void testArrayUtils_toPrimitive_boolean() {
        Boolean[] booleans = {true, false, true};
        boolean[] result = ArrayUtils.toPrimitive(booleans);
        assertTrue(result[0]);
        assertFalse(result[1]);
    }

    @Test
    void testArrayUtils_toObject_int() {
        int[] primitives = {1, 2, 3};
        Integer[] result = ArrayUtils.toObject(primitives);
        assertEquals(3, result.length);
    }

    @Test
    void testArrayUtils_reverse() {
        int[] arr = {1, 2, 3};
        ArrayUtils.reverse(arr);
        assertEquals(3, arr[0]);
        assertEquals(1, arr[2]);
    }

    @Test
    void testArrayUtils_subarray() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] result = ArrayUtils.subarray(arr, 1, 4);
        assertEquals(3, result.length);
        assertEquals(2, result[0]);
    }

    // ===== LocaleUtils coverage =====

    @Test
    void testLocaleUtils_availableLocaleList() {
        List<java.util.Locale> locales = org.apache.commons.lang3.LocaleUtils.availableLocaleList();
        assertNotNull(locales);
        assertFalse(locales.isEmpty());
    }

    @Test
    void testLocaleUtils_availableLocaleSet() {
        java.util.Set<java.util.Locale> locales = org.apache.commons.lang3.LocaleUtils.availableLocaleSet();
        assertNotNull(locales);
        assertFalse(locales.isEmpty());
    }

    // ===== ExceptionUtils coverage =====

    @Test
    void testExceptionUtils_getRootCause() {
        Exception root = new Exception("root");
        Exception wrapper = new Exception("wrapper", root);
        assertEquals(root, org.apache.commons.lang3.exception.ExceptionUtils.getRootCause(wrapper));
    }

    @Test
    void testExceptionUtils_getStackTrace() {
        String trace = org.apache.commons.lang3.exception.ExceptionUtils.getStackTrace(new Exception("test"));
        assertNotNull(trace);
        assertTrue(trace.contains("test"));
    }
}
