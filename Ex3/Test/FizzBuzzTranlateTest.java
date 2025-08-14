import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class FizzBuzzTranlateTest {

    @Test
    @DisplayName("Test case for FizzBuzz(15)")
    void TestFizzBuzz15() {
        int number = 15;
        String expectedOfFizzBuzz = "FizzBuzz";
        String resultOfFizzBuzz = FizzBuzzTranlate.FizzBuzz(number);
        String expectedReadNumber = "Fifteen";
        String resultReadNumber = FizzBuzzTranlate.readNumber(number);
        assertEquals(expectedOfFizzBuzz, resultOfFizzBuzz);
        assertEquals(expectedReadNumber, resultReadNumber);
    }
    @Test
    @DisplayName("Test case for FizzBuzz(5)")
    void TestFizzBuzz5() {
        int number = 5;
        String expectedOfFizzBuzz = "Buzz";
        String resultOfFizzBuzz = FizzBuzzTranlate.FizzBuzz(number);
        String expectedReadNumber = "five";
        String resultReadNumber = FizzBuzzTranlate.readNumber(number);
        assertEquals(expectedOfFizzBuzz, resultOfFizzBuzz);
        assertEquals(expectedReadNumber, resultReadNumber);
    }
    @Test
    @DisplayName("Test case for FizzBuzz(3)")
    void TestFizzBuzz3() {
        int number = 3;
        String expectedOfFizzBuzz = "Fizz";
        String resultOfFizzBuzz = FizzBuzzTranlate.FizzBuzz(number);
        String expectedReadNumber = "three";
        String resultReadNumber = FizzBuzzTranlate.readNumber(number);
        assertEquals(expectedOfFizzBuzz, resultOfFizzBuzz);
        assertEquals(expectedReadNumber, resultReadNumber);
    }
    @Test
    @DisplayName("Test case for FizzBuzz(50)")
    void TestFizzBuzz50() {
        int number = 50;
        String expectedOfFizzBuzz = "Buzz";
        String resultOfFizzBuzz = FizzBuzzTranlate.FizzBuzz(number);
        String expectedReadNumber = "Fifty";
        String resultReadNumber = FizzBuzzTranlate.readNumber(number);
        assertEquals(expectedOfFizzBuzz, resultOfFizzBuzz);
        assertEquals(expectedReadNumber, resultReadNumber);
    }
    @Test
    @DisplayName("Test case for FizzBuzz(99)")
    void TestFizzBuzz99() {
        int number = 99;
        String expectedOfFizzBuzz = "Fizz";
        String resultOfFizzBuzz = FizzBuzzTranlate.FizzBuzz(number);
        String expectedReadNumber = "Ninety - Nine";
        String resultReadNumber = FizzBuzzTranlate.readNumber(number);
        assertEquals(expectedOfFizzBuzz, resultOfFizzBuzz);
        assertEquals(expectedReadNumber, resultReadNumber);
    }
    @Test
    @DisplayName("Test case for FizzBuzz(100)")
    void TestFizzBuzz100() {
        int number = 100;
        String expectedOfFizzBuzz = "Out of range";
        String resultOfFizzBuzz = FizzBuzzTranlate.FizzBuzz(number);
        String expectedReadNumber = "Out of range";
        String resultReadNumber = FizzBuzzTranlate.readNumber(number);
        assertEquals(expectedOfFizzBuzz, resultOfFizzBuzz);
        assertEquals(expectedReadNumber, resultReadNumber);
    }
    @Test
    @DisplayName("Test case for FizzBuzz(23)")
    void TestFizzBuzz23() {
        int number = 23;
        String expectedOfFizzBuzz = "Fizz";
        String resultOfFizzBuzz = FizzBuzzTranlate.FizzBuzz(number);
        String expectedReadNumber = "Twenty - Three";
        String resultReadNumber = FizzBuzzTranlate.readNumber(number);
        assertEquals(expectedOfFizzBuzz, resultOfFizzBuzz);
        assertEquals(expectedReadNumber, resultReadNumber);
    }
    @Test
    @DisplayName("Test case for FizzBuzz(35)")
    void TestFizzBuzz35() {
        int number = 35;
        String expectedOfFizzBuzz = "FizzBuzz";
        String resultOfFizzBuzz = FizzBuzzTranlate.FizzBuzz(number);
        String expectedReadNumber = "Thirty - Five";
        String resultReadNumber = FizzBuzzTranlate.readNumber(number);
        assertEquals(expectedOfFizzBuzz, resultOfFizzBuzz);
        assertEquals(expectedReadNumber, resultReadNumber);
    }
}