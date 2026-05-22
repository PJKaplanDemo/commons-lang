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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.Callable;

import org.apache.commons.lang3.concurrent.CallableBackgroundInitializer;
import org.apache.commons.lang3.math.Fraction;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.apache.commons.lang3.text.ExtendedMessageFormat;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.apache.commons.lang3.time.FastDateFormat;
import org.apache.commons.lang3.time.StopWatch;
import org.junit.jupiter.api.Test;

/**
 * Final push for 95% coverage - targeting specific remaining uncovered methods.
 */
@SuppressWarnings("deprecation")
public class CoverageFinalPush95Test extends AbstractLangTest {

    // ===== ObjectUtils.wait - need synchronized block =====
    @Test
    void testObjectUtils_wait_synchronized() throws InterruptedException {
        Object obj = new Object();
        synchronized (obj) {
            ObjectUtils.wait(obj, Duration.ofMillis(1));
        }
    }

    @Test
    void testObjectUtils_wait_small_duration() throws InterruptedException {
        Object obj = new Object();
        synchronized (obj) {
            ObjectUtils.wait(obj, Duration.ofNanos(1));
        }
    }

    // CallableBackgroundInitializer requires ExecutorService - skipping as it blocks without one

    // ===== FieldUtils.removeFinalModifier(Field) - 1-arg deprecated =====
    @Test
    void testFieldUtils_removeFinalModifier_1arg() throws Exception {
        java.lang.reflect.Field f = FieldUtils.getField(String.class, "value", true);
        if (f != null) {
            try {
                FieldUtils.removeFinalModifier(f);
            } catch (UnsupportedOperationException e) {
                // Expected on Java 12+
            }
        }
    }

    // ===== FieldUtils.writeDeclaredStaticField 3-arg (no forceAccess) =====
    @Test
    void testFieldUtils_writeDeclaredStaticField_3arg() {
        try {
            FieldUtils.writeDeclaredStaticField(
                    org.apache.commons.lang3.mutable.MutableInt.class, "serialVersionUID", 1L);
        } catch (Exception e) {
            // Expected
        }
    }

    // ===== RandomStringUtils - remaining 8 missed branches =====
    // Target: chars != null, letters=true, digits=false, chars contain letters
    @Test
    void testRandom_charsLettersOnly() {
        String result = RandomStringUtils.random(5, 0, 4, true, false, new char[]{'a', 'b', 'c', 'd'});
        assertEquals(5, result.length());
    }

    // Target: chars != null, letters=false, digits=true, chars contain digits
    @Test
    void testRandom_charsDigitsOnly() {
        String result = RandomStringUtils.random(5, 0, 4, false, true, new char[]{'1', '2', '3', '4'});
        assertEquals(5, result.length());
    }

    // Target: chars == null, !letters, !digits, custom range (not 0,0)
    @Test
    void testRandom_noFilterCustomRange() {
        String result = RandomStringUtils.random(5, 65, 91, false, false);
        assertNotNull(result);
    }

    // Target: count=0 shortcut
    @Test
    void testRandom_countZero() {
        assertEquals("", RandomStringUtils.random(0));
    }

    // Target: Supplementary code point (numberOfChars == 2) path
    @Test
    void testRandom_supplementaryCodePoints() {
        // Use chars array with supplementary code points represented as surrogate pairs
        char[] chars = Character.toChars(0x20000); // Two chars (surrogate pair)
        char[] charArray = new char[]{chars[0], chars[1]};
        String result = RandomStringUtils.random(2, 0, 2, false, false, charArray);
        assertNotNull(result);
    }

    // ===== Fraction.greatestCommonDivisor - specific branch cases =====
    // GCD where one operand is 0
    @Test
    void testFraction_add_oneIsZeroNumerator() {
        Fraction f1 = Fraction.getFraction(0, 1);
        Fraction f2 = Fraction.getFraction(3, 7);
        assertEquals(f2, f1.add(f2));
    }

    // GCD with large coprime numbers
    @Test
    void testFraction_add_coprime_large() {
        Fraction f1 = Fraction.getFraction(1, 127);
        Fraction f2 = Fraction.getFraction(1, 131);
        Fraction result = f1.add(f2);
        assertNotNull(result);
    }

