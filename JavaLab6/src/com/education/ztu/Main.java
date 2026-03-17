package com.education.ztu;

import java.io.File;
import java.io.RandomAccessFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Main {

    private static final String BASE_DIR = "directory_for_files";

    public static void main(String[] args) {
        File baseDir = new File(BASE_DIR);
        if (!baseDir.exists()) {
            baseDir.mkdirs();
        }

        System.out.println("Завдання 2: Перевірка логіну та паролю");
        LoginValidator.checkCredentials("test_login123", "P@ss12345", "P@ss12345");
        LoginValidator.checkCredentials("very_long_invalid_login_over_20_chars", "valid123", "valid123");
        LoginValidator.checkCredentials("login1", "short", "short");

        System.out.println("\nЗавдання 3: Робота зі звітом");
        String[] basketItems = {"Ноутбук", "Мишка", "Клавіатура", "Монітор"};
        ReportGenerator.generateAndReadReport(basketItems);

        System.out.println("\nЗавдання 4: Копіювання файлів");
        try {
            Files.writeString(Paths.get(BASE_DIR, "source_text.txt"), "Оригінальний текстовий вміст.");
            Files.write(Paths.get(BASE_DIR, "source_image.bin"), new byte[]{1, 2, 3, 4, 5});
        } catch (IOException e) {
            e.printStackTrace();
        }
        FileCopyUtil.copyTextFile(BASE_DIR + "/source_text.txt", BASE_DIR + "/copied_text.txt");
        FileCopyUtil.copyBinaryFile(BASE_DIR + "/source_image.bin", BASE_DIR + "/copied_image.bin");

        System.out.println("\nЗавдання 5: RandomAccessFile");
        randomAccessFileDemo(BASE_DIR + "/text_for_append.txt");

        System.out.println("\nЗавдання 6: Робота з класом File");
        fileClassDemo();

        System.out.println("\nЗавдання 7: Створення архіву");
        zipDemo();
    }

    private static void randomAccessFileDemo(String filePath) {
        try (RandomAccessFile raf = new RandomAccessFile(filePath, "rw")) {
            long fileSize = raf.length();
            raf.seek(fileSize);
            raf.writeBytes("\nДоданий текст в кінці.");

            raf.seek(0);
            raf.writeBytes("Початок");

            raf.seek(fileSize / 2);
            raf.writeBytes("Середина");

            System.out.println("Текст успішно змінено/додано за допомогою RandomAccessFile.");
        } catch (IOException e) {
            System.out.println("Помилка RandomAccessFile: " + e.getMessage());
        }
    }

    private static void fileClassDemo() {
        String innerDirName = "inner_directory";
        File innerDir = new File(BASE_DIR, innerDirName);

        innerDir.mkdirs();
        System.out.println("1. Створена директорія: " + innerDir.getName());

        System.out.println("2. Абсолютний шлях: " + innerDir.getAbsolutePath());

        System.out.println("3. Ім'я батьківської директорії: " + innerDir.getParentFile().getName());

        File file1 = new File(innerDir, "temp_file_1.txt");
        File file2 = new File(innerDir, "temp_file_2.txt");
        try {
            file1.createNewFile();
            file2.createNewFile();
            System.out.println("4. Створено два файли: " + file1.getName() + ", " + file2.getName());
        } catch (IOException e) {
            e.printStackTrace();
        }

        file1.delete();
        System.out.println("5. Видалено один файл: " + file1.getName());

        File renamedDir = new File(BASE_DIR, "renamed_inner_directory");
        innerDir.renameTo(renamedDir);
        System.out.println("6. Директорію перейменовано на: " + renamedDir.getName());

        File baseDir = new File(BASE_DIR);
        File[] entries = baseDir.listFiles();
        System.out.println("7. Вміст " + BASE_DIR + ":");
        if (entries != null) {
            Arrays.stream(entries)
                    .map(f -> String.format("   %s | Розмір: %d байт | Тип: %s",
                            f.getName(), f.length(), f.isDirectory() ? "папка" : "файл"))
                    .forEach(System.out::println);
        }
    }

    private static void zipDemo() {
        String zipFileName = BASE_DIR + "/directory_files_archive.zip";
        File dirToZip = new File(BASE_DIR);
        Path baseDirPath = dirToZip.toPath();

        try (FileOutputStream fos = new FileOutputStream(zipFileName);
             ZipOutputStream zos = new ZipOutputStream(fos)) {

            Files.walk(baseDirPath)
                    .filter(path -> !Files.isDirectory(path))
                    .filter(path -> !path.getFileName().toString().endsWith(".zip"))
                    .forEach(path -> {
                        try {
                            String zipEntryName = baseDirPath.relativize(path).toString();
                            zos.putNextEntry(new ZipEntry(zipEntryName));
                            Files.copy(path, zos);
                            zos.closeEntry();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    });
            System.out.println("Архів успішно створено: " + zipFileName);

        } catch (IOException e) {
            System.out.println("Помилка створення архіву: " + e.getMessage());
        }

        System.out.println("Список файлів в архіві:");
        try (FileInputStream fis = new FileInputStream(zipFileName);
             ZipInputStream zis = new ZipInputStream(fis)) {

            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                System.out.println("  - " + entry.getName());
                zis.closeEntry();
            }
        } catch (IOException e) {
            System.out.println("Помилка зчитування архіву: " + e.getMessage());
        }
    }
}