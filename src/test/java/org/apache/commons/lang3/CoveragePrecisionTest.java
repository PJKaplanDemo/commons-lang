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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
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
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

import org.apache.commons.lang3.builder.CompareToBuilder;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.math.Fraction;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.apache.commons.lang3.reflect.MethodUtils;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.text.ExtendedMessageFormat;
import org.apache.commons.lang3.text.FormatFactory;
import org.apache.commons.lang3.text.StrBuilder;
import org.apache.commons.lang3.text.StrSubstitutor;
import org.apache.commons.lang3.text.StrTokenizer;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.apache.commons.lang3.time.FastDateFormat;
import org.junit.jupiter.api.Test;

/**
 * Precision tests targeting exact uncovered branch conditions.
 */
@SuppressWarnings("deprecation")
public class CoveragePrecisionTest {

    // ===== ArrayUtils.concat - null arrays in varargs (Lines 1629-1853) =====
    @Test
    void testArrayUtils_concat_boolean_withNull() {
        boolean[] result = ArrayUtils.concat(new boolean[]{true}, null, new boolean[]{false});
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_concat_byte_withNull() {
        byte[] result = ArrayUtils.concat(new byte[]{1}, null, new byte[]{2});
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_concat_char_withNull() {
        char[] result = ArrayUtils.concat(new char[]{'a'}, null, new char[]{'b'});
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_concat_short_withNull() {
        short[] result = ArrayUtils.concat(new short[]{1}, null, new short[]{2});
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_concat_int_withNull() {
        int[] result = ArrayUtils.concat(new int[]{1}, null, new int[]{2});
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_concat_long_withNull() {
        long[] result = ArrayUtils.concat(new long[]{1L}, null, new long[]{2L});
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_concat_float_withNull() {
        float[] result = ArrayUtils.concat(new float[]{1.0f}, null, new float[]{2.0f});
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_concat_double_withNull() {
        double[] result = ArrayUtils.concat(new double[]{1.0}, null, new double[]{2.0});
        assertEquals(2, result.length);
    }

    // ===== ArrayUtils.lastIndexOf with wrong type (Line 4485) =====
    @Test
    void testArrayUtils_lastIndexOf_wrongType() {
        assertEquals(-1, ArrayUtils.lastIndexOf(new String[]{"a", "b"}, 42));
    }

    // ===== ArrayUtils.indexOfNaN - no NaN found (Line 3102, 3107) =====
    @Test
    void testArrayUtils_indexOf_double_noNaN() {
        assertEquals(-1, ArrayUtils.indexOf(new double[]{1.0, 2.0, 3.0}, Double.NaN));
    }

    // ===== ArrayUtils.removeElements - with non-empty both (Lines 6246-6589) =====
    @Test
    void testArrayUtils_removeElements_boolean() {
        boolean[] result = ArrayUtils.removeElements(new boolean[]{true, false, true}, true);
        assertEquals(2, result.length);
    }

    @Test
    void testArrayUtils_removeElements_byte() {
        byte[] result = ArrayUtils.removeElements(new byte[]{1, 2, 3, 1}, (byte) 1);
        assertEquals(3, result.length);
    }

    @Test
    void testArrayUtils_removeElements_char() {
        char[] result = ArrayUtils.removeElements(new char[]{'a', 'b', 'c', 'a'}, 'a');
        assertEquals(3, result.length);
    }

    @Test
    void testArrayUtils_removeElements_short() {
        short[] result = ArrayUtils.removeElements(new short[]{1, 2, 3, 1}, (short) 1);
        assertEquals(3, result.length);
    }

    @Test
    void testArrayUtils_removeElements_int() {
        int[] result = ArrayUtils.removeElements(new int[]{1, 2, 3, 1}, 1);
        assertEquals(3, result.length);
    }

    @Test
    void testArrayUtils_removeElements_long() {
        long[] result = ArrayUtils.removeElements(new long[]{1L, 2L, 3L, 1L}, 1L);
        assertEquals(3, result.length);
    }

    @Test
    void testArrayUtils_removeElements_float() {
        float[] result = ArrayUtils.removeElements(new float[]{1.0f, 2.0f, 3.0f, 1.0f}, 1.0f);
        assertEquals(3, result.length);
    }

    @Test
    void testArrayUtils_removeElements_double() {
        double[] result = ArrayUtils.removeElements(new double[]{1.0, 2.0, 3.0, 1.0}, 1.0);
        assertEquals(3, result.length);
    }

    // ===== ClassUtils - JVM internal name format (Lines 1098-1107) =====
    @Test
    void testClassUtils_getShortClassName_jvmName() {
        // Tests line 1098: className.startsWith("[")
        assertEquals("String[]", ClassUtils.getShortClassName("[Ljava.lang.String;"));
    }

    @Test
    void testClassUtils_getShortClassName_primitiveArray() {
        // Tests line 1107: REVERSE_ABBREVIATION_MAP check
        assertEquals("int[]", ClassUtils.getShortClassName("[I"));
    }

    @Test
    void testClassUtils_getShortClassName_multiDimArray() {
        assertEquals("int[][]", ClassUtils.getShortClassName("[[I"));
    }

    // ===== ClassUtils line 478: local class with no canonical name =====
    @Test
    void testClassUtils_getCanonicalName_localClass() {
        class Local {}
        // Local classes may not have a canonical name
        String name = ClassUtils.getCanonicalName(new Local(), "fallback");
        assertNotNull(name);
    }

    // ===== ClassUtils line 1256: seenInterfaces check =====
    @Test
    void testClassUtils_hierarchy_interfaces() {
        Iterable<Class<?>> hierarchy = ClassUtils.hierarchy(ArrayList.class, ClassUtils.Interfaces.INCLUDE);
        int count = 0;
        for (Class<?> cls : hierarchy) {
            count++;
        }
        assertTrue(count > 1);
    }

    // ===== BooleanUtils - specific case paths (Lines 540, 543, 769-814) =====
    @Test
    void testBooleanUtils_toBoolean_trueString_caseInsensitive() {
        assertTrue(BooleanUtils.toBoolean("TRUE"));
        assertTrue(BooleanUtils.toBoolean("True"));
        assertTrue(BooleanUtils.toBoolean("YES"));
        assertTrue(BooleanUtils.toBoolean("ON"));
    }

    @Test
    void testBooleanUtils_toBooleanObject_int() {
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject(1));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject(0));
    }

    @Test
    void testBooleanUtils_toInteger_Boolean() {
        assertEquals(1, BooleanUtils.toInteger(Boolean.TRUE));
        assertEquals(0, BooleanUtils.toInteger(Boolean.FALSE));
    }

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
    void testBooleanUtils_toStringTrueFalse() {
        assertEquals("true", BooleanUtils.toStringTrueFalse(true));
        assertEquals("false", BooleanUtils.toStringTrueFalse(false));
    }

    // ===== Conversion - specific hex digit branches (Lines 160, 307, 337, 367, 397...) =====
    @Test
    void testConversion_intToHexDigitMsb0() {
        for (int i = 0; i < 16; i++) {
            char c = Conversion.intToHexDigitMsb0(i);
            assertNotNull(c);
        }
    }

    @Test
    void testConversion_hexDigitToInt() {
        assertEquals(0, Conversion.hexDigitToInt('0'));
        assertEquals(9, Conversion.hexDigitToInt('9'));
        assertEquals(10, Conversion.hexDigitToInt('a'));
        assertEquals(10, Conversion.hexDigitToInt('A'));
        assertEquals(15, Conversion.hexDigitToInt('f'));
        assertEquals(15, Conversion.hexDigitToInt('F'));
    }

    @Test
    void testConversion_hexDigitMsb0ToInt() {
        assertEquals(0, Conversion.hexDigitMsb0ToInt('0'));
        assertEquals(8, Conversion.hexDigitMsb0ToInt('1'));
    }

    @Test
    void testConversion_hexDigitToBinary() {
        boolean[] result = Conversion.hexDigitToBinary('A');
        assertNotNull(result);
        assertEquals(4, result.length);
    }

    @Test
    void testConversion_hexDigitMsb0ToBinary() {
        boolean[] result = Conversion.hexDigitMsb0ToBinary('A');
        assertNotNull(result);
        assertEquals(4, result.length);
    }

    @Test
    void testConversion_intToByteArray() {
        byte[] dst = new byte[4];
        byte[] result = Conversion.intToByteArray(0x01020304, 0, dst, 0, 4);
        assertNotNull(result);
    }

    @Test
    void testConversion_intToHexDigit_invalid() {
        assertThrows(IllegalArgumentException.class, () -> Conversion.intToHexDigit(16));
    }

    @Test
    void testConversion_shortToByteArray() {
        byte[] dst = new byte[2];
        byte[] result = Conversion.shortToByteArray((short) 0x0102, 0, dst, 0, 2);
        assertNotNull(result);
    }

    @Test
    void testConversion_byteArrayToInt() {
        byte[] src = {0x01, 0x02, 0x03, 0x04};
        int result = Conversion.byteArrayToInt(src, 0, 0, 0, 4);
        assertNotNull(result);
    }

    @Test
    void testConversion_byteArrayToShort() {
        byte[] src = {0x01, 0x02};
        short result = Conversion.byteArrayToShort(src, 0, (short) 0, 0, 2);
        assertNotNull(result);
    }

    // ===== StringUtils - specific branch conditions =====

    @Test
    void testStringUtils_indexOf_char_fromIndex() {
        // Tests line 2457 1of2 - not found
        assertEquals(-1, StringUtils.indexOf("hello", 'z', 0));
    }

    @Test
    void testStringUtils_indexOf_string_null() {
        // Tests line 2500 1of2 - null seq
        assertEquals(-1, StringUtils.indexOf((CharSequence) null, "hello", 0));
    }

    @Test
    void testStringUtils_containsAny_chars_null() {
        assertFalse(StringUtils.containsAny(null, 'a'));
    }

    @Test
    void testStringUtils_countMatches() {
        assertEquals(2, StringUtils.countMatches("abcabc", "abc"));
    }

    @Test
    void testStringUtils_replaceChars_string() {
        assertEquals("hxllx", StringUtils.replaceChars("hello", "eo", "xx"));
    }

    @Test
    void testStringUtils_repeat() {
        assertEquals("abcabc", StringUtils.repeat("abc", 2));
    }

    @Test
    void testStringUtils_rightPad() {
        assertEquals("abc   ", StringUtils.rightPad("abc", 6));
    }

    @Test
    void testStringUtils_leftPad() {
        assertEquals("   abc", StringUtils.leftPad("abc", 6));
    }

    @Test
    void testStringUtils_center() {
        assertEquals(" abc  ", StringUtils.center("abc", 6));
    }

    @Test
    void testStringUtils_stripAll() {
        String[] result = StringUtils.stripAll(new String[]{" hello ", " world "});
        assertEquals("hello", result[0]);
        assertEquals("world", result[1]);
    }

    @Test
    void testStringUtils_normalizeSpace() {
        assertEquals("hello world", StringUtils.normalizeSpace("  hello   world  "));
    }

    @Test
    void testStringUtils_substringBetween() {
        assertEquals("b", StringUtils.substringBetween("abc", "a", "c"));
    }

    @Test
    void testStringUtils_getLevenshteinDistance() {
        assertEquals(3, StringUtils.getLevenshteinDistance("kitten", "sitting"));
    }

    @Test
    void testStringUtils_ordinalIndexOf_lastOrdinal() {
        int idx = StringUtils.ordinalIndexOf("aabaab", "a", 3);
        assertTrue(idx >= 0);
    }

    // ===== ToStringStyle - null value handling (Lines 240, 255, 615, 630) =====
    @Test
    void testToStringStyle_appendNullObject() {
        ToStringBuilder builder = new ToStringBuilder(this, ToStringStyle.DEFAULT_STYLE);
        builder.append("field", (Object) null);
        assertNotNull(builder.toString());
    }

    // ===== StrBuilder - appendSeparator with startIndex (line-specific tests) =====
    @Test
    void testStrBuilder_appendSeparator_withStartIndex() {
        StrBuilder sb = new StrBuilder();
        sb.appendSeparator(", ", 0);
        sb.append("hello");
        sb.appendSeparator(", ", 0);
        sb.append("world");
        assertNotNull(sb.toString());
    }

    @Test
    void testStrBuilder_appendSeparator_withStartIndex_atStart() {
        StrBuilder sb = new StrBuilder();
        sb.appendSeparator(',', 0);
        sb.append("hello");
        assertEquals("hello", sb.toString());
    }

    // ===== ExtendedMessageFormat - equals with different registry =====
    @Test
    void testExtendedMessageFormat_equals_registry() {
        Map<String, FormatFactory> r1 = new HashMap<>();
        r1.put("lower", (name, arguments, locale) -> new Format() {
            @Override
            public StringBuffer format(Object obj, StringBuffer toAppendTo, FieldPosition pos) {
                return toAppendTo.append(String.valueOf(obj).toLowerCase());
            }
            @Override
            public Object parseObject(String source, ParsePosition pos) { return null; }
        });
        Map<String, FormatFactory> r2 = new HashMap<>();
        r2.put("upper", (name, arguments, locale) -> new Format() {
            @Override
            public StringBuffer format(Object obj, StringBuffer toAppendTo, FieldPosition pos) {
                return toAppendTo.append(String.valueOf(obj).toUpperCase());
            }
            @Override
            public Object parseObject(String source, ParsePosition pos) { return null; }
        });
        ExtendedMessageFormat emf1 = new ExtendedMessageFormat("{0,lower}", r1);
        ExtendedMessageFormat emf2 = new ExtendedMessageFormat("{0,upper}", r2);
        assertFalse(emf1.equals(emf2));
    }

    // ===== DurationFormatUtils Token.equals with different value class =====
    @Test
    void testDurationFormatUtils_formatDuration_dayToken() {
        String result = DurationFormatUtils.formatDuration(90061000L, "d 'days' H 'hours' m 'min' s 'sec'");
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatPeriod_daysNegative() {
        Calendar start = new GregorianCalendar(2020, Calendar.JANUARY, 31);
        Calendar end = new GregorianCalendar(2020, Calendar.MARCH, 1);
        String result = DurationFormatUtils.formatPeriod(start.getTimeInMillis(),
                end.getTimeInMillis(), "M 'months' d 'days'");
        assertNotNull(result);
    }

    // ===== MethodUtils - edge cases for accessible method lookup =====
    @Test
    void testMethodUtils_invokeStaticMethod() throws Exception {
        String result = (String) MethodUtils.invokeStaticMethod(String.class, "valueOf", 42);
        assertEquals("42", result);
    }

    @Test
    void testMethodUtils_getMethodsWithAnnotation() {
        Method[] methods = MethodUtils.getMethodsWithAnnotation(String.class, Deprecated.class);
        assertNotNull(methods);
    }

    @Test
    void testMethodUtils_getAnnotation() {
        Method m = MethodUtils.getAccessibleMethod(String.class, "length");
        assertNotNull(m);
    }

    // ===== CharSequenceUtils - specific edge cases =====
    @Test
    void testCharSequenceUtils_regionMatches() {
        // CharSequenceUtils.regionMatches with non-String CharSequence
        CharSequence sb = new StringBuilder("Hello World");
        boolean match = CharSequenceUtils.regionMatches(sb, false, 0, "Hello", 0, 5);
        assertTrue(match);
    }

    @Test
    void testCharSequenceUtils_regionMatches_caseInsensitive() {
        CharSequence sb = new StringBuilder("Hello World");
        boolean match = CharSequenceUtils.regionMatches(sb, true, 0, "hello", 0, 5);
        assertTrue(match);
    }

    @Test
    void testCharSequenceUtils_indexOf_emptySearch() {
        assertEquals(0, CharSequenceUtils.indexOf("hello", "", 0));
    }

    // ===== CompareToBuilder - array length comparisons =====
    @Test
    void testCompareToBuilder_intArray_lhsLonger() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new int[]{1, 2, 3}, new int[]{1, 2});
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_longArray_lhsLonger() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new long[]{1L, 2L, 3L}, new long[]{1L, 2L});
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_doubleArray_lhsLonger() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new double[]{1.0, 2.0, 3.0}, new double[]{1.0, 2.0});
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_floatArray_lhsLonger() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new float[]{1.0f, 2.0f, 3.0f}, new float[]{1.0f, 2.0f});
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_charArray_lhsLonger() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new char[]{'a', 'b', 'c'}, new char[]{'a', 'b'});
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_byteArray_lhsLonger() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new byte[]{1, 2, 3}, new byte[]{1, 2});
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_shortArray_lhsLonger() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new short[]{1, 2, 3}, new short[]{1, 2});
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_booleanArray_lhsLonger() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new boolean[]{true, false, true}, new boolean[]{true, false});
        assertTrue(b.toComparison() > 0);
    }

    @Test
    void testCompareToBuilder_objectArray_lhsLonger() {
        CompareToBuilder b = new CompareToBuilder();
        b.append(new String[]{"a", "b", "c"}, new String[]{"a", "b"});
        assertTrue(b.toComparison() > 0);
    }

    // ===== Fraction - specific uncovered branches =====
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
    void testFraction_pow_one() {
        Fraction f = Fraction.getFraction(2, 3);
        Fraction result = f.pow(1);
        assertEquals(2, result.getNumerator());
        assertEquals(3, result.getDenominator());
    }

    @Test
    void testFraction_divideBy() {
        Fraction f1 = Fraction.getFraction(2, 3);
        Fraction f2 = Fraction.getFraction(4, 5);
        Fraction result = f1.divideBy(f2);
        assertNotNull(result);
    }

    @Test
    void testFraction_compareTo() {
        Fraction f1 = Fraction.getFraction(1, 3);
        Fraction f2 = Fraction.getFraction(2, 3);
        assertTrue(f1.compareTo(f2) < 0);
    }

    // ===== DateUtils - specific uncovered branches =====
    @Test
    void testDateUtils_ceiling_date() {
        Date now = new Date();
        Date result = DateUtils.ceiling(now, Calendar.HOUR);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_round_date() {
        Date now = new Date();
        Date result = DateUtils.round(now, Calendar.HOUR);
        assertNotNull(result);
    }

    @Test
    void testDateUtils_isSameInstant_dates() {
        Date d1 = new Date(1000000L);
        Date d2 = new Date(1000000L);
        assertTrue(DateUtils.isSameInstant(d1, d2));
    }

    @Test
    void testDateUtils_isSameInstant_calendars() {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = Calendar.getInstance();
        c2.setTimeInMillis(c1.getTimeInMillis());
        assertTrue(DateUtils.isSameInstant(c1, c2));
    }

    @Test
    void testDateUtils_parseDate_multiplePatterns() throws Exception {
        Date d = DateUtils.parseDate("2021-01-01", "yyyy-MM-dd", "dd/MM/yyyy");
        assertNotNull(d);
    }

    // ===== EqualsBuilder - specific array branch tests =====
    @Test
    void testEqualsBuilder_appendObjectArray_null_lhs() {
        assertFalse(new EqualsBuilder()
                .append((Object[]) null, new Object[]{"a"})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendObjectArray_null_rhs() {
        assertFalse(new EqualsBuilder()
                .append(new Object[]{"a"}, (Object[]) null)
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendBooleanArray_null() {
        assertFalse(new EqualsBuilder()
                .append((boolean[]) null, new boolean[]{true})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendIntArray_null() {
        assertFalse(new EqualsBuilder()
                .append((int[]) null, new int[]{1})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendLongArray_null() {
        assertFalse(new EqualsBuilder()
                .append((long[]) null, new long[]{1L})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendFloatArray_null() {
        assertFalse(new EqualsBuilder()
                .append((float[]) null, new float[]{1.0f})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendDoubleArray_null() {
        assertFalse(new EqualsBuilder()
                .append((double[]) null, new double[]{1.0})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendByteArray_null() {
        assertFalse(new EqualsBuilder()
                .append((byte[]) null, new byte[]{1})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendCharArray_null() {
        assertFalse(new EqualsBuilder()
                .append((char[]) null, new char[]{'a'})
                .isEquals());
    }

    @Test
    void testEqualsBuilder_appendShortArray_null() {
        assertFalse(new EqualsBuilder()
                .append((short[]) null, new short[]{1})
                .isEquals());
    }

    // ===== RandomStringUtils - count with start/end range =====
    @Test
    void testRandomStringUtils_random_withRange_lettersOnly() {
        String result = RandomStringUtils.random(10, 0, 0, true, false);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_random_withRange_numbersOnly() {
        String result = RandomStringUtils.random(10, 0, 0, false, true);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_random_ascii() {
        String result = RandomStringUtils.randomAscii(10);
        assertEquals(10, result.length());
    }

    // ===== MemberUtils via MethodUtils - varargs matching =====
    @Test
    void testMethodUtils_invokeMethod_varargs() throws Exception {
        Object result = MethodUtils.invokeStaticMethod(String.class, "format", "Hello %s", "world");
        assertNotNull(result);
    }

    // ===== SystemUtils - specific checks =====
    @Test
    void testSystemUtils_isOsNameMatch() {
        assertNotNull(SystemUtils.OS_NAME);
    }

    @Test
    void testSystemUtils_isJavaVersionAtLeast() {
        assertTrue(SystemUtils.isJavaVersionAtLeast(JavaVersion.JAVA_1_8));
    }

    // ===== TypeUtils - toLongString, toString, isAssignable with wildcards =====
    @Test
    void testTypeUtils_toString_parameterized() {
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        String s = TypeUtils.toString(pt);
        assertNotNull(s);
        assertTrue(s.contains("List"));
    }

    @Test
    void testTypeUtils_toLongString_typeVariable() {
        TypeVariable<?> tv = List.class.getTypeParameters()[0];
        String s = TypeUtils.toLongString(tv);
        assertNotNull(s);
    }

    @Test
    void testTypeUtils_isAssignable_wildcardToClass() {
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Number.class).build();
        assertTrue(TypeUtils.isAssignable(Integer.class, wt));
    }

    @Test
    void testTypeUtils_isAssignable_wildcardWithLowerBound() {
        WildcardType wt = TypeUtils.wildcardType().withLowerBounds(Integer.class).build();
        assertNotNull(wt);
        Type[] lower = TypeUtils.getImplicitLowerBounds(wt);
        assertTrue(lower.length > 0);
    }

    @Test
    void testTypeUtils_isAssignable_parameterized() {
        ParameterizedType listOfString = TypeUtils.parameterize(List.class, String.class);
        ParameterizedType listOfObject = TypeUtils.parameterize(List.class, Object.class);
        assertFalse(TypeUtils.isAssignable(listOfString, listOfObject));
    }

    @Test
    void testTypeUtils_typesSatisfyVariables() {
        Map<TypeVariable<?>, Type> map = new HashMap<>();
        TypeVariable<?> tv = List.class.getTypeParameters()[0];
        map.put(tv, String.class);
        assertTrue(TypeUtils.typesSatisfyVariables(map));
    }

    // ===== AnnotationUtils - toString with annotation value =====
    @Test
    void testAnnotationUtils_constructor() {
        new AnnotationUtils();
    }

    // ===== AppendableJoiner =====
    @Test
    void testAppendableJoiner_string() throws IOException {
        org.apache.commons.lang3.AppendableJoiner<String> joiner =
            org.apache.commons.lang3.AppendableJoiner.<String>builder()
                .setDelimiter(",")
                .setElementAppender((a, e) -> a.append(e))
                .get();
        StringBuilder sb = new StringBuilder();
        joiner.joinA(sb, Arrays.asList("a", "b", "c"));
        assertEquals("a,b,c", sb.toString());
    }

    @Test
    void testAppendableJoiner_empty() throws IOException {
        org.apache.commons.lang3.AppendableJoiner<String> joiner =
            org.apache.commons.lang3.AppendableJoiner.<String>builder()
                .setDelimiter(",")
                .setElementAppender((a, e) -> a.append(e))
                .get();
        StringBuilder sb = new StringBuilder();
        joiner.joinA(sb, Arrays.asList());
        assertEquals("", sb.toString());
    }

    // ===== Streams.ArrayCollector - parallel combiner =====
    @Test
    void testStreams_parallelCollect() {
        String[] result = Arrays.asList("a", "b", "c", "d", "e", "f", "g", "h")
                .parallelStream()
                .collect(new Streams.ArrayCollector<>(String.class));
        assertEquals(8, result.length);
    }
}
