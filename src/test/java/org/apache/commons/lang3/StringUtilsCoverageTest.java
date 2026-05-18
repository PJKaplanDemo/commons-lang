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
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Tests for {@link StringUtils} targeting previously uncovered branches
 * and edge cases identified by JaCoCo coverage analysis.
 */
class StringUtilsCoverageTest {

    // -----------------------------------------------------------------------
    // stripAccents - D with stroke characters (convertRemainingAccentCharacters)
    // -----------------------------------------------------------------------

    @Test
    void testStripAccents_DWithStroke() {
        assertEquals("D", StringUtils.stripAccents("\u0110"));
        assertEquals("d", StringUtils.stripAccents("\u0111"));
        assertEquals("D d", StringUtils.stripAccents("\u0110 \u0111"));
    }

    @Test
    void testStripAccents_MixedStrokeCharacters() {
        // Mix D-stroke with already-tested L-stroke and T-stroke
        assertEquals("LDTldt", StringUtils.stripAccents("\u0141\u0110\u0166\u0142\u0111\u0167"));
    }

    // -----------------------------------------------------------------------
    // getLevenshteinDistance with threshold - swap and edge cases
    // -----------------------------------------------------------------------

    @SuppressWarnings("deprecation")
    @Test
    void testGetLevenshteinDistance_Threshold_SwapStrings() {
        // s longer than t triggers swap (n > m)
        assertEquals(1, StringUtils.getLevenshteinDistance("ab", "a", 2));
        assertEquals(1, StringUtils.getLevenshteinDistance("elephant", "elephan", 2));
    }

    @SuppressWarnings("deprecation")
    @Test
    void testGetLevenshteinDistance_Threshold_EmptyFirstString() {
        assertEquals(3, StringUtils.getLevenshteinDistance("", "abc", 5));
        assertEquals(-1, StringUtils.getLevenshteinDistance("", "abc", 2));
    }

    @SuppressWarnings("deprecation")
    @Test
    void testGetLevenshteinDistance_Threshold_EmptySecondString() {
        assertEquals(3, StringUtils.getLevenshteinDistance("abc", "", 5));
        assertEquals(-1, StringUtils.getLevenshteinDistance("abc", "", 2));
    }

    @SuppressWarnings("deprecation")
    @Test
    void testGetLevenshteinDistance_Threshold_LengthDiffExceedsThreshold() {
        assertEquals(-1, StringUtils.getLevenshteinDistance("a", "abcdef", 2));
    }

    @SuppressWarnings("deprecation")
    @Test
    void testGetLevenshteinDistance_Threshold_EqualStrings() {
        assertEquals(0, StringUtils.getLevenshteinDistance("abc", "abc", 0));
    }

    @SuppressWarnings("deprecation")
    @Test
    void testGetLevenshteinDistance_Threshold_BothEmpty() {
        assertEquals(0, StringUtils.getLevenshteinDistance("", "", 0));
    }

    // -----------------------------------------------------------------------
    // indexOfAny with start offset - supplementary character (surrogate) handling
    // -----------------------------------------------------------------------

    @Test
    void testIndexOfAny_WithOffset() {
        assertEquals(3, StringUtils.indexOfAny("zzabyycdxx", 2, 'b', 'y'));
        assertEquals(-1, StringUtils.indexOfAny("zzabyycdxx", 9, 'b', 'y'));
        assertEquals(0, StringUtils.indexOfAny("zzabyycdxx", 0, 'z'));
    }

    @Test
    void testIndexOfAny_SupplementaryCharacters() {
        // Supplementary character: U+20000 encoded as surrogate pair \uD840\uDC00
        final String str = "abc\uD840\uDC00def";
        // Search for the high surrogate as part of the pair
        assertEquals(3, StringUtils.indexOfAny(str, '\uD840', '\uDC00'));
    }

    @Test
    void testIndexOfAny_HighSurrogateAtEndOfString() {
        // High surrogate at the very end of string (csLast condition)
        final String str = "abc\uD840";
        assertEquals(3, StringUtils.indexOfAny(str, '\uD840'));
    }

