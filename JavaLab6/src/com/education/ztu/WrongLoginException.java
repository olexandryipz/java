package com.education.ztu;

public class WrongLoginException extends Exception {
    public WrongLoginException() {
        super("Логін не відповідає вимогам.");
    }

    public WrongLoginException(String message) {
        super(message);
    }
}