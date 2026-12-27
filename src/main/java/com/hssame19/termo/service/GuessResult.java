package com.hssame19.termo.service;

import java.util.List;

public record GuessResult(List<CurrentGuessStatus> result, int attemptsLeft, boolean won, boolean lost, String answer) { }
