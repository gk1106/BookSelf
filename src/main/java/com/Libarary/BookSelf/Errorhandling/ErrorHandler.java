package com.Libarary.BookSelf.Errorhandling;

import org.springframework.web.bind.annotation.ControllerAdvice;

@ControllerAdvice
public class ErrorHandler  extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public ErrorHandler(String message) {
        super(message);
    }
    
}
