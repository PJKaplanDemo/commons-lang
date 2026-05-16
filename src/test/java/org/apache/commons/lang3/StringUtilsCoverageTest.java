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

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

import org.junit.jupiter.api.Test;

/**
 * Additional tests for {@link StringUtils} to improve coverage
 * of under-tested methods and edge cases.
 */
@SuppressWarnings("deprecation")
class StringUtilsCoverageTest extends AbstractLangTest {

    // -----------------------------------------------------------------------
    // reverse
    // -----------------------------------------------------------------------

    @Test
    void testReverse_singleChar() {
        assertEquals("a", StringUtils.reverse("a"));
    }

    @Test
    void testReverse_palindrome() {
        assertEquals("abcba", StringUtils.reverse("abcba"));
    }

    @Test
    void testReverse_withSpaces() {
        assertEquals("cba fed", StringUtils.reverse("def abc"));
    }

    @Test
    void testReverse_withSpecialChars() {
        assertEquals("!@#$", StringUtils.reverse("$#@!"));
    }

    @Test
    void testReverse_unicodeChars() {
        assertEquals("\u00FC\u00E9", StringUtils.reverse("\u00E9\u00FC"));
    }

    // -----------------------------------------------------------------------
    // reverseDelimited
    // -----------------------------------------------------------------------

    @Test
    void testReverseDelimited_singleElement() {
        assertEquals("a", StringUtils.reverseDelimited("a", '.'));
    }

    @Test
    void testReverseDelimited_twoElements() {
        assertEquals("b.a", StringUtils.reverseDelimited("a.b", '.'));
    }

    @Test
    void testReverseDelimited_withDifferentDelimiters() {
        assertEquals("c/b/a", StringUtils.reverseDelimited("a/b/c", '/'));
    }

    @Test
    void testReverseDelimited_noDelimiterFound() {
        assertEquals("abc", StringUtils.reverseDelimited("abc", '.'));
    }

    @Test
    void testReverseDelimited_multipleAdjacentDelimiters() {
        // split on '.' treats adjacent delimiters as one, so "a..b..c" splits to [a,b,c]
        assertEquals("c.b.a", StringUtils.reverseDelimited("a..b..c", '.'));
    }

    // -----------------------------------------------------------------------
    // chop
    // -----------------------------------------------------------------------

    @Test
    void testChop_singleNewline() {
        assertEquals("", StringUtils.chop("\n"));
    }

    @Test
    void testChop_singleCR() {
        assertEquals("", StringUtils.chop("\r"));
    }

    @Test
    void testChop_crLf() {
        assertEquals("", StringUtils.chop("\r\n"));
    }

    @Test
    void testChop_multipleLines() {
        assertEquals("abc\ndef\ngh", StringUtils.chop("abc\ndef\nghi"));
    }

    @Test
    void testChop_trailingCrLf() {
        assertEquals("abc", StringUtils.chop("abc\r\n"));
    }

    @Test
    void testChop_twoCharString() {
        assertEquals("a", StringUtils.chop("ab"));
    }

    // -----------------------------------------------------------------------
    // toString (deprecated)
    // -----------------------------------------------------------------------

    @Test
    void testToString_nullCharset() throws Exception {
        final String expectedString = "hello";
        final byte[] bytes = expectedString.getBytes(Charset.defaultCharset());
        assertEquals(expectedString, StringUtils.toString(bytes, null));
    }

    @Test
    void testToString_utf8() throws Exception {
        final String expectedString = "hello world";
        final byte[] bytes = expectedString.getBytes(StandardCharsets.UTF_8);
        assertEquals(expectedString, StringUtils.toString(bytes, StandardCharsets.UTF_8.name()));
    }

    @Test
    void testToString_utf16() throws Exception {
        final String expectedString = "unicode \u00E9\u00FC";
        final byte[] bytes = expectedString.getBytes(StandardCharsets.UTF_16);
        assertEquals(expectedString, StringUtils.toString(bytes, StandardCharsets.UTF_16.name()));
    }

    // -----------------------------------------------------------------------
    // toEncodedString
    // -----------------------------------------------------------------------

    @Test
    void testToEncodedString_nullCharset() {
        final String expectedString = "test string";
        final byte[] bytes = expectedString.getBytes(Charset.defaultCharset());
        assertEquals(expectedString, StringUtils.toEncodedString(bytes, null));
    }

    @Test
    void testToEncodedString_utf8() {
        final String expectedString = "hello \u00E9";
        final byte[] bytes = expectedString.getBytes(StandardCharsets.UTF_8);
        assertEquals(expectedString, StringUtils.toEncodedString(bytes, StandardCharsets.UTF_8));
    }

    @Test
    void testToEncodedString_emptyArray() {
        assertEquals("", StringUtils.toEncodedString(new byte[0], StandardCharsets.UTF_8));
    }

    // -----------------------------------------------------------------------
    // valueOf
    // -----------------------------------------------------------------------

    @Test
    void testValueOf_nullArray() {
        assertNull(StringUtils.valueOf(null));
    }

    @Test
    void testValueOf_emptyArray() {
        assertEquals("", StringUtils.valueOf(new char[0]));
    }

    @Test
    void testValueOf_singleChar() {
        assertEquals("a", StringUtils.valueOf(new char[] { 'a' }));
    }

    @Test
    void testValueOf_multipleChars() {
        assertEquals("hello", StringUtils.valueOf(new char[] { 'h', 'e', 'l', 'l', 'o' }));
    }

    // -----------------------------------------------------------------------
    // toRootLowerCase
    // -----------------------------------------------------------------------

    @Test
    void testToRootLowerCase_null() {
        assertNull(StringUtils.toRootLowerCase(null));
    }

    @Test
    void testToRootLowerCase_empty() {
        assertEquals("", StringUtils.toRootLowerCase(""));
    }

    @Test
    void testToRootLowerCase_alreadyLower() {
        assertEquals("abc", StringUtils.toRootLowerCase("abc"));
    }

    @Test
    void testToRootLowerCase_mixed() {
        assertEquals("abc def", StringUtils.toRootLowerCase("AbC dEf"));
    }

    @Test
    void testToRootLowerCase_allUpper() {
        assertEquals("hello", StringUtils.toRootLowerCase("HELLO"));
    }

    // -----------------------------------------------------------------------
    // toRootUpperCase
    // -----------------------------------------------------------------------

    @Test
    void testToRootUpperCase_null() {
        assertNull(StringUtils.toRootUpperCase(null));
    }

    @Test
    void testToRootUpperCase_empty() {
        assertEquals("", StringUtils.toRootUpperCase(""));
    }

    @Test
    void testToRootUpperCase_alreadyUpper() {
        assertEquals("ABC", StringUtils.toRootUpperCase("ABC"));
    }

    @Test
    void testToRootUpperCase_mixed() {
        assertEquals("ABC DEF", StringUtils.toRootUpperCase("AbC dEf"));
    }

    @Test
    void testToRootUpperCase_allLower() {
        assertEquals("HELLO", StringUtils.toRootUpperCase("hello"));
    }

    // -----------------------------------------------------------------------
    // swapCase
    // -----------------------------------------------------------------------

    @Test
    void testSwapCase_null() {
        assertNull(StringUtils.swapCase(null));
    }

    @Test
    void testSwapCase_empty() {
        assertEquals("", StringUtils.swapCase(""));
    }

    @Test
    void testSwapCase_allUpper() {
        assertEquals("hello", StringUtils.swapCase("HELLO"));
    }

    @Test
    void testSwapCase_allLower() {
        assertEquals("HELLO", StringUtils.swapCase("hello"));
    }

    @Test
    void testSwapCase_withDigits() {
        assertEquals("hELLO 123 wORLD", StringUtils.swapCase("Hello 123 World"));
    }

    @Test
    void testSwapCase_withSpecialChars() {
        assertEquals("hELLO!@#wORLD", StringUtils.swapCase("Hello!@#World"));
    }

    @Test
    void testSwapCase_singleChar() {
        assertEquals("a", StringUtils.swapCase("A"));
        assertEquals("A", StringUtils.swapCase("a"));
    }

    // -----------------------------------------------------------------------
    // deleteWhitespace
    // -----------------------------------------------------------------------

    @Test
    void testDeleteWhitespace_null() {
        assertNull(StringUtils.deleteWhitespace(null));
    }

    @Test
    void testDeleteWhitespace_empty() {
        assertEquals("", StringUtils.deleteWhitespace(""));
    }

    @Test
    void testDeleteWhitespace_noWhitespace() {
        assertEquals("abc", StringUtils.deleteWhitespace("abc"));
    }

    @Test
    void testDeleteWhitespace_allWhitespace() {
        assertEquals("", StringUtils.deleteWhitespace("   \t\n\r  "));
    }

    @Test
    void testDeleteWhitespace_mixed() {
        assertEquals("abc", StringUtils.deleteWhitespace(" a b c "));
    }

    @Test
    void testDeleteWhitespace_tabsAndNewlines() {
        assertEquals("abc", StringUtils.deleteWhitespace("a\tb\nc"));
    }

    // -----------------------------------------------------------------------
    // defaultString
    // -----------------------------------------------------------------------

    @Test
    void testDefaultString_null() {
        assertEquals("", StringUtils.defaultString(null));
    }

    @Test
    void testDefaultString_empty() {
        assertEquals("", StringUtils.defaultString(""));
    }

    @Test
    void testDefaultString_nonEmpty() {
        assertEquals("abc", StringUtils.defaultString("abc"));
    }

    @Test
    void testDefaultString_nullWithDefault() {
        assertEquals("default", StringUtils.defaultString(null, "default"));
    }

    @Test
    void testDefaultString_emptyWithDefault() {
        assertEquals("", StringUtils.defaultString("", "default"));
    }

    @Test
    void testDefaultString_nonEmptyWithDefault() {
        assertEquals("abc", StringUtils.defaultString("abc", "default"));
    }

    @Test
    void testDefaultString_nullDefaultWithNull() {
        assertNull(StringUtils.defaultString(null, null));
    }

    // -----------------------------------------------------------------------
    // getCommonPrefix
    // -----------------------------------------------------------------------

    @Test
    void testGetCommonPrefix_nullArray() {
        assertEquals("", StringUtils.getCommonPrefix((String[]) null));
    }

    @Test
    void testGetCommonPrefix_emptyArray() {
        assertEquals("", StringUtils.getCommonPrefix(new String[] {}));
    }

    @Test
    void testGetCommonPrefix_singleElement() {
        assertEquals("abc", StringUtils.getCommonPrefix("abc"));
    }

    @Test
    void testGetCommonPrefix_allSame() {
        assertEquals("abc", StringUtils.getCommonPrefix("abc", "abc", "abc"));
    }

    @Test
    void testGetCommonPrefix_noCommon() {
        assertEquals("", StringUtils.getCommonPrefix("abc", "xyz"));
    }

    @Test
    void testGetCommonPrefix_partialCommon() {
        assertEquals("ab", StringUtils.getCommonPrefix("abcde", "abfgh", "abxyz"));
    }

    @Test
    void testGetCommonPrefix_withNull() {
        assertEquals("", StringUtils.getCommonPrefix("abc", null, "abd"));
    }

    @Test
    void testGetCommonPrefix_withEmpty() {
        assertEquals("", StringUtils.getCommonPrefix("abc", "", "abd"));
    }

    // -----------------------------------------------------------------------
    // normalizeSpace
    // -----------------------------------------------------------------------

    @Test
    void testNormalizeSpace_null() {
        assertNull(StringUtils.normalizeSpace(null));
    }

    @Test
    void testNormalizeSpace_empty() {
        assertEquals("", StringUtils.normalizeSpace(""));
    }

    @Test
    void testNormalizeSpace_noChange() {
        assertEquals("abc", StringUtils.normalizeSpace("abc"));
    }

    @Test
    void testNormalizeSpace_leadingTrailing() {
        assertEquals("abc", StringUtils.normalizeSpace("  abc  "));
    }

    @Test
    void testNormalizeSpace_multipleSpaces() {
        assertEquals("a b c", StringUtils.normalizeSpace("a   b   c"));
    }

    @Test
    void testNormalizeSpace_tabs() {
        assertEquals("a b c", StringUtils.normalizeSpace("a\tb\tc"));
    }

    @Test
    void testNormalizeSpace_newlines() {
        assertEquals("a b c", StringUtils.normalizeSpace("a\nb\nc"));
    }

    @Test
    void testNormalizeSpace_mixedWhitespace() {
        assertEquals("a b c", StringUtils.normalizeSpace("  a \t b \n c  "));
    }

    @Test
    void testNormalizeSpace_onlyWhitespace() {
        assertEquals("", StringUtils.normalizeSpace("   \t \n \r "));
    }

    @Test
    void testNormalizeSpace_nonBreakingSpace() {
        assertEquals("a b", StringUtils.normalizeSpace("a\u00A0b"));
    }

