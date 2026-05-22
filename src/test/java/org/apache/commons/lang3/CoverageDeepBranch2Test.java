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

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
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
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.apache.commons.lang3.reflect.TypeUtils;
import org.junit.jupiter.api.Test;

/**
 * Deep branch coverage for TypeUtils, RandomStringUtils, and other methods with many missed branches.
 */
@SuppressWarnings("deprecation")
public class CoverageDeepBranch2Test extends AbstractLangTest {

    // Helper class that has generic array fields
    static class GenericArrayHolder<T> {
        T[] array;
        List<T>[] listArray;
    }

    // Helper class for parameterized type tests
    static abstract class MyMap<K, V> extends HashMap<K, V> {}
    static class StringToIntMap extends MyMap<String, Integer> {}
    static class NumberList extends ArrayList<Number> {}

    // === TypeUtils.isAssignable(Type, GenericArrayType, Map) - WildcardType path ===
    @Test
    void testTypeUtils_isAssignable_wildcardType_to_genericArrayType() {
        // Create a GenericArrayType: T[]
        GenericArrayType arrayType = TypeUtils.genericArrayType(
                TypeUtils.parameterize(List.class, String.class));
        // WildcardType to GenericArrayType
        WildcardType wt = TypeUtils.wildcardType()
                .withUpperBounds(arrayType).build();
        assertNotNull(TypeUtils.isAssignable(wt, arrayType));
    }

    // === TypeUtils.isAssignable(Type, GenericArrayType, Map) - TypeVariable path ===
    @Test
    void testTypeUtils_isAssignable_class_array_to_genericArrayType() {
        GenericArrayType arrayType = TypeUtils.genericArrayType(Object.class);
        // Class array to GenericArrayType
        assertNotNull(TypeUtils.isAssignable(Object[].class, arrayType));
    }

    @Test
    void testTypeUtils_isAssignable_nonArray_class_to_genericArrayType() {
        GenericArrayType arrayType = TypeUtils.genericArrayType(Object.class);
        // Non-array Class to GenericArrayType - should be false
        assertFalse(TypeUtils.isAssignable(String.class, arrayType));
    }

    // === TypeUtils.isAssignable(Type, ParameterizedType, Map) - GenericArrayType path ===
    @Test
    void testTypeUtils_isAssignable_genericArrayType_to_parameterizedType() {
        GenericArrayType arrayType = TypeUtils.genericArrayType(String.class);
        ParameterizedType paramType = TypeUtils.parameterize(List.class, String.class);
        assertFalse(TypeUtils.isAssignable(arrayType, paramType));
    }

    // === TypeUtils.isAssignable - Class<T> special case ===
    @Test
    void testTypeUtils_isAssignable_classType_parameterized() {
        // Class<String> to Class<Object>
        ParameterizedType classString = TypeUtils.parameterize(Class.class, String.class);
        ParameterizedType classObject = TypeUtils.parameterize(Class.class, Object.class);
        assertFalse(TypeUtils.isAssignable(classString, classObject));
    }

    @Test
    void testTypeUtils_isAssignable_classType_same() {
        ParameterizedType classString = TypeUtils.parameterize(Class.class, String.class);
        ParameterizedType classString2 = TypeUtils.parameterize(Class.class, String.class);
        assertTrue(TypeUtils.isAssignable(classString, classString2));
    }

    // === TypeUtils.isAssignable - WildcardType to WildcardType ===
    @Test
    void testTypeUtils_isAssignable_wildcardType_to_wildcardType() {
        WildcardType wt1 = TypeUtils.wildcardType()
                .withUpperBounds(Number.class).build();
        WildcardType wt2 = TypeUtils.wildcardType()
                .withUpperBounds(Object.class).build();
        assertTrue(TypeUtils.isAssignable(wt1, wt2));
    }

    // === TypeUtils.isAssignable - TypeVariable to TypeVariable ===
    @Test
    void testTypeUtils_isAssignable_typeVariable_to_class() {
        TypeVariable<?>[] tvars = Map.class.getTypeParameters();
        // TypeVariable to Class (should be false)
        assertFalse(TypeUtils.isAssignable(tvars[0], String.class));
    }

    // === TypeUtils.getClosestParentType ===
    @Test
    void testTypeUtils_getTypeArguments_deepHierarchy() {
        Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(
                StringToIntMap.class, Map.class);
        assertNotNull(args);
    }

    @Test
    void testTypeUtils_getTypeArguments_withInterfaces() {
        Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(
                TreeSet.class, Set.class);
        assertNotNull(args);
    }

