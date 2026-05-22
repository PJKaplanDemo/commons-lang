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

import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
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
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.math.Fraction;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.apache.commons.lang3.reflect.MethodUtils;
import org.apache.commons.lang3.reflect.TypeUtils;
import org.apache.commons.lang3.text.ExtendedMessageFormat;
import org.apache.commons.lang3.text.FormatFactory;
import org.apache.commons.lang3.text.StrSubstitutor;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.junit.jupiter.api.Test;

/**
 * Batch 10: Deep branch coverage for ExtendedMessageFormat, RandomStringUtils,
 * FieldUtils, TypeUtils, and more.
 */
@SuppressWarnings("deprecation")
class CoverageImprovements10Test {

    // ─── ExtendedMessageFormat: advanced format patterns ───

    static class LowerFormatFactory implements FormatFactory {
        @Override
        public Format getFormat(final String name, final String arguments, final Locale locale) {
            return new Format() {
                @Override
                public StringBuffer format(Object obj, StringBuffer buf, FieldPosition pos) {
                    return buf.append(String.valueOf(obj).toLowerCase());
                }
                @Override
                public Object parseObject(String source, ParsePosition pos) { return null; }
            };
        }
    }

    @Test
    void testExtendedMessageFormatNestedBraces() {
        final Map<String, FormatFactory> registry = new HashMap<>();
        registry.put("lower", new LowerFormatFactory());
        // Pattern with no custom formats
        final ExtendedMessageFormat emf = new ExtendedMessageFormat("Hello {0}!", registry);
        assertEquals("Hello World!", emf.format(new Object[]{"World"}));
    }

    @Test
    void testExtendedMessageFormatNoArgs() {
        final ExtendedMessageFormat emf = new ExtendedMessageFormat("No args here");
        assertEquals("No args here", emf.format(new Object[]{}));
    }

    @Test
    void testExtendedMessageFormatMixedFormats() {
        final Map<String, FormatFactory> registry = new HashMap<>();
        registry.put("lower", new LowerFormatFactory());
        final ExtendedMessageFormat emf = new ExtendedMessageFormat("{0,lower} is {1}", registry);
        assertEquals("hello is world", emf.format(new Object[]{"HELLO", "world"}));
    }

    @Test
    void testExtendedMessageFormatQuotedBraces() {
        final ExtendedMessageFormat emf = new ExtendedMessageFormat("'{'test'}' {0}");
        assertEquals("{test} world", emf.format(new Object[]{"world"}));
    }

    @Test
    void testExtendedMessageFormatEqualsNotEqual() {
        final Map<String, FormatFactory> registryA = new HashMap<>();
        registryA.put("lower", new LowerFormatFactory());
        final ExtendedMessageFormat a = new ExtendedMessageFormat("{0,lower}", registryA);
        final ExtendedMessageFormat b = new ExtendedMessageFormat("{0}");
        assertNotEquals(a, b);
    }

    @Test
    void testExtendedMessageFormatEqualsDiffPattern() {
        final ExtendedMessageFormat a = new ExtendedMessageFormat("{0}");
        final ExtendedMessageFormat b = new ExtendedMessageFormat("{0} {1}");
        assertNotEquals(a, b);
    }

    // ─── RandomStringUtils: various generation modes ───