    // -----------------------------------------------------------------------
    // overlay
    // -----------------------------------------------------------------------

    @Test
    void testOverlay_null() {
        assertNull(StringUtils.overlay(null, "abc", 0, 0));
    }

    @Test
    void testOverlay_nullOverlay() {
        assertEquals("abef", StringUtils.overlay("abcdef", null, 2, 4));
    }

    @Test
    void testOverlay_emptyOverlay() {
        assertEquals("abef", StringUtils.overlay("abcdef", "", 2, 4));
    }

    @Test
    void testOverlay_swappedIndices() {
        assertEquals("abzzzzef", StringUtils.overlay("abcdef", "zzzz", 4, 2));
    }

    @Test
    void testOverlay_negativeStart() {
        assertEquals("zzzzef", StringUtils.overlay("abcdef", "zzzz", -1, 4));
    }

    @Test
    void testOverlay_endBeyondLength() {
        assertEquals("abzzzz", StringUtils.overlay("abcdef", "zzzz", 2, 8));
    }

    @Test
    void testOverlay_bothNegative() {
        assertEquals("zzzzabcdef", StringUtils.overlay("abcdef", "zzzz", -2, -3));
    }

    @Test
    void testOverlay_bothBeyondLength() {
        assertEquals("abcdefzzzz", StringUtils.overlay("abcdef", "zzzz", 8, 10));
    }

    @Test
    void testOverlay_sameStartEnd() {
        assertEquals("abzzzzcdef", StringUtils.overlay("abcdef", "zzzz", 2, 2));
    }

    // -----------------------------------------------------------------------
    // rotate
    // -----------------------------------------------------------------------

    @Test
    void testRotate_null() {
        assertNull(StringUtils.rotate(null, 2));
    }

    @Test
    void testRotate_empty() {
        assertEquals("", StringUtils.rotate("", 3));
    }

    @Test
    void testRotate_zero() {
        assertEquals("abcdefg", StringUtils.rotate("abcdefg", 0));
    }

    @Test
    void testRotate_positiveShift() {
        assertEquals("fgabcde", StringUtils.rotate("abcdefg", 2));
    }

    @Test
    void testRotate_negativeShift() {
        assertEquals("cdefgab", StringUtils.rotate("abcdefg", -2));
    }

    @Test
    void testRotate_fullRotation() {
        assertEquals("abcdefg", StringUtils.rotate("abcdefg", 7));
    }

    @Test
    void testRotate_negativeFullRotation() {
        assertEquals("abcdefg", StringUtils.rotate("abcdefg", -7));
    }

    @Test
    void testRotate_overFullRotation() {
        assertEquals("fgabcde", StringUtils.rotate("abcdefg", 9));
    }

    // -----------------------------------------------------------------------
    // truncate
    // -----------------------------------------------------------------------

    @Test
    void testTruncate_nullZero() {
        assertNull(StringUtils.truncate(null, 0));
    }

    @Test
    void testTruncate_emptyString() {
        assertEquals("", StringUtils.truncate("", 5));
    }

    @Test
    void testTruncate_shorterThanMax() {
        assertEquals("abc", StringUtils.truncate("abc", 5));
    }

    @Test
    void testTruncate_exactLength() {
        assertEquals("abc", StringUtils.truncate("abc", 3));
    }

    @Test
    void testTruncate_longerThanMax() {
        assertEquals("ab", StringUtils.truncate("abc", 2));
    }

    @Test
    void testTruncate_zeroWidth() {
        assertEquals("", StringUtils.truncate("abc", 0));
    }

    @Test
    void testTruncate_negativeWidth() {
        assertThrows(IllegalArgumentException.class, () -> StringUtils.truncate("abc", -1));
    }

    @Test
    void testTruncate_withOffset() {
        assertEquals("cde", StringUtils.truncate("abcdefg", 2, 3));
    }

    @Test
    void testTruncate_withOffsetBeyondLength() {
        assertEquals("", StringUtils.truncate("abc", 5, 3));
    }

    @Test
    void testTruncate_withNegativeOffset() {
        assertThrows(IllegalArgumentException.class, () -> StringUtils.truncate("abc", -1, 3));
    }

    @Test
    void testTruncate_withOffsetAndNegativeWidth() {
        assertThrows(IllegalArgumentException.class, () -> StringUtils.truncate("abc", 0, -1));
    }

    // -----------------------------------------------------------------------
    // getDigits
    // -----------------------------------------------------------------------

    @Test
    void testGetDigits_null() {
        assertNull(StringUtils.getDigits(null));
    }

    @Test
    void testGetDigits_empty() {
        assertEquals("", StringUtils.getDigits(""));
    }

    @Test
    void testGetDigits_noDigits() {
        assertEquals("", StringUtils.getDigits("abc"));
    }

    @Test
    void testGetDigits_onlyDigits() {
        assertEquals("123", StringUtils.getDigits("123"));
    }

    @Test
    void testGetDigits_mixed() {
        assertEquals("1234", StringUtils.getDigits("a1b2c3d4"));
    }

    @Test
    void testGetDigits_phoneNumber() {
        assertEquals("18005551234", StringUtils.getDigits("1(800)555-1234"));
    }

    // -----------------------------------------------------------------------
    // joinWith
    // -----------------------------------------------------------------------

    @Test
    void testJoinWith_nullDelimiter() {
        // joinWith delegates to join which treats null delimiter as empty
        assertNotNull(StringUtils.joinWith(null, "a", "b"));
    }

    @Test
    void testJoinWith_singleElement() {
        assertEquals("a", StringUtils.joinWith(",", "a"));
    }

    @Test
    void testJoinWith_multipleElements() {
        assertEquals("a,b,c", StringUtils.joinWith(",", "a", "b", "c"));
    }

    @Test
    void testJoinWith_emptyDelimiter() {
        assertEquals("abc", StringUtils.joinWith("", "a", "b", "c"));
    }

    @Test
    void testJoinWith_nullElements() {
        assertEquals("a,,c", StringUtils.joinWith(",", "a", null, "c"));
    }

    @Test
    void testJoinWith_longDelimiter() {
        assertEquals("a---b---c", StringUtils.joinWith("---", "a", "b", "c"));
    }

    // -----------------------------------------------------------------------
    // replaceEach
    // -----------------------------------------------------------------------

    @Test
    void testReplaceEach_nullText() {
        assertNull(StringUtils.replaceEach(null, new String[] { "a" }, new String[] { "b" }));
    }

    @Test
    void testReplaceEach_emptyText() {
        assertEquals("", StringUtils.replaceEach("", new String[] { "a" }, new String[] { "b" }));
    }

    @Test
    void testReplaceEach_nullSearchList() {
        assertEquals("abc", StringUtils.replaceEach("abc", null, new String[] { "b" }));
    }

    @Test
    void testReplaceEach_nullReplacementList() {
        assertEquals("abc", StringUtils.replaceEach("abc", new String[] { "a" }, null));
    }

    @Test
    void testReplaceEach_emptySearchList() {
        assertEquals("abc", StringUtils.replaceEach("abc", new String[] {}, new String[] {}));
    }

    @Test
    void testReplaceEach_singleReplacement() {
        assertEquals("xbc", StringUtils.replaceEach("abc", new String[] { "a" }, new String[] { "x" }));
    }

    @Test
    void testReplaceEach_multipleReplacements() {
        assertEquals("xyz", StringUtils.replaceEach("abc", new String[] { "a", "b", "c" }, new String[] { "x", "y", "z" }));
    }

    @Test
    void testReplaceEach_noMatch() {
        assertEquals("abc", StringUtils.replaceEach("abc", new String[] { "x" }, new String[] { "y" }));
    }

    @Test
    void testReplaceEach_overlappingKeys() {
        assertEquals("aaaa", StringUtils.replaceEach("abab", new String[] { "ab" }, new String[] { "aa" }));
    }

    @Test
    void testReplaceEach_mismatchedArrayLengths() {
        assertThrows(IllegalArgumentException.class,
            () -> StringUtils.replaceEach("abc", new String[] { "a", "b" }, new String[] { "x" }));
    }

    // -----------------------------------------------------------------------
    // replaceEachRepeatedly
    // -----------------------------------------------------------------------

    @Test
    void testReplaceEachRepeatedly_nullText() {
        assertNull(StringUtils.replaceEachRepeatedly(null, new String[] { "a" }, new String[] { "b" }));
    }

    @Test
    void testReplaceEachRepeatedly_emptyText() {
        assertEquals("", StringUtils.replaceEachRepeatedly("", new String[] { "a" }, new String[] { "b" }));
    }

    @Test
    void testReplaceEachRepeatedly_nullSearchList() {
        assertEquals("abc", StringUtils.replaceEachRepeatedly("abc", null, new String[] { "b" }));
    }

    @Test
    void testReplaceEachRepeatedly_singleReplacement() {
        assertEquals("xbc", StringUtils.replaceEachRepeatedly("abc", new String[] { "a" }, new String[] { "x" }));
    }

    @Test
    void testReplaceEachRepeatedly_chainedReplacements() {
        assertEquals("d", StringUtils.replaceEachRepeatedly("a",
            new String[] { "a", "b", "c" }, new String[] { "b", "c", "d" }));
    }

    // -----------------------------------------------------------------------
    // lowerCase
    // -----------------------------------------------------------------------

    @Test
    void testLowerCase_null() {
        assertNull(StringUtils.lowerCase(null));
    }

    @Test
    void testLowerCase_empty() {
        assertEquals("", StringUtils.lowerCase(""));
    }

    @Test
    void testLowerCase_mixed() {
        assertEquals("abc", StringUtils.lowerCase("AbC"));
    }

    @Test
    void testLowerCase_withLocale() {
        assertNull(StringUtils.lowerCase(null, Locale.ENGLISH));
        assertEquals("", StringUtils.lowerCase("", Locale.ENGLISH));
        assertEquals("abc", StringUtils.lowerCase("ABC", Locale.ENGLISH));
    }

    // -----------------------------------------------------------------------
    // upperCase
    // -----------------------------------------------------------------------

    @Test
    void testUpperCase_null() {
        assertNull(StringUtils.upperCase(null));
    }

    @Test
    void testUpperCase_empty() {
        assertEquals("", StringUtils.upperCase(""));
    }

    @Test
    void testUpperCase_mixed() {
        assertEquals("ABC", StringUtils.upperCase("AbC"));
    }

    @Test
    void testUpperCase_withLocale() {
        assertNull(StringUtils.upperCase(null, Locale.ENGLISH));
        assertEquals("", StringUtils.upperCase("", Locale.ENGLISH));
        assertEquals("ABC", StringUtils.upperCase("abc", Locale.ENGLISH));
    }

    // -----------------------------------------------------------------------
    // capitalize / uncapitalize
    // -----------------------------------------------------------------------

    @Test
    void testCapitalize_null() {
        assertNull(StringUtils.capitalize(null));
    }

    @Test
    void testCapitalize_empty() {
        assertEquals("", StringUtils.capitalize(""));
    }

    @Test
    void testCapitalize_alreadyCapitalized() {
        assertEquals("Hello", StringUtils.capitalize("Hello"));
    }

    @Test
    void testCapitalize_singleLower() {
        assertEquals("A", StringUtils.capitalize("a"));
    }

    @Test
    void testUncapitalize_null() {
        assertNull(StringUtils.uncapitalize(null));
    }

    @Test
    void testUncapitalize_empty() {
        assertEquals("", StringUtils.uncapitalize(""));
    }

    @Test
    void testUncapitalize_alreadyUncapitalized() {
        assertEquals("hello", StringUtils.uncapitalize("hello"));
    }

    @Test
    void testUncapitalize_singleUpper() {
        assertEquals("a", StringUtils.uncapitalize("A"));
    }

    @Test
    void testUncapitalize_allCaps() {
        assertEquals("cAT", StringUtils.uncapitalize("CAT"));
    }

    // -----------------------------------------------------------------------
    // wrap / unwrap
    // -----------------------------------------------------------------------

    @Test
    void testWrap_nullStr() {
        assertNull(StringUtils.wrap(null, 'x'));
    }

    @Test
    void testWrap_emptyStr() {
        assertEquals("", StringUtils.wrap("", CharUtils.NUL));
    }

    @Test
    void testWrap_normalCase() {
        assertEquals("xabcx", StringUtils.wrap("abc", 'x'));
    }

    @Test
    void testWrap_stringWrapper() {
        assertNull(StringUtils.wrap(null, "x"));
        assertEquals("xabcx", StringUtils.wrap("abc", "x"));
        assertEquals("abc", StringUtils.wrap("abc", null));
        assertEquals("abc", StringUtils.wrap("abc", ""));
    }

    @Test
    void testUnwrap_char_null() {
        assertNull(StringUtils.unwrap(null, 'x'));
    }

    @Test
    void testUnwrap_char_empty() {
        assertEquals("", StringUtils.unwrap("", 'x'));
    }

