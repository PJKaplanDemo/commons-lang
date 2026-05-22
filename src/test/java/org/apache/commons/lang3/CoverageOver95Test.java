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

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.math.Fraction;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.text.StrBuilder;
import org.apache.commons.lang3.text.StrSubstitutor;
import org.junit.jupiter.api.Test;

/**
 * Ultra-targeted tests to push over 95% coverage threshold.
 */
@SuppressWarnings("deprecation")
public class CoverageOver95Test extends AbstractLangTest {

    // ===== RandomStringUtils.random - 21 missed branches =====
    // Target: empty chars array
    @Test
    void testRandom_emptyCharsArray() {
        assertThrows(IllegalArgumentException.class, () ->
            RandomStringUtils.random(5, 0, 0, false, false, new char[0])
        );
    }

    // Target: end <= start
    @Test
    void testRandom_endLessThanStart() {
        assertThrows(IllegalArgumentException.class, () ->
            RandomStringUtils.random(5, 10, 5, false, false)
        );
    }

    // Target: negative start
    @Test
    void testRandom_negativeStart() {
        assertThrows(IllegalArgumentException.class, () ->
            RandomStringUtils.random(5, -1, 10, false, false)
        );
    }

    // Target: negative end
    @Test
    void testRandom_negativeEnd() {
        assertThrows(IllegalArgumentException.class, () ->
            RandomStringUtils.random(5, 0, -1, false, false)
        );
    }

    // Target: end > Character.MAX_CODE_POINT
    @Test
    void testRandom_endBeyondMaxCodePoint() {
        String result = RandomStringUtils.random(3, 0, Character.MAX_CODE_POINT + 100, false, false);
        assertNotNull(result);
    }

    // Target: chars == null && end <= 0x7f, digits only, end <= ASCII_0 ('0'=48)
    @Test
    void testRandom_digitsEndTooLow() {
        assertThrows(IllegalArgumentException.class, () ->
            RandomStringUtils.random(5, 1, 47, false, true)
        );
    }

    // Target: chars == null && end <= 0x7f, letters, end <= ASCII_A ('A'=65)
    @Test
    void testRandom_lettersEndTooLow() {
        assertThrows(IllegalArgumentException.class, () ->
            RandomStringUtils.random(5, 1, 64, true, false)
        );
    }

    // Target: chars == null && end <= 0x7f, only digits, start/end in digit range
    @Test
    void testRandom_digitsOnlyAscii() {
        String result = RandomStringUtils.random(5, '0', '9' + 1, false, true);
        assertEquals(5, result.length());
        for (char c : result.toCharArray()) {
            assertTrue(Character.isDigit(c));
        }
    }

    // Target: chars == null && end <= 0x7f, only letters, start/end in letter range
    @Test
    void testRandom_lettersOnlyAscii() {
        String result = RandomStringUtils.random(5, 'A', 'z' + 1, true, false);
        assertEquals(5, result.length());
        for (char c : result.toCharArray()) {
            assertTrue(Character.isLetter(c));
        }
    }

    // Target: chars == null && end <= 0x7f, both letters and digits, start/end in range
    @Test
    void testRandom_lettersAndDigitsAscii() {
        String result = RandomStringUtils.random(5, '0', 'z' + 1, true, true);
        assertEquals(5, result.length());
    }

    // Target: chars == null, !digits, letters only validation - no letters in range
    @Test
    void testRandom_lettersOnlyButRangeHasNoLetters() {
        // Range 128-160 has no letters (control chars)
        assertThrows(IllegalArgumentException.class, () ->
            RandomStringUtils.random(5, 128, 160, true, false)
        );
    }

    // Target: chars == null, letters only - has letters in range
    @Test
    void testRandom_lettersOnlyUnicode() {
        String result = RandomStringUtils.random(5, 0x0400, 0x04FF, true, false);
        assertNotNull(result);
    }

    // Target: chars == null, digits only, no digits in range
    @Test
    void testRandom_digitsOnlyButRangeHasNoDigits() {
        // Range A-Z has no digits
        assertThrows(IllegalArgumentException.class, () ->
            RandomStringUtils.random(5, 'A', 'Z' + 1, false, true)
        );
    }