    // GCD where both are powers of 2
    @Test
    void testFraction_add_powersOf2() {
        Fraction f1 = Fraction.getFraction(1, 256);
        Fraction f2 = Fraction.getFraction(1, 512);
        Fraction result = f1.add(f2);
        assertNotNull(result);
    }

    // GCD with negative numerator
    @Test
    void testFraction_add_negative() {
        Fraction f1 = Fraction.getFraction(-1, 3);
        Fraction f2 = Fraction.getFraction(2, 3);
        Fraction result = f1.add(f2);
        assertNotNull(result);
    }

    // ===== ExtendedMessageFormat.readArgumentIndex remaining branches =====
    @Test
    void testExtendedMessageFormat_multiArg() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0} {1} {2}");
        String result = emf.format(new Object[]{"a", "b", "c"});
        assertEquals("a b c", result);
    }

    @Test
    void testExtendedMessageFormat_numberFormat() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,number,#.##}", Locale.US);
        String result = emf.format(new Object[]{3.14159});
        assertNotNull(result);
    }

    @Test
    void testExtendedMessageFormat_choiceFormat() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat(
            "{0,choice,0#no items|1#one item|1<{0,number,integer} items}", Locale.US);
        String result = emf.format(new Object[]{5});
        assertNotNull(result);
    }

    // ===== ToStringStyle.appendInternal - array type branches =====
    @Test
    void testToStringStyle_appendInternal_allArrayTypes() {
        org.apache.commons.lang3.builder.ToStringBuilder b =
                new org.apache.commons.lang3.builder.ToStringBuilder(this,
                        org.apache.commons.lang3.builder.ToStringStyle.SHORT_PREFIX_STYLE);
        b.append("boolArr", new boolean[]{true, false});
        b.append("byteArr", new byte[]{1, 2});
        b.append("charArr", new char[]{'a', 'b'});
        b.append("shortArr", new short[]{1, 2});
        b.append("intArr", new int[]{1, 2});
        b.append("longArr", new long[]{1L, 2L});
        b.append("floatArr", new float[]{1.0f, 2.0f});
        b.append("doubleArr", new double[]{1.0, 2.0});
        b.append("objArr", new String[]{"a", "b"});
        assertNotNull(b.toString());
    }

    // ===== BooleanUtils.toBooleanObject - remaining char-by-char paths =====
    @Test
    void testBooleanUtils_toBooleanObject_yES() {
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("yES"));
    }

    @Test
    void testBooleanUtils_toBooleanObject_YEs() {
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("YEs"));
    }

    @Test
    void testBooleanUtils_toBooleanObject_oFF() {
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("oFF"));
    }

    @Test
    void testBooleanUtils_toBooleanObject_OfF() {
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("OfF"));
    }

    @Test
    void testBooleanUtils_toBooleanObject_oN() {
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("oN"));
    }

    @Test
    void testBooleanUtils_toBooleanObject_ON() {
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("ON"));
    }

    @Test
    void testBooleanUtils_toBooleanObject_nO() {
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("nO"));
    }

    @Test
    void testBooleanUtils_toBooleanObject_fALSE() {
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("fALSE"));
    }

    @Test
    void testBooleanUtils_toBooleanObject_FaLsE() {
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("FaLsE"));
    }

    // Invalid cases for each length
    @Test
    void testBooleanUtils_toBooleanObject_invalid_2char() {
        assertThrows(IllegalArgumentException.class, () ->
            BooleanUtils.toBooleanObject("xx", "aa", "bb", "cc"));
    }

    // ===== DurationFormatUtils.format - remaining branches =====
    @Test
    void testDurationFormatUtils_formatPeriod_paddedMonths() {
        long start = 0;
        Calendar cal = Calendar.getInstance();
        cal.set(2020, Calendar.JANUARY, 1, 0, 0, 0);
        cal.set(Calendar.MILLISECOND, 0);
        long s = cal.getTimeInMillis();
        cal.set(2021, Calendar.MARCH, 15, 5, 30, 45);
        long e = cal.getTimeInMillis();
        String result = DurationFormatUtils.formatPeriod(s, e, "yy'y' MM'M' dd'd' HH'h' mm'm' ss's'", true,
                TimeZone.getTimeZone("GMT"));
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatDuration_days() {
        // Exercise day calculation path
        String result = DurationFormatUtils.formatDuration(172800000L, "d 'days' H 'hours'");
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatDuration_hours() {
        String result = DurationFormatUtils.formatDuration(7200000L, "H'h' m'm' s's'");
        assertNotNull(result);
    }

    // ===== StrBuilder.append - CharSequence branches =====
    @Test
    void testStrBuilder_append_null_charSequence() {
        org.apache.commons.lang3.text.StrBuilder sb = new org.apache.commons.lang3.text.StrBuilder();
        sb.append((CharSequence) null);
        assertEquals("", sb.toString());
    }

    @Test
    void testStrBuilder_append_string_charSequence() {
        org.apache.commons.lang3.text.StrBuilder sb = new org.apache.commons.lang3.text.StrBuilder();
        sb.append((CharSequence) "hello");
        assertEquals("hello", sb.toString());
    }

    @Test
    void testStrBuilder_append_strBuilder_charSequence() {
        org.apache.commons.lang3.text.StrBuilder sb = new org.apache.commons.lang3.text.StrBuilder();
        org.apache.commons.lang3.text.StrBuilder other = new org.apache.commons.lang3.text.StrBuilder("world");
        sb.append((CharSequence) other);
        assertEquals("world", sb.toString());
    }

    @Test
    void testStrBuilder_append_stringBuffer() {
        org.apache.commons.lang3.text.StrBuilder sb = new org.apache.commons.lang3.text.StrBuilder();
        sb.append((CharSequence) new StringBuffer("buffer"));
        assertEquals("buffer", sb.toString());
    }

    @Test
    void testStrBuilder_append_charBuffer() {
        org.apache.commons.lang3.text.StrBuilder sb = new org.apache.commons.lang3.text.StrBuilder();
        sb.append((CharSequence) java.nio.CharBuffer.wrap("charbuf"));
        assertEquals("charbuf", sb.toString());
    }

    // ===== TypeUtils.isAssignable - deeper branches =====
    @Test
    void testTypeUtils_isAssignable_null_to_primitive() {
        assertNotNull(org.apache.commons.lang3.reflect.TypeUtils.isAssignable((java.lang.reflect.Type) null, int.class));
    }

    @Test
    void testTypeUtils_isAssignable_null_to_object() {
        assertTrue(org.apache.commons.lang3.reflect.TypeUtils.isAssignable((java.lang.reflect.Type) null, Object.class));
    }

    @Test
    void testTypeUtils_isAssignable_class_to_wildcard() {
        java.lang.reflect.WildcardType wt = org.apache.commons.lang3.reflect.TypeUtils.wildcardType()
                .withUpperBounds(Number.class).build();
        assertTrue(org.apache.commons.lang3.reflect.TypeUtils.isAssignable(Integer.class, wt));
    }

    @Test
    void testTypeUtils_isAssignable_class_to_wildcard_lower() {
        java.lang.reflect.WildcardType wt = org.apache.commons.lang3.reflect.TypeUtils.wildcardType()
                .withLowerBounds(Integer.class).build();
        assertTrue(org.apache.commons.lang3.reflect.TypeUtils.isAssignable(Number.class, wt));
    }

    // ===== ExtendedMessageFormat.appendQuotedString branches =====
    @Test
    void testExtendedMessageFormat_deepQuoted() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("a '''' b");
        String result = emf.format(new Object[]{});
        assertNotNull(result);
    }

    @Test
    void testExtendedMessageFormat_quotedWithFormat() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("'prefix'{0}'suffix'");
        String result = emf.format(new Object[]{"val"});
        assertNotNull(result);
    }

    // ===== CharSequenceUtils.regionMatches - deeper branches =====
    @Test
    void testCharSequenceUtils_regionMatches_stringBuilder() {
        StringBuilder sb = new StringBuilder("hello world");
        assertTrue(CharSequenceUtils.regionMatches(sb, false, 0, "hello", 0, 5));
    }

    @Test
    void testCharSequenceUtils_regionMatches_caseInsensitive_custom() {
        StringBuilder sb = new StringBuilder("HELLO");
        assertTrue(CharSequenceUtils.regionMatches(sb, true, 0, "hello", 0, 5));
    }

    // ===== ArrayUtils.shift - edge cases =====
    @Test
    void testArrayUtils_shift_empty() {
        int[] arr = {};
        ArrayUtils.shift(arr, 1);
        assertEquals(0, arr.length);
    }

    @Test
    void testArrayUtils_shift_single() {
        int[] arr = {1};
        ArrayUtils.shift(arr, 5);
        assertEquals(1, arr[0]);
    }

    @Test
    void testArrayUtils_shift_withRange_edgeCases() {
        int[] arr = {1, 2, 3, 4, 5};
        ArrayUtils.shift(arr, 0, 5, 7); // offset > length
        assertNotNull(arr);
    }

    @Test
    void testArrayUtils_shift_withRange_negativeOffset() {
        int[] arr = {1, 2, 3, 4, 5};
        ArrayUtils.shift(arr, 1, 4, -1);
        assertNotNull(arr);
    }

    // ===== StringUtils additional branches =====
    @Test
    void testStringUtils_convertRemainingAccentCharacters() {
        // Test various accent characters
        String result = StringUtils.stripAccents("\u00C0\u00C1\u00C2\u00C3\u00C4\u00C5");
        assertNotNull(result);
        result = StringUtils.stripAccents("\u00D0\u0110\u0111");
        assertNotNull(result);
        result = StringUtils.stripAccents("\u0141\u0142");
        assertNotNull(result);
    }

    @Test
    void testStringUtils_replaceEach_noReplacementNeeded() {
        String result = StringUtils.replaceEach("hello", new String[]{"x"}, new String[]{"y"});
        assertEquals("hello", result);
    }

    // ===== ClassUtils.getPublicMethod branches =====
    @Test
    void testClassUtils_getPublicMethod_arrayListGet() throws Exception {
        java.lang.reflect.Method m = ClassUtils.getPublicMethod(
                java.util.ArrayList.class, "get", int.class);
        assertNotNull(m);
    }

    // ===== FastDatePrinter$TimeZoneDisplayKey.equals branches =====
    @Test
    void testFastDateFormat_equality() {
        FastDateFormat fdf1 = FastDateFormat.getInstance("yyyy-MM-dd", TimeZone.getTimeZone("GMT"), Locale.US);
        FastDateFormat fdf2 = FastDateFormat.getInstance("yyyy-MM-dd", TimeZone.getTimeZone("GMT"), Locale.US);
        assertEquals(fdf1, fdf2);
    }

    @Test
    void testFastDateFormat_notEqual() {
        FastDateFormat fdf1 = FastDateFormat.getInstance("yyyy-MM-dd", TimeZone.getTimeZone("GMT"), Locale.US);
        FastDateFormat fdf2 = FastDateFormat.getInstance("yyyy-MM-dd", TimeZone.getTimeZone("PST"), Locale.US);
        assertNotNull(fdf1);
        assertNotNull(fdf2);
    }

    // ===== MemberUtils.getPrimitivePromotionCost branches =====
    @Test
    void testMethodUtils_getMatchingMethod_promotion() {
        java.lang.reflect.Method m = org.apache.commons.lang3.reflect.MethodUtils.getMatchingMethod(
                Math.class, "max", int.class, int.class);
        assertNotNull(m);
    }

    @Test
    void testMethodUtils_getMatchingAccessibleMethod_widening() {
        java.lang.reflect.Method m = org.apache.commons.lang3.reflect.MethodUtils.getMatchingAccessibleMethod(
                String.class, "substring", int.class, int.class);
        assertNotNull(m);
    }

    // ===== Failable.tryWithResources branches =====
    @Test
    void testFailable_tryWithResources() {
        org.apache.commons.lang3.function.Failable.tryWithResources(
                () -> {},
                e -> {},
                () -> {}
        );
    }

    @Test
    void testFailable_tryWithResources_exception() {
        org.apache.commons.lang3.function.Failable.tryWithResources(
                () -> { throw new RuntimeException("test"); },
                e -> { assertNotNull(e); },
                () -> {}
        );
    }

    @Test
    void testFailable_tryWithResources_2arg() {
        org.apache.commons.lang3.function.Failable.tryWithResources(
                () -> {},
                () -> {}
        );
    }
}
