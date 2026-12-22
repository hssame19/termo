package com.hssame19.termo.controller;

import com.hssame19.termo.service.GameIsOverException;
import com.hssame19.termo.service.GameNotFoundException;
import com.hssame19.termo.service.NotInWordListException;
import com.hssame19.termo.service.NullInputException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CustomExceptionsHandler {

    @ExceptionHandler(GameNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleGameNotFound(GameNotFoundException ex) {
        return ex.getMessage();
    }

    @ExceptionHandler(GameIsOverException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public String handleGameIsOver(GameIsOverException ex) {
        return ex.getMessage();
    }

    @ExceptionHandler(NotInWordListException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleBadInput(NotInWordListException ex) {
        return ex.getMessage();
    }

    @ExceptionHandler(NullInputException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleNullInput(NullInputException ex) {
        return ex.getMessage();
    }
}
