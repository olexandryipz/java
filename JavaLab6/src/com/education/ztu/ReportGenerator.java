package com.education.ztu;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class ReportGenerator {

    private static final String REPORT_FILE = "directory_for_files/purchase_report.txt";

    public static void generateAndReadReport(String[] items) {
        try (FileWriter fileWriter = new FileWriter(REPORT_FILE);
             PrintWriter printWriter = new PrintWriter(fileWriter)) {

            printWriter.println("Звіт про покупки");
            for (String item : items) {
                printWriter.println("Товар: " + item);
            }
            System.out.println("Звіт успішно згенеровано: " + REPORT_FILE);

        } catch (IOException e) {
            System.out.println("Помилка запису звіту: " + e.getMessage());
        }

        System.out.println("\nЗчитування згенерованого звіту з консолі:");
        try (FileReader fileReader = new FileReader(REPORT_FILE);
             BufferedReader bufferedReader = new BufferedReader(fileReader)) {

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Помилка зчитування звіту: " + e.getMessage());
        }
    }
}