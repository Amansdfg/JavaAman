package com.example;

/**
 * Главный класс для запуска всех примеров
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║     Примеры Java: Concurrency, Streams, Virtual Threads ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
        
        // Запускаем примеры по порядку
        System.out.println("1. ExecutorService и Future:");
        ExecutorServiceExample.main(args);
        
        System.out.println("\n2. CompletableFuture:");
        CompletableFutureExample.main(args);
        
        System.out.println("\n3. Виртуальные потоки:");
        VirtualThreadsExample.main(args);
        
        System.out.println("\n4. Stream API:");
        StreamAPIExample.main(args);
        
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                    Все примеры завершены!                ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }
}

