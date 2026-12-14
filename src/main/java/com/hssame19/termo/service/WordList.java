package com.hssame19.termo.service;

import java.util.Random;

public class WordList {
    final private String[] words = {
            "anchor",
            "beacon",
            "castle",
            "dagger",
            "empire",
            "falcon",
            "garden",
            "harbor",
            "island",
            "jungle",
            "knight",
            "lizard",
            "marble",
            "nectar",
            "orchid",
            "planet",
            "quartz",
            "ribbon",
            "silver",
            "tunnel",
            "unique",
            "velvet",
            "winter",
            "yellow",
            "severe"
    };

    final Random rand = new Random();

    public String getWord() {
        return words[rand.nextInt(words.length)];
    }
}