    @Test
    void testUnwrap_char_singleChar() {
        assertEquals("a", StringUtils.unwrap("a", 'a'));
    }

    @Test
    void testUnwrap_char_wrapped() {
        assertEquals("abc", StringUtils.unwrap("xabcx", 'x'));
    }

    @Test
    void testUnwrap_char_notWrapped() {
        assertEquals("abc", StringUtils.unwrap("abc", 'x'));
    }

    @Test
    void testUnwrap_char_onlyStartWrapped() {
        assertEquals("xabc", StringUtils.unwrap("xabc", 'x'));
    }

    @Test
    void testUnwrap_string_null() {
        assertNull(StringUtils.unwrap(null, "xx"));
    }

    @Test
    void testUnwrap_string_empty() {
        assertEquals("", StringUtils.unwrap("", "xx"));
    }

    @Test
    void testUnwrap_string_wrapped() {
        assertEquals("abc", StringUtils.unwrap("xxabcxx", "xx"));
    }

    @Test
    void testUnwrap_string_notWrapped() {
        assertEquals("abc", StringUtils.unwrap("abc", "xx"));
    }

    @Test
    void testUnwrap_string_nullToken() {
        assertNull(StringUtils.unwrap(null, (String) null));
    }

    @Test
    void testUnwrap_string_emptyToken() {
        assertEquals("abc", StringUtils.unwrap("abc", ""));
    }

    // -----------------------------------------------------------------------
    // wrapIfMissing
    // -----------------------------------------------------------------------

    @Test
    void testWrapIfMissing_char_null() {
        assertNull(StringUtils.wrapIfMissing(null, 'x'));
    }

    @Test
    void testWrapIfMissing_char_alreadyWrapped() {
        assertEquals("xabcx", StringUtils.wrapIfMissing("xabcx", 'x'));
    }

    @Test
    void testWrapIfMissing_char_notWrapped() {
        assertEquals("xabcx", StringUtils.wrapIfMissing("abc", 'x'));
    }

    @Test
    void testWrapIfMissing_char_startOnly() {
        assertEquals("xabcx", StringUtils.wrapIfMissing("xabc", 'x'));
    }

    @Test
    void testWrapIfMissing_char_endOnly() {
        assertEquals("xabcx", StringUtils.wrapIfMissing("abcx", 'x'));
    }

    @Test
    void testWrapIfMissing_string_null() {
        assertNull(StringUtils.wrapIfMissing(null, "x"));
    }

    @Test
    void testWrapIfMissing_string_alreadyWrapped() {
        assertEquals("xxabcxx", StringUtils.wrapIfMissing("xxabcxx", "xx"));
    }

    @Test
    void testWrapIfMissing_string_notWrapped() {
        assertEquals("xxabcxx", StringUtils.wrapIfMissing("abc", "xx"));
    }

    @Test
    void testWrapIfMissing_string_emptyWrapper() {
        assertEquals("abc", StringUtils.wrapIfMissing("abc", ""));
    }

    @Test
    void testWrapIfMissing_string_nullWrapper() {
        assertEquals("abc", StringUtils.wrapIfMissing("abc", null));
    }

    // -----------------------------------------------------------------------
    // difference / indexOfDifference
    // -----------------------------------------------------------------------

    @Test
    void testDifference_nullFirst() {
        assertEquals("abc", StringUtils.difference(null, "abc"));
    }

    @Test
    void testDifference_nullSecond() {
        assertEquals("abc", StringUtils.difference("abc", null));
    }

    @Test
    void testDifference_identical() {
        assertEquals("", StringUtils.difference("abc", "abc"));
    }

    @Test
    void testDifference_different() {
        assertEquals("xyz", StringUtils.difference("abc", "abxyz"));
    }

    @Test
    void testDifference_empty() {
        assertEquals("abc", StringUtils.difference("", "abc"));
    }

    @Test
    void testIndexOfDifference_twoArgs_null() {
        assertEquals(-1, StringUtils.indexOfDifference(null, null));
        assertEquals(0, StringUtils.indexOfDifference(null, "abc"));
        assertEquals(0, StringUtils.indexOfDifference("abc", null));
    }

    @Test
    void testIndexOfDifference_twoArgs_same() {
        assertEquals(-1, StringUtils.indexOfDifference("abc", "abc"));
    }

    @Test
    void testIndexOfDifference_twoArgs_different() {
        assertEquals(2, StringUtils.indexOfDifference("abcde", "abxyz"));
    }

    @Test
    void testIndexOfDifference_varargs_null() {
        assertEquals(-1, StringUtils.indexOfDifference((CharSequence[]) null));
    }

    @Test
    void testIndexOfDifference_varargs_empty() {
        assertEquals(-1, StringUtils.indexOfDifference(new CharSequence[] {}));
    }

    @Test
    void testIndexOfDifference_varargs_single() {
        assertEquals(-1, StringUtils.indexOfDifference("abc"));
    }

    @Test
    void testIndexOfDifference_varargs_allSame() {
        assertEquals(-1, StringUtils.indexOfDifference("abc", "abc", "abc"));
    }

    @Test
    void testIndexOfDifference_varargs_different() {
        assertEquals(2, StringUtils.indexOfDifference("abc", "abx", "aby"));
    }

    // -----------------------------------------------------------------------
    // getBytes
    // -----------------------------------------------------------------------

    @Test
    void testGetBytes_charset_null() {
        assertArrayEquals(ArrayUtils.EMPTY_BYTE_ARRAY, StringUtils.getBytes(null, StandardCharsets.UTF_8));
    }

    @Test
    void testGetBytes_charset_empty() {
        assertArrayEquals(new byte[0], StringUtils.getBytes("", StandardCharsets.UTF_8));
    }

    @Test
    void testGetBytes_charset_normal() {
        assertArrayEquals("abc".getBytes(StandardCharsets.UTF_8),
            StringUtils.getBytes("abc", StandardCharsets.UTF_8));
    }

    @Test
    void testGetBytes_string_null() throws Exception {
        assertArrayEquals(ArrayUtils.EMPTY_BYTE_ARRAY, StringUtils.getBytes(null, StandardCharsets.UTF_8.name()));
    }

    @Test
    void testGetBytes_string_empty() throws Exception {
        assertArrayEquals(new byte[0], StringUtils.getBytes("", StandardCharsets.UTF_8.name()));
    }

    // -----------------------------------------------------------------------
    // toCodePoints
    // -----------------------------------------------------------------------

    @Test
    void testToCodePoints_null() {
        assertNull(StringUtils.toCodePoints(null));
    }

    @Test
    void testToCodePoints_empty() {
        assertArrayEquals(ArrayUtils.EMPTY_INT_ARRAY, StringUtils.toCodePoints(""));
    }

    @Test
    void testToCodePoints_single() {
        assertArrayEquals(new int[] { 'a' }, StringUtils.toCodePoints("a"));
    }

    @Test
    void testToCodePoints_ascii() {
        assertArrayEquals(new int[] { 'h', 'e', 'l', 'l', 'o' }, StringUtils.toCodePoints("hello"));
    }

    @Test
    void testToCodePoints_supplementary() {
        final int supplementary = 0x1F600;
        final String emoji = new String(Character.toChars(supplementary));
        assertArrayEquals(new int[] { supplementary }, StringUtils.toCodePoints(emoji));
    }

    // -----------------------------------------------------------------------
    // compare / compareIgnoreCase
    // -----------------------------------------------------------------------

    @Test
    void testCompare_bothNull() {
        assertEquals(0, StringUtils.compare(null, null));
    }

    @Test
    void testCompare_firstNull() {
        assertTrue(StringUtils.compare(null, "abc") < 0);
    }

    @Test
    void testCompare_secondNull() {
        assertTrue(StringUtils.compare("abc", null) > 0);
    }

    @Test
    void testCompare_equal() {
        assertEquals(0, StringUtils.compare("abc", "abc"));
    }

    @Test
    void testCompare_different() {
        assertTrue(StringUtils.compare("abc", "abd") < 0);
    }

    @Test
    void testCompare_nullIsLess_true() {
        assertTrue(StringUtils.compare(null, "abc", true) < 0);
        assertTrue(StringUtils.compare("abc", null, true) > 0);
    }

    @Test
    void testCompare_nullIsLess_false() {
        assertTrue(StringUtils.compare(null, "abc", false) > 0);
        assertTrue(StringUtils.compare("abc", null, false) < 0);
    }

    @Test
    void testCompareIgnoreCase_bothNull() {
        assertEquals(0, StringUtils.compareIgnoreCase(null, null));
    }

    @Test
    void testCompareIgnoreCase_firstNull() {
        assertTrue(StringUtils.compareIgnoreCase(null, "abc") < 0);
    }

    @Test
    void testCompareIgnoreCase_secondNull() {
        assertTrue(StringUtils.compareIgnoreCase("abc", null) > 0);
    }

    @Test
    void testCompareIgnoreCase_equal() {
        assertEquals(0, StringUtils.compareIgnoreCase("ABC", "abc"));
    }

    @Test
    void testCompareIgnoreCase_different() {
        assertTrue(StringUtils.compareIgnoreCase("abc", "abd") < 0);
    }

    @Test
    void testCompareIgnoreCase_nullIsLess_true() {
        assertTrue(StringUtils.compareIgnoreCase(null, "abc", true) < 0);
    }

    @Test
    void testCompareIgnoreCase_nullIsLess_false() {
        assertTrue(StringUtils.compareIgnoreCase(null, "abc", false) > 0);
    }

    // -----------------------------------------------------------------------
    // repeat
    // -----------------------------------------------------------------------

    @Test
    void testRepeat_charZero() {
        assertEquals("", StringUtils.repeat('a', 0));
    }

    @Test
    void testRepeat_charNegative() {
        assertEquals("", StringUtils.repeat('a', -1));
    }

    @Test
    void testRepeat_charPositive() {
        assertEquals("aaa", StringUtils.repeat('a', 3));
    }

    @Test
    void testRepeat_stringNull() {
        assertNull(StringUtils.repeat(null, 3));
    }

    @Test
    void testRepeat_stringEmpty() {
        assertEquals("", StringUtils.repeat("", 3));
    }

    @Test
    void testRepeat_stringZero() {
        assertEquals("", StringUtils.repeat("abc", 0));
    }

    @Test
    void testRepeat_stringNegative() {
        assertEquals("", StringUtils.repeat("abc", -1));
    }

    @Test
    void testRepeat_stringPositive() {
        assertEquals("abcabc", StringUtils.repeat("abc", 2));
    }

    @Test
    void testRepeat_stringOne() {
        assertEquals("abc", StringUtils.repeat("abc", 1));
    }

    @Test
    void testRepeat_withSeparator_null() {
        assertNull(StringUtils.repeat(null, ",", 3));
    }

    @Test
    void testRepeat_withSeparator_normal() {
        assertEquals("a,a,a", StringUtils.repeat("a", ",", 3));
    }

    @Test
    void testRepeat_withSeparator_nullSep() {
        assertEquals("aaa", StringUtils.repeat("a", null, 3));
    }

    @Test
    void testRepeat_withSeparator_zero() {
        assertEquals("", StringUtils.repeat("a", ",", 0));
    }

    @Test
    void testRepeat_withSeparator_one() {
        assertEquals("a", StringUtils.repeat("a", ",", 1));
    }

    // -----------------------------------------------------------------------
    // left / right / mid
    // -----------------------------------------------------------------------

    @Test
    void testLeft_null() {
        assertNull(StringUtils.left(null, 3));
    }

    @Test
    void testLeft_negative() {
        assertEquals("", StringUtils.left("abc", -1));
    }

    @Test
    void testLeft_zero() {
        assertEquals("", StringUtils.left("abc", 0));
    }

    @Test
    void testLeft_partial() {
        assertEquals("ab", StringUtils.left("abc", 2));
    }

    @Test
    void testLeft_exceedsLength() {
        assertEquals("abc", StringUtils.left("abc", 5));
    }

    @Test
    void testRight_null() {
        assertNull(StringUtils.right(null, 3));
    }

    @Test
    void testRight_negative() {
        assertEquals("", StringUtils.right("abc", -1));
    }

    @Test
    void testRight_zero() {
        assertEquals("", StringUtils.right("abc", 0));
    }

    @Test
    void testRight_partial() {
        assertEquals("bc", StringUtils.right("abc", 2));
    }

    @Test
    void testRight_exceedsLength() {
        assertEquals("abc", StringUtils.right("abc", 5));
    }

    @Test
    void testMid_null() {
        assertNull(StringUtils.mid(null, 0, 3));
    }

    @Test
    void testMid_negativeLen() {
        assertEquals("", StringUtils.mid("abc", 0, -1));
    }

    @Test
    void testMid_posExceedsLength() {
        assertEquals("", StringUtils.mid("abc", 5, 2));
    }

