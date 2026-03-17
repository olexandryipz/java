package com.education.ztu;

class ProgressionBlock implements Runnable {
    private static final Object lock = new Object();
    private static int result = 0;
    private final String threadName;

    public ProgressionBlock(String name) {
        this.threadName = name;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 100; i++) {
            synchronized (lock) {
                result += i;
                System.out.println(Thread.currentThread().getName() + " оновив result: " + result);
            }
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static int getResult() {
        return result;
    }
}

public class Task5 {
    public static void main(String[] args) {
        ProgressionBlock progressionRunnable = new ProgressionBlock("Progression");

        Thread thread1 = new Thread(progressionRunnable, "Потік-X");
        Thread thread2 = new Thread(progressionRunnable, "Потік-Y");
        Thread thread3 = new Thread(progressionRunnable, "Потік-Z");

        thread1.start();
        thread2.start();
        thread3.start();

        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Фінальний результат (з блоком синхронізації): " + ProgressionBlock.getResult());
    }
}