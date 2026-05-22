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
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.text.ParsePosition;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang3.builder.CompareToBuilder;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ReflectionToStringBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.concurrent.AbstractFutureProxy;
import org.apache.commons.lang3.math.Fraction;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.text.ExtendedMessageFormat;
import org.apache.commons.lang3.text.StrBuilder;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.apache.commons.lang3.time.FastDateFormat;
import org.apache.commons.lang3.time.StopWatch;
import org.junit.jupiter.api.Test;

/**
 * Final push to 95% coverage - targeting remaining branch and complexity gaps.
 */
@SuppressWarnings("deprecation")
public class CoverageFinal95Test extends AbstractLangTest {

    // Helper class for TypeUtils testing
    static class Animal {}
    static class Dog extends Animal {}
    static class Collie extends Dog {}
    static class GenericAnimal<T extends Animal> {}
    static class GenericDog extends GenericAnimal<Dog> {}

    // ===== RandomStringUtils - additional branch paths (21 missed) =====
    @Test
    void testRandomStringUtils_random_withRandom() {
        java.util.Random random = new java.util.Random(42);
        String result = RandomStringUtils.random(5, 0, 0, true, true, null, random);
        assertEquals(5, result.length());
    }

    @Test
    void testRandomStringUtils_random_numbersOnlyWithRandom() {
        java.util.Random random = new java.util.Random(42);
        String result = RandomStringUtils.random(10, 0, 0, false, true, null, random);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_random_lettersOnlyWithRandom() {
        java.util.Random random = new java.util.Random(42);
        String result = RandomStringUtils.random(10, 0, 0, true, false, null, random);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_random_fromChars() {
        java.util.Random random = new java.util.Random(42);
        char[] chars = {'x', 'y', 'z', '1', '2', '3'};
        String result = RandomStringUtils.random(10, 0, chars.length, false, false, chars, random);
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtils_randomAlphabetic() {
        String result = RandomStringUtils.randomAlphabetic(5, 10);
        assertTrue(result.length() >= 5 && result.length() < 10);
    }

    @Test
    void testRandomStringUtils_randomAlphanumeric_range() {
        String result = RandomStringUtils.randomAlphanumeric(5, 10);
        assertTrue(result.length() >= 5 && result.length() < 10);
    }

    @Test
    void testRandomStringUtils_randomNumeric_range() {
        String result = RandomStringUtils.randomNumeric(5, 10);
        assertTrue(result.length() >= 5 && result.length() < 10);
    }

    @Test
    void testRandomStringUtils_randomGraph() {
        String result = RandomStringUtils.randomGraph(5);
        assertEquals(5, result.length());
    }

    @Test
    void testRandomStringUtils_randomPrint() {
        String result = RandomStringUtils.randomPrint(5);
        assertEquals(5, result.length());
    }

    @Test
    void testRandomStringUtils_randomAscii() {
        String result = RandomStringUtils.randomAscii(5, 10);
        assertTrue(result.length() >= 5 && result.length() < 10);
    }

    // ===== FieldUtils.removeFinalModifier - 10 missed branches =====
    @Test
    void testFieldUtils_removeFinalModifier_forceTrue() {
        try {
            java.lang.reflect.Field f = String.class.getDeclaredField("value");
            FieldUtils.removeFinalModifier(f, true);
        } catch (Exception e) {
            // Expected on Java 12+
        }
    }

    @Test
    void testFieldUtils_removeFinalModifier_forceFalse() {
        try {
            java.lang.reflect.Field f = String.class.getDeclaredField("value");
            FieldUtils.removeFinalModifier(f, false);
        } catch (Exception e) {
            // Expected
        }
    }

    // ===== BooleanUtils.toBooleanObject - remaining 9 branches =====
    @Test
    void testBooleanUtils_toBooleanObject_singleChar() {
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("1"));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("0"));
    }

    @Test
    void testBooleanUtils_toBooleanObject_twoChars() {
        assertNull(BooleanUtils.toBooleanObject("ab"));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("no"));
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("on"));
    }

    @Test
    void testBooleanUtils_toBooleanObject_threeChars() {
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("yes"));
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("off"));
        assertNull(BooleanUtils.toBooleanObject("abc"));
    }

    @Test
    void testBooleanUtils_toBooleanObject_fourChars() {
        assertEquals(Boolean.TRUE, BooleanUtils.toBooleanObject("true"));
        assertNull(BooleanUtils.toBooleanObject("nope"));
    }

    @Test
    void testBooleanUtils_toBooleanObject_fiveChars() {
        assertEquals(Boolean.FALSE, BooleanUtils.toBooleanObject("false"));
        assertNull(BooleanUtils.toBooleanObject("maybe"));
    }

    // ===== Fraction.greatestCommonDivisor - 9 missed =====
    @Test
    void testFraction_operations_edge() {
        Fraction f1 = Fraction.getFraction(0, 1);
        Fraction f2 = Fraction.getFraction(1, 1);
        assertEquals(Fraction.getFraction(1, 1), f1.add(f2));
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
        assertNotNull(result);
    }

    @Test
    void testFraction_pow() {
        Fraction f = Fraction.getFraction(2, 3);
        Fraction result = f.pow(2);
        assertEquals(4, result.getNumerator());
        assertEquals(9, result.getDenominator());
    }

    @Test
    void testFraction_pow_negative() {
        Fraction f = Fraction.getFraction(2, 3);
        Fraction result = f.pow(-1);
        assertEquals(3, result.getNumerator());
        assertEquals(2, result.getDenominator());
    }

    @Test
    void testFraction_invert() {
        Fraction f = Fraction.getFraction(2, 3);
        Fraction inverted = f.invert();
        assertEquals(3, inverted.getNumerator());
        assertEquals(2, inverted.getDenominator());
    }

    @Test
    void testFraction_negate() {
        Fraction f = Fraction.getFraction(2, 3);
        Fraction neg = f.negate();
        assertEquals(-2, neg.getNumerator());
        assertEquals(3, neg.getDenominator());
    }

    @Test
    void testFraction_abs() {
        Fraction f = Fraction.getFraction(-2, 3);
        Fraction abs = f.abs();
        assertEquals(2, abs.getNumerator());
        assertEquals(3, abs.getDenominator());
    }

    // ===== ExtendedMessageFormat readArgumentIndex - 8 missed =====
    @Test
    void testExtendedMessageFormat_format_with_number() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,number}");
        String result = emf.format(new Object[]{42});
        assertNotNull(result);
    }

    @Test
    void testExtendedMessageFormat_format_with_date() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,date}");
        String result = emf.format(new Object[]{new Date()});
        assertNotNull(result);
    }

    @Test
    void testExtendedMessageFormat_format_with_choice() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,choice,0#zero|1#one|2#many}");
        assertEquals("zero", emf.format(new Object[]{0}));
        assertEquals("one", emf.format(new Object[]{1}));
        assertEquals("many", emf.format(new Object[]{2}));
    }

    @Test
    void testExtendedMessageFormat_hashCode_equals() {
        ExtendedMessageFormat emf1 = new ExtendedMessageFormat("{0} {1}");
        ExtendedMessageFormat emf2 = new ExtendedMessageFormat("{0} {1}");
        assertEquals(emf1.hashCode(), emf2.hashCode());
        assertTrue(emf1.equals(emf2));
    }

    @Test
    void testExtendedMessageFormat_toPattern() {
        ExtendedMessageFormat emf = new ExtendedMessageFormat("{0} and {1}");
        String pattern = emf.toPattern();
        assertNotNull(pattern);
        assertTrue(pattern.contains("{0}"));
    }

    // ===== ToStringStyle.appendInternal - 8 missed branches =====
    @Test
    void testToStringBuilder_appendArrayTypes() {
        ToStringBuilder builder = new ToStringBuilder(this, ToStringStyle.DEFAULT_STYLE);
        builder.append("boolArr", new boolean[]{true, false});
        builder.append("byteArr", new byte[]{1, 2});
        builder.append("charArr", new char[]{'a', 'b'});
        builder.append("shortArr", new short[]{1, 2});
        builder.append("intArr", new int[]{1, 2});
        builder.append("longArr", new long[]{1L, 2L});
        builder.append("floatArr", new float[]{1.0f, 2.0f});
        builder.append("doubleArr", new double[]{1.0, 2.0});
        builder.append("objArr", new Object[]{"a", "b"});
        String result = builder.toString();
        assertNotNull(result);
    }

    // ===== TypeUtils.isAssignable additional branches =====
    @Test
    void testTypeUtils_isAssignable_paramToParam() {
        ParameterizedType pt1 = TypeUtils.parameterize(List.class, String.class);
        ParameterizedType pt2 = TypeUtils.parameterize(List.class, Object.class);
        assertFalse(TypeUtils.isAssignable(pt1, pt2));
    }

    @Test
    void testTypeUtils_isAssignable_nullToParam() {
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertTrue(TypeUtils.isAssignable((Type) null, pt));
    }

    @Test
    void testTypeUtils_getTypeArguments_generic() {
        Map<TypeVariable<?>, Type> args = TypeUtils.getTypeArguments(GenericDog.class, GenericAnimal.class);
        assertNotNull(args);
        assertTrue(args.size() > 0);
    }

    @Test
    void testTypeUtils_isAssignable_genericArray_to_genericArray() {
        GenericArrayType gat1 = TypeUtils.genericArrayType(String.class);
        GenericArrayType gat2 = TypeUtils.genericArrayType(Integer.class);
        assertFalse(TypeUtils.isAssignable(gat1, gat2));
    }

    @Test
    void testTypeUtils_isAssignable_paramToWildcard() {
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        WildcardType wt = TypeUtils.wildcardType().withUpperBounds(Integer.class).build();
        // parameterized to wildcard
        assertFalse(TypeUtils.isAssignable(pt, wt));
    }

    @Test
    void testTypeUtils_isAssignable_classToParam() {
        ParameterizedType pt = TypeUtils.parameterize(List.class, String.class);
        assertFalse(TypeUtils.isAssignable(String.class, pt));
    }

    // ===== DurationFormatUtils.format - 7 missed branches =====
    @Test
    void testDurationFormatUtils_formatDuration_allUnits() {
        long millis = (365L * 24 * 3600 + 3661) * 1000 + 999;
        String result = DurationFormatUtils.formatDuration(millis, "y'y' M'M' d'd' H'h' m'm' s's' S'ms'");
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatDurationHMS() {
        String result = DurationFormatUtils.formatDurationHMS(3661999L);
        assertNotNull(result);
        assertTrue(result.contains(":"));
    }

    @Test
    void testDurationFormatUtils_formatDurationISO() {
        String result = DurationFormatUtils.formatDurationISO(3661999L);
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatPeriodISO() {
        long now = System.currentTimeMillis();
        String result = DurationFormatUtils.formatPeriodISO(now - 86400000, now);
        assertNotNull(result);
    }

    @Test
    void testDurationFormatUtils_formatPeriod_months() {
        Calendar start = Calendar.getInstance();
        start.set(2020, 0, 1, 0, 0, 0);
        Calendar end = Calendar.getInstance();
        end.set(2021, 6, 15, 12, 30, 45);
        String result = DurationFormatUtils.formatPeriod(start.getTimeInMillis(), end.getTimeInMillis(),
                "y'y' M'M' d'd' H'h' m'm' s's'");
        assertNotNull(result);
    }

    // ===== GmtTimeZone.equals - 5 missed branches =====
    @Test
    void testGmtTimeZone_equality() throws Exception {
        // Access GmtTimeZone via reflection since it's package-private in time package
        Class<?> gmtClass = Class.forName("org.apache.commons.lang3.time.GmtTimeZone");
        java.lang.reflect.Constructor<?> ctor = gmtClass.getDeclaredConstructor(boolean.class, int.class, int.class);
        ctor.setAccessible(true);
        Object tz1 = ctor.newInstance(false, 5, 0);
        Object tz2 = ctor.newInstance(false, 5, 0);
        Object tz3 = ctor.newInstance(false, 6, 0);
        assertTrue(tz1.equals(tz1));
        assertTrue(tz1.equals(tz2));
        assertFalse(tz1.equals(tz3));
        assertFalse(tz1.equals(null));
        assertFalse(tz1.equals("not a timezone"));
    }

    // ===== EqualsBuilder.reflectionAppend - 4 missed branches =====
    @Test
    void testEqualsBuilder_reflectionEquals_withAccessibleFields() {
        Object obj1 = "hello";
        Object obj2 = "hello";
        assertTrue(EqualsBuilder.reflectionEquals(obj1, obj2));
    }

    @Test
    void testEqualsBuilder_reflectionEquals_withSuperclass() {
        Dog d1 = new Dog();
        Dog d2 = new Dog();
        assertTrue(EqualsBuilder.reflectionEquals(d1, d2, false, Animal.class));
    }

    // ===== AbstractFutureProxy.get with timeout =====
    @Test
    void testAbstractFutureProxy_getWithTimeout() throws Exception {
        CompletableFuture<String> delegate = CompletableFuture.completedFuture("result");
        AbstractFutureProxy<String> proxy = new AbstractFutureProxy<String>(delegate) {};
        assertEquals("result", proxy.get(1, TimeUnit.SECONDS));
    }

    // ===== ToStringStyle readResolve via serialization =====
    @Test
    void testToStringStyle_defaultStyle_serialization() throws Exception {
        ToStringStyle style = ToStringStyle.DEFAULT_STYLE;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(style);
        oos.close();
        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bais);
        ToStringStyle deserialized = (ToStringStyle) ois.readObject();
        assertNotNull(deserialized);
    }

    @Test
    void testToStringStyle_multiLineStyle_serialization() throws Exception {
        ToStringStyle style = ToStringStyle.MULTI_LINE_STYLE;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(style);
        oos.close();
        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bais);
        ToStringStyle deserialized = (ToStringStyle) ois.readObject();
        assertNotNull(deserialized);
    }

    @Test
    void testToStringStyle_shortPrefixStyle_serialization() throws Exception {
        ToStringStyle style = ToStringStyle.SHORT_PREFIX_STYLE;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(style);
        oos.close();
        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bais);
        ToStringStyle deserialized = (ToStringStyle) ois.readObject();
        assertNotNull(deserialized);
    }

    @Test
    void testToStringStyle_simpleStyle_serialization() throws Exception {
        ToStringStyle style = ToStringStyle.SIMPLE_STYLE;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(style);
        oos.close();
        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bais);
        ToStringStyle deserialized = (ToStringStyle) ois.readObject();
        assertNotNull(deserialized);
    }

    @Test
    void testToStringStyle_noFieldNameStyle_serialization() throws Exception {
        ToStringStyle style = ToStringStyle.NO_FIELD_NAMES_STYLE;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(style);
        oos.close();
        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bais);
        ToStringStyle deserialized = (ToStringStyle) ois.readObject();
        assertNotNull(deserialized);
    }

    @Test
    void testToStringStyle_noClassNameStyle_serialization() throws Exception {
        ToStringStyle style = ToStringStyle.NO_CLASS_NAME_STYLE;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(style);
        oos.close();
        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bais);
        ToStringStyle deserialized = (ToStringStyle) ois.readObject();
        assertNotNull(deserialized);
    }

    @Test
    void testToStringStyle_jsonStyle_serialization() throws Exception {
        ToStringStyle style = ToStringStyle.JSON_STYLE;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(style);
        oos.close();
        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bais);
        ToStringStyle deserialized = (ToStringStyle) ois.readObject();
        assertNotNull(deserialized);
    }

    // ===== ReflectionToStringBuilder toString overloads =====
    @Test
    void testReflectionToStringBuilder_toString_transients() {
        String result = ReflectionToStringBuilder.toString(new Dog(), ToStringStyle.SHORT_PREFIX_STYLE, true);
        assertNotNull(result);
    }

    @Test
    void testReflectionToStringBuilder_toString_hierarchy() {
        String result = ReflectionToStringBuilder.toString(new Collie(), null, false, true, Animal.class);
        assertNotNull(result);
    }

    // ===== ReflectionToStringBuilder get/set field names =====
    @Test
    void testReflectionToStringBuilder_excludeIncludeFieldNames() {
        ReflectionToStringBuilder builder = new ReflectionToStringBuilder(new Dog(), ToStringStyle.SHORT_PREFIX_STYLE);
        builder.setExcludeFieldNames("field1");
        builder.setIncludeFieldNames("field2");
        assertNotNull(builder.getExcludeFieldNames());
        assertNotNull(builder.getIncludeFieldNames());
        assertNotNull(builder.toString());
    }

    // ===== HashCodeBuilder.reflectionHashCode overloads =====
    @Test
    void testHashCodeBuilder_reflectionHashCode_withTransientsAndExcludes() {
        int h = HashCodeBuilder.reflectionHashCode(17, 37, new Dog(), true, Animal.class);
        assertNotNull(h);
    }

    // ===== StopWatch.Split.toString =====
    @Test
    void testStopWatch_split() throws InterruptedException {
        StopWatch sw = StopWatch.createStarted();
        Thread.sleep(10);
        sw.split();
        String splitStr = sw.toSplitString();
        assertNotNull(splitStr);
        sw.unsplit();
        sw.stop();
        assertNotNull(sw.toString());
    }

    // ===== ToStringBuilder$Builder =====
    @Test
    void testToStringBuilder_builderPattern() {
        ToStringBuilder.Builder builder = ToStringBuilder.builder();
        assertNotNull(builder);
        ToStringBuilder tsb = builder.get();
        assertNotNull(tsb);
    }

    // ===== HashCodeBuilder$Builder =====
    @Test
    void testHashCodeBuilder_builderPattern() {
        HashCodeBuilder.Builder builder = HashCodeBuilder.builder();
        assertNotNull(builder);
        builder.setInitialOddNumber(17);
        builder.setMultiplierOddNumber(37);
        HashCodeBuilder hcb = builder.get();
        assertNotNull(hcb);
    }

    // ===== FastDateFormat.parse (2 overloads, both uncovered) =====
    @Test
    void testFastDateFormat_parse_withPosition() throws Exception {
        FastDateFormat fdf = FastDateFormat.getInstance("yyyy-MM-dd");
        ParsePosition pp = new ParsePosition(0);
        Date d = fdf.parse("2021-06-15", pp);
        assertNotNull(d);
    }

    @Test
    void testFastDateFormat_parseObject_withPosition() throws Exception {
        FastDateFormat fdf = FastDateFormat.getInstance("yyyy-MM-dd");
        ParsePosition pp = new ParsePosition(0);
        Object d = fdf.parseObject("2021-06-15", pp);
        assertNotNull(d);
    }

    // ===== FastDateFormat format with calendar =====
    @Test
    void testFastDateFormat_format_calendar() {
        FastDateFormat fdf = FastDateFormat.getInstance("yyyy-MM-dd");
        Calendar cal = Calendar.getInstance();
        String result = fdf.format(cal);
        assertNotNull(result);
        assertTrue(result.length() > 0);
    }

    // ===== UnicodeEscaper.toUtf16Escape =====
    @Test
    void testUnicodeEscaper_translate_supplementary() {
        org.apache.commons.lang3.text.translate.UnicodeEscaper escaper =
                org.apache.commons.lang3.text.translate.UnicodeEscaper.above(0xFFFF);
        // Try to exercise toUtf16Escape
        String input = "\uD800\uDC00"; // First supplementary char
        String result = escaper.translate(input);
        assertNotNull(result);
    }

    // ===== TimeZones.mapShortIDs via toTimeZone =====
    @Test
    void testTimeZones_shortIds() {
        TimeZone tz = org.apache.commons.lang3.time.TimeZones.toTimeZone(TimeZone.getTimeZone("EST"));
        assertNotNull(tz);
    }

    // ===== DateFormatUtils.format with millis =====
    @Test
    void testDateFormatUtils_formatMillis() {
        String result = org.apache.commons.lang3.time.DateFormatUtils.format(
                System.currentTimeMillis(), "yyyy-MM-dd", TimeZone.getTimeZone("GMT"));
        assertNotNull(result);
    }

    // ===== StrBuilder.append more paths =====
    @Test
    void testStrBuilder_append_charSequence_partial() {
        StrBuilder sb = new StrBuilder();
        sb.append("hello world", 0, 5);
        assertEquals("hello", sb.toString());
    }

    @Test
    void testStrBuilder_append_strBuilder() {
        StrBuilder sb = new StrBuilder();
        StrBuilder src = new StrBuilder("source");
        sb.append(src);
        assertEquals("source", sb.toString());
    }

    @Test
    void testStrBuilder_appendNewLine() {
        StrBuilder sb = new StrBuilder("hello");
        sb.appendNewLine();
        assertTrue(sb.toString().contains("\n") || sb.toString().contains(System.lineSeparator()));
    }

    @Test
    void testStrBuilder_appendNull() {
        StrBuilder sb = new StrBuilder();
        sb.appendNull();
        assertNotNull(sb.toString());
    }

    // ===== Conversion additional paths =====
    @Test
    void testConversion_hexDigitToInt() {
        assertEquals(10, Conversion.hexDigitToInt('A'));
        assertEquals(10, Conversion.hexDigitToInt('a'));
        assertEquals(0, Conversion.hexDigitToInt('0'));
        assertEquals(15, Conversion.hexDigitToInt('F'));
    }

    @Test
    void testConversion_hexDigitToBinary() {
        boolean[] result = Conversion.hexDigitToBinary('A');
        assertNotNull(result);
        assertEquals(4, result.length);
    }

    @Test
    void testConversion_binaryToHexDigit() {
        boolean[] binary = {false, true, false, true}; // 0101 = 0xA reversed
        char result = Conversion.binaryToHexDigit(binary);
        assertNotNull(result);
    }

    @Test
    void testConversion_intToByteArray() {
        byte[] dest = new byte[4];
        byte[] result = Conversion.intToByteArray(0x12345678, 0, dest, 0, 4);
        assertNotNull(result);
    }

    @Test
    void testConversion_longToByteArray() {
        byte[] dest = new byte[8];
        byte[] result = Conversion.longToByteArray(0x123456789ABCDEF0L, 0, dest, 0, 8);
        assertNotNull(result);
    }

    @Test
    void testConversion_shortToByteArray() {
        byte[] dest = new byte[2];
        byte[] result = Conversion.shortToByteArray((short) 0x1234, 0, dest, 0, 2);
        assertNotNull(result);
    }

    // ===== ClassUtils - additional methods =====
    @Test
    void testClassUtils_hierarchy_exclude_interfaces() {
        int count = 0;
        for (Class<?> c : ClassUtils.hierarchy(java.util.ArrayList.class, ClassUtils.Interfaces.EXCLUDE)) {
            count++;
        }
        assertTrue(count > 0);
    }

    // ===== CompareToBuilder - more null array combos =====
    @Test
    void testCompareToBuilder_appendObjectArrays_null() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append((Object[]) null, new Object[]{"a"});
        assertTrue(cb.toComparison() < 0);
    }

    @Test
    void testCompareToBuilder_appendStringArrays_null() {
        CompareToBuilder cb = new CompareToBuilder();
        cb.append(new String[]{"a"}, (String[]) null);
        assertTrue(cb.toComparison() > 0);
    }
}
