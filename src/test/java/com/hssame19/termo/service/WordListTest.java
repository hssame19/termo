package com.hssame19.termo.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WordListTest {
    private final WordList wordList = new WordList();

    @Test
    public void isWord() {
        assertTrue(wordList.isWord("Apples"));

        assertTrue(wordList.isWord("APPLES"));

        assertTrue(wordList.isWord("apples"));
    }

    @Test
    public void isNotWord() {
        assertFalse(wordList.isWord("zzzzzz"));
    }
}