    @Test
    void testMid_negativePos() {
        assertEquals("ab", StringUtils.mid("abc", -1, 2));
    }

    @Test
    void testMid_normal() {
        assertEquals("bc", StringUtils.mid("abcde", 1, 2));
    }

    @Test
    void testMid_exceedsEnd() {
        assertEquals("c", StringUtils.mid("abc", 2, 5));
    }

    // -----------------------------------------------------------------------
    // ordinalIndexOf / lastOrdinalIndexOf
    // -----------------------------------------------------------------------

    @Test
    void testOrdinalIndexOf_null() {
        assertEquals(-1, StringUtils.ordinalIndexOf(null, "a", 1));
        assertEquals(-1, StringUtils.ordinalIndexOf("abc", null, 1));
    }

    @Test
    void testOrdinalIndexOf_emptySearch() {
        assertEquals(0, StringUtils.ordinalIndexOf("abc", "", 1));
    }

    @Test
    void testOrdinalIndexOf_first() {
        assertEquals(0, StringUtils.ordinalIndexOf("aabaabaa", "a", 1));
    }

    @Test
    void testOrdinalIndexOf_second() {
        assertEquals(1, StringUtils.ordinalIndexOf("aabaabaa", "a", 2));
    }

    @Test
    void testOrdinalIndexOf_notFound() {
        assertEquals(-1, StringUtils.ordinalIndexOf("aabaabaa", "x", 1));
    }

    @Test
    void testOrdinalIndexOf_overlapping() {
        assertEquals(0, StringUtils.ordinalIndexOf("ababab", "aba", 1));
        assertEquals(2, StringUtils.ordinalIndexOf("ababab", "aba", 2));
    }

    @Test
    void testLastOrdinalIndexOf_null() {
        assertEquals(-1, StringUtils.lastOrdinalIndexOf(null, "a", 1));
        assertEquals(-1, StringUtils.lastOrdinalIndexOf("abc", null, 1));
    }

    @Test
    void testLastOrdinalIndexOf_first() {
        assertEquals(7, StringUtils.lastOrdinalIndexOf("aabaabaa", "a", 1));
    }

    @Test
    void testLastOrdinalIndexOf_second() {
        assertEquals(6, StringUtils.lastOrdinalIndexOf("aabaabaa", "a", 2));
    }

    // -----------------------------------------------------------------------
    // chomp
    // -----------------------------------------------------------------------

    @Test
    void testChomp_null() {
        assertNull(StringUtils.chomp(null));
    }

    @Test
    void testChomp_empty() {
        assertEquals("", StringUtils.chomp(""));
    }

    @Test
    void testChomp_noNewline() {
        assertEquals("abc", StringUtils.chomp("abc"));
    }

    @Test
    void testChomp_trailingLf() {
        assertEquals("abc", StringUtils.chomp("abc\n"));
    }

    @Test
    void testChomp_trailingCr() {
        assertEquals("abc", StringUtils.chomp("abc\r"));
    }

    @Test
    void testChomp_trailingCrLf() {
        assertEquals("abc", StringUtils.chomp("abc\r\n"));
    }

    @Test
    void testChomp_multipleNewlines() {
        assertEquals("abc\n", StringUtils.chomp("abc\n\n"));
    }

    @Test
    void testChomp_onlyNewline() {
        assertEquals("", StringUtils.chomp("\n"));
        assertEquals("", StringUtils.chomp("\r"));
        assertEquals("", StringUtils.chomp("\r\n"));
    }

    @Test
    void testChomp_deprecated_nullSeparator() {
        assertNull(StringUtils.chomp(null, "sep"));
        assertEquals("abc", StringUtils.chomp("abc", null));
    }

    @Test
    void testChomp_deprecated_withSeparator() {
        assertEquals("", StringUtils.chomp("foo", "foo"));
        assertEquals("foo ", StringUtils.chomp("foo ", "foo"));
    }

    // -----------------------------------------------------------------------
    // isAllBlank / isAnyBlank / isNoneBlank
    // -----------------------------------------------------------------------

    @Test
    void testIsAllBlank_null() {
        assertTrue(StringUtils.isAllBlank((CharSequence[]) null));
    }

    @Test
    void testIsAllBlank_allBlank() {
        assertTrue(StringUtils.isAllBlank("", " ", null, "\t"));
    }

    @Test
    void testIsAllBlank_oneNonBlank() {
        assertFalse(StringUtils.isAllBlank("", "a", null));
    }

    @Test
    void testIsAnyBlank_null() {
        assertFalse(StringUtils.isAnyBlank((CharSequence[]) null));
    }

    @Test
    void testIsAnyBlank_oneBlank() {
        assertTrue(StringUtils.isAnyBlank("a", "", "b"));
    }

    @Test
    void testIsAnyBlank_noneBlank() {
        assertFalse(StringUtils.isAnyBlank("a", "b", "c"));
    }

    @Test
    void testIsNoneBlank_null() {
        assertTrue(StringUtils.isNoneBlank((CharSequence[]) null));
    }

    @Test
    void testIsNoneBlank_allNonBlank() {
        assertTrue(StringUtils.isNoneBlank("a", "b", "c"));
    }

    @Test
    void testIsNoneBlank_someBlank() {
        assertFalse(StringUtils.isNoneBlank("a", " ", "c"));
    }

    // -----------------------------------------------------------------------
    // isAllEmpty / isAnyEmpty / isNoneEmpty
    // -----------------------------------------------------------------------

    @Test
    void testIsAllEmpty_null() {
        assertTrue(StringUtils.isAllEmpty((CharSequence[]) null));
    }

    @Test
    void testIsAllEmpty_allEmpty() {
        assertTrue(StringUtils.isAllEmpty("", null));
    }

    @Test
    void testIsAllEmpty_oneNonEmpty() {
        assertFalse(StringUtils.isAllEmpty("", "a", null));
    }

    @Test
    void testIsAnyEmpty_null() {
        assertFalse(StringUtils.isAnyEmpty((CharSequence[]) null));
    }

    @Test
    void testIsAnyEmpty_oneEmpty() {
        assertTrue(StringUtils.isAnyEmpty("a", "", "b"));
    }

    @Test
    void testIsAnyEmpty_noneEmpty() {
        assertFalse(StringUtils.isAnyEmpty("a", "b", "c"));
    }

    @Test
    void testIsNoneEmpty_null() {
        assertTrue(StringUtils.isNoneEmpty((CharSequence[]) null));
    }

    @Test
    void testIsNoneEmpty_allNonEmpty() {
        assertTrue(StringUtils.isNoneEmpty("a", "b", "c"));
    }

    @Test
    void testIsNoneEmpty_someEmpty() {
        assertFalse(StringUtils.isNoneEmpty("a", "", "c"));
    }

    // -----------------------------------------------------------------------
    // firstNonBlank / firstNonEmpty
    // -----------------------------------------------------------------------

    @Test
    void testFirstNonBlank_null() {
        assertNull(StringUtils.firstNonBlank((CharSequence[]) null));
    }

    @Test
    void testFirstNonBlank_allBlank() {
        assertNull(StringUtils.firstNonBlank("", " ", null));
    }

    @Test
    void testFirstNonBlank_normal() {
        assertEquals("abc", StringUtils.firstNonBlank("", " ", "abc", "def"));
    }

    @Test
    void testFirstNonEmpty_null() {
        assertNull(StringUtils.firstNonEmpty((CharSequence[]) null));
    }

    @Test
    void testFirstNonEmpty_allEmpty() {
        assertNull(StringUtils.firstNonEmpty("", null));
    }

    @Test
    void testFirstNonEmpty_normal() {
        assertEquals(" ", StringUtils.firstNonEmpty("", null, " ", "abc"));
    }

    // -----------------------------------------------------------------------
    // containsWhitespace
    // -----------------------------------------------------------------------

    @Test
    void testContainsWhitespace_null() {
        assertFalse(StringUtils.containsWhitespace(null));
    }

    @Test
    void testContainsWhitespace_empty() {
        assertFalse(StringUtils.containsWhitespace(""));
    }

    @Test
    void testContainsWhitespace_noWhitespace() {
        assertFalse(StringUtils.containsWhitespace("abc"));
    }

    @Test
    void testContainsWhitespace_space() {
        assertTrue(StringUtils.containsWhitespace("a b"));
    }

    @Test
    void testContainsWhitespace_tab() {
        assertTrue(StringUtils.containsWhitespace("a\tb"));
    }

    @Test
    void testContainsWhitespace_newline() {
        assertTrue(StringUtils.containsWhitespace("a\nb"));
    }

    // -----------------------------------------------------------------------
    // length
    // -----------------------------------------------------------------------

    @Test
    void testLength_null() {
        assertEquals(0, StringUtils.length(null));
    }

    @Test
    void testLength_empty() {
        assertEquals(0, StringUtils.length(""));
    }

    @Test
    void testLength_normal() {
        assertEquals(3, StringUtils.length("abc"));
    }

    @Test
    void testLength_stringBuilder() {
        assertEquals(3, StringUtils.length(new StringBuilder("abc")));
    }

    // -----------------------------------------------------------------------
    // countMatches
    // -----------------------------------------------------------------------

    @Test
    void testCountMatches_char_null() {
        assertEquals(0, StringUtils.countMatches(null, 'a'));
    }

    @Test
    void testCountMatches_char_empty() {
        assertEquals(0, StringUtils.countMatches("", 'a'));
    }

    @Test
    void testCountMatches_char_noMatch() {
        assertEquals(0, StringUtils.countMatches("abc", 'x'));
    }

    @Test
    void testCountMatches_char_single() {
        assertEquals(1, StringUtils.countMatches("abc", 'a'));
    }

    @Test
    void testCountMatches_char_multiple() {
        assertEquals(3, StringUtils.countMatches("ababa", 'a'));
    }

    @Test
    void testCountMatches_string_null() {
        assertEquals(0, StringUtils.countMatches(null, "a"));
        assertEquals(0, StringUtils.countMatches("abc", (CharSequence) null));
    }

    @Test
    void testCountMatches_string_empty() {
        assertEquals(0, StringUtils.countMatches("", "a"));
        assertEquals(0, StringUtils.countMatches("abc", ""));
    }

    @Test
    void testCountMatches_string_normal() {
        assertEquals(2, StringUtils.countMatches("abcabc", "abc"));
    }

    // -----------------------------------------------------------------------
    // stripAccents
    // -----------------------------------------------------------------------

    @Test
    void testStripAccents_null() {
        assertNull(StringUtils.stripAccents(null));
    }

    @Test
    void testStripAccents_empty() {
        assertEquals("", StringUtils.stripAccents(""));
    }

    @Test
    void testStripAccents_noAccents() {
        assertEquals("abc", StringUtils.stripAccents("abc"));
    }

    @Test
    void testStripAccents_withAccents() {
        assertEquals("eclair", StringUtils.stripAccents("\u00E9clair"));
    }

    @Test
    void testStripAccents_multiple() {
        assertEquals("aeiou", StringUtils.stripAccents("\u00E0\u00E9\u00EE\u00F6\u00FC"));
    }

    // -----------------------------------------------------------------------
    // isMixedCase
    // -----------------------------------------------------------------------

    @Test
    void testIsMixedCase_null() {
        assertFalse(StringUtils.isMixedCase(null));
    }

    @Test
    void testIsMixedCase_empty() {
        assertFalse(StringUtils.isMixedCase(""));
    }

    @Test
    void testIsMixedCase_allLower() {
        assertFalse(StringUtils.isMixedCase("abc"));
    }

    @Test
    void testIsMixedCase_allUpper() {
        assertFalse(StringUtils.isMixedCase("ABC"));
    }

    @Test
    void testIsMixedCase_mixed() {
        assertTrue(StringUtils.isMixedCase("aBc"));
    }

    @Test
    void testIsMixedCase_singleChar() {
        assertFalse(StringUtils.isMixedCase("A"));
        assertFalse(StringUtils.isMixedCase("a"));
    }

    // -----------------------------------------------------------------------
    // splitByWholeSeparator
    // -----------------------------------------------------------------------

    @Test
    void testSplitByWholeSeparator_null() {
        assertNull(StringUtils.splitByWholeSeparator(null, "."));
    }

    @Test
    void testSplitByWholeSeparator_empty() {
        assertArrayEquals(new String[0], StringUtils.splitByWholeSeparator("", "."));
    }

    @Test
    void testSplitByWholeSeparator_noSep() {
        assertArrayEquals(new String[] { "ab", "de", "fg" },
            StringUtils.splitByWholeSeparator("ab de fg", null));
    }

    @Test
    void testSplitByWholeSeparator_normal() {
        assertArrayEquals(new String[] { "ab", "cd", "ef" },
            StringUtils.splitByWholeSeparator("ab-!-cd-!-ef", "-!-"));
    }

