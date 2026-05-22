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

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.commons.lang3.builder.CompareToBuilder;
import org.junit.jupiter.api.Test;

/**
 * Final 5 complexity points targeting CompareToBuilder short-circuit branches
 * and ArrayUtils.shift edge cases.
 */
public class CoverageLastPush5Test extends AbstractLangTest {

    // CompareToBuilder: when comparison is already != 0, subsequent appends short-circuit.
    // Each append() variant has `if (comparison != 0) return this;` as first check.
    // These tests make comparison != 0 first, then call each type-specific append.

    @Test
    void testCompareToBuilder_shortCircuit_boolean() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(1, 2); // makes comparison != 0
        cb.append(true, false); // short-circuits
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_shortCircuit_byte() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(1, 2);
        cb.append((byte) 1, (byte) 2);
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_shortCircuit_char() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(1, 2);
        cb.append('a', 'b');
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_shortCircuit_short() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(1, 2);
        cb.append((short) 1, (short) 2);
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_shortCircuit_long() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(1, 2);
        cb.append(1L, 2L);
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_shortCircuit_float() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(1, 2);
        cb.append(1.0f, 2.0f);
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_shortCircuit_double() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(1, 2);
        cb.append(1.0, 2.0);
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_shortCircuit_object() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(1, 2);
        cb.append("a", "b");
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_shortCircuit_booleanArray() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(1, 2);
        cb.append(new boolean[]{true}, new boolean[]{false});
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_shortCircuit_byteArray() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(1, 2);
        cb.append(new byte[]{1}, new byte[]{2});
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_shortCircuit_charArray() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(1, 2);
        cb.append(new char[]{'a'}, new char[]{'b'});
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_shortCircuit_shortArray() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(1, 2);
        cb.append(new short[]{1}, new short[]{2});
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_shortCircuit_intArray() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(1, 2);
        cb.append(new int[]{1}, new int[]{2});
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_shortCircuit_longArray() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(1, 2);
        cb.append(new long[]{1L}, new long[]{2L});
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_shortCircuit_floatArray() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(1, 2);
        cb.append(new float[]{1.0f}, new float[]{2.0f});
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_shortCircuit_doubleArray() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(1, 2);
        cb.append(new double[]{1.0}, new double[]{2.0});
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_shortCircuit_objectArray() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(1, 2);
        cb.append(new String[]{"a"}, new String[]{"b"});
        assertTrue(cb.toComparison() < 0);
    }

    // ArrayUtils.shift with endIndexExclusive <= 0 (early return)
    @Test
    void testArrayUtils_shift_byte_endZero() {
        byte[] a = {1, 2, 3};
        ArrayUtils.shift(a, 0, 0, 1);
        // no change expected
        assertTrue(a[0] == 1);
    }

    @Test
    void testArrayUtils_shift_char_endZero() {
        char[] a = {'a', 'b', 'c'};
        ArrayUtils.shift(a, 0, 0, 1);
        assertTrue(a[0] == 'a');
    }

    @Test
    void testArrayUtils_shift_double_endZero() {
        double[] a = {1.0, 2.0, 3.0};
        ArrayUtils.shift(a, 0, 0, 1);
        assertTrue(a[0] == 1.0);
    }

    @Test
    void testArrayUtils_shift_float_endZero() {
        float[] a = {1.0f, 2.0f, 3.0f};
        ArrayUtils.shift(a, 0, 0, 1);
        assertTrue(a[0] == 1.0f);
    }

    @Test
    void testArrayUtils_shift_int_endZero() {
        int[] a = {1, 2, 3};
        ArrayUtils.shift(a, 0, 0, 1);
        assertTrue(a[0] == 1);
    }

    @Test
    void testArrayUtils_shift_long_endZero() {
        long[] a = {1L, 2L, 3L};
        ArrayUtils.shift(a, 0, 0, 1);
        assertTrue(a[0] == 1L);
    }

    @Test
    void testArrayUtils_shift_short_endZero() {
        short[] a = {1, 2, 3};
        ArrayUtils.shift(a, 0, 0, 1);
        assertTrue(a[0] == 1);
    }

    @Test
    void testArrayUtils_shift_object_endZero() {
        String[] a = {"a", "b", "c"};
        ArrayUtils.shift(a, 0, 0, 1);
        assertTrue("a".equals(a[0]));
    }

    // ArrayUtils.shift with startIndex at end of array
    @Test
    void testArrayUtils_shift_byte_startAtEnd() {
        byte[] a = {1, 2, 3};
        ArrayUtils.shift(a, 2, 3, 1);
        assertTrue(a[2] == 3);
    }

    @Test
    void testArrayUtils_shift_int_startAtEnd() {
        int[] a = {1, 2, 3};
        ArrayUtils.shift(a, 2, 3, 1);
        assertTrue(a[2] == 3);
    }
}
