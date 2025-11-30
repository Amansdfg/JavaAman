package com.example;

import java.util.concurrent.*;
import java.util.List;
import java.util.ArrayList;

/**
 * Примеры использования ExecutorService и Future
 * 
 * ExecutorService - интерфейс для управления потоками выполнения
 * Future - представляет результат асинхронной операции
 */
public class ExecutorServiceExample {

    public static void main(String[] args) {
        System.out.println("=== ExecutorService и Future Примеры ===\n");
        
        example1_BasicExecutorService();
        example2_FutureWithTimeout();
        example3_InvokeAll();
        example4_Shutdown();
    }

    /**
     * Пример 1: Базовое использование ExecutorService и Future
     */
    public static void example1_BasicExecutorService() {
        System.out.println("--- Пример 1: Базовое использование ---");
        
        // Создаем пул из 3 потоков
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        // Создаем задачу
        Callable<String> task = () -> {
            Thread.sleep(1000);
            return "Задача выполнена потоком: " + Thread.currentThread().getName();
        };
        
        // Отправляем задачу на выполнение
        Future<String> future = executor.submit(task);
        
        try {
            // Получаем результат (блокирующий вызов)
            String result = future.get();
            System.out.println("Результат: " + result);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        
        executor.shutdown();
        System.out.println();
    }

    /**
     * Пример 2: Future с таймаутом
     */
    public static void example2_FutureWithTimeout() {
        System.out.println("--- Пример 2: Future с таймаутом ---");
        
        ExecutorService executor = Executors.newSingleThreadExecutor();
        
        Callable<String> longTask = () -> {
            Thread.sleep(5000); // Долгая задача
            return "Готово!";
        };
        
        Future<String> future = executor.submit(longTask);
        
        try {
            // Ждем максимум 2 секунды
            String result = future.get(2, TimeUnit.SECONDS);
            System.out.println("Результат: " + result);
        } catch (TimeoutException e) {
            System.out.println("Задача не завершилась за 2 секунды, отменяем...");
            future.cancel(true); // Отменяем задачу
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        
        executor.shutdown();
        System.out.println();
    }

    /**
     * Пример 3: Выполнение нескольких задач одновременно (invokeAll)
     */
    public static void example3_InvokeAll() {
        System.out.println("--- Пример 3: Выполнение нескольких задач ---");
        
        ExecutorService executor = Executors.newFixedThreadPool(5);
        
        List<Callable<String>> tasks = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            final int taskId = i;
            tasks.add(() -> {
                Thread.sleep(1000);
                return "Задача " + taskId + " выполнена";
            });
        }
        
        try {
            // Выполняем все задачи и ждем их завершения
            List<Future<String>> futures = executor.invokeAll(tasks);
            
            for (Future<String> future : futures) {
                System.out.println(future.get());
            }
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        
        executor.shutdown();
        System.out.println();
    }

    /**
     * Пример 4: Правильное завершение ExecutorService
     */
    public static void example4_Shutdown() {
        System.out.println("--- Пример 4: Правильное завершение ---");
        
        ExecutorService executor = Executors.newFixedThreadPool(2);
        
        for (int i = 0; i < 5; i++) {
            final int taskId = i;
            executor.submit(() -> {
                System.out.println("Выполняется задача " + taskId);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        
        // Завершаем ExecutorService
        executor.shutdown();
        
        try {
            // Ждем завершения всех задач максимум 5 секунд
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                System.out.println("Принудительное завершение...");
                executor.shutdownNow(); // Принудительно завершаем
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
        
        System.out.println("ExecutorService завершен\n");
    }
}