    @Test
    void testSplitByWholeSeparator_withMax() {
        assertArrayEquals(new String[] { "ab", "cd-!-ef" },
            StringUtils.splitByWholeSeparator("ab-!-cd-!-ef", "-!-", 2));
    }

    // -----------------------------------------------------------------------
    // splitByWholeSeparatorPreserveAllTokens
    // -----------------------------------------------------------------------

    @Test
    void testSplitByWholeSeparatorPreserveAllTokens_null() {
        assertNull(StringUtils.splitByWholeSeparatorPreserveAllTokens(null, "."));
    }

    @Test
    void testSplitByWholeSeparatorPreserveAllTokens_normal() {
        assertArrayEquals(new String[] { "ab", "", "cd" },
            StringUtils.splitByWholeSeparatorPreserveAllTokens("ab-!--!-cd", "-!-"));
    }

    @Test
    void testSplitByWholeSeparatorPreserveAllTokens_withMax() {
        assertArrayEquals(new String[] { "ab", "-!-cd" },
            StringUtils.splitByWholeSeparatorPreserveAllTokens("ab-!--!-cd", "-!-", 2));
    }

    // -----------------------------------------------------------------------
    // splitByCharacterType
    // -----------------------------------------------------------------------

    @Test
    void testSplitByCharacterType_null() {
        assertNull(StringUtils.splitByCharacterType(null));
    }

    @Test
    void testSplitByCharacterType_empty() {
        assertArrayEquals(new String[0], StringUtils.splitByCharacterType(""));
    }

    @Test
    void testSplitByCharacterType_normal() {
        assertArrayEquals(new String[] { "ab", " ", "de", " ", "fg" },
            StringUtils.splitByCharacterType("ab de fg"));
    }

    @Test
    void testSplitByCharacterType_mixed() {
        assertArrayEquals(new String[] { "foo", "Bar" },
            StringUtils.splitByCharacterTypeCamelCase("fooBar"));
    }

    // -----------------------------------------------------------------------
    // removeStart / removeEnd / removeStartIgnoreCase / removeEndIgnoreCase
    // -----------------------------------------------------------------------

    @Test
    void testRemoveStart_char_null() {
        assertNull(StringUtils.removeStart(null, 'x'));
    }

    @Test
    void testRemoveStart_char_empty() {
        assertEquals("", StringUtils.removeStart("", 'x'));
    }

    @Test
    void testRemoveStart_char_match() {
        assertEquals("bc", StringUtils.removeStart("abc", 'a'));
    }

    @Test
    void testRemoveStart_char_noMatch() {
        assertEquals("abc", StringUtils.removeStart("abc", 'x'));
    }

    @Test
    void testRemoveStart_string_null() {
        assertNull(StringUtils.removeStart(null, "abc"));
    }

    @Test
    void testRemoveStart_string_match() {
        assertEquals("def", StringUtils.removeStart("abcdef", "abc"));
    }

    @Test
    void testRemoveStart_string_noMatch() {
        assertEquals("abcdef", StringUtils.removeStart("abcdef", "xyz"));
    }

    @Test
    void testRemoveStart_string_nullRemove() {
        assertEquals("abc", StringUtils.removeStart("abc", null));
    }

    @Test
    void testRemoveEnd_null() {
        assertNull(StringUtils.removeEnd(null, "abc"));
    }

    @Test
    void testRemoveEnd_match() {
        assertEquals("abc", StringUtils.removeEnd("abcdef", "def"));
    }

    @Test
    void testRemoveEnd_noMatch() {
        assertEquals("abcdef", StringUtils.removeEnd("abcdef", "xyz"));
    }

    @Test
    void testRemoveEnd_nullRemove() {
        assertEquals("abc", StringUtils.removeEnd("abc", null));
    }

    @Test
    void testRemoveStartIgnoreCase_null() {
        assertNull(StringUtils.removeStartIgnoreCase(null, "abc"));
    }

    @Test
    void testRemoveStartIgnoreCase_match() {
        assertEquals("def", StringUtils.removeStartIgnoreCase("ABCdef", "abc"));
    }

    @Test
    void testRemoveStartIgnoreCase_noMatch() {
        assertEquals("abcdef", StringUtils.removeStartIgnoreCase("abcdef", "xyz"));
    }

    @Test
    void testRemoveEndIgnoreCase_null() {
        assertNull(StringUtils.removeEndIgnoreCase(null, "abc"));
    }

    @Test
    void testRemoveEndIgnoreCase_match() {
        assertEquals("abc", StringUtils.removeEndIgnoreCase("abcDEF", "def"));
    }

    @Test
    void testRemoveEndIgnoreCase_noMatch() {
        assertEquals("abcdef", StringUtils.removeEndIgnoreCase("abcdef", "xyz"));
    }

    // -----------------------------------------------------------------------
    // remove / removeIgnoreCase
    // -----------------------------------------------------------------------

    @Test
    void testRemove_char_null() {
        assertNull(StringUtils.remove(null, 'a'));
    }

    @Test
    void testRemove_char_empty() {
        assertEquals("", StringUtils.remove("", 'a'));
    }

    @Test
    void testRemove_char_noMatch() {
        assertEquals("abc", StringUtils.remove("abc", 'x'));
    }

    @Test
    void testRemove_char_match() {
        assertEquals("bc", StringUtils.remove("abc", 'a'));
    }

    @Test
    void testRemove_char_multipleMatch() {
        assertEquals("bc", StringUtils.remove("aabac", 'a'));
    }

    @Test
    void testRemove_string_null() {
        assertNull(StringUtils.remove(null, "abc"));
    }

    @Test
    void testRemove_string_empty() {
        assertEquals("", StringUtils.remove("", "abc"));
    }

    @Test
    void testRemove_string_nullRemove() {
        assertEquals("abc", StringUtils.remove("abc", null));
    }

    @Test
    void testRemove_string_emptyRemove() {
        assertEquals("abc", StringUtils.remove("abc", ""));
    }

    @Test
    void testRemove_string_match() {
        assertEquals("qd", StringUtils.remove("queued", "ue"));
    }

    @Test
    void testRemoveIgnoreCase_null() {
        assertNull(StringUtils.removeIgnoreCase(null, "abc"));
    }

    @Test
    void testRemoveIgnoreCase_match() {
        assertEquals("qd", StringUtils.removeIgnoreCase("queued", "UE"));
    }

    @Test
    void testRemoveIgnoreCase_noMatch() {
        assertEquals("queued", StringUtils.removeIgnoreCase("queued", "xyz"));
    }

    // -----------------------------------------------------------------------
    // equalsAny / equalsAnyIgnoreCase
    // -----------------------------------------------------------------------

    @Test
    void testEqualsAny_null() {
        assertFalse(StringUtils.equalsAny(null, "a", "b"));
    }

    @Test
    void testEqualsAny_match() {
        assertTrue(StringUtils.equalsAny("abc", "xyz", "abc", "def"));
    }

    @Test
    void testEqualsAny_noMatch() {
        assertFalse(StringUtils.equalsAny("abc", "xyz", "def"));
    }

    @Test
    void testEqualsAny_nullSearchStrings() {
        assertFalse(StringUtils.equalsAny("abc", (CharSequence[]) null));
    }

    @Test
    void testEqualsAnyIgnoreCase_null() {
        assertFalse(StringUtils.equalsAnyIgnoreCase(null, "a", "b"));
    }

    @Test
    void testEqualsAnyIgnoreCase_match() {
        assertTrue(StringUtils.equalsAnyIgnoreCase("ABC", "xyz", "abc", "def"));
    }

    @Test
    void testEqualsAnyIgnoreCase_noMatch() {
        assertFalse(StringUtils.equalsAnyIgnoreCase("abc", "xyz", "def"));
    }

    // -----------------------------------------------------------------------
    // startsWithAny / endsWithAny
    // -----------------------------------------------------------------------

    @Test
    void testStartsWithAny_null() {
        assertFalse(StringUtils.startsWithAny(null, "a", "b"));
    }

    @Test
    void testStartsWithAny_match() {
        assertTrue(StringUtils.startsWithAny("abcdef", "xyz", "abc"));
    }

    @Test
    void testStartsWithAny_noMatch() {
        assertFalse(StringUtils.startsWithAny("abcdef", "xyz", "def"));
    }

    @Test
    void testStartsWithAny_nullSearchStrings() {
        assertFalse(StringUtils.startsWithAny("abc", (CharSequence[]) null));
    }

    @Test
    void testEndsWithAny_null() {
        assertFalse(StringUtils.endsWithAny(null, "a", "b"));
    }

    @Test
    void testEndsWithAny_match() {
        assertTrue(StringUtils.endsWithAny("abcdef", "xyz", "def"));
    }

    @Test
    void testEndsWithAny_noMatch() {
        assertFalse(StringUtils.endsWithAny("abcdef", "xyz", "abc"));
    }

    @Test
    void testEndsWithAny_nullSearchStrings() {
        assertFalse(StringUtils.endsWithAny("abc", (CharSequence[]) null));
    }

    // -----------------------------------------------------------------------
    // replaceIgnoreCase
    // -----------------------------------------------------------------------

    @Test
    void testReplaceIgnoreCase_null() {
        assertNull(StringUtils.replaceIgnoreCase(null, "a", "b"));
    }

    @Test
    void testReplaceIgnoreCase_normal() {
        assertEquals("xbcxbc", StringUtils.replaceIgnoreCase("AbcAbc", "a", "x"));
    }

    @Test
    void testReplaceIgnoreCase_nullSearch() {
        assertEquals("abc", StringUtils.replaceIgnoreCase("abc", null, "x"));
    }

    @Test
    void testReplaceIgnoreCase_withMax() {
        assertEquals("xbcAbc", StringUtils.replaceIgnoreCase("AbcAbc", "a", "x", 1));
    }

    // -----------------------------------------------------------------------
    // replaceOnce / replaceOnceIgnoreCase
    // -----------------------------------------------------------------------

    @Test
    void testReplaceOnce_null() {
        assertNull(StringUtils.replaceOnce(null, "a", "b"));
    }

    @Test
    void testReplaceOnce_normal() {
        assertEquals("xbc", StringUtils.replaceOnce("abc", "a", "x"));
    }

    @Test
    void testReplaceOnce_onlyFirst() {
        assertEquals("xbcabc", StringUtils.replaceOnce("abcabc", "a", "x"));
    }

    @Test
    void testReplaceOnceIgnoreCase_null() {
        assertNull(StringUtils.replaceOnceIgnoreCase(null, "a", "b"));
    }

    @Test
    void testReplaceOnceIgnoreCase_normal() {
        assertEquals("xbc", StringUtils.replaceOnceIgnoreCase("Abc", "a", "x"));
    }

    // -----------------------------------------------------------------------
    // substringsBetween
    // -----------------------------------------------------------------------

    @Test
    void testSubstringsBetween_null() {
        assertNull(StringUtils.substringsBetween(null, "[", "]"));
    }

    @Test
    void testSubstringsBetween_empty() {
        assertArrayEquals(ArrayUtils.EMPTY_STRING_ARRAY, StringUtils.substringsBetween("", "[", "]"));
    }

    @Test
    void testSubstringsBetween_noMatch() {
        assertNull(StringUtils.substringsBetween("abc", "[", "]"));
    }

    @Test
    void testSubstringsBetween_singleMatch() {
        assertArrayEquals(new String[] { "abc" },
            StringUtils.substringsBetween("[abc]", "[", "]"));
    }

    @Test
    void testSubstringsBetween_multipleMatches() {
        assertArrayEquals(new String[] { "a", "b" },
            StringUtils.substringsBetween("[a][b]", "[", "]"));
    }

    @Test
    void testSubstringsBetween_sameTags() {
        assertArrayEquals(new String[] { "abc" },
            StringUtils.substringsBetween("*abc*", "*", "*"));
    }

    // -----------------------------------------------------------------------
    // substringBetween
    // -----------------------------------------------------------------------

    @Test
    void testSubstringBetween_null() {
        assertNull(StringUtils.substringBetween(null, "a"));
    }

    @Test
    void testSubstringBetween_sameTag() {
        assertEquals("bcb", StringUtils.substringBetween("abcba", "a"));
    }

    @Test
    void testSubstringBetween_openClose() {
        assertEquals("abc", StringUtils.substringBetween("[abc]", "[", "]"));
    }

    @Test
    void testSubstringBetween_noMatch() {
        assertNull(StringUtils.substringBetween("abc", "[", "]"));
    }

    // -----------------------------------------------------------------------
    // trim / trimToNull / trimToEmpty
    // -----------------------------------------------------------------------

    @Test
    void testTrim_null() {
        assertNull(StringUtils.trim(null));
    }

    @Test
    void testTrim_empty() {
        assertEquals("", StringUtils.trim(""));
    }

    @Test
    void testTrim_whitespace() {
        assertEquals("", StringUtils.trim("   "));
    }

    @Test
    void testTrim_normal() {
        assertEquals("abc", StringUtils.trim("  abc  "));
    }