    // -----------------------------------------------------------------------
    // indexOfDifference(CharSequence...) - edge cases
    // -----------------------------------------------------------------------

    @Test
    void testIndexOfDifference_AllNulls() {
        assertEquals(-1, StringUtils.indexOfDifference(null, null, null));
    }

    @Test
    void testIndexOfDifference_AllEmptyStrings() {
        assertEquals(-1, StringUtils.indexOfDifference("", "", ""));
    }

    @Test
    void testIndexOfDifference_SomeNulls() {
        assertEquals(0, StringUtils.indexOfDifference("abc", null));
        assertEquals(0, StringUtils.indexOfDifference(null, "abc"));
    }

    @Test
    void testIndexOfDifference_SingleElement() {
        assertEquals(-1, StringUtils.indexOfDifference(new CharSequence[]{"abc"}));
    }

    @Test
    void testIndexOfDifference_EmptyArray() {
        assertEquals(-1, StringUtils.indexOfDifference(new CharSequence[]{}));
    }

    @Test
    void testIndexOfDifference_AllEqualDifferentLengths() {
        // All chars match up to shortest, but lengths differ
        assertEquals(2, StringUtils.indexOfDifference("ab", "abxyz", "abcd"));
    }

    // -----------------------------------------------------------------------
    // repeat(String, int) - overflow and edge cases
    // -----------------------------------------------------------------------

    @Test
    void testRepeat_Overflow() {
        assertThrows(IllegalArgumentException.class,
                () -> StringUtils.repeat("ab", Integer.MAX_VALUE));
    }

    @Test
    void testRepeat_SingleCharOverPadLimit() {
        // Single char string with count > PAD_LIMIT (8192) uses the switch case 1 path
        final String result = StringUtils.repeat("a", 9000);
        assertEquals(9000, result.length());
        for (int i = 0; i < result.length(); i++) {
            assertEquals('a', result.charAt(i));
        }
    }

    @Test
    void testRepeat_TwoCharString() {
        // Two-char string goes through the optimized case 2 path
        assertEquals("ababab", StringUtils.repeat("ab", 3));
        assertEquals("ab", StringUtils.repeat("ab", 1));
    }

    @Test
    void testRepeat_EmptyString() {
        assertEquals("", StringUtils.repeat("", 5));
    }

    @Test
    void testRepeat_NegativeCount() {
        assertEquals("", StringUtils.repeat("abc", -1));
    }

    @Test
    void testRepeat_CountOne() {
        assertEquals("abc", StringUtils.repeat("abc", 1));
    }

    // -----------------------------------------------------------------------
    // replaceEach - null entries in search/replacement arrays
    // -----------------------------------------------------------------------

    @Test
    void testReplaceEach_NullSearchEntry() {
        assertEquals("aba",
                StringUtils.replaceEach("aba", new String[]{null}, new String[]{"x"}));
    }

    @Test
    void testReplaceEach_NullReplacementEntry() {
        assertEquals("aba",
                StringUtils.replaceEach("aba", new String[]{"a"}, new String[]{null}));
    }

    @Test
    void testReplaceEach_MismatchedArrayLengths() {
        assertThrows(IllegalArgumentException.class,
                () -> StringUtils.replaceEach("aba", new String[]{"a"}, new String[]{"x", "y"}));
    }

    @Test
    void testReplaceEach_EmptySearchEntry() {
        assertEquals("aba",
                StringUtils.replaceEach("aba", new String[]{""}, new String[]{"x"}));
    }

    @Test
    void testReplaceEach_NoMatchFound() {
        assertEquals("aba",
                StringUtils.replaceEach("aba", new String[]{"z"}, new String[]{"x"}));
    }

    @Test
    void testReplaceEach_SearchLargerThanReplacement() {
        assertEquals("b",
                StringUtils.replaceEach("aba", new String[]{"a"}, new String[]{""}));
    }

    @Test
    void testReplaceEach_ReplacementLargerThanSearch() {
        assertEquals("xxbxx",
                StringUtils.replaceEach("aba", new String[]{"a"}, new String[]{"xx"}));
    }

