package com.education.ztu;

public class Task7 {

    public static void main(String[] args) {

        final int ALPHABET_SIZE = 26;
        char[] alphabetArray = new char[ALPHABET_SIZE];

        char currentChar = 'A';
        for (int i = 0; i < ALPHABET_SIZE; i++) {
            alphabetArray[i] = currentChar;
            currentChar++;
        }

        for (char symbol : alphabetArray) {
            int charCode = (int) symbol;

            System.out.println(symbol + " ==> " + charCode);
        }
    }
}