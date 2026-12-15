package com.hssame19.termo.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WordListTest {
    @Test
    public void isWord() {
        WordList wordList = new WordList();

        assertTrue(wordList.isWord("Apples"));

        assertTrue(wordList.isWord("APPLES"));

        assertTrue(wordList.isWord("apples"));

        assertFalse(wordList.isWord("zzzzzz"));
    }
}