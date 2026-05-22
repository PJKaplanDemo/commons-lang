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

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Additional tests for {@link Conversion} to improve branch and complexity coverage.
 */
class ConversionAdditionalTest {

    @Test
    void testHexDigitMsb0ToBinaryAllDigits() {
        assertArrayEquals(new boolean[]{false, false, false, false}, Conversion.hexDigitMsb0ToBinary('0'));
        assertArrayEquals(new boolean[]{false, false, false, true}, Conversion.hexDigitMsb0ToBinary('1'));
        assertArrayEquals(new boolean[]{false, false, true, false}, Conversion.hexDigitMsb0ToBinary('2'));
        assertArrayEquals(new boolean[]{false, false, true, true}, Conversion.hexDigitMsb0ToBinary('3'));
        assertArrayEquals(new boolean[]{false, true, false, false}, Conversion.hexDigitMsb0ToBinary('4'));
        assertArrayEquals(new boolean[]{false, true, false, true}, Conversion.hexDigitMsb0ToBinary('5'));
        assertArrayEquals(new boolean[]{false, true, true, false}, Conversion.hexDigitMsb0ToBinary('6'));
        assertArrayEquals(new boolean[]{false, true, true, true}, Conversion.hexDigitMsb0ToBinary('7'));
        assertArrayEquals(new boolean[]{true, false, false, false}, Conversion.hexDigitMsb0ToBinary('8'));
        assertArrayEquals(new boolean[]{true, false, false, true}, Conversion.hexDigitMsb0ToBinary('9'));
        assertArrayEquals(new boolean[]{true, false, true, false}, Conversion.hexDigitMsb0ToBinary('a'));
        assertArrayEquals(new boolean[]{true, false, true, false}, Conversion.hexDigitMsb0ToBinary('A'));
        assertArrayEquals(new boolean[]{true, false, true, true}, Conversion.hexDigitMsb0ToBinary('b'));
        assertArrayEquals(new boolean[]{true, false, true, true}, Conversion.hexDigitMsb0ToBinary('B'));
        assertArrayEquals(new boolean[]{true, true, false, false}, Conversion.hexDigitMsb0ToBinary('c'));
        assertArrayEquals(new boolean[]{true, true, false, false}, Conversion.hexDigitMsb0ToBinary('C'));
        assertArrayEquals(new boolean[]{true, true, false, true}, Conversion.hexDigitMsb0ToBinary('d'));
        assertArrayEquals(new boolean[]{true, true, false, true}, Conversion.hexDigitMsb0ToBinary('D'));
        assertArrayEquals(new boolean[]{true, true, true, false}, Conversion.hexDigitMsb0ToBinary('e'));
        assertArrayEquals(new boolean[]{true, true, true, false}, Conversion.hexDigitMsb0ToBinary('E'));
        assertArrayEquals(new boolean[]{true, true, true, true}, Conversion.hexDigitMsb0ToBinary('f'));
        assertArrayEquals(new boolean[]{true, true, true, true}, Conversion.hexDigitMsb0ToBinary('F'));
        assertThrows(IllegalArgumentException.class, () -> Conversion.hexDigitMsb0ToBinary('g'));
    }

    @Test
    void testHexDigitMsb0ToIntAllDigits() {
        assertEquals(0x0, Conversion.hexDigitMsb0ToInt('0'));
        assertEquals(0x8, Conversion.hexDigitMsb0ToInt('1'));
        assertEquals(0x4, Conversion.hexDigitMsb0ToInt('2'));
        assertEquals(0xC, Conversion.hexDigitMsb0ToInt('3'));
        assertEquals(0x2, Conversion.hexDigitMsb0ToInt('4'));
        assertEquals(0xA, Conversion.hexDigitMsb0ToInt('5'));
        assertEquals(0x6, Conversion.hexDigitMsb0ToInt('6'));
        assertEquals(0xE, Conversion.hexDigitMsb0ToInt('7'));
        assertEquals(0x1, Conversion.hexDigitMsb0ToInt('8'));
        assertEquals(0x9, Conversion.hexDigitMsb0ToInt('9'));
        assertEquals(0x5, Conversion.hexDigitMsb0ToInt('a'));
        assertEquals(0x5, Conversion.hexDigitMsb0ToInt('A'));
        assertEquals(0xD, Conversion.hexDigitMsb0ToInt('b'));
        assertEquals(0xD, Conversion.hexDigitMsb0ToInt('B'));
        assertEquals(0x3, Conversion.hexDigitMsb0ToInt('c'));
        assertEquals(0x3, Conversion.hexDigitMsb0ToInt('C'));
        assertEquals(0xB, Conversion.hexDigitMsb0ToInt('d'));
        assertEquals(0xB, Conversion.hexDigitMsb0ToInt('D'));
        assertEquals(0x7, Conversion.hexDigitMsb0ToInt('e'));
        assertEquals(0x7, Conversion.hexDigitMsb0ToInt('E'));
        assertEquals(0xF, Conversion.hexDigitMsb0ToInt('f'));
        assertEquals(0xF, Conversion.hexDigitMsb0ToInt('F'));
        assertThrows(IllegalArgumentException.class, () -> Conversion.hexDigitMsb0ToInt('g'));
    }