    @Test
    void testTrimToNull_null() {
        assertNull(StringUtils.trimToNull(null));
    }

    @Test
    void testTrimToNull_empty() {
        assertNull(StringUtils.trimToNull(""));
    }

    @Test
    void testTrimToNull_whitespace() {
        assertNull(StringUtils.trimToNull("   "));
    }

    @Test
    void testTrimToNull_normal() {
        assertEquals("abc", StringUtils.trimToNull("  abc  "));
    }

    @Test
    void testTrimToEmpty_null() {
        assertEquals("", StringUtils.trimToEmpty(null));
    }

    @Test
    void testTrimToEmpty_empty() {
        assertEquals("", StringUtils.trimToEmpty(""));
    }

    @Test
    void testTrimToEmpty_whitespace() {
        assertEquals("", StringUtils.trimToEmpty("   "));
    }

    @Test
    void testTrimToEmpty_normal() {
        assertEquals("abc", StringUtils.trimToEmpty("  abc  "));
    }

    // -----------------------------------------------------------------------
    // strip / stripToNull / stripToEmpty
    // -----------------------------------------------------------------------

    @Test
    void testStrip_null() {
        assertNull(StringUtils.strip(null));
    }

    @Test
    void testStrip_empty() {
        assertEquals("", StringUtils.strip(""));
    }

    @Test
    void testStrip_whitespace() {
        assertEquals("", StringUtils.strip("   "));
    }

    @Test
    void testStrip_normal() {
        assertEquals("abc", StringUtils.strip("  abc  "));
    }

    @Test
    void testStrip_withChars() {
        assertEquals("bc", StringUtils.strip("aabcaa", "a"));
    }

    @Test
    void testStripToNull_null() {
        assertNull(StringUtils.stripToNull(null));
    }

    @Test
    void testStripToNull_empty() {
        assertNull(StringUtils.stripToNull(""));
    }

    @Test
    void testStripToNull_whitespace() {
        assertNull(StringUtils.stripToNull("   "));
    }

    @Test
    void testStripToNull_normal() {
        assertEquals("abc", StringUtils.stripToNull("  abc  "));
    }

    @Test
    void testStripToEmpty_null() {
        assertEquals("", StringUtils.stripToEmpty(null));
    }

    @Test
    void testStripToEmpty_empty() {
        assertEquals("", StringUtils.stripToEmpty(""));
    }

    @Test
    void testStripToEmpty_whitespace() {
        assertEquals("", StringUtils.stripToEmpty("   "));
    }

    @Test
    void testStripToEmpty_normal() {
        assertEquals("abc", StringUtils.stripToEmpty("  abc  "));
    }

    // -----------------------------------------------------------------------
    // stripStart / stripEnd
    // -----------------------------------------------------------------------

    @Test
    void testStripStart_null() {
        assertNull(StringUtils.stripStart(null, "a"));
    }

    @Test
    void testStripStart_empty() {
        assertEquals("", StringUtils.stripStart("", "a"));
    }

    @Test
    void testStripStart_match() {
        assertEquals("bca", StringUtils.stripStart("aabca", "a"));
    }

    @Test
    void testStripStart_noMatch() {
        assertEquals("abc", StringUtils.stripStart("abc", "x"));
    }

    @Test
    void testStripStart_nullChars() {
        assertEquals("abc", StringUtils.stripStart("  abc", null));
    }

    @Test
    void testStripEnd_null() {
        assertNull(StringUtils.stripEnd(null, "a"));
    }

    @Test
    void testStripEnd_empty() {
        assertEquals("", StringUtils.stripEnd("", "a"));
    }

    @Test
    void testStripEnd_match() {
        assertEquals("abc", StringUtils.stripEnd("abcaa", "a"));
    }

    @Test
    void testStripEnd_noMatch() {
        assertEquals("abc", StringUtils.stripEnd("abc", "x"));
    }

    @Test
    void testStripEnd_nullChars() {
        assertEquals("abc", StringUtils.stripEnd("abc  ", null));
    }

    // -----------------------------------------------------------------------
    // stripAll
    // -----------------------------------------------------------------------

    @Test
    void testStripAll_null() {
        assertNull(StringUtils.stripAll((String[]) null));
    }

    @Test
    void testStripAll_empty() {
        assertArrayEquals(new String[0], StringUtils.stripAll(new String[0]));
    }

    @Test
    void testStripAll_normal() {
        assertArrayEquals(new String[] { "abc", "def" },
            StringUtils.stripAll("  abc  ", "  def  "));
    }

    @Test
    void testStripAll_withChars_null() {
        assertNull(StringUtils.stripAll(null, "a"));
    }

    @Test
    void testStripAll_withChars() {
        assertArrayEquals(new String[] { "bc", "de" },
            StringUtils.stripAll(new String[] { "aabcaa", "aadeaa" }, "a"));
    }

    // -----------------------------------------------------------------------
    // isBlank / isEmpty / isNotBlank / isNotEmpty
    // -----------------------------------------------------------------------

    @Test
    void testIsBlank_null() {
        assertTrue(StringUtils.isBlank(null));
    }

    @Test
    void testIsBlank_empty() {
        assertTrue(StringUtils.isBlank(""));
    }

    @Test
    void testIsBlank_whitespace() {
        assertTrue(StringUtils.isBlank("  \t"));
    }

    @Test
    void testIsBlank_nonBlank() {
        assertFalse(StringUtils.isBlank("a"));
    }

    @Test
    void testIsEmpty_null() {
        assertTrue(StringUtils.isEmpty(null));
    }

    @Test
    void testIsEmpty_empty() {
        assertTrue(StringUtils.isEmpty(""));
    }

    @Test
    void testIsEmpty_whitespace() {
        assertFalse(StringUtils.isEmpty("  "));
    }

    @Test
    void testIsEmpty_nonEmpty() {
        assertFalse(StringUtils.isEmpty("a"));
    }

    @Test
    void testIsNotBlank_null() {
        assertFalse(StringUtils.isNotBlank(null));
    }

    @Test
    void testIsNotBlank_nonBlank() {
        assertTrue(StringUtils.isNotBlank("a"));
    }

    @Test
    void testIsNotEmpty_null() {
        assertFalse(StringUtils.isNotEmpty(null));
    }

    @Test
    void testIsNotEmpty_nonEmpty() {
        assertTrue(StringUtils.isNotEmpty("a"));
    }

    // -----------------------------------------------------------------------
    // isAlpha / isAlphanumeric / isAlphaSpace / isAlphanumericSpace / isNumeric / isNumericSpace
    // -----------------------------------------------------------------------

    @Test
    void testIsAlpha_null() {
        assertFalse(StringUtils.isAlpha(null));
    }

    @Test
    void testIsAlpha_empty() {
        assertFalse(StringUtils.isAlpha(""));
    }

    @Test
    void testIsAlpha_valid() {
        assertTrue(StringUtils.isAlpha("abc"));
    }

    @Test
    void testIsAlpha_withDigit() {
        assertFalse(StringUtils.isAlpha("abc1"));
    }

    @Test
    void testIsAlpha_withSpace() {
        assertFalse(StringUtils.isAlpha("ab c"));
    }

    @Test
    void testIsAlphanumeric_null() {
        assertFalse(StringUtils.isAlphanumeric(null));
    }

    @Test
    void testIsAlphanumeric_valid() {
        assertTrue(StringUtils.isAlphanumeric("abc123"));
    }

    @Test
    void testIsAlphanumeric_withSpace() {
        assertFalse(StringUtils.isAlphanumeric("ab 12"));
    }

    @Test
    void testIsAlphaSpace_null() {
        assertFalse(StringUtils.isAlphaSpace(null));
    }

    @Test
    void testIsAlphaSpace_valid() {
        assertTrue(StringUtils.isAlphaSpace("ab cd"));
    }

    @Test
    void testIsAlphaSpace_withDigit() {
        assertFalse(StringUtils.isAlphaSpace("ab1"));
    }

    @Test
    void testIsAlphanumericSpace_null() {
        assertFalse(StringUtils.isAlphanumericSpace(null));
    }

    @Test
    void testIsAlphanumericSpace_valid() {
        assertTrue(StringUtils.isAlphanumericSpace("ab 12"));
    }

    @Test
    void testIsAlphanumericSpace_withSpecial() {
        assertFalse(StringUtils.isAlphanumericSpace("ab!"));
    }

    @Test
    void testIsNumeric_null() {
        assertFalse(StringUtils.isNumeric(null));
    }

    @Test
    void testIsNumeric_empty() {
        assertFalse(StringUtils.isNumeric(""));
    }

    @Test
    void testIsNumeric_valid() {
        assertTrue(StringUtils.isNumeric("12345"));
    }

    @Test
    void testIsNumeric_withLetter() {
        assertFalse(StringUtils.isNumeric("123a"));
    }

    @Test
    void testIsNumericSpace_null() {
        assertFalse(StringUtils.isNumericSpace(null));
    }

    @Test
    void testIsNumericSpace_valid() {
        assertTrue(StringUtils.isNumericSpace("12 34"));
    }

    @Test
    void testIsNumericSpace_withLetter() {
        assertFalse(StringUtils.isNumericSpace("12a"));
    }

    // -----------------------------------------------------------------------
    // isWhitespace / isAsciiPrintable
    // -----------------------------------------------------------------------

    @Test
    void testIsWhitespace_null() {
        assertFalse(StringUtils.isWhitespace(null));
    }

    @Test
    void testIsWhitespace_empty() {
        assertTrue(StringUtils.isWhitespace(""));
    }

    @Test
    void testIsWhitespace_valid() {
        assertTrue(StringUtils.isWhitespace("  \t\n"));
    }

    @Test
    void testIsWhitespace_withNonWhitespace() {
        assertFalse(StringUtils.isWhitespace("  a  "));
    }

    @Test
    void testIsAsciiPrintable_null() {
        assertFalse(StringUtils.isAsciiPrintable(null));
    }

    @Test
    void testIsAsciiPrintable_empty() {
        assertTrue(StringUtils.isAsciiPrintable(""));
    }

    @Test
    void testIsAsciiPrintable_valid() {
        assertTrue(StringUtils.isAsciiPrintable("Hello World!"));
    }

    @Test
    void testIsAsciiPrintable_controlChar() {
        assertFalse(StringUtils.isAsciiPrintable("Hello\u0000"));
    }

    // -----------------------------------------------------------------------
    // defaultIfBlank / defaultIfEmpty
    // -----------------------------------------------------------------------

    @Test
    void testDefaultIfBlank_blank() {
        assertEquals("default", StringUtils.defaultIfBlank("", "default"));
    }

    @Test
    void testDefaultIfBlank_whitespace() {
        assertEquals("default", StringUtils.defaultIfBlank("  ", "default"));
    }

    @Test
    void testDefaultIfBlank_nonBlank() {
        assertEquals("abc", StringUtils.defaultIfBlank("abc", "default"));
    }

    @Test
    void testDefaultIfBlank_null() {
        assertEquals("default", StringUtils.defaultIfBlank(null, "default"));
    }

    @Test
    void testDefaultIfEmpty_empty() {
        assertEquals("default", StringUtils.defaultIfEmpty("", "default"));
    }

    @Test
    void testDefaultIfEmpty_nonEmpty() {
        assertEquals("abc", StringUtils.defaultIfEmpty("abc", "default"));
    }

    @Test
    void testDefaultIfEmpty_null() {
        assertEquals("default", StringUtils.defaultIfEmpty(null, "default"));
    }

    @Test
    void testDefaultIfEmpty_whitespace() {
        assertEquals("  ", StringUtils.defaultIfEmpty("  ", "default"));
    }

    // -----------------------------------------------------------------------
    // getIfBlank / getIfEmpty
    // -----------------------------------------------------------------------

    @Test
    void testGetIfBlank_blank() {
        assertEquals("default", StringUtils.getIfBlank("", () -> "default"));
    }

    @Test
    void testGetIfBlank_nonBlank() {
        assertEquals("abc", StringUtils.getIfBlank("abc", () -> "default"));
    }

    @Test
    void testGetIfEmpty_empty() {
        assertEquals("default", StringUtils.getIfEmpty("", () -> "default"));
    }

    @Test
    void testGetIfEmpty_nonEmpty() {
        assertEquals("abc", StringUtils.getIfEmpty("abc", () -> "default"));
    }

    // -----------------------------------------------------------------------
    // indexOf / lastIndexOf / indexOfIgnoreCase / lastIndexOfIgnoreCase
    // -----------------------------------------------------------------------

    @Test
    void testIndexOf_charSequence_null() {
        assertEquals(-1, StringUtils.indexOf(null, "a"));
        assertEquals(-1, StringUtils.indexOf("abc", (CharSequence) null));
    }

    @Test
    void testIndexOf_charSequence_normal() {
        assertEquals(1, StringUtils.indexOf("abcdef", "bc"));
    }

