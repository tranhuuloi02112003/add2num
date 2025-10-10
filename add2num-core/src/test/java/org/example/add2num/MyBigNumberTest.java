package org.example.add2num;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MyBigNumberTest {

    private final MyBigNumber myBigNumber = new MyBigNumber();

    @Test
    @DisplayName("Test sum with example from requirements")
    void testSumWithExampleFromRequirements() {
        assertEquals("2131", myBigNumber.sum("1234", "897"));
    }

    @Test
    @DisplayName("Test sum with equal length numbers")
    void testSumEqualLength() {
        assertEquals("246", myBigNumber.sum("123", "123"));
        assertEquals("1087", myBigNumber.sum("524", "563"));
    }

    @Test
    @DisplayName("Test sum with different length numbers")
    void testSumDifferentLength() {
        assertEquals("1000", myBigNumber.sum("999", "1"));
        assertEquals("10000", myBigNumber.sum("9999", "1"));
        assertEquals("1234567890", myBigNumber.sum("1234567889", "1"));
    }

    @Test
    @DisplayName("Test sum with zero")
    void testSumWithZero() {
        assertEquals("123", myBigNumber.sum("123", "0"));
        assertEquals("123", myBigNumber.sum("0", "123"));
        assertEquals("0", myBigNumber.sum("0", "0"));
    }

    @Test
    @DisplayName("Test sum with large numbers")
    void testSumWithLargeNumbers() {
        assertEquals("98765432109876543210", myBigNumber.sum("98765432109876543209", "1"));
        assertEquals("10000000000000000000", myBigNumber.sum("9999999999999999999", "1"));
    }
}