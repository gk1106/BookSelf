package com.Libarary.BookSelf.Errorhandling;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.Libarary.BookSelf.ExceptionHandler.BuisnessExecption;
import com.Libarary.BookSelfdto.ErrorResponse;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BuisnessExecption.class)
    public ErrorResponse handleBuisnessExecption(BuisnessExecption ex) {
        return new ErrorResponse(400, ex.getMessage());
    }
    
}
