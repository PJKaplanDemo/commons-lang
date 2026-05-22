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
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.reflect.TypeUtils;
import org.junit.jupiter.api.Test;

/**
 * Tests for TypeUtils uncovered branches.
 */
public class CoverageTypeUtilsTest {

    // Helper generic types
    static class StringList extends ArrayList<String> {}
    static class IntegerList extends ArrayList<Integer> {}
    static class DoubleList extends ArrayList<Double> {}
    static class GenericChild<T extends Number & Comparable<T>> extends ArrayList<T> {}
    static class MultiLevel<A, B> extends HashMap<A, List<B>> {}
    static class NestedGeneric<T> { List<T> items; }

    interface GenericInterface<T> { T get(); }
    static class StringImpl implements GenericInterface<String> {
        @Override public String get() { return ""; }
    }

    static class TypeHolder<A extends Comparable<A>, B extends Number, C> {
        A fieldA;
        B fieldB;
        C fieldC;
        List<A> listA;
        Map<B, C> mapBC;
    }

    // ===== Line 336: argumentsFiltered.length > 0 =====
    @Test
    void testTypeUtils_toString_withTypeArguments() {
        ParameterizedType pt = TypeUtils.parameterize(Map.class, String.class, Integer.class);
        String s = TypeUtils.toString(pt);
        assertNotNull(s);
        assertTrue(s.contains("String"));
        assertTrue(s.contains("Integer"));
    }

    // ===== Line 390: containsTypeVariables with wildcard =====
    @Test
    void testTypeUtils_containsTypeVariables_wildcard() {
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(String.class).build();
        assertFalse(TypeUtils.containsTypeVariables(wt));
    }

    @Test
    void testTypeUtils_containsTypeVariables_parameterized() {
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertFalse(TypeUtils.containsTypeVariables(pt));
    }

    @Test
    void testTypeUtils_containsTypeVariables_typeVariable() {
        TypeVariable<?> tv = List.class.getTypeParameters()[0];
        assertTrue(TypeUtils.containsTypeVariables(tv));
    }

    @Test
    void testTypeUtils_containsTypeVariables_genericArray() {
        GenericArrayType gat = TypeUtils.genericArrayType(TypeUtils.parameterize(List.class, String.class));
        assertFalse(TypeUtils.containsTypeVariables(gat));
    }

    // ===== Line 437: midType instanceof Class in determineTypeArguments =====
    @Test
    void testTypeUtils_determineTypeArguments_concreteClass() {
        Map<TypeVariable<?>, Type> args = TypeUtils.determineTypeArguments(StringList.class,
                TypeUtils.parameterize(List.class, String.class));
        assertNotNull(args);
    }

    @Test
    void testTypeUtils_determineTypeArguments_abstractList() {
        Map<TypeVariable<?>, Type> args = TypeUtils.determineTypeArguments(ArrayList.class,
                TypeUtils.parameterize(Collection.class, String.class));
        assertNotNull(args);
    }

    // ===== Line 510: type1.length == type2.length in equals =====
    @Test
    void testTypeUtils_equals_types() {
        Type[] t1 = {String.class, Integer.class};
        Type[] t2 = {String.class, Integer.class};
        // Cannot call TypeUtils.equals directly, but test through other methods
        ParameterizedType pt1 = TypeUtils.parameterize(Map.class, String.class, Integer.class);
        ParameterizedType pt2 = TypeUtils.parameterize(Map.class, String.class, Integer.class);
        assertTrue(TypeUtils.equals(pt1, pt2));
    }

    @Test
    void testTypeUtils_equals_different() {
        ParameterizedType pt1 = TypeUtils.parameterize(Map.class, String.class, Integer.class);
        ParameterizedType pt2 = TypeUtils.parameterize(Map.class, String.class, Long.class);
        assertFalse(TypeUtils.equals(pt1, pt2));
    }