    @Test
    void testReplaceEachRepeatedly_CircularReference() {
        assertThrows(IllegalStateException.class,
                () -> StringUtils.replaceEachRepeatedly("abcde",
                        new String[]{"ab", "d"}, new String[]{"d", "ab"}));
    }

    // -----------------------------------------------------------------------
    // splitByWholeSeparator - max limit and preserveAllTokens
    // -----------------------------------------------------------------------

    @Test
    void testSplitByWholeSeparator_MaxLimit() {
        assertArrayEquals(new String[]{"a", "b-c-d"},
                StringUtils.splitByWholeSeparator("a-b-c-d", "-", 2));
    }

    @Test
    void testSplitByWholeSeparator_EmptySeparator() {
        // Empty separator falls through to whitespace splitting
        assertArrayEquals(new String[]{"a", "b"},
                StringUtils.splitByWholeSeparator("a b", ""));
    }

    @Test
    void testSplitByWholeSeparatorPreserveAllTokens_ConsecutiveSeparators() {
        assertArrayEquals(new String[]{"a", "", "b"},
                StringUtils.splitByWholeSeparatorPreserveAllTokens("a--b", "-"));
    }

    @Test
    void testSplitByWholeSeparatorPreserveAllTokens_MaxLimit() {
        assertArrayEquals(new String[]{"a", "", "b--c"},
                StringUtils.splitByWholeSeparatorPreserveAllTokens("a--b--c", "-", 3));
    }

    @Test
    void testSplitByWholeSeparatorPreserveAllTokens_MaxLimitWithConsecutive() {
        // Hitting max when there are consecutive separators
        assertArrayEquals(new String[]{"a", "-b-c"},
                StringUtils.splitByWholeSeparatorPreserveAllTokens("a--b-c", "-", 2));
    }

    // -----------------------------------------------------------------------
    // split - trailing separator edge cases (splitWorker)
    // -----------------------------------------------------------------------

    @Test
    void testSplit_TrailingSeparator() {
        assertArrayEquals(new String[]{"a", "b"},
                StringUtils.split("a,b,", ','));
    }

    @Test
    void testSplitPreserveAllTokens_TrailingSeparator() {
        assertArrayEquals(new String[]{"a", "b", ""},
                StringUtils.splitPreserveAllTokens("a,b,", ','));
    }

    @Test
    void testSplit_ConsecutiveSeparators() {
        assertArrayEquals(new String[]{"a", "b"},
                StringUtils.split("a,,b", ','));
    }

    @Test
    void testSplitPreserveAllTokens_ConsecutiveSeparators() {
        assertArrayEquals(new String[]{"a", "", "b"},
                StringUtils.splitPreserveAllTokens("a,,b", ','));
    }

    @Test
    void testSplit_MultiCharSeparator_MaxLimit() {
        assertArrayEquals(new String[]{"a", "b;c;d"},
                StringUtils.split("a;b;c;d", ";", 2));
    }

    // -----------------------------------------------------------------------
    // unwrap(String, char) - edge cases
    // -----------------------------------------------------------------------

    @Test
    void testUnwrap_SingleCharString() {
        assertEquals("a", StringUtils.unwrap("a", 'a'));
    }

    @Test
    void testUnwrap_NulCharWrap() {
        assertEquals("abc", StringUtils.unwrap("abc", CharUtils.NUL));
    }

    @Test
    void testUnwrap_EmptyString() {
        assertEquals("", StringUtils.unwrap("", 'a'));
    }

    @Test
    void testUnwrap_NullString() {
        assertNull(StringUtils.unwrap(null, 'a'));
    }

    @Test
    void testUnwrap_NotWrapped() {
        assertEquals("abc", StringUtils.unwrap("abc", 'x'));
    }

    @Test
    void testUnwrap_OnlyStartWrapped() {
        assertEquals("xabc", StringUtils.unwrap("xabc", 'x'));
    }

    @Test
    void testUnwrap_OnlyEndWrapped() {
        assertEquals("abcx", StringUtils.unwrap("abcx", 'x'));
    }

