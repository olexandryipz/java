package com.education.ztu;

public class LoginValidator {

    public static boolean checkCredentials(String login, String password, String confirmPassword) {
        try {
            if (login == null || login.length() >= 20 || !login.matches("^[a-zA-Z0-9_]+$")) {
                throw new WrongLoginException();
            }

            if (password == null || password.length() < 5 || !password.matches("^[a-zA-Z0-9_]+$")) {
                throw new WrongPasswordException("Пароль занадто короткий або містить неприпустимі символи.");
            }

            if (!password.equals(confirmPassword)) {
                throw new WrongPasswordException("Пароль та підтвердження пароля не збігаються.");
            }

            return true;
        } catch (WrongLoginException | WrongPasswordException e) {
            System.out.println("Валідація не вдалася: " + e.getMessage());
            return false;
        }
    }
}