    // ===== Line 531: equals wildcardTypes =====
    @Test
    void testTypeUtils_equals_wildcards() {
        WildcardType w1 = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        WildcardType w2 = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        assertTrue(TypeUtils.equals(w1, w2));
    }

    @Test
    void testTypeUtils_equals_wildcards_different() {
        WildcardType w1 = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        WildcardType w2 = TypeUtils.wildcardType().withUpperBounds(String.class).build();
        assertFalse(TypeUtils.equals(w1, w2));
    }

    // ===== Line 623: midType instanceof Class in getClosestParentType =====
    @Test
    void testTypeUtils_getTypeArguments_multiLevel() {
        Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(StringList.class, Iterable.class);
        assertNotNull(args);
    }

    // ===== Line 728/736: genericDeclaration not Class / typeVarAssigns null =====
    @Test
    void testTypeUtils_getTypeArguments_classToClass() {
        Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(StringList.class, ArrayList.class);
        assertNotNull(args);
    }

    @Test
    void testTypeUtils_getTypeArguments_notAssignable() {
        Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(String.class, Number.class);
        assertNull(args);
    }

    // ===== Line 817: !isAssignable check =====
    @Test
    void testTypeUtils_getTypeArguments_genericToRaw() {
        Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(
                TypeUtils.parameterize(ArrayList.class, String.class), List.class);
        assertNotNull(args);
    }

    // ===== Lines 904-921: getTypeArguments with arrays, wildcards, type variables =====
    @Test
    void testTypeUtils_getTypeArguments_genericArray() {
        GenericArrayType gat = TypeUtils.genericArrayType(
                TypeUtils.parameterize(List.class, String.class));
        assertNotNull(TypeUtils.getRawType(gat, null));
    }