    // -----------------------------------------------------------------------
    // wrap(String, char) - edge cases
    // -----------------------------------------------------------------------

    @Test
    void testWrap_NulChar() {
        assertEquals("ab", StringUtils.wrap("ab", CharUtils.NUL));
    }

    @Test
    void testWrap_EmptyStringNulChar() {
        assertEquals("", StringUtils.wrap("", CharUtils.NUL));
    }

    @Test
    void testWrap_NullStringWithChar() {
        assertNull(StringUtils.wrap(null, 'x'));
    }

    @Test
    void testWrap_EmptyStringWithChar() {
        assertEquals("", StringUtils.wrap("", 'x'));
    }

    @Test
    void testWrap_StringString_EmptyStr() {
        assertEquals("", StringUtils.wrap("", "x"));
    }

    // -----------------------------------------------------------------------
    // wrapIfMissing(String, char) - partial wrapping cases
    // -----------------------------------------------------------------------

    @Test
    void testWrapIfMissing_OnlyStartMissing() {
        // End already has the wrap char, start doesn't
        assertEquals("/abc/", StringUtils.wrapIfMissing("abc/", '/'));
    }

    @Test
    void testWrapIfMissing_OnlyEndMissing() {
        // Start already has the wrap char, end doesn't
        assertEquals("/abc/", StringUtils.wrapIfMissing("/abc", '/'));
    }

    @Test
    void testWrapIfMissing_NulChar() {
        assertEquals("abc", StringUtils.wrapIfMissing("abc", CharUtils.NUL));
    }

    @Test
    void testWrapIfMissing_EmptyString() {
        assertEquals("", StringUtils.wrapIfMissing("", 'x'));
    }

    @Test
    void testWrapIfMissing_NullString() {
        assertNull(StringUtils.wrapIfMissing(null, 'x'));
    }

    @Test
    void testWrapIfMissing_AlreadyWrapped() {
        assertSame("/abc/", StringUtils.wrapIfMissing("/abc/", '/'));
    }

    // -----------------------------------------------------------------------
    // wrapIfMissing(String, String) - partial wrapping cases
    // -----------------------------------------------------------------------

    @Test
    void testWrapIfMissing_String_OnlyStartMissing() {
        assertEquals("<<abc<<", StringUtils.wrapIfMissing("abc<<", "<<"));
    }

    @Test
    void testWrapIfMissing_String_OnlyEndMissing() {
        assertEquals("<<abc<<", StringUtils.wrapIfMissing("<<abc", "<<"));
    }

    @Test
    void testWrapIfMissing_String_NullWrapWith() {
        assertEquals("abc", StringUtils.wrapIfMissing("abc", (String) null));
    }

    @Test
    void testWrapIfMissing_String_EmptyWrapWith() {
        assertEquals("abc", StringUtils.wrapIfMissing("abc", ""));
    }

    @Test
    void testWrapIfMissing_String_NullString() {
        assertNull(StringUtils.wrapIfMissing(null, "x"));
    }

    @Test
    void testWrapIfMissing_String_EmptyString() {
        assertEquals("", StringUtils.wrapIfMissing("", "x"));
    }

    @Test
    void testWrapIfMissing_String_AlreadyWrapped() {
        assertSame("<<abc<<", StringUtils.wrapIfMissing("<<abc<<", "<<"));
    }

    // -----------------------------------------------------------------------
    // indexOfDifference(CharSequence, CharSequence) - two-arg version
    // -----------------------------------------------------------------------

    @Test
    void testIndexOfDifference_TwoArg_BothNull() {
        assertEquals(-1, StringUtils.indexOfDifference((String) null, null));
    }

    @Test
    void testIndexOfDifference_TwoArg_FirstNull() {
        assertEquals(0, StringUtils.indexOfDifference(null, "abc"));
    }

    @Test
    void testIndexOfDifference_TwoArg_SecondNull() {
        assertEquals(0, StringUtils.indexOfDifference("abc", null));
    }

    @Test
    void testIndexOfDifference_TwoArg_EqualStrings() {
        assertEquals(-1, StringUtils.indexOfDifference("abc", "abc"));
    }