    @Test
    void testIntToHexDigitAllValues() {
        assertEquals('0', Conversion.intToHexDigit(0));
        assertEquals('1', Conversion.intToHexDigit(1));
        assertEquals('2', Conversion.intToHexDigit(2));
        assertEquals('3', Conversion.intToHexDigit(3));
        assertEquals('4', Conversion.intToHexDigit(4));
        assertEquals('5', Conversion.intToHexDigit(5));
        assertEquals('6', Conversion.intToHexDigit(6));
        assertEquals('7', Conversion.intToHexDigit(7));
        assertEquals('8', Conversion.intToHexDigit(8));
        assertEquals('9', Conversion.intToHexDigit(9));
        assertEquals('a', Conversion.intToHexDigit(10));
        assertEquals('b', Conversion.intToHexDigit(11));
        assertEquals('c', Conversion.intToHexDigit(12));
        assertEquals('d', Conversion.intToHexDigit(13));
        assertEquals('e', Conversion.intToHexDigit(14));
        assertEquals('f', Conversion.intToHexDigit(15));
        assertThrows(IllegalArgumentException.class, () -> Conversion.intToHexDigit(16));
    }

    @Test
    void testIntToHexDigitMsb0AllValues() {
        assertEquals('0', Conversion.intToHexDigitMsb0(0));
        assertEquals('8', Conversion.intToHexDigitMsb0(1));
        assertEquals('4', Conversion.intToHexDigitMsb0(2));
        assertEquals('c', Conversion.intToHexDigitMsb0(3));
        assertEquals('2', Conversion.intToHexDigitMsb0(4));
        assertEquals('a', Conversion.intToHexDigitMsb0(5));
        assertEquals('6', Conversion.intToHexDigitMsb0(6));
        assertEquals('e', Conversion.intToHexDigitMsb0(7));
        assertEquals('1', Conversion.intToHexDigitMsb0(8));
        assertEquals('9', Conversion.intToHexDigitMsb0(9));
        assertEquals('5', Conversion.intToHexDigitMsb0(10));
        assertEquals('d', Conversion.intToHexDigitMsb0(11));
        assertEquals('3', Conversion.intToHexDigitMsb0(12));
        assertEquals('b', Conversion.intToHexDigitMsb0(13));
        assertEquals('7', Conversion.intToHexDigitMsb0(14));
        assertEquals('f', Conversion.intToHexDigitMsb0(15));
        assertThrows(IllegalArgumentException.class, () -> Conversion.intToHexDigitMsb0(16));
    }

    @Test
    void testBinaryToHexDigitAllCombinations() {
        assertEquals('0', Conversion.binaryToHexDigit(new boolean[]{false, false, false, false}));
        assertEquals('1', Conversion.binaryToHexDigit(new boolean[]{true, false, false, false}));
        assertEquals('2', Conversion.binaryToHexDigit(new boolean[]{false, true, false, false}));
        assertEquals('5', Conversion.binaryToHexDigit(new boolean[]{true, false, true, false}));
        assertEquals('f', Conversion.binaryToHexDigit(new boolean[]{true, true, true, true}));
    }

    @Test
    void testBinaryToHexDigitMsb0AllCombinations() {
        assertEquals('0', Conversion.binaryToHexDigitMsb0_4bits(new boolean[]{false, false, false, false}));
        assertEquals('1', Conversion.binaryToHexDigitMsb0_4bits(new boolean[]{false, false, false, true}));
        assertEquals('8', Conversion.binaryToHexDigitMsb0_4bits(new boolean[]{true, false, false, false}));
        assertEquals('f', Conversion.binaryToHexDigitMsb0_4bits(new boolean[]{true, true, true, true}));
    }

    @Test
    void testHexToByteConversions() {
        assertEquals((byte) 0x21, Conversion.hexToByte("12", 0, (byte) 0, 0, 2));
        assertEquals((byte) 0, Conversion.hexToByte("12", 0, (byte) 0, 0, 0));
    }

    @Test
    void testHexToShortConversions() {
        assertEquals((short) 0x0021, Conversion.hexToShort("12", 0, (short) 0, 0, 2));
        assertEquals((short) 0, Conversion.hexToShort("12", 0, (short) 0, 0, 0));
    }