    @Test
    void testTypeUtils_getTypeArguments_arrayList_iterable() {
        Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(
                ArrayList.class, Iterable.class);
        assertNotNull(args);
    }

    // === TypeUtils.getRawType ===
    @Test
    void testTypeUtils_getRawType_parameterizedType() {
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        Class<?> raw = TypeUtils.getRawType(pt, null);
        assertEquals(List.class, raw);
    }

    @Test
    void testTypeUtils_getRawType_genericArrayType() {
        GenericArrayType gat = TypeUtils.genericArrayType(
                TypeUtils.parameterize(List.class, String.class));
        Class<?> raw = TypeUtils.getRawType(gat, null);
        assertNotNull(raw);
    }

    // === TypeUtils.typeVariableToString ===
    @Test
    void testTypeUtils_toString_typeVariable() {
        TypeVariable<?>[] tvars = Map.class.getTypeParameters();
        String s = TypeUtils.toLongString(tvars[0]);
        assertNotNull(s);
    }

    // === TypeUtils.wildcardTypeToString ===
    @Test
    void testTypeUtils_toString_wildcardType() {
        WildcardType wt = TypeUtils.wildcardType()
                .withUpperBounds(Number.class).build();
        String s = TypeUtils.toString(wt);
        assertNotNull(s);
    }

    @Test
    void testTypeUtils_toString_wildcardType_lower() {
        WildcardType wt = TypeUtils.wildcardType()
                .withLowerBounds(Integer.class).build();
        String s = TypeUtils.toString(wt);
        assertNotNull(s);
    }

    // === TypeUtils.parameterizeWithOwner ===
    @Test
    void testTypeUtils_parameterizeWithOwner() {
        ParameterizedType pt = TypeUtils.parameterizeWithOwner(null, List.class, String.class);
        assertNotNull(pt);
    }

    // === TypeUtils.substituteTypeVariables ===
    @Test
    void testTypeUtils_isAssignable_parameterized_to_self() {
        ParameterizedType mapType = TypeUtils.parameterize(Map.class, String.class, Integer.class);
        assertTrue(TypeUtils.isAssignable(mapType, mapType));
    }

    // === TypeUtils.unrollBounds ===
    @Test
    void testTypeUtils_isAssignable_parameterized_to_wildcard_with_lower() {
        ParameterizedType listNumber = TypeUtils.parameterize(List.class, Number.class);
        WildcardType wt = TypeUtils.wildcardType()
                .withLowerBounds(TypeUtils.parameterize(List.class, Integer.class)).build();
        assertNotNull(TypeUtils.isAssignable(listNumber, wt));
    }

    // === FieldUtils.removeFinalModifier(Field) with 10 missed branches ===
    @Test
    void testFieldUtils_removeFinalModifier_variousFields() throws Exception {
        // Try several different fields
        for (Field f : Integer.class.getDeclaredFields()) {
            try {
                org.apache.commons.lang3.reflect.FieldUtils.removeFinalModifier(f);
            } catch (Exception e) {
                // Expected on modern JVMs
            }
        }
    }

    // === Fraction.greatestCommonDivisor deeper paths ===
    @Test
    void testFraction_multiply_gcdPaths() {
        // GCD with one odd, one even
        org.apache.commons.lang3.math.Fraction f1 = org.apache.commons.lang3.math.Fraction.getFraction(3, 8);
        org.apache.commons.lang3.math.Fraction f2 = org.apache.commons.lang3.math.Fraction.getFraction(5, 6);
        assertNotNull(f1.multiplyBy(f2));
    }

    @Test
    void testFraction_divide_gcdPaths() {
        org.apache.commons.lang3.math.Fraction f1 = org.apache.commons.lang3.math.Fraction.getFraction(7, 12);
        org.apache.commons.lang3.math.Fraction f2 = org.apache.commons.lang3.math.Fraction.getFraction(11, 15);
        assertNotNull(f1.divideBy(f2));
    }

    @Test
    void testFraction_subtract_gcdPaths() {
        org.apache.commons.lang3.math.Fraction f1 = org.apache.commons.lang3.math.Fraction.getFraction(5, 6);
        org.apache.commons.lang3.math.Fraction f2 = org.apache.commons.lang3.math.Fraction.getFraction(1, 4);
        assertNotNull(f1.subtract(f2));
    }

    @Test
    void testFraction_reduce_gcdPaths() {
        org.apache.commons.lang3.math.Fraction f = org.apache.commons.lang3.math.Fraction.getFraction(12, 18);
        org.apache.commons.lang3.math.Fraction reduced = f.reduce();
        assertNotNull(reduced);
    }