    @Test
    void testIndexOfDifference_TwoArg_DifferentLengths() {
        assertEquals(2, StringUtils.indexOfDifference("ab", "abxyz"));
    }

    @Test
    void testIndexOfDifference_TwoArg_SameReference() {
        final String s = "abc";
        assertEquals(-1, StringUtils.indexOfDifference(s, s));
    }

    @Test
    void testIndexOfDifference_TwoArg_BothEmpty() {
        assertEquals(-1, StringUtils.indexOfDifference("", ""));
    }

    @Test
    void testIndexOfDifference_TwoArg_FirstEmpty() {
        assertEquals(0, StringUtils.indexOfDifference("", "abc"));
    }

    @Test
    void testIndexOfDifference_TwoArg_SecondEmpty() {
        assertEquals(0, StringUtils.indexOfDifference("abc", ""));
    }

    @Test
    void testIndexOfDifference_TwoArg_FirstShorter() {
        assertEquals(3, StringUtils.indexOfDifference("abc", "abcdef"));
    }

    @Test
    void testIndexOfDifference_TwoArg_SecondShorter() {
        assertEquals(3, StringUtils.indexOfDifference("abcdef", "abc"));
    }

    // -----------------------------------------------------------------------
    // splitWorker(char) - preserveAllTokens trailing separator
    // -----------------------------------------------------------------------

    @Test
    void testSplitPreserveAllTokens_OnlySeparators() {
        // String of only separators: match is always false, lastMatch is true
        assertArrayEquals(new String[]{"", "", ""},
                StringUtils.splitPreserveAllTokens(",,", ','));
    }

    @Test
    void testSplit_OnlySeparator() {
        // Single separator with non-preserve: no tokens
        assertArrayEquals(new String[]{},
                StringUtils.split(",", ','));
    }

    @Test
    void testSplitPreserveAllTokens_LeadingAndTrailingSeparators() {
        assertArrayEquals(new String[]{"", "a", ""},
                StringUtils.splitPreserveAllTokens(",a,", ','));
    }

    // -----------------------------------------------------------------------
    // replaceEach - multiple replacements with noMoreMatchesForReplIndex
    // -----------------------------------------------------------------------

    @Test
    void testReplaceEach_MultipleSearchesFirstExhausted() {
        // "z" is not in the text, so noMoreMatchesForReplIndex[0] is set
        assertEquals("xbx",
                StringUtils.replaceEach("aba",
                        new String[]{"z", "a"}, new String[]{"y", "x"}));
    }

    @Test
    void testReplaceEach_MultipleSearchesBothMatch() {
        assertEquals("wcte",
                StringUtils.replaceEach("abcde",
                        new String[]{"ab", "d"}, new String[]{"w", "t"}));
    }

    @Test
    void testReplaceEach_NullAndEmptyMixed() {
        // Mix of null, empty, and valid entries
        assertEquals("xbx",
                StringUtils.replaceEach("aba",
                        new String[]{null, "", "a"}, new String[]{"y", "y", "x"}));
    }

    @Test
    void testReplaceEachRepeatedly_BasicRepeat() {
        // "d" replaces "ab", then "t" replaces "d"
        assertEquals("tcte",
                StringUtils.replaceEachRepeatedly("abcde",
                        new String[]{"ab", "d"}, new String[]{"d", "t"}));
    }

    // -----------------------------------------------------------------------
    // getLevenshteinDistance with threshold - stripe runs off matrix
    // -----------------------------------------------------------------------

    @SuppressWarnings("deprecation")
    @Test
    void testGetLevenshteinDistance_Threshold_StripeRunsOff() {
        // Very tight threshold with different length strings: stripe runs off
        assertEquals(-1, StringUtils.getLevenshteinDistance("abcde", "fghij", 1));
    }

    @SuppressWarnings("deprecation")
    @Test
    void testGetLevenshteinDistance_Threshold_MinGreaterThanOne() {
        // Triggers the min > 1 path
        assertEquals(-1, StringUtils.getLevenshteinDistance("abc", "xyz", 1));
    }
}
