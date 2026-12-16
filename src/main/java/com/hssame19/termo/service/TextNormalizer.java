package com.hssame19.termo.service;

import java.text.Normalizer;
import java.util.Locale;

public class TextNormalizer {
    public static String normalize(String word) {
        word = Normalizer.normalize(word, Normalizer.Form.NFD);
        word = word.replaceAll("\\p{M}", "");
        word = word.toLowerCase(Locale.ROOT);
        return word;
    }
}
