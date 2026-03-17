package com.education.ztu;

class SharedData {
    private String data = null;
    private boolean isDataReady = false;

    private final Object lock = new Object();

    public void writeData(String newData) throws InterruptedException {
        synchronized (lock) {
            while (isDataReady) {
                System.out.println("Reader чекає: Дані ще не оброблені.");
                lock.wait();
            }
            this.data = newData;
            this.isDataReady = true;
            System.out.println("Reader записав: " + newData);

            lock.notify();
            Thread.sleep(1000);
        }
    }

    public String readData() throws InterruptedException {
        synchronized (lock) {
            while (!isDataReady) {
                System.out.println("Printer чекає: Дані ще не готові.");
                lock.wait();
            }
            String receivedData = this.data;
            this.isDataReady = false;
            System.out.println("Printer вивів: " + receivedData);

            lock.notify();
            return receivedData;
        }
    }
}

class Reader implements Runnable {
    private final SharedData sharedData;

    public Reader(SharedData sharedData) {
        this.sharedData = sharedData;
    }

    @Override
    public void run() {
        try (java.util.Scanner scanner = new java.util.Scanner(System.in)) {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.print("\nВведіть рядок (або 'exit' для завершення): ");
                String input = scanner.nextLine();
                if ("exit".equalsIgnoreCase(input)) {
                    System.out.println("Reader: Вихід із програми.");
                    break;
                }
                sharedData.writeData(input);
            }
        } catch (InterruptedException e) {
            System.out.println("Reader: Перервано.");
            Thread.currentThread().interrupt();
        }
    }
}

class Printer implements Runnable {
    private final SharedData sharedData;

    public Printer(SharedData sharedData) {
        this.sharedData = sharedData;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                sharedData.readData();
            }
        } catch (InterruptedException e) {
            System.out.println("Printer: Перервано.");
            Thread.currentThread().interrupt();
        }
    }
}

public class Task6 {
    public static void main(String[] args) {
        SharedData sharedData = new SharedData();

        Thread readerThread = new Thread(new Reader(sharedData), "Reader");
        Thread printerThread = new Thread(new Printer(sharedData), "Printer");

        readerThread.start();
        printerThread.start();

        try {
            Thread.sleep(60000);
            readerThread.interrupt();
            printerThread.interrupt();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}