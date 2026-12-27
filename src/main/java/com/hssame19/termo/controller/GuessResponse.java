package com.hssame19.termo.controller;

import com.hssame19.termo.service.CurrentGuessStatus;

import java.util.List;

public record GuessResponse(List<CurrentGuessStatus> result, int attemptsLeft, boolean won, boolean lost, String answer) { }