    @Test
    void testIndexOf_charSequence_withStartPos() {
        assertEquals(4, StringUtils.indexOf("abcabc", "bc", 2));
    }

    @Test
    void testIndexOf_char_null() {
        assertEquals(-1, StringUtils.indexOf(null, 'a'));
    }

    @Test
    void testIndexOf_char_normal() {
        assertEquals(0, StringUtils.indexOf("abc", 'a'));
    }

    @Test
    void testIndexOf_char_withStartPos() {
        assertEquals(3, StringUtils.indexOf("abcabc", 'a', 1));
    }

    @Test
    void testLastIndexOf_charSequence_null() {
        assertEquals(-1, StringUtils.lastIndexOf(null, "a"));
        assertEquals(-1, StringUtils.lastIndexOf("abc", (CharSequence) null));
    }

    @Test
    void testLastIndexOf_charSequence_normal() {
        assertEquals(4, StringUtils.lastIndexOf("abcabc", "bc"));
    }

    @Test
    void testLastIndexOf_char_null() {
        assertEquals(-1, StringUtils.lastIndexOf(null, 'a'));
    }

    @Test
    void testLastIndexOf_char_normal() {
        assertEquals(3, StringUtils.lastIndexOf("abcabc", 'a'));
    }

    @Test
    void testIndexOfIgnoreCase_null() {
        assertEquals(-1, StringUtils.indexOfIgnoreCase(null, "a"));
    }

    @Test
    void testIndexOfIgnoreCase_normal() {
        assertEquals(0, StringUtils.indexOfIgnoreCase("ABC", "abc"));
    }

    @Test
    void testIndexOfIgnoreCase_withStartPos() {
        assertEquals(3, StringUtils.indexOfIgnoreCase("abcABC", "abc", 1));
    }

    @Test
    void testLastIndexOfIgnoreCase_null() {
        assertEquals(-1, StringUtils.lastIndexOfIgnoreCase(null, "a"));
    }

    @Test
    void testLastIndexOfIgnoreCase_normal() {
        assertEquals(3, StringUtils.lastIndexOfIgnoreCase("ABCABC", "abc"));
    }

    // -----------------------------------------------------------------------
    // indexOfAny / lastIndexOfAny / indexOfAnyBut
    // -----------------------------------------------------------------------

    @Test
    void testIndexOfAny_chars_null() {
        assertEquals(-1, StringUtils.indexOfAny(null, 'a', 'b'));
    }

    @Test
    void testIndexOfAny_chars_normal() {
        assertEquals(1, StringUtils.indexOfAny("abc", 'b', 'c'));
    }

    @Test
    void testIndexOfAny_strings_null() {
        assertEquals(-1, StringUtils.indexOfAny(null, "a", "b"));
    }

    @Test
    void testIndexOfAny_strings_normal() {
        assertEquals(0, StringUtils.indexOfAny("abc", "a", "b"));
    }

    @Test
    void testLastIndexOfAny_null() {
        assertEquals(-1, StringUtils.lastIndexOfAny(null, "a", "b"));
    }

    @Test
    void testLastIndexOfAny_normal() {
        assertEquals(3, StringUtils.lastIndexOfAny("abcabc", "a"));
    }

    @Test
    void testIndexOfAnyBut_chars_null() {
        assertEquals(-1, StringUtils.indexOfAnyBut(null, 'a', 'b'));
    }

    @Test
    void testIndexOfAnyBut_chars_normal() {
        assertEquals(2, StringUtils.indexOfAnyBut("aab", 'a'));
    }

    @Test
    void testIndexOfAnyBut_string_null() {
        assertEquals(-1, StringUtils.indexOfAnyBut(null, "ab"));
    }

    @Test
    void testIndexOfAnyBut_string_normal() {
        assertEquals(2, StringUtils.indexOfAnyBut("aab", "a"));
    }

    // -----------------------------------------------------------------------
    // contains / containsIgnoreCase / containsAny / containsAnyIgnoreCase
    // -----------------------------------------------------------------------

    @Test
    void testContains_charSequence_null() {
        assertFalse(StringUtils.contains(null, "a"));
    }

    @Test
    void testContains_charSequence_normal() {
        assertTrue(StringUtils.contains("abc", "bc"));
    }

    @Test
    void testContains_char_null() {
        assertFalse(StringUtils.contains(null, 'a'));
    }

    @Test
    void testContains_char_normal() {
        assertTrue(StringUtils.contains("abc", 'b'));
    }

    @Test
    void testContainsIgnoreCase_null() {
        assertFalse(StringUtils.containsIgnoreCase(null, "a"));
    }

    @Test
    void testContainsIgnoreCase_normal() {
        assertTrue(StringUtils.containsIgnoreCase("ABC", "abc"));
    }

    @Test
    void testContainsAny_chars_null() {
        assertFalse(StringUtils.containsAny(null, 'a', 'b'));
    }

    @Test
    void testContainsAny_chars_normal() {
        assertTrue(StringUtils.containsAny("abc", 'b', 'x'));
    }

    @Test
    void testContainsAny_strings_null() {
        assertFalse(StringUtils.containsAny(null, "a", "b"));
    }

    @Test
    void testContainsAny_strings_normal() {
        assertTrue(StringUtils.containsAny("abc", "xy", "bc"));
    }

    @Test
    void testContainsAnyIgnoreCase_null() {
        assertFalse(StringUtils.containsAnyIgnoreCase(null, "a", "b"));
    }

    @Test
    void testContainsAnyIgnoreCase_normal() {
        assertTrue(StringUtils.containsAnyIgnoreCase("ABC", "xy", "bc"));
    }

    // -----------------------------------------------------------------------
    // containsNone / containsOnly
    // -----------------------------------------------------------------------

    @Test
    void testContainsNone_chars_null() {
        assertTrue(StringUtils.containsNone(null, 'a', 'b'));
    }

    @Test
    void testContainsNone_chars_true() {
        assertTrue(StringUtils.containsNone("abc", 'x', 'y'));
    }

    @Test
    void testContainsNone_chars_false() {
        assertFalse(StringUtils.containsNone("abc", 'a', 'x'));
    }

    @Test
    void testContainsOnly_chars_null() {
        assertFalse(StringUtils.containsOnly(null, 'a', 'b'));
    }

    @Test
    void testContainsOnly_chars_true() {
        assertTrue(StringUtils.containsOnly("aab", 'a', 'b'));
    }

    @Test
    void testContainsOnly_chars_false() {
        assertFalse(StringUtils.containsOnly("abc", 'a', 'b'));
    }

    // -----------------------------------------------------------------------
    // startsWith / endsWith / startsWithIgnoreCase / endsWithIgnoreCase
    // -----------------------------------------------------------------------

    @Test
    void testStartsWith_null() {
        assertFalse(StringUtils.startsWith(null, "a"));
        assertFalse(StringUtils.startsWith("abc", null));
    }

    @Test
    void testStartsWith_normal() {
        assertTrue(StringUtils.startsWith("abc", "ab"));
    }

    @Test
    void testStartsWith_caseSensitive() {
        assertFalse(StringUtils.startsWith("abc", "AB"));
    }

    @Test
    void testStartsWithIgnoreCase_null() {
        assertFalse(StringUtils.startsWithIgnoreCase(null, "a"));
    }

    @Test
    void testStartsWithIgnoreCase_normal() {
        assertTrue(StringUtils.startsWithIgnoreCase("ABC", "ab"));
    }

    @Test
    void testEndsWith_null() {
        assertFalse(StringUtils.endsWith(null, "a"));
        assertFalse(StringUtils.endsWith("abc", null));
    }

    @Test
    void testEndsWith_normal() {
        assertTrue(StringUtils.endsWith("abc", "bc"));
    }

    @Test
    void testEndsWith_caseSensitive() {
        assertFalse(StringUtils.endsWith("abc", "BC"));
    }

    @Test
    void testEndsWithIgnoreCase_null() {
        assertFalse(StringUtils.endsWithIgnoreCase(null, "a"));
    }

    @Test
    void testEndsWithIgnoreCase_normal() {
        assertTrue(StringUtils.endsWithIgnoreCase("ABC", "bc"));
    }

    // -----------------------------------------------------------------------
    // equals / equalsIgnoreCase
    // -----------------------------------------------------------------------

    @Test
    void testEquals_bothNull() {
        assertTrue(StringUtils.equals(null, null));
    }

    @Test
    void testEquals_oneNull() {
        assertFalse(StringUtils.equals(null, "abc"));
        assertFalse(StringUtils.equals("abc", null));
    }

    @Test
    void testEquals_same() {
        assertTrue(StringUtils.equals("abc", "abc"));
    }

    @Test
    void testEquals_different() {
        assertFalse(StringUtils.equals("abc", "ABC"));
    }

    @Test
    void testEqualsIgnoreCase_bothNull() {
        assertTrue(StringUtils.equalsIgnoreCase(null, null));
    }

    @Test
    void testEqualsIgnoreCase_oneNull() {
        assertFalse(StringUtils.equalsIgnoreCase(null, "abc"));
    }

    @Test
    void testEqualsIgnoreCase_same() {
        assertTrue(StringUtils.equalsIgnoreCase("ABC", "abc"));
    }

    @Test
    void testEqualsIgnoreCase_different() {
        assertFalse(StringUtils.equalsIgnoreCase("abc", "xyz"));
    }

    // -----------------------------------------------------------------------
    // substring
    // -----------------------------------------------------------------------

    @Test
    void testSubstring_null() {
        assertNull(StringUtils.substring(null, 0));
    }

    @Test
    void testSubstring_empty() {
        assertEquals("", StringUtils.substring("", 0));
    }

    @Test
    void testSubstring_normal() {
        assertEquals("cdef", StringUtils.substring("abcdef", 2));
    }

    @Test
    void testSubstring_negativeStart() {
        assertEquals("ef", StringUtils.substring("abcdef", -2));
    }

    @Test
    void testSubstring_startEnd() {
        assertEquals("bcd", StringUtils.substring("abcdef", 1, 4));
    }

    @Test
    void testSubstring_startEnd_negativeEnd() {
        assertEquals("bcde", StringUtils.substring("abcdef", 1, -1));
    }

    // -----------------------------------------------------------------------
    // substringBefore / substringAfter / substringBeforeLast / substringAfterLast
    // -----------------------------------------------------------------------

    @Test
    void testSubstringBefore_null() {
        assertNull(StringUtils.substringBefore(null, "a"));
    }

    @Test
    void testSubstringBefore_normal() {
        assertEquals("ab", StringUtils.substringBefore("abcdef", "cd"));
    }

    @Test
    void testSubstringBefore_noMatch() {
        assertEquals("abcdef", StringUtils.substringBefore("abcdef", "xyz"));
    }

    @Test
    void testSubstringBefore_int() {
        assertNull(StringUtils.substringBefore(null, 'a'));
        assertEquals("", StringUtils.substringBefore("abc", 'a'));
        assertEquals("ab", StringUtils.substringBefore("abc", 'c'));
    }

    @Test
    void testSubstringAfter_null() {
        assertNull(StringUtils.substringAfter(null, "a"));
    }

    @Test
    void testSubstringAfter_normal() {
        assertEquals("ef", StringUtils.substringAfter("abcdef", "cd"));
    }

    @Test
    void testSubstringAfter_noMatch() {
        assertEquals("", StringUtils.substringAfter("abcdef", "xyz"));
    }

    @Test
    void testSubstringAfter_int() {
        assertNull(StringUtils.substringAfter(null, 'a'));
        assertEquals("bc", StringUtils.substringAfter("abc", 'a'));
    }

    @Test
    void testSubstringBeforeLast_null() {
        assertNull(StringUtils.substringBeforeLast(null, "a"));
    }

    @Test
    void testSubstringBeforeLast_normal() {
        assertEquals("abcab", StringUtils.substringBeforeLast("abcabc", "c"));
    }

    @Test
    void testSubstringAfterLast_null() {
        assertNull(StringUtils.substringAfterLast(null, "a"));
    }

    @Test
    void testSubstringAfterLast_normal() {
        assertEquals("c", StringUtils.substringAfterLast("abcabc", "ab"));
    }

    @Test
    void testSubstringAfterLast_int() {
        assertNull(StringUtils.substringAfterLast(null, 'a'));
        assertEquals("c", StringUtils.substringAfterLast("abcabc", 'b'));
    }

    // -----------------------------------------------------------------------
    // removeAll / removeFirst / removePattern
    // -----------------------------------------------------------------------

    @Test
    void testRemoveAll_null() {
        assertNull(StringUtils.removeAll(null, "a"));
    }

    @Test
    void testRemoveAll_normal() {
        assertEquals("bc", StringUtils.removeAll("aabca", "a"));
    }

    @Test
    void testRemoveAll_regex() {
        assertEquals("123", StringUtils.removeAll("abc123", "[a-z]"));
    }