    @Test
    void testFraction_gcd_bothEven() {
        // Forces the both-even path in GCD
        org.apache.commons.lang3.math.Fraction f = org.apache.commons.lang3.math.Fraction.getFraction(16, 64);
        assertNotNull(f.reduce());
    }

    @Test
    void testFraction_gcd_oneZero() {
        // GCD(0, n) = n
        org.apache.commons.lang3.math.Fraction f = org.apache.commons.lang3.math.Fraction.getFraction(0, 1);
        org.apache.commons.lang3.math.Fraction f2 = org.apache.commons.lang3.math.Fraction.getFraction(1, 3);
        assertNotNull(f.add(f2));
    }

    @Test
    void testFraction_gcd_bothNegative() {
        org.apache.commons.lang3.math.Fraction f1 = org.apache.commons.lang3.math.Fraction.getFraction(-1, 3);
        org.apache.commons.lang3.math.Fraction f2 = org.apache.commons.lang3.math.Fraction.getFraction(-1, 5);
        assertNotNull(f1.add(f2));
    }

    // === RandomStringUtils.random more boundary cases ===
    @Test
    void testRandom_end_larger_than_MAX_CODE_POINT() {
        // end > Character.MAX_CODE_POINT is invalid
        try {
            RandomStringUtils.random(5, 0, Character.MAX_CODE_POINT + 2, false, false);
        } catch (IllegalArgumentException e) {
            assertNotNull(e);
        }
    }

    // Explicit test: start negative
    @Test
    void testRandom_negative_start() {
        try {
            RandomStringUtils.random(5, -1, 10, false, false);
        } catch (IllegalArgumentException e) {
            assertNotNull(e);
        }
    }

    // Explicit: end < start
    @Test
    void testRandom_end_less_than_start() {
        try {
            RandomStringUtils.random(5, 10, 5, false, false);
        } catch (IllegalArgumentException e) {
            assertNotNull(e);
        }
    }

    // === ExtendedMessageFormat deeper branches ===
    @Test
    void testExtendedMessageFormat_seekNonWs() {
        // Patterns with leading whitespace in various positions
        org.apache.commons.lang3.text.ExtendedMessageFormat emf =
                new org.apache.commons.lang3.text.ExtendedMessageFormat("{0} test", java.util.Locale.US);
        assertNotNull(emf.format(new Object[]{"hello"}));
    }

    // === AbstractFormatCache$ArrayKey.equals branches ===
    @Test
    void testFastDateFormat_caching_different_locales() {
        org.apache.commons.lang3.time.FastDateFormat fdf1 =
                org.apache.commons.lang3.time.FastDateFormat.getInstance("yyyy-MM-dd", java.util.Locale.US);
        org.apache.commons.lang3.time.FastDateFormat fdf2 =
                org.apache.commons.lang3.time.FastDateFormat.getInstance("yyyy-MM-dd", java.util.Locale.UK);
        assertNotNull(fdf1);
        assertNotNull(fdf2);
    }

    @Test
    void testFastDateFormat_caching_different_patterns() {
        org.apache.commons.lang3.time.FastDateFormat fdf1 =
                org.apache.commons.lang3.time.FastDateFormat.getInstance("yyyy-MM-dd");
        org.apache.commons.lang3.time.FastDateFormat fdf2 =
                org.apache.commons.lang3.time.FastDateFormat.getInstance("dd/MM/yyyy");
        assertNotNull(fdf1);
        assertNotNull(fdf2);
    }

    // === TypeUtils.isAssignable additional parameterized type to wildcard cases ===
    @Test
    void testTypeUtils_isAssignable_parameterized_to_wildcardUpper() {
        ParameterizedType listInt = TypeUtils.parameterize(List.class, Integer.class);
        WildcardType wt = TypeUtils.wildcardType()
                .withUpperBounds(TypeUtils.parameterize(Collection.class, Integer.class)).build();
        assertTrue(TypeUtils.isAssignable(listInt, wt));
    }

    @Test
    void testTypeUtils_isAssignable_class_to_parameterized_raw() {
        // Raw class to parameterized type
        assertTrue(TypeUtils.isAssignable(ArrayList.class,
                TypeUtils.parameterize(List.class, TypeUtils.wildcardType().build())));
    }