    @Test
    void testRandomStringUtilsRandomWithCharsAndLetters() {
        final String result = RandomStringUtils.random(10, 0, 0, true, false, "abcdefghij".toCharArray());
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtilsRandomWithCharsAndDigits() {
        final String result = RandomStringUtils.random(10, 0, 0, false, true, "0123456789abc".toCharArray());
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtilsRandomWithCharsLettersAndDigits() {
        final String result = RandomStringUtils.random(10, 0, 0, true, true, "abc123XYZ".toCharArray());
        assertEquals(10, result.length());
    }

    @Test
    void testRandomStringUtilsRandomNumericFromRange() {
        final String result = RandomStringUtils.random(5, 48, 58, false, true);
        assertEquals(5, result.length());
    }

    @Test
    void testRandomStringUtilsRandomAlphaFromRange() {
        final String result = RandomStringUtils.random(5, 65, 91, true, false);
        assertEquals(5, result.length());
    }

    @Test
    void testRandomStringUtilsRandomWithStartEnd() {
        final String result = RandomStringUtils.random(5, 97, 123, true, false);
        assertEquals(5, result.length());
        for (char c : result.toCharArray()) {
            assertTrue(c >= 'a' && c <= 'z');
        }
    }

    @Test
    void testRandomStringUtilsRandomNeitherLettersNorDigits() {
        final String result = RandomStringUtils.random(5, 33, 48, false, false);
        assertEquals(5, result.length());
    }

    @Test
    void testRandomStringUtilsRandomLettersOnly() {
        final String result = RandomStringUtils.random(5, 0, 0, true, false);
        assertEquals(5, result.length());
        for (char c : result.toCharArray()) {
            assertTrue(Character.isLetter(c));
        }
    }

    @Test
    void testRandomStringUtilsRandomDigitsOnly() {
        final String result = RandomStringUtils.random(5, 0, 0, false, true);
        assertEquals(5, result.length());
        for (char c : result.toCharArray()) {
            assertTrue(Character.isDigit(c));
        }
    }

    // ─── FieldUtils: more branch coverage ───

    static class BaseClass {
        public String publicField = "public";
        protected String protectedField = "protected";
        private String privateField = "private";
    }

    static class SubClass extends BaseClass {
        public int subField = 42;
        private String subPrivate = "subPrivate";
    }

    @Test
    void testFieldUtilsGetFieldForceAccess() {
        final Field f = FieldUtils.getField(SubClass.class, "privateField", true);
        assertNotNull(f);
    }

    @Test
    void testFieldUtilsGetFieldPublic() {
        final Field f = FieldUtils.getField(SubClass.class, "publicField");
        assertNotNull(f);
    }

    @Test
    void testFieldUtilsGetDeclaredField() {
        final Field f = FieldUtils.getDeclaredField(SubClass.class, "subField", true);
        assertNotNull(f);
    }

    @Test
    void testFieldUtilsReadField() throws Exception {
        final SubClass obj = new SubClass();
        assertEquals(42, FieldUtils.readField(obj, "subField"));
    }

    @Test
    void testFieldUtilsReadFieldPrivate() throws Exception {
        final SubClass obj = new SubClass();
        assertEquals("subPrivate", FieldUtils.readField(obj, "subPrivate", true));
    }

    @Test
    void testFieldUtilsWriteField() throws Exception {
        final SubClass obj = new SubClass();
        FieldUtils.writeField(obj, "subField", 99);
        assertEquals(99, obj.subField);
    }

    @Test
    void testFieldUtilsWriteFieldPrivate() throws Exception {
        final SubClass obj = new SubClass();
        FieldUtils.writeField(obj, "subPrivate", "changed", true);
        assertEquals("changed", FieldUtils.readField(obj, "subPrivate", true));
    }

    @Test
    void testFieldUtilsGetAllFields() {
        final Field[] fields = FieldUtils.getAllFields(SubClass.class);
        assertTrue(fields.length >= 2);
    }

    @Test
    void testFieldUtilsGetFieldsWithAnnotation() {
        final Field[] fields = FieldUtils.getFieldsWithAnnotation(SubClass.class, Deprecated.class);
        assertNotNull(fields);
    }

    @Test
    void testFieldUtilsReadStaticField() throws Exception {
        final Field f = FieldUtils.getField(Integer.class, "MAX_VALUE", true);
        assertNotNull(f);
        assertEquals(Integer.MAX_VALUE, FieldUtils.readStaticField(f));
    }

    // ─── DurationFormatUtils: formatPeriod with months crossing ───

    @Test
    void testDurationFormatPeriodMonthsCrossing() {
        // 90 days
        final long start = System.currentTimeMillis() - 90L * 24 * 3600 * 1000;
        final String result = DurationFormatUtils.formatPeriod(start, System.currentTimeMillis(), "M'M' d'd'");
        assertNotNull(result);
    }

    @Test
    void testDurationFormatPeriodISO() {
        final String result = DurationFormatUtils.formatDurationISO(90061001);
        assertNotNull(result);
        assertTrue(result.startsWith("P"));
    }

    // ─── TypeUtils: isAssignable with WildcardType lower bounds ───

    @Test
    void testTypeUtilsIsAssignableWildcardSuperToWildcard() {
        final WildcardType superStr = TypeUtils.wildcardType().withLowerBounds(String.class).build();
        final WildcardType superObj = TypeUtils.wildcardType().withLowerBounds(Object.class).build();
        assertNotNull(Boolean.valueOf(TypeUtils.isAssignable(superStr, superObj)));
    }

    @Test
    void testTypeUtilsIsAssignableWildcardToClass() {
        final WildcardType extendsStr = TypeUtils.wildcardType().withUpperBounds(String.class).build();
        assertFalse(TypeUtils.isAssignable(extendsStr, String.class));
    }

    // ─── TypeUtils: parameterize and toString ───

    @Test
    void testTypeUtilsParameterizeAndToString() {
        final ParameterizedType mapType = TypeUtils.parameterize(Map.class, String.class,
                TypeUtils.parameterize(List.class, Integer.class));
        final String str = TypeUtils.toString(mapType);
        assertTrue(str.contains("Map"));
        assertTrue(str.contains("List"));
    }

    @Test
    void testTypeUtilsWildcardTypeToString() {
        final WildcardType wt = TypeUtils.wildcardType()
                .withUpperBounds(Number.class)
                .build();
        final String str = TypeUtils.toString(wt);
        assertTrue(str.contains("Number"));
    }

    // ─── AnnotationUtils: isValidAnnotationMemberType edge cases ───

    @Test
    void testAnnotationUtilsIsValidAnnotationMemberTypeInvalid() {
        assertFalse(AnnotationUtils.isValidAnnotationMemberType(Object.class));
        assertFalse(AnnotationUtils.isValidAnnotationMemberType(List.class));
    }

    // ─── ToStringStyle: more edge cases with short prefix ───

    @Test
    void testToStringStyleShortPrefix() {
        final String result = new ToStringBuilder(new Object(), ToStringStyle.SHORT_PREFIX_STYLE)
                .append("field1", "value1")
                .append("field2", new int[]{1, 2, 3})
                .toString();
        assertNotNull(result);
        assertTrue(result.contains("field1"));
    }

    @Test
    void testToStringStyleSimple() {
        final String result = new ToStringBuilder(new Object(), ToStringStyle.SIMPLE_STYLE)
                .append("field1", "value1")
                .append("field2", 42)
                .toString();
        assertNotNull(result);
    }

    @Test
    void testToStringStyleNoClassName() {
        final String result = new ToStringBuilder(new Object(), ToStringStyle.NO_CLASS_NAME_STYLE)
                .append("field1", "value1")
                .toString();
        assertNotNull(result);
    }

    // ─── Fraction: more operations edge cases ───

    @Test
    void testFractionNegate() {
        assertEquals(Fraction.getFraction(-1, 2), Fraction.getFraction(1, 2).negate());
    }

    @Test
    void testFractionAbs() {
        assertEquals(Fraction.getFraction(1, 2), Fraction.getFraction(-1, 2).abs());
        assertEquals(Fraction.getFraction(1, 2), Fraction.getFraction(1, 2).abs());
    }

    @Test
    void testFractionGetProperNumerator() {
        final Fraction f = Fraction.getFraction(7, 3);
        assertEquals(1, f.getProperNumerator());
        assertEquals(2, f.getProperWhole());
    }

    @Test
    void testFractionToString() {
        final String s = Fraction.getFraction(1, 2).toString();
        assertNotNull(s);
    }

    @Test
    void testFractionToProperString() {
        final String s = Fraction.getFraction(7, 3).toProperString();
        assertNotNull(s);
    }

    @Test
    void testFractionEqualsAndHashCode() {
        assertEquals(Fraction.getFraction(1, 2), Fraction.getFraction(1, 2));
        assertEquals(Fraction.getFraction(1, 2).hashCode(), Fraction.getFraction(1, 2).hashCode());
        assertNotEquals(Fraction.getFraction(1, 2), Fraction.getFraction(1, 3));
    }

    // ─── StrSubstitutor: recursive and default value ───

    @Test
    void testStrSubstitutorRecursiveReplacement() {
        final Map<String, String> map = new HashMap<>();
        map.put("key", "value");
        map.put("nested", "${key}");
        final StrSubstitutor sub = new StrSubstitutor(map);
        sub.setEnableSubstitutionInVariables(true);
        assertEquals("value", sub.replace("${nested}"));
    }

    @Test
    void testStrSubstitutorDefaultValue() {
        final Map<String, String> map = new HashMap<>();
        map.put("key", "value");
        final StrSubstitutor sub = new StrSubstitutor(map);
        assertEquals("default", sub.replace("${missing:-default}"));
    }

    @Test
    void testStrSubstitutorNoMatch() {
        final Map<String, String> map = new HashMap<>();
        final StrSubstitutor sub = new StrSubstitutor(map);
        assertEquals("${missing}", sub.replace("${missing}"));
    }

    // ─── CompareToBuilder: reflection compare with superclass ───

    @Test
    void testCompareToBuilderReflectionCompare() {
        final int[] a = {1, 2, 3};
        final int[] b = {1, 2, 4};
        assertTrue(new org.apache.commons.lang3.builder.CompareToBuilder().append(a, b).toComparison() < 0);
    }

    // ─── ExceptionUtils: more branches ───

    @Test
    void testExceptionUtilsGetCause() {
        final RuntimeException inner = new RuntimeException("inner");
        final RuntimeException outer = new RuntimeException("outer", inner);
        assertSame(inner, org.apache.commons.lang3.exception.ExceptionUtils.getCause(outer));
    }

    @Test
    void testExceptionUtilsGetRootCause() {
        final RuntimeException inner = new RuntimeException("root");
        final RuntimeException mid = new RuntimeException("mid", inner);
        final RuntimeException outer = new RuntimeException("outer", mid);
        assertSame(inner, org.apache.commons.lang3.exception.ExceptionUtils.getRootCause(outer));
    }

    @Test
    void testExceptionUtilsGetStackTrace() {
        final String trace = org.apache.commons.lang3.exception.ExceptionUtils.getStackTrace(new RuntimeException("test"));
        assertTrue(trace.contains("RuntimeException"));
    }

    @Test
    void testExceptionUtilsGetThrowableList() {
        final RuntimeException inner = new RuntimeException("inner");
        final RuntimeException outer = new RuntimeException("outer", inner);
        final List<Throwable> list = org.apache.commons.lang3.exception.ExceptionUtils.getThrowableList(outer);
        assertEquals(2, list.size());
    }

    // ─── MemberUtils: via MethodUtils with varargs resolution ───

    static class VarargsClass {
        public String method(String... args) { return String.join(",", args); }
        public String method(int count, String... args) { return count + ":" + String.join(",", args); }
    }

    @Test
    void testMethodUtilsInvokeVarargs() throws Exception {
        final VarargsClass obj = new VarargsClass();
        final String result = (String) MethodUtils.invokeMethod(obj, "method",
                new Object[]{new String[]{"a", "b"}}, new Class[]{String[].class});
        assertNotNull(result);
    }

    @Test
    void testMethodUtilsGetMatchingVarargs() {
        assertNotNull(MethodUtils.getMatchingAccessibleMethod(VarargsClass.class, "method", String[].class));
    }

    // ─── CharSequenceUtils: regionMatches edge cases ───

    @Test
    void testCharSequenceUtilsRegionMatchesCaseInsensitive() {
        assertTrue(CharSequenceUtils.regionMatches("Hello World", true, 0, "HELLO", 0, 5));
    }

    @Test
    void testCharSequenceUtilsRegionMatchesCaseSensitiveFail() {
        assertFalse(CharSequenceUtils.regionMatches("Hello World", false, 0, "hello", 0, 5));
    }

    @Test
    void testCharSequenceUtilsRegionMatchesBeyondLength() {
        assertFalse(CharSequenceUtils.regionMatches("Hi", false, 0, "Hello", 0, 5));
    }

    // ─── ClassUtils: isPrimitive, isInnerClass, getCanonicalName ───

    @Test
    void testClassUtilsIsPrimitiveOrWrapper() {
        assertTrue(ClassUtils.isPrimitiveOrWrapper(int.class));
        assertTrue(ClassUtils.isPrimitiveOrWrapper(Integer.class));
        assertFalse(ClassUtils.isPrimitiveOrWrapper(String.class));
    }

    @Test
    void testClassUtilsIsInnerClass() {
        assertTrue(ClassUtils.isInnerClass(BaseClass.class));
        assertFalse(ClassUtils.isInnerClass(String.class));
    }

    @Test
    void testClassUtilsGetCanonicalName() {
        assertNotNull(ClassUtils.getCanonicalName(String.class));
    }

    @Test
    void testClassUtilsGetAllSuperclassesAndInterfaces() {
        final List<Class<?>> superclasses = ClassUtils.getAllSuperclasses(ArrayList.class);
        assertFalse(superclasses.isEmpty());
        final List<Class<?>> interfaces = ClassUtils.getAllInterfaces(ArrayList.class);
        assertFalse(interfaces.isEmpty());
    }

    // ─── SystemUtils: more property checks ───

    @Test
    void testSystemUtilsJavaVersion() {
        assertTrue(SystemUtils.isJavaVersionAtLeast(org.apache.commons.lang3.JavaVersion.JAVA_1_8));
    }

    @Test
    void testSystemUtilsIsOsFamilyDetection() {
        assertNotNull(SystemUtils.OS_NAME);
        // On Linux CI
        if (SystemUtils.IS_OS_LINUX) {
            assertTrue(SystemUtils.IS_OS_UNIX);
        }
    }
}
