package com.education.ztu;

import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileCopyUtil {

    public static void copyTextFile(String sourcePath, String destPath) {
        System.out.println("Копіювання текстового файлу...");
        try (BufferedReader reader = new BufferedReader(new FileReader(sourcePath));
             BufferedWriter writer = new BufferedWriter(new FileWriter(destPath))) {

            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Текстовий файл успішно скопійовано з " + sourcePath + " до " + destPath);
        } catch (IOException e) {
            System.out.println("Помилка копіювання текстового файлу: " + e.getMessage());
        }
    }

    public static void copyBinaryFile(String sourcePath, String destPath) {
        System.out.println("Копіювання бінарного файлу...");
        try (FileInputStream fis = new FileInputStream(sourcePath);
             FileOutputStream fos = new FileOutputStream(destPath)) {

            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) > 0) {
                fos.write(buffer, 0, length);
            }
            System.out.println("Бінарний файл успішно скопійовано з " + sourcePath + " до " + destPath);
        } catch (IOException e) {
            System.out.println("Помилка копіювання бінарного файлу: " + e.getMessage());
        }
    }
}