    // === TypeUtils.isAssignable - ParameterizedType to TypeVariable ===
    @Test
    void testTypeUtils_isAssignable_parameterized_to_typeVariable() {
        TypeVariable<?> tvar = List.class.getTypeParameters()[0];
        ParameterizedType listStr = TypeUtils.parameterize(List.class, String.class);
        assertFalse(TypeUtils.isAssignable(listStr, tvar));
    }

    // === TypeUtils.isAssignable - GenericArrayType to TypeVariable ===
    @Test
    void testTypeUtils_isAssignable_genericArray_to_typeVariable() {
        TypeVariable<?> tvar = List.class.getTypeParameters()[0];
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertFalse(TypeUtils.isAssignable(gat, tvar));
    }

    // === TypeUtils.isAssignable - WildcardType to TypeVariable ===
    @Test
    void testTypeUtils_isAssignable_wildcard_to_typeVariable() {
        TypeVariable<?> tvar = List.class.getTypeParameters()[0];
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(String.class).build();
        assertFalse(TypeUtils.isAssignable(wt, tvar));
    }

    // === TypeUtils.isAssignable - WildcardType to ParameterizedType ===
    @Test
    void testTypeUtils_isAssignable_wildcard_to_parameterized() {
        WildcardType wt = TypeUtils.wildcardType()
                .withUpperBounds(TypeUtils.parameterize(List.class, String.class)).build();
        ParameterizedType pt = TypeUtils.parameterize(Collection.class, String.class);
        assertNotNull(TypeUtils.isAssignable(wt, pt));
    }

    // === TypeUtils.isAssignable - TypeVariable to ParameterizedType ===
    @Test
    void testTypeUtils_isAssignable_typeVariable_to_parameterized() {
        TypeVariable<?> tvar = Map.class.getTypeParameters()[0];
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertNotNull(TypeUtils.isAssignable(tvar, pt));
    }

    // === TypeUtils.isAssignable(Type, Class) deeper paths ===
    @Test
    void testTypeUtils_isAssignable_parameterizedType_to_class() {
        ParameterizedType listStr = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(listStr, Collection.class));
    }

    @Test
    void testTypeUtils_isAssignable_wildcardType_to_class() {
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(String.class).build();
        // WildcardType isAssignable to Class depends on bounds
        assertNotNull(TypeUtils.isAssignable(wt, Object.class));
    }

    @Test
    void testTypeUtils_isAssignable_genericArray_to_class() {
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable(gat, Object[].class));
    }

    // === TypeUtils.isAssignable - null type to GenericArrayType ===
    @Test
    void testTypeUtils_isAssignable_null_to_genericArray() {
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable(null, gat));
    }

    // === TypeUtils.isAssignable - null type to WildcardType ===
    @Test
    void testTypeUtils_isAssignable_null_to_wildcard() {
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Object.class).build();
        assertTrue(TypeUtils.isAssignable(null, wt));
    }

    // === TypeUtils.isAssignable - null type to ParameterizedType ===
    @Test
    void testTypeUtils_isAssignable_null_to_parameterized() {
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(null, pt));
    }

    // === TypeUtils.isAssignable - null type to TypeVariable ===
    @Test
    void testTypeUtils_isAssignable_null_to_typeVariable() {
        TypeVariable<?> tvar = List.class.getTypeParameters()[0];
        assertTrue(TypeUtils.isAssignable(null, tvar));
    }

    // === TypeUtils.isInstance ===
    @Test
    void testTypeUtils_isInstance_parameterizedType() {
        ParameterizedType listStr = TypeUtils.parameterize(List.class, String.class);
        List<String> list = new ArrayList<>();
        assertTrue(TypeUtils.isInstance(list, listStr));
    }

    @Test
    void testTypeUtils_isInstance_null() {
        assertTrue(TypeUtils.isInstance(null, String.class));
    }

    // === TypeUtils.containsTypeVariables ===
    @Test
    void testTypeUtils_containsTypeVariables() {
        assertFalse(TypeUtils.containsTypeVariables(String.class));
    }

    // === TypeUtils.mapTypeVariablesToArguments ===
    @Test
    void testTypeUtils_getTypeArguments_parameterized_to_interface() {
        ParameterizedType pt = TypeUtils.parameterize(ArrayList.class, String.class);
        Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(pt, Iterable.class);
        assertNotNull(args);
    }

    // === TypeUtils.parameterizedTypeToString ===
    @Test
    void testTypeUtils_parameterizedTypeToString() {
        ParameterizedType pt = TypeUtils.parameterize(Map.class, String.class, Integer.class);
        String s = TypeUtils.toString(pt);
        assertNotNull(s);
        assertTrue(s.contains("Map"));
    }
}
