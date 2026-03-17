package com.education.ztu;

public class Task3 {
    public static void main(String[] args) {
        MyRunnable runnable1 = new MyRunnable("Потік-1");
        MyRunnable runnable2 = new MyRunnable("Потік-2");
        MyRunnable runnable3 = new MyRunnable("Потік-3");

        Thread thread1 = new Thread(runnable1);
        Thread thread2 = new Thread(runnable2);
        Thread thread3 = new Thread(runnable3);

        thread1.start();
        thread2.start();
        thread3.start();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        runnable1.interrupt();
        runnable2.interrupt();
        runnable3.interrupt();

        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Головний потік завершив роботу.");
    }
}