package com.education.ztu;

public class ArithmeticProgression implements Runnable {
    private static int result = 0;
    private final String threadName;

    public ArithmeticProgression(String name) {
        this.threadName = name;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 100; i++) {
            try {
                updateResult(i);
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private synchronized static void updateResult(int nextValue) {
        result += nextValue;
        System.out.println(Thread.currentThread().getName() + " оновив result: " + result);
    }

    public static int getResult() {
        return result;
    }
}