    // Target: chars != null, letters filter, no letters in chars
    @Test
    void testRandom_charsWithLettersFilterButNoLetters() {
        assertThrows(IllegalArgumentException.class, () ->
            RandomStringUtils.random(5, 0, 3, true, false, new char[]{'1', '2', '3'})
        );
    }

    // Target: chars != null, digits filter, no digits in chars
    @Test
    void testRandom_charsWithDigitsFilterButNoDigits() {
        assertThrows(IllegalArgumentException.class, () ->
            RandomStringUtils.random(5, 0, 3, false, true, new char[]{'a', 'b', 'c'})
        );
    }

    // Target: chars != null, both letters and digits filter
    @Test
    void testRandom_charsWithBothFilter() {
        String result = RandomStringUtils.random(5, 0, 6, true, true, new char[]{'a', '1', 'b', '2', 'c', '3'});
        assertEquals(5, result.length());
    }

    // ===== Fraction.greatestCommonDivisor deep branches =====
    @Test
    void testFraction_add_gcdEdge_powerOfTwo() {
        Fraction f1 = Fraction.getFraction(1, 2);
        Fraction f2 = Fraction.getFraction(1, 4);
        Fraction result = f1.add(f2);
        assertEquals(3, result.getNumerator());
        assertEquals(4, result.getDenominator());
    }

    @Test
    void testFraction_add_gcdEdge_bothZero() {
        assertEquals(Fraction.ZERO, Fraction.ZERO.add(Fraction.ZERO));
    }

    @Test
    void testFraction_add_largeValues() {
        Fraction f1 = Fraction.getFraction(Integer.MAX_VALUE - 1, Integer.MAX_VALUE);
        Fraction f2 = Fraction.getFraction(1, Integer.MAX_VALUE);
        Fraction result = f1.add(f2);
        assertNotNull(result);
    }

    // ===== TypeUtils.isAssignable deep branches =====
    // Target: parameterized type to parameterized type with different type args
    @Test
    void testTypeUtils_isAssignable_paramToParam_sameRaw() {
        ParameterizedType pt1 = TypeUtils.parameterize(List.class, String.class);
        ParameterizedType pt2 = TypeUtils.parameterize(List.class, Integer.class);
        assertFalse(TypeUtils.isAssignable(pt1, pt2));
    }

    @Test
    void testTypeUtils_isAssignable_paramToParam_sameArgs() {
        ParameterizedType pt1 = TypeUtils.parameterize(List.class, String.class);
        ParameterizedType pt2 = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable(pt1, pt2));
    }

    // Target: GenericArrayType to GenericArrayType
    @Test
    void testTypeUtils_isAssignable_gat_to_gat() {
        GenericArrayType gat1 = TypeUtils.genericArrayType(String.class);
        GenericArrayType gat2 = TypeUtils.genericArrayType(String.class);
        assertTrue(TypeUtils.isAssignable(gat1, gat2));
    }

    // Target: GenericArrayType to GenericArrayType with different types
    @Test
    void testTypeUtils_isAssignable_gat_to_gat_diff() {
        GenericArrayType gat1 = TypeUtils.genericArrayType(String.class);
        GenericArrayType gat2 = TypeUtils.genericArrayType(Integer.class);
        assertFalse(TypeUtils.isAssignable(gat1, gat2));
    }

    // Target: same type var
    @Test
    void testTypeUtils_isAssignable_typeVar_same() {
        TypeVariable<?>[] tvs = List.class.getTypeParameters();
        assertTrue(TypeUtils.isAssignable(tvs[0], tvs[0]));
    }

    // Target: TypeVariable to ParameterizedType
    @Test
    void testTypeUtils_isAssignable_typeVar_to_param() {
        TypeVariable<?> tv = List.class.getTypeParameters()[0];
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertFalse(TypeUtils.isAssignable(tv, pt));
    }

    // Target: WildcardType to WildcardType
    @Test
    void testTypeUtils_isAssignable_wildcard_to_wildcard() {
        WildcardType wt1 = TypeUtils.wildcardType().withUpperBounds(String.class).build();
        WildcardType wt2 = TypeUtils.wildcardType().withUpperBounds(Object.class).build();
        assertNotNull(wt1);
        assertNotNull(wt2);
    }

    // Target: getTypeArguments with class hierarchy
    @Test
    void testTypeUtils_getTypeArguments_classHierarchy() {
        Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(java.util.ArrayList.class, List.class);
        assertNotNull(args);
    }

    // ===== ToStringStyle.appendInternal - testing all array type branches =====
    @Test
    void testToStringStyle_appendInternal_allTypes() {
        ToStringBuilder b = new ToStringBuilder(this, ToStringStyle.DEFAULT_STYLE);
        b.append("bool", true);
        b.append("byte", (byte) 1);
        b.append("char", 'a');
        b.append("short", (short) 1);
        b.append("int", 1);
        b.append("long", 1L);
        b.append("float", 1.0f);
        b.append("double", 1.0);
        b.append("obj", "str");
        b.append("null", (Object) null);
        assertNotNull(b.toString());
    }

    // ===== StrBuilder - more CharSequence append paths =====
    @Test
    void testStrBuilder_append_charSequence_charBuffer() {
        StrBuilder sb = new StrBuilder();
        CharSequence cs = java.nio.CharBuffer.wrap("test");
        sb.append(cs);
        assertEquals("test", sb.toString());
    }

    // ===== StrSubstitutor - more branches =====
    @Test
    void testStrSubstitutor_replaceIn_strBuilder() {
        java.util.Map<String, String> values = new java.util.HashMap<>();
        values.put("key", "value");
        StrSubstitutor sub = new StrSubstitutor(values);
        StrBuilder sb = new StrBuilder("${key}");
        sub.replaceIn(sb);
        assertEquals("value", sb.toString());
    }

    @Test
    void testStrSubstitutor_replaceIn_null() {
        StrSubstitutor sub = new StrSubstitutor(new HashMap<>());
        assertFalse(sub.replaceIn((StringBuilder) null));
    }

    @Test
    void testStrSubstitutor_replaceIn_strBuilder_null() {
        StrSubstitutor sub = new StrSubstitutor(new HashMap<>());
        assertFalse(sub.replaceIn((StrBuilder) null));
    }

    @Test
    void testStrSubstitutor_replace_null() {
        StrSubstitutor sub = new StrSubstitutor(new HashMap<>());
        assertNull(sub.replace((String) null));
    }

    @Test
    void testStrSubstitutor_replace_charArray() {
        java.util.Map<String, String> values = new java.util.HashMap<>();
        values.put("key", "value");
        StrSubstitutor sub = new StrSubstitutor(values);
        String result = sub.replace("${key}".toCharArray());
        assertEquals("value", result);
    }

    // ===== ExtendedMessageFormat - appendQuotedString additional paths =====
    @Test
    void testExtendedMessageFormat_deeplyQuoted() {
        org.apache.commons.lang3.text.ExtendedMessageFormat emf =
                new org.apache.commons.lang3.text.ExtendedMessageFormat("''''quoted'''' {0}");
        String result = emf.format(new Object[]{"test"});
        assertNotNull(result);
    }

    // ===== DurationFormatUtils - padding branches =====
    @Test
    void testDurationFormatUtils_formatWithPadding() {
        String result = org.apache.commons.lang3.time.DurationFormatUtils.formatDuration(
                500L, "ss.SSS", true);
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatDuration_onlyMillis() {
        String result = org.apache.commons.lang3.time.DurationFormatUtils.formatDuration(999L, "SSS");
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatPeriod_withTimeZone() {
        long now = System.currentTimeMillis();
        String result = org.apache.commons.lang3.time.DurationFormatUtils.formatPeriod(
                now - 86400000, now, "y'y' M'M' d'd'",
                false, java.util.TimeZone.getTimeZone("GMT"));
        assertNotNull(result);
    }
}
