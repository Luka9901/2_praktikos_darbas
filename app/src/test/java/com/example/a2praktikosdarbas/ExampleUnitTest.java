package com.example.a2praktikosdarbas;

import org.junit.Test;

import static org.junit.Assert.*;

import com.example.a2praktikosdarbas.utils.TextCounter;

public class ExampleUnitTest {
    // ---getCharsCount---
    @Test
    public void Given_EmptyString_When_getCharsCountIsCalled_Then_ReturnZero() {
        final String givenString = "";
        final int expectedResult = 0;
        final int actualResult = TextCounter.getCharsCount(givenString);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void Given_NormalString_When_getCharsCountIsCalled_Then_ReturnCorrectLength() {
        final String givenString = "Hello";
        final int expectedResult = 5;
        final int actualResult = TextCounter.getCharsCount(givenString);
        assertEquals(expectedResult, actualResult);
    }

    // ---getWordsCount---
    @Test
    public void Given_StringWithWords_When_getWordsCountIsCalled_Then_ReturnWordCount() {
        final String givenString = "Hello world!";
        final int expectedResult = 2;
        final int actualResult = TextCounter.getWordsCount(givenString);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void Given_StringWithNumbers_When_getWordsCountIsCalled_Then_ReturnWordsOnly() {
        final String givenString = "abc 123 def";
        final int expectedResult = 2; // tik "abc" ir "def"
        final int actualResult = TextCounter.getWordsCount(givenString);
        assertEquals(expectedResult, actualResult);
    }

    // ---getSentencesCount---
    @Test
    public void Given_TextWithMultipleSentences_When_getSentencesCountIsCalled_Then_ReturnSentenceCount() {
        final String givenString = "Hello world. This is a test. Another sentence.";
        final int expectedResult = 3;
        final int actualResult = TextCounter.getSentencesCount(givenString);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void Given_TextWithoutDot_When_getSentencesCountIsCalled_Then_ReturnOne() {
        final String givenString = "Just one sentence without dot";
        final int expectedResult = 1;
        final int actualResult = TextCounter.getSentencesCount(givenString);
        assertEquals(expectedResult, actualResult);
    }

    // ---getNumbersCount---
    @Test
    public void Given_TextWithNumbers_When_getNumbersCountIsCalled_Then_ReturnCorrectCount() {
        final String givenString = "123 abc 456 789";
        final int expectedResult = 3;
        final int actualResult = TextCounter.getNumbersCount(givenString);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void Given_TextWithoutNumbers_When_getNumbersCountIsCalled_Then_ReturnZero() {
        final String givenString = "Hello world";
        final int expectedResult = 0;
        final int actualResult = TextCounter.getNumbersCount(givenString);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void Given_MixedText_When_getNumbersCountIsCalled_Then_CountOnlyFullNumbers() {
        final String givenString = "abc123 456 def 78gh";
        final int expectedResult = 1; // tik "456"
        final int actualResult = TextCounter.getNumbersCount(givenString);
        assertEquals(expectedResult, actualResult);
    }
}