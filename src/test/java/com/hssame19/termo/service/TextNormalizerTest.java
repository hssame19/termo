package com.hssame19.termo.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static com.hssame19.termo.service.TextNormalizer.normalize;

class TextNormalizerTest {
    @Test
    public void normalizeWord() {
        String word = "\u00c0ppl\u00cb";
        word = normalize(word);

        assertEquals("apple", word);
    }

    @Test
    public void normalizeDecomposed() {
        String word = "a\u0301";
        assertEquals(2, word.length());
        word = normalize(word);

        assertEquals("a", word);
    }
}