package com.example;

import java.util.concurrent.*;
import java.util.stream.IntStream;

/**
 * Примеры использования виртуальных потоков (Virtual Threads)
 * 
 * Виртуальные потоки были добавлены в Java 21 (JEP 444)
 * Они легковесные и позволяют создавать миллионы потоков без проблем
 * 
 * Требуется Java 21+
 */
public class VirtualThreadsExample {

    public static void main(String[] args) {
        System.out.println("=== Виртуальные потоки (Virtual Threads) Примеры ===\n");
        
        example1_BasicVirtualThread();
        example2_VirtualThreadExecutor();
        example3_ManyVirtualThreads();
        example4_ComparisonWithPlatformThreads();
    }

    /**
     * Пример 1: Базовое создание виртуального потока
     */
    public static void example1_BasicVirtualThread() {
        System.out.println("--- Пример 1: Базовое создание виртуального потока ---");
        
        // Создание виртуального потока (Java 21+)
        Thread virtualThread = Thread.ofVirtual().start(() -> {
            System.out.println("Виртуальный поток: " + Thread.currentThread().getName());
            System.out.println("Это виртуальный поток: " + Thread.currentThread().isVirtual());
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Виртуальный поток завершен");
        });
        
        try {
            virtualThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println();
    }

    /**
     * Пример 2: ExecutorService с виртуальными потоками
     */
    public static void example2_VirtualThreadExecutor() {
        System.out.println("--- Пример 2: ExecutorService с виртуальными потоками ---");
        
        // Создаем ExecutorService на основе виртуальных потоков
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            
            // Отправляем несколько задач
            for (int i = 1; i <= 5; i++) {
                final int taskId = i;
                executor.submit(() -> {
                    System.out.println("Задача " + taskId + " выполняется в потоке: " 
                        + Thread.currentThread().getName());
                    System.out.println("Виртуальный поток: " + Thread.currentThread().isVirtual());
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    return "Задача " + taskId + " завершена";
                });
            }
            
            executor.shutdown();
            try {
                executor.awaitTermination(3, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println();
    }

    /**
     * Пример 3: Создание большого количества виртуальных потоков
     */
    public static void example3_ManyVirtualThreads() {
        System.out.println("--- Пример 3: Много виртуальных потоков ---");
        
        int numberOfThreads = 10_000;
        CountDownLatch latch = new CountDownLatch(numberOfThreads);
        
        long startTime = System.currentTimeMillis();
        
        // Создаем 10,000 виртуальных потоков
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            IntStream.range(0, numberOfThreads).forEach(i -> {
                executor.submit(() -> {
                    try {
                        Thread.sleep(100); // Имитация работы
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        latch.countDown();
                    }
                });
            });
            
            executor.shutdown();
        }
        
        try {
            latch.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        long endTime = System.currentTimeMillis();
        System.out.println("Создано и выполнено " + numberOfThreads + " виртуальных потоков");
        System.out.println("Время выполнения: " + (endTime - startTime) + " мс");
        System.out.println();
    }

    /**
     * Пример 4: Сравнение виртуальных и платформенных потоков
     */
    public static void example4_ComparisonWithPlatformThreads() {
        System.out.println("--- Пример 4: Сравнение виртуальных и платформенных потоков ---");
        
        int numberOfTasks = 1000;
        
        // Тест с платформенными потоками
        System.out.println("Тест с платформенными потоками:");
        long start1 = System.currentTimeMillis();
        try (ExecutorService executor = Executors.newFixedThreadPool(100)) {
            CountDownLatch latch1 = new CountDownLatch(numberOfTasks);
            for (int i = 0; i < numberOfTasks; i++) {
                executor.submit(() -> {
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        latch1.countDown();
                    }
                });
            }
            try {
                latch1.await();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        long end1 = System.currentTimeMillis();
        System.out.println("Время: " + (end1 - start1) + " мс");
        
        // Тест с виртуальными потоками
        System.out.println("\nТест с виртуальными потоками:");
        long start2 = System.currentTimeMillis();
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            CountDownLatch latch2 = new CountDownLatch(numberOfTasks);
            for (int i = 0; i < numberOfTasks; i++) {
                executor.submit(() -> {
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        latch2.countDown();
                    }
                });
            }
            try {
                latch2.await();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        long end2 = System.currentTimeMillis();
        System.out.println("Время: " + (end2 - start2) + " мс");
        System.out.println();
    }
}