    @Test
    void testHexToIntConversions() {
        assertEquals(0x00000021, Conversion.hexToInt("12", 0, 0, 0, 2));
        assertEquals(0, Conversion.hexToInt("12", 0, 0, 0, 0));
    }

    @Test
    void testHexToLongConversions() {
        assertEquals(0x0000000000000021L, Conversion.hexToLong("12", 0, 0L, 0, 2));
        assertEquals(0L, Conversion.hexToLong("12", 0, 0L, 0, 0));
    }

    @Test
    void testBinaryToByteConversions() {
        boolean[] bits = {true, false, true, false, false, false, false, false};
        assertEquals((byte) 5, Conversion.binaryToByte(bits, 0, (byte) 0, 0, 8));
        assertEquals((byte) 0, Conversion.binaryToByte(bits, 0, (byte) 0, 0, 0));
    }

    @Test
    void testBinaryToShortConversions() {
        boolean[] bits = {true, false, true, false, false, false, false, false};
        assertEquals((short) 5, Conversion.binaryToShort(bits, 0, (short) 0, 0, 8));
        assertEquals((short) 0, Conversion.binaryToShort(bits, 0, (short) 0, 0, 0));
    }

    @Test
    void testBinaryToIntConversions() {
        boolean[] bits = {true, false, true, false, false, false, false, false};
        assertEquals(5, Conversion.binaryToInt(bits, 0, 0, 0, 8));
        assertEquals(0, Conversion.binaryToInt(bits, 0, 0, 0, 0));
    }

    @Test
    void testBinaryToLongConversions() {
        boolean[] bits = {true, false, true, false, false, false, false, false};
        assertEquals(5L, Conversion.binaryToLong(bits, 0, 0L, 0, 8));
        assertEquals(0L, Conversion.binaryToLong(bits, 0, 0L, 0, 0));
    }

    @Test
    void testByteToHex() {
        assertEquals("50", Conversion.byteToHex((byte) 5, 0, "00", 0, 2));
        assertEquals("00", Conversion.byteToHex((byte) 5, 0, "00", 0, 0));
    }

    @Test
    void testShortToHex() {
        assertEquals("5000", Conversion.shortToHex((short) 5, 0, "0000", 0, 4));
        assertEquals("0000", Conversion.shortToHex((short) 5, 0, "0000", 0, 0));
    }

    @Test
    void testIntToHex() {
        assertEquals("50000000", Conversion.intToHex(5, 0, "00000000", 0, 8));
        assertEquals("00000000", Conversion.intToHex(5, 0, "00000000", 0, 0));
    }

    @Test
    void testLongToHex() {
        assertEquals("5000000000000000", Conversion.longToHex(5L, 0, "0000000000000000", 0, 16));
        assertEquals("0000000000000000", Conversion.longToHex(5L, 0, "0000000000000000", 0, 0));
    }

    @Test
    void testByteToBinary() {
        boolean[] result = Conversion.byteToBinary((byte) 5, 0, new boolean[8], 0, 8);
        assertTrue(result[0]);
        assertFalse(result[1]);
        assertTrue(result[2]);

        boolean[] noop = Conversion.byteToBinary((byte) 5, 0, new boolean[8], 0, 0);
        assertFalse(noop[0]);
    }

    @Test
    void testShortToBinary() {
        boolean[] result = Conversion.shortToBinary((short) 5, 0, new boolean[16], 0, 16);
        assertTrue(result[0]);
        assertFalse(result[1]);
        assertTrue(result[2]);

        boolean[] noop = Conversion.shortToBinary((short) 5, 0, new boolean[16], 0, 0);
        assertFalse(noop[0]);
    }

    @Test
    void testIntToBinary() {
        boolean[] result = Conversion.intToBinary(5, 0, new boolean[32], 0, 32);
        assertTrue(result[0]);
        assertFalse(result[1]);
        assertTrue(result[2]);

        boolean[] noop = Conversion.intToBinary(5, 0, new boolean[32], 0, 0);
        assertFalse(noop[0]);
    }

    @Test
    void testLongToBinary() {
        boolean[] result = Conversion.longToBinary(5L, 0, new boolean[64], 0, 64);
        assertTrue(result[0]);
        assertFalse(result[1]);
        assertTrue(result[2]);

        boolean[] noop = Conversion.longToBinary(5L, 0, new boolean[64], 0, 0);
        assertFalse(noop[0]);
    }

    @Test
    void testUuidToByteArrayAndBack() {
        java.util.UUID uuid = java.util.UUID.randomUUID();
        byte[] bytes = Conversion.uuidToByteArray(uuid, new byte[16], 0, 16);
        java.util.UUID reconstructed = Conversion.byteArrayToUuid(bytes, 0);
        assertEquals(uuid, reconstructed);
    }
}
