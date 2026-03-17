package com.education.ztu;

public class Task2 {

    public static void main(String[] args) {
        MyThread myThread = new MyThread("OriginalThread");
        myThread.start();

        System.out.println("Інформація про потік до змін:");
        System.out.println("Ім'я: " + myThread.getName());
        System.out.println("Пріоритет: " + myThread.getPriority());
        System.out.println("Живий?: " + myThread.isAlive());
        System.out.println("Демон?: " + myThread.isDaemon());
        System.out.println("Стан: " + myThread.getState());

        myThread.setName("NewNameThread");
        myThread.setPriority(Thread.MAX_PRIORITY);

        System.out.println("Інформація про потік після змін:");
        System.out.println("Оновлене Ім'я: " + myThread.getName());
        System.out.println("Оновлений Пріоритет: " + myThread.getPriority());

        try {
            myThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        Thread mainThread = Thread.currentThread();
        System.out.println("Інформація про головний потік:");
        System.out.println("Ім'я головного потоку: " + mainThread.getName());
        System.out.println("Пріоритет головного потоку: " + mainThread.getPriority());

        System.out.println("Стан потоків:");
        MyThread newThread = new MyThread("StateCheckThread");
        System.out.println("Стан (NEW): " + newThread.getState());

        newThread.start();
        System.out.println("Стан (RUNNABLE/RUNNING): " + newThread.getState());

        try {
            newThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Стан (TERMINATED): " + newThread.getState());
    }
}