package com.Libarary.BookSelf.Errorhandling;


public class ErrorHandler  extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public ErrorHandler(String message) {
        super(message);
    }
    
}
