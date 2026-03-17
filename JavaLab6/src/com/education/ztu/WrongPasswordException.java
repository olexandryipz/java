package com.education.ztu;

public class WrongPasswordException extends Exception {
    public WrongPasswordException() {
        super("Пароль не відповідає вимогам або паролі не збігаються.");
    }

    public WrongPasswordException(String message) {
        super(message);
    }
}