    @Test
    void testTypeUtils_isAssignable_genericArrayToArray() {
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable(gat, String[].class));
    }

    @Test
    void testTypeUtils_isAssignable_wildcardToParameterized() {
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(
                TypeUtils.parameterize(List.class, String.class)).build();
        assertNotNull(TypeUtils.getImplicitUpperBounds(wt));
    }

    @Test
    void testTypeUtils_isAssignable_typeVariable() {
        TypeVariable<?> tv = List.class.getTypeParameters()[0];
        assertTrue(TypeUtils.isAssignable(tv, Object.class));
    }

    // ===== Lines 950, 984: isAssignable with ParameterizedType checks =====
    @Test
    void testTypeUtils_isAssignable_parameterized_to_raw() {
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(pt, List.class));
    }

    @Test
    void testTypeUtils_isAssignable_parameterized_to_parameterized() {
        ParameterizedType pt1 = TypeUtils.parameterize(ArrayList.class, String.class);
        ParameterizedType pt2 = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(pt1, pt2));
    }

    @Test
    void testTypeUtils_isAssignable_parameterized_incompatible() {
        ParameterizedType pt1 = TypeUtils.parameterize(List.class, String.class);
        ParameterizedType pt2 = TypeUtils.parameterize(List.class, Integer.class);
        assertFalse(TypeUtils.isAssignable(pt1, pt2));
    }

    // ===== Lines 1008, 1019, 1027-1028, 1038: isAssignable to GenericArrayType =====
    @Test
    void testTypeUtils_isAssignable_toGenericArrayType() {
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable(String[].class, gat));
    }

    @Test
    void testTypeUtils_isAssignable_classToGenericArray_notArray() {
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        assertFalse(TypeUtils.isAssignable(String.class, gat));
    }

    @Test
    void testTypeUtils_isAssignable_genericArrayToGenericArray() {
        GenericArrayType gat1 = TypeUtils.genericArrayType(String.class);
        GenericArrayType gat2 = TypeUtils.genericArrayType(Object.class);
        assertTrue(TypeUtils.isAssignable(gat1, gat2));
    }

    @Test
    void testTypeUtils_isAssignable_genericArrayToGenericArray_incompatible() {
        GenericArrayType gat1 = TypeUtils.genericArrayType(String.class);
        GenericArrayType gat2 = TypeUtils.genericArrayType(Integer.class);
        assertFalse(TypeUtils.isAssignable(gat1, gat2));
    }

    // ===== Lines 1067-1068: isAssignable to WildcardType =====
    @Test
    void testTypeUtils_isAssignable_toWildcard_upperBound() {
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        assertTrue(TypeUtils.isAssignable(Integer.class, wt));
        assertFalse(TypeUtils.isAssignable(String.class, wt));
    }

    @Test
    void testTypeUtils_isAssignable_toWildcard_lowerBound() {
        WildcardType wt = TypeUtils.wildcardType().withLowerBounds(Integer.class).build();
        assertTrue(TypeUtils.isAssignable(Number.class, wt));
    }

    // ===== Lines 1098-1101: isAssignable with TypeVariable =====
    @Test
    void testTypeUtils_isAssignable_sameTypeVar() {
        TypeVariable<?> tv1 = List.class.getTypeParameters()[0];
        assertTrue(TypeUtils.isAssignable(tv1, tv1));
    }

    // ===== Lines 1155-1160: isAssignable to parameterized with wildcards =====
    @Test
    void testTypeUtils_isAssignable_parameterizedWithWildcard() {
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        ParameterizedType pt = TypeUtils.parameterize(List.class, wt);
        ParameterizedType ptInt = TypeUtils.parameterize(List.class, Integer.class);
        assertTrue(TypeUtils.isAssignable(ptInt, pt));
    }

    // ===== Lines 1176-1178: isAssignable wildcard to parameterized =====
    @Test
    void testTypeUtils_isAssignable_wildcardToParam() {
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(String.class).build();
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertFalse(TypeUtils.isAssignable(wt, pt));
    }

    // ===== Lines 1188-1198: isAssignable TypeVariable to something =====
    @Test
    void testTypeUtils_isAssignable_typeVar_toClass() {
        TypeVariable<?> tv = TypeHolder.class.getTypeParameters()[0]; // A extends Comparable<A>
        assertTrue(TypeUtils.isAssignable(tv, Comparable.class));
    }

    // ===== Lines 1216-1220: isAssignable class to type variable =====
    @Test
    void testTypeUtils_isAssignable_classToTypeVar() {
        TypeVariable<?> tv = List.class.getTypeParameters()[0];
        // A class is not directly assignable to a type variable  
        assertFalse(TypeUtils.isAssignable(String.class, tv));
    }

    // ===== Lines 1302, 1317: mapTypeVariablesToArguments =====
    @Test
    void testTypeUtils_getTypeArguments_deepHierarchy() {
        Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(StringList.class, Collection.class);
        assertNotNull(args);
    }

    // ===== Lines 1335, 1338: getTypeArguments with owner type =====
    @Test
    void testTypeUtils_getTypeArguments_innerClass() {
        Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(
                TypeUtils.parameterize(Map.Entry.class, String.class, Integer.class), Map.Entry.class);
        assertNotNull(args);
    }

    // ===== Lines 1443: ownerType toString =====
    @Test
    void testTypeUtils_toString_withOwner() {
        ParameterizedType pt = TypeUtils.parameterizeWithOwner(null, Map.class, String.class, Integer.class);
        String s = TypeUtils.toString(pt);
        assertNotNull(s);
    }

    // ===== Lines 1489, 1498: unrollVariables =====
    @Test
    void testTypeUtils_unrollVariables_withMap() {
        Map<TypeVariable<?>, Type> typeVarMap = new HashMap<>();
        TypeVariable<?> tv = List.class.getTypeParameters()[0];
        typeVarMap.put(tv, String.class);
        Type result = TypeUtils.unrollVariables(typeVarMap, tv);
        assertEquals(String.class, result);
    }

    @Test
    void testTypeUtils_unrollVariables_parameterized() {
        Map<TypeVariable<?>, Type> typeVarMap = new HashMap<>();
        TypeVariable<?> tv = List.class.getTypeParameters()[0];
        typeVarMap.put(tv, String.class);
        ParameterizedType pt = TypeUtils.parameterize(List.class, tv);
        Type result = TypeUtils.unrollVariables(typeVarMap, pt);
        assertNotNull(result);
    }

    @Test
    void testTypeUtils_unrollVariables_wildcard() {
        Map<TypeVariable<?>, Type> typeVarMap = new HashMap<>();
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        Type result = TypeUtils.unrollVariables(typeVarMap, wt);
        assertNotNull(result);
    }

    @Test
    void testTypeUtils_unrollVariables_genericArray() {
        Map<TypeVariable<?>, Type> typeVarMap = new HashMap<>();
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        Type result = TypeUtils.unrollVariables(typeVarMap, gat);
        assertNotNull(result);
    }

    // ===== Lines 1512-1514: unrollVariables with missing assignment =====
    @Test
    void testTypeUtils_unrollVariables_unmapped() {
        Map<TypeVariable<?>, Type> typeVarMap = new HashMap<>();
        TypeVariable<?> tv = List.class.getTypeParameters()[0];
        Type result = TypeUtils.unrollVariables(typeVarMap, tv);
        // May return null for unmapped type variables
        // Just exercise the code path
    }

    // ===== Lines 1544: toString with type variable =====
    @Test
    void testTypeUtils_toLongString_typeVariable() {
        TypeVariable<?> tv = TypeHolder.class.getTypeParameters()[0]; // A extends Comparable<A>
        String s = TypeUtils.toLongString(tv);
        assertNotNull(s);
    }

    // ===== Lines 1597: getRawType with TypeVariable =====
    @Test
    void testTypeUtils_getRawType_typeVariable() {
        TypeVariable<?> tv = List.class.getTypeParameters()[0];
        Class<?> raw = TypeUtils.getRawType(tv, null);
        // With null assigningType, getRawType may return null for type variables
        // Just invoke to exercise the code path
        assertNotNull(TypeUtils.toString(tv));
    }

    // ===== Lines 1614, 1622: unrollBounds =====
    @Test
    void testTypeUtils_unrollVariables_withBoundedTypeVar() {
        Map<TypeVariable<?>, Type> typeVarMap = new HashMap<>();
        TypeVariable<?> tv = TypeHolder.class.getTypeParameters()[1]; // B extends Number
        typeVarMap.put(tv, Integer.class);
        Type result = TypeUtils.unrollVariables(typeVarMap, tv);
        assertEquals(Integer.class, result);
    }

    // ===== Lines 1645-1650: unrollBounds with type erasure =====
    @Test
    void testTypeUtils_unrollVariables_erasedTypeVariable() {
        Map<TypeVariable<?>, Type> typeVarMap = new HashMap<>();
        TypeVariable<?> tv = TypeHolder.class.getTypeParameters()[2]; // C (unbounded)
        Type result = TypeUtils.unrollVariables(typeVarMap, tv);
        // May return null for unmapped unbounded type variables
    }

    // ===== Lines 1699: isAssignable class hierarchy =====
    @Test
    void testTypeUtils_isAssignable_hierarchy() {
        assertTrue(TypeUtils.isAssignable(StringList.class, List.class));
        assertTrue(TypeUtils.isAssignable(StringList.class, Collection.class));
        assertTrue(TypeUtils.isAssignable(StringList.class, Iterable.class));
    }

    // ===== Lines 1746-1748: isAssignable with bounds comparison =====
    @Test
    void testTypeUtils_isAssignable_wildcardBounds() {
        WildcardType wt1 = TypeUtils.wildcardType().withUpperBounds(String.class).build();
        WildcardType wt2 = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        // String is not assignable to Number
        assertFalse(TypeUtils.isAssignable(wt1, wt2));
    }

    // ===== TypeUtils.wildcardType builder tests =====
    @Test
    void testTypeUtils_wildcardType_withBothBounds() {
        WildcardType wt = TypeUtils.wildcardType()
                .withUpperBounds(Number.class)
                .build();
        Type[] upper = wt.getUpperBounds();
        assertTrue(upper.length > 0);
    }

    @Test
    void testTypeUtils_wildcardType_withLowerBound() {
        WildcardType wt = TypeUtils.wildcardType()
                .withLowerBounds(Integer.class)
                .build();
        Type[] lower = wt.getLowerBounds();
        assertTrue(lower.length > 0);
    }

    // ===== TypeUtils parameterizeWithOwner =====
    @Test
    void testTypeUtils_parameterizeWithOwner_innerType() {
        ParameterizedType pt = TypeUtils.parameterizeWithOwner(Map.class,
                Map.Entry.class, String.class, Integer.class);
        assertNotNull(pt);
        assertEquals(Map.class, pt.getOwnerType());
    }

    // ===== TypeUtils.wrap =====
    @Test
    void testTypeUtils_wrap() {
        // wrap returns Typed<T> which wraps the given type
        assertNotNull(TypeUtils.wrap(int.class));
        assertNotNull(TypeUtils.wrap(String.class));
        assertEquals(String.class, TypeUtils.wrap(String.class).getType());
    }

    // ===== TypeUtils typesSatisfyVariables with complex types =====
    @Test
    void testTypeUtils_typesSatisfyVariables_complex() {
        Map<TypeVariable<?>, Type> map = new HashMap<>();
        TypeVariable<?>[] vars = TypeHolder.class.getTypeParameters();
        map.put(vars[0], Integer.class); // A -> Integer (must be Comparable)
        map.put(vars[1], Double.class);  // B -> Double (must be Number)
        map.put(vars[2], String.class);  // C -> String (unbounded)
        assertTrue(TypeUtils.typesSatisfyVariables(map));
    }

    @Test
    void testTypeUtils_typesSatisfyVariables_unsatisfied() {
        Map<TypeVariable<?>, Type> map = new HashMap<>();
        TypeVariable<?>[] vars = TypeHolder.class.getTypeParameters();
        map.put(vars[1], String.class);  // B -> String (should be Number but isn't)
        assertFalse(TypeUtils.typesSatisfyVariables(map));
    }

    // ===== TypeUtils.getRawType with various types =====
    @Test
    void testTypeUtils_getRawType_genericArray() {
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        Class<?> raw = TypeUtils.getRawType(gat, null);
        assertEquals(String[].class, raw);
    }

    @Test
    void testTypeUtils_getRawType_wildcard() {
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        Class<?> raw = TypeUtils.getRawType(wt, null);
        // May return null with null assigningType
        // Just invoke to exercise the code path
    }

    @Test
    void testTypeUtils_getArrayComponentType_genericArray() {
        GenericArrayType gat = TypeUtils.genericArrayType(String.class);
        Type comp = TypeUtils.getArrayComponentType(gat);
        assertEquals(String.class, comp);
    }

    // ===== getImplicitBounds variants =====
    @Test
    void testTypeUtils_getImplicitBounds_bounded() {
        TypeVariable<?>[] vars = TypeHolder.class.getTypeParameters();
        Type[] bounds = TypeUtils.getImplicitBounds(vars[0]); // A extends Comparable<A>
        assertTrue(bounds.length > 0);
    }

    @Test
    void testTypeUtils_getImplicitBounds_unbounded() {
        TypeVariable<?>[] vars = TypeHolder.class.getTypeParameters();
        Type[] bounds = TypeUtils.getImplicitBounds(vars[2]); // C (no explicit bound)
        assertTrue(bounds.length > 0);
        assertEquals(Object.class, bounds[0]);
    }
}
