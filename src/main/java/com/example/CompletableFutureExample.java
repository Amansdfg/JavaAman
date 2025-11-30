package com.example;

import java.util.concurrent.*;
import java.util.function.Supplier;

/**
 * Примеры использования CompletableFuture
 * 
 * CompletableFuture - улучшенная версия Future, добавленная в Java 8
 * Поддерживает цепочки вызовов, комбинирование результатов, обработку ошибок
 */
public class CompletableFutureExample {

    public static void main(String[] args) {
        System.out.println("=== CompletableFuture Примеры ===\n");
        
        example1_BasicCompletableFuture();
        example2_Chaining();
        example3_CombiningFutures();
        example4_ExceptionHandling();
        example5_AllOf_AnyOf();
    }

    /**
     * Пример 1: Базовое использование CompletableFuture
     */
    public static void example1_BasicCompletableFuture() {
        System.out.println("--- Пример 1: Базовое использование ---");
        
        // Создаем CompletableFuture асинхронно
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Результат асинхронной задачи";
        });
        
        // Обрабатываем результат
        future.thenAccept(result -> {
            System.out.println("Получен результат: " + result);
        });
        
        // Ждем завершения
        future.join(); // Блокирующий вызов
        System.out.println();
    }

    /**
     * Пример 2: Цепочки вызовов (chaining)
     */
    public static void example2_Chaining() {
        System.out.println("--- Пример 2: Цепочки вызовов ---");
        
        CompletableFuture<String> future = CompletableFuture
            .supplyAsync(() -> {
                System.out.println("Шаг 1: Получение данных");
                return "Данные";
            })
            .thenApply(data -> {
                System.out.println("Шаг 2: Обработка данных: " + data);
                return data.toUpperCase();
            })
            .thenApply(data -> {
                System.out.println("Шаг 3: Форматирование: " + data);
                return "Результат: " + data;
            })
            .thenCompose(result -> {
                // Асинхронное продолжение
                return CompletableFuture.supplyAsync(() -> {
                    System.out.println("Шаг 4: Финальная обработка");
                    return result + " (завершено)";
                });
            });
        
        System.out.println("Итоговый результат: " + future.join());
        System.out.println();
    }

    /**
     * Пример 3: Комбинирование нескольких CompletableFuture
     */
    public static void example3_CombiningFutures() {
        System.out.println("--- Пример 3: Комбинирование Future ---");
        
        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Результат 1";
        });
        
        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Результат 2";
        });
        
        // Комбинируем результаты двух Future
        CompletableFuture<String> combined = future1.thenCombine(future2, (result1, result2) -> {
            return result1 + " + " + result2;
        });
        
        System.out.println("Комбинированный результат: " + combined.join());
        System.out.println();
    }

    /**
     * Пример 4: Обработка исключений
     */
    public static void example4_ExceptionHandling() {
        System.out.println("--- Пример 4: Обработка исключений ---");
        
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            if (Math.random() > 0.5) {
                throw new RuntimeException("Произошла ошибка!");
            }
            return "Успешный результат";
        });
        
        // Обработка исключений
        CompletableFuture<String> handled = future
            .exceptionally(ex -> {
                System.out.println("Обработана ошибка: " + ex.getMessage());
                return "Значение по умолчанию";
            })
            .thenApply(result -> {
                System.out.println("Результат: " + result);
                return result;
            });
        
        handled.join();
        System.out.println();
    }

    /**
     * Пример 5: allOf и anyOf
     */
    public static void example5_AllOf_AnyOf() {
        System.out.println("--- Пример 5: allOf и anyOf ---");
        
        // Создаем несколько задач
        CompletableFuture<String> task1 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Задача 1";
        });
        
        CompletableFuture<String> task2 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Задача 2";
        });
        
        CompletableFuture<String> task3 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Задача 3";
        });
        
        // allOf - ждем завершения всех задач
        CompletableFuture<Void> allOf = CompletableFuture.allOf(task1, task2, task3);
        allOf.thenRun(() -> {
            System.out.println("Все задачи завершены!");
            System.out.println("Результаты: " + task1.join() + ", " + task2.join() + ", " + task3.join());
        });
        allOf.join();
        
        // anyOf - ждем завершения любой задачи
        CompletableFuture<Object> anyOf = CompletableFuture.anyOf(task1, task2, task3);
        System.out.println("Первая завершенная задача: " + anyOf.join());
        System.out.println();
    }
}

