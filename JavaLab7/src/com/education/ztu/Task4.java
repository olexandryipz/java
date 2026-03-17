package com.education.ztu;

public class Task4 {
    public static void main(String[] args) {
        ArithmeticProgression progressionRunnable = new ArithmeticProgression("Progression");

        Thread thread1 = new Thread(progressionRunnable, "Потік-A");
        Thread thread2 = new Thread(progressionRunnable, "Потік-B");
        Thread thread3 = new Thread(progressionRunnable, "Потік-C");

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

        System.out.println("Фінальний результат арифметичної прогресії (сума 1..100 * 3 потоки): " + ArithmeticProgression.getResult());
    }
}