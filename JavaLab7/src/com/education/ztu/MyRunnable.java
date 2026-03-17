package com.education.ztu;

public class MyRunnable implements Runnable {
    private final String threadName;
    private volatile boolean isInterrupted = false;

    public MyRunnable(String name) {
        this.threadName = name;
    }

    @Override
    public void run() {
        System.out.println(threadName + " розпочав роботу.");
        for (int i = 0; i <= 10000; i++) {
            if (isInterrupted) {
                System.out.println(threadName + " перервано! «Розрахунок завершено!!!»");
                return;
            }
            if (i % 10 == 0) {
                System.out.println(threadName + ": " + i);
            }
        }
        System.out.println(threadName + " завершив роботу природним шляхом.");
    }

    public void interrupt() {
        this.isInterrupted = true;
    }
}