    @Test
    void testRemoveFirst_null() {
        assertNull(StringUtils.removeFirst(null, "a"));
    }

    @Test
    void testRemoveFirst_normal() {
        assertEquals("abca", StringUtils.removeFirst("aabca", "a"));
    }

    @Test
    void testRemovePattern_null() {
        assertNull(StringUtils.removePattern(null, "a"));
    }

    @Test
    void testRemovePattern_multiline() {
        assertEquals("", StringUtils.removePattern("abc\ndef", "(?s).*"));
    }

    // -----------------------------------------------------------------------
    // replaceAll / replaceFirst / replacePattern
    // -----------------------------------------------------------------------

    @Test
    void testReplaceAll_null() {
        assertNull(StringUtils.replaceAll(null, "a", "b"));
    }

    @Test
    void testReplaceAll_normal() {
        assertEquals("xbcx", StringUtils.replaceAll("abca", "a", "x"));
    }

    @Test
    void testReplaceFirst_null() {
        assertNull(StringUtils.replaceFirst(null, "a", "b"));
    }

    @Test
    void testReplaceFirst_normal() {
        assertEquals("xbca", StringUtils.replaceFirst("abca", "a", "x"));
    }

    @Test
    void testReplacePattern_null() {
        assertNull(StringUtils.replacePattern(null, "a", "b"));
    }

    @Test
    void testReplacePattern_multiline() {
        assertEquals("z", StringUtils.replacePattern("<__>\n<__>", "<.*>", "z"));
    }

    // -----------------------------------------------------------------------
    // replaceChars
    // -----------------------------------------------------------------------

    @Test
    void testReplaceChars_charChar_null() {
        assertNull(StringUtils.replaceChars(null, 'a', 'b'));
    }

    @Test
    void testReplaceChars_charChar_normal() {
        assertEquals("bbc", StringUtils.replaceChars("abc", 'a', 'b'));
    }

    @Test
    void testReplaceChars_stringString_null() {
        assertNull(StringUtils.replaceChars(null, "abc", "xyz"));
    }

    @Test
    void testReplaceChars_stringString_normal() {
        assertEquals("xyz", StringUtils.replaceChars("abc", "abc", "xyz"));
    }

    @Test
    void testReplaceChars_stringString_shorterReplacement() {
        assertEquals("xy", StringUtils.replaceChars("abc", "abc", "xy"));
    }

    // -----------------------------------------------------------------------
    // replace
    // -----------------------------------------------------------------------

    @Test
    void testReplace_null() {
        assertNull(StringUtils.replace(null, "a", "b"));
    }

    @Test
    void testReplace_normal() {
        assertEquals("xbcxbc", StringUtils.replace("abcabc", "a", "x"));
    }

    @Test
    void testReplace_withMax() {
        assertEquals("xbcabc", StringUtils.replace("abcabc", "a", "x", 1));
    }

    @Test
    void testReplace_nullSearch() {
        assertEquals("abc", StringUtils.replace("abc", null, "x"));
    }

    @Test
    void testReplace_emptySearch() {
        assertEquals("abc", StringUtils.replace("abc", "", "x"));
    }

    // -----------------------------------------------------------------------
    // isAllLowerCase / isAllUpperCase
    // -----------------------------------------------------------------------

    @Test
    void testIsAllLowerCase_null() {
        assertFalse(StringUtils.isAllLowerCase(null));
    }

    @Test
    void testIsAllLowerCase_empty() {
        assertFalse(StringUtils.isAllLowerCase(""));
    }

    @Test
    void testIsAllLowerCase_valid() {
        assertTrue(StringUtils.isAllLowerCase("abc"));
    }

    @Test
    void testIsAllLowerCase_withUpper() {
        assertFalse(StringUtils.isAllLowerCase("aBc"));
    }

    @Test
    void testIsAllLowerCase_withSpace() {
        assertFalse(StringUtils.isAllLowerCase("ab c"));
    }

    @Test
    void testIsAllUpperCase_null() {
        assertFalse(StringUtils.isAllUpperCase(null));
    }

    @Test
    void testIsAllUpperCase_empty() {
        assertFalse(StringUtils.isAllUpperCase(""));
    }

    @Test
    void testIsAllUpperCase_valid() {
        assertTrue(StringUtils.isAllUpperCase("ABC"));
    }

    @Test
    void testIsAllUpperCase_withLower() {
        assertFalse(StringUtils.isAllUpperCase("AbC"));
    }

    @Test
    void testIsAllUpperCase_withSpace() {
        assertFalse(StringUtils.isAllUpperCase("AB C"));
    }

    // -----------------------------------------------------------------------
    // leftPad / rightPad
    // -----------------------------------------------------------------------

    @Test
    void testLeftPad_null() {
        assertNull(StringUtils.leftPad(null, 5));
    }

    @Test
    void testLeftPad_normal() {
        assertEquals("  abc", StringUtils.leftPad("abc", 5));
    }

    @Test
    void testLeftPad_noNeeded() {
        assertEquals("abcdef", StringUtils.leftPad("abcdef", 3));
    }

    @Test
    void testLeftPad_withChar() {
        assertEquals("xxabc", StringUtils.leftPad("abc", 5, 'x'));
    }

    @Test
    void testLeftPad_withString() {
        assertEquals("-+abc", StringUtils.leftPad("abc", 5, "-+"));
    }

    @Test
    void testRightPad_null() {
        assertNull(StringUtils.rightPad(null, 5));
    }

    @Test
    void testRightPad_normal() {
        assertEquals("abc  ", StringUtils.rightPad("abc", 5));
    }

    @Test
    void testRightPad_noNeeded() {
        assertEquals("abcdef", StringUtils.rightPad("abcdef", 3));
    }

    @Test
    void testRightPad_withChar() {
        assertEquals("abcxx", StringUtils.rightPad("abc", 5, 'x'));
    }

    @Test
    void testRightPad_withString() {
        assertEquals("abc-+", StringUtils.rightPad("abc", 5, "-+"));
    }

    // -----------------------------------------------------------------------
    // center
    // -----------------------------------------------------------------------

    @Test
    void testCenter_null() {
        assertNull(StringUtils.center(null, 4));
    }

    @Test
    void testCenter_smallerSize() {
        assertEquals("abc", StringUtils.center("abc", 2));
    }

    @Test
    void testCenter_normal() {
        assertEquals(" ab ", StringUtils.center("ab", 4));
    }

    @Test
    void testCenter_withChar() {
        assertEquals("xxaxx", StringUtils.center("a", 5, 'x'));
    }

    @Test
    void testCenter_withString() {
        assertEquals("yzyayzy", StringUtils.center("a", 7, "yz"));
    }

    // -----------------------------------------------------------------------
    // abbreviate
    // -----------------------------------------------------------------------

    @Test
    void testAbbreviate_null() {
        assertNull(StringUtils.abbreviate(null, 4));
    }

    @Test
    void testAbbreviate_shortEnough() {
        assertEquals("abc", StringUtils.abbreviate("abc", 4));
    }

    @Test
    void testAbbreviate_tooLong() {
        assertEquals("a...", StringUtils.abbreviate("abcdefg", 4));
    }

    @Test
    void testAbbreviate_withOffset() {
        assertEquals("...fg", StringUtils.abbreviate("abcdefg", 5, 5));
    }

    @Test
    void testAbbreviate_customMarker() {
        assertEquals("ab--", StringUtils.abbreviate("abcdefg", "--", 4));
    }

    // -----------------------------------------------------------------------
    // abbreviateMiddle
    // -----------------------------------------------------------------------

    @Test
    void testAbbreviateMiddle_null() {
        assertNull(StringUtils.abbreviateMiddle(null, ".", 4));
    }

    @Test
    void testAbbreviateMiddle_shortEnough() {
        assertEquals("abc", StringUtils.abbreviateMiddle("abc", ".", 4));
    }

    @Test
    void testAbbreviateMiddle_normal() {
        assertEquals("ab.fg", StringUtils.abbreviateMiddle("abcdefg", ".", 5));
    }

    @Test
    void testAbbreviateMiddle_tooSmallLength() {
        assertEquals("abcdefg", StringUtils.abbreviateMiddle("abcdefg", "..", 3));
    }

    // -----------------------------------------------------------------------
    // split
    // -----------------------------------------------------------------------

    @Test
    void testSplit_null() {
        assertNull(StringUtils.split(null));
    }

    @Test
    void testSplit_empty() {
        assertArrayEquals(new String[0], StringUtils.split(""));
    }

    @Test
    void testSplit_normal() {
        assertArrayEquals(new String[] { "abc", "def" },
            StringUtils.split("abc def"));
    }

    @Test
    void testSplit_multipleSpaces() {
        assertArrayEquals(new String[] { "abc", "def" },
            StringUtils.split("abc  def"));
    }

    @Test
    void testSplit_withChar() {
        assertArrayEquals(new String[] { "a", "b", "c" },
            StringUtils.split("a.b.c", '.'));
    }

    @Test
    void testSplit_withCharString() {
        assertArrayEquals(new String[] { "a", "b", "c" },
            StringUtils.split("a.b.c", "."));
    }

    @Test
    void testSplit_withMax() {
        assertArrayEquals(new String[] { "a", "b.c" },
            StringUtils.split("a.b.c", ".", 2));
    }

    // -----------------------------------------------------------------------
    // splitPreserveAllTokens
    // -----------------------------------------------------------------------

    @Test
    void testSplitPreserveAllTokens_null() {
        assertNull(StringUtils.splitPreserveAllTokens(null));
    }

    @Test
    void testSplitPreserveAllTokens_empty() {
        assertArrayEquals(new String[0], StringUtils.splitPreserveAllTokens(""));
    }

    @Test
    void testSplitPreserveAllTokens_normal() {
        assertArrayEquals(new String[] { "a", "", "b" },
            StringUtils.splitPreserveAllTokens("a..b", '.'));
    }

    // -----------------------------------------------------------------------
    // appendIfMissing / prependIfMissing
    // -----------------------------------------------------------------------

    @Test
    void testAppendIfMissing_null() {
        assertNull(StringUtils.appendIfMissing(null, "xyz"));
    }

    @Test
    void testAppendIfMissing_alreadyPresent() {
        assertEquals("abcxyz", StringUtils.appendIfMissing("abcxyz", "xyz"));
    }

    @Test
    void testAppendIfMissing_absent() {
        assertEquals("abcxyz", StringUtils.appendIfMissing("abc", "xyz"));
    }

    @Test
    void testPrependIfMissing_null() {
        assertNull(StringUtils.prependIfMissing(null, "xyz"));
    }

    @Test
    void testPrependIfMissing_alreadyPresent() {
        assertEquals("xyzabc", StringUtils.prependIfMissing("xyzabc", "xyz"));
    }

    @Test
    void testPrependIfMissing_absent() {
        assertEquals("xyzabc", StringUtils.prependIfMissing("abc", "xyz"));
    }

    @Test
    void testPrependIfMissingIgnoreCase_match() {
        assertEquals("XYZabc", StringUtils.prependIfMissingIgnoreCase("XYZabc", "xyz"));
    }

    @Test
    void testPrependIfMissingIgnoreCase_noMatch() {
        assertEquals("xyzabc", StringUtils.prependIfMissingIgnoreCase("abc", "xyz"));
    }

    // -----------------------------------------------------------------------
    // getFuzzyDistance / getJaroWinklerDistance / getLevenshteinDistance
    // -----------------------------------------------------------------------

    @Test
    void testGetFuzzyDistance_normal() {
        assertEquals(22, StringUtils.getFuzzyDistance("Workshop", "workshop", Locale.ENGLISH));
    }

    @Test
    void testGetFuzzyDistance_caseInsensitive() {
        assertEquals(22, StringUtils.getFuzzyDistance("Workshop", "WORKSHOP", Locale.ENGLISH));
    }

    @Test
    void testGetJaroWinklerDistance_identical() {
        assertEquals(1.0, StringUtils.getJaroWinklerDistance("abc", "abc"), 0.001);
    }

    @Test
    void testGetJaroWinklerDistance_different() {
        assertTrue(StringUtils.getJaroWinklerDistance("abc", "xyz") < 0.5);
    }

    @Test
    void testGetLevenshteinDistance_identical() {
        assertEquals(0, StringUtils.getLevenshteinDistance("abc", "abc"));
    }

    @Test
    void testGetLevenshteinDistance_different() {
        assertEquals(3, StringUtils.getLevenshteinDistance("abc", "xyz"));
    }

    @Test
    void testGetLevenshteinDistance_withThreshold_within() {
        assertEquals(1, StringUtils.getLevenshteinDistance("abc", "axc", 2));
    }

    @Test
    void testGetLevenshteinDistance_withThreshold_exceeded() {
        assertEquals(-1, StringUtils.getLevenshteinDistance("abc", "xyz", 1));
    }
}
