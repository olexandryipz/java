package com.education.ztu;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.*;

class DigitSumCallable implements Callable<Long> {
    private final int[] array;
    private final int start;
    private final int end;

    public DigitSumCallable(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    @Override
    public Long call() {
        long partialSum = 0;
        for (int i = start; i < end; i++) {
            partialSum += calculateDigitSum(array[i]);
        }
        return partialSum;
    }

    private long calculateDigitSum(int number) {
        long sum = 0;
        int num = Math.abs(number);
        while (num != 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }
}

public class Task7 {

    private static final int ARRAY_SIZE = 1_000_000;
    private static final int NUM_THREADS = 5;

    public static void main(String[] args) {
        int[] array = new int[ARRAY_SIZE];
        Random random = new Random();

        for (int i = 0; i < ARRAY_SIZE; i++) {
            array[i] = random.nextInt(100000);
        }

        System.out.println("Розмір масиву: " + ARRAY_SIZE);
        System.out.println("Кількість потоків для багатопоточного обчислення: " + NUM_THREADS);

        System.out.println("\nОднопоточне обчислення");
        long startTimeSingle = System.currentTimeMillis();
        long singleThreadSum = singleThreadCalculation(array);
        long endTimeSingle = System.currentTimeMillis();

        System.out.println("Сума цифр (однопоточна): " + singleThreadSum);
        System.out.println("Час виконання (однопоточна): " + (endTimeSingle - startTimeSingle) + " мс");

        System.out.println("\nБагатопоточне обчислення");
        try {
            long startTimeMulti = System.currentTimeMillis();
            long multiThreadSum = multiThreadCalculation(array);
            long endTimeMulti = System.currentTimeMillis();

            System.out.println("Сума цифр (багатопоточна): " + multiThreadSum);
            System.out.println("Час виконання (багатопоточна): " + (endTimeMulti - startTimeMulti) + " мс");

            if (singleThreadSum == multiThreadSum) {
                System.out.println("\nРезультати збігаються. Обчислення виконано коректно.");
            } else {
                System.out.println("\nПОМИЛКА: Результати не збігаються!");
            }

            System.out.println("\nПорівняння часу виконання");
            System.out.println("Різниця: " + (endTimeSingle - endTimeMulti) + " мс");

        } catch (Exception e) {
            System.err.println("Помилка багатопоточного обчислення: " + e.getMessage());
        }
    }

    private static long singleThreadCalculation(int[] array) {
        long totalSum = 0;
        for (int value : array) {
            totalSum += calculateDigitSum(value);
        }
        return totalSum;
    }

    private static long calculateDigitSum(int number) {
        long sum = 0;
        int num = Math.abs(number);
        while (num != 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }

    private static long multiThreadCalculation(int[] array) throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);
        int chunkSize = ARRAY_SIZE / NUM_THREADS;
        int start = 0;
        Future<Long>[] futures = new Future[NUM_THREADS];

        for (int i = 0; i < NUM_THREADS; i++) {
            int end = start + chunkSize;
            if (i == NUM_THREADS - 1) {
                end = ARRAY_SIZE;
            }
            DigitSumCallable callable = new DigitSumCallable(array, start, end);
            futures[i] = executor.submit(callable);
            start = end;
        }

        long totalSum = 0;
        for (Future<Long> future : futures) {
            totalSum += future.get();
        }

        executor.shutdown();
        return totalSum;
    }
}