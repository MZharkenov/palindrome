package com.example.palindrome;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PalindromeNumberTest {

    private final PalindromeNumber palindromeNumber = new PalindromeNumber();

    @ParameterizedTest(name = "isPalindrome({0}) returns {1}")
    @CsvSource({
            "121, true",
            "-121, false",
            "10, false",
            "0, true",
            "7, true",
            "11, true",
            "1221, true",
            "1231, false",
            "101, true",
            "1001, true",
            "100, false",
            "1000000039, false",
            "2147447412, true",
            "2147483647, false",
            "-2147483648, false"
    })
    void checksWhetherTheNumberReadsTheSameBothWays(int x, boolean expected) {
        assertEquals(expected, palindromeNumber.isPalindrome(x));
    }
}
