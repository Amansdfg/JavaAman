# Java Concurrency и Stream API Примеры

Этот проект содержит примеры использования различных возможностей Java для работы с многопоточностью и Stream API.

## 📋 Содержание

1. **ExecutorService и Future** - базовые инструменты для асинхронного выполнения задач
2. **CompletableFuture** - улучшенная версия Future с поддержкой цепочек и комбинирования
3. **Виртуальные потоки (Virtual Threads)** - легковесные потоки из Java 21
4. **Stream API** - функциональная обработка коллекций

## 🚀 Требования

- Java 21 или выше (для виртуальных потоков)
- Maven 3.6+

## 📦 Установка и запуск

```bash
# Компиляция проекта
mvn clean compile

# Запуск всех примеров
mvn exec:java -Dexec.mainClass="com.example.Main"

# Или запуск отдельных примеров:
mvn exec:java -Dexec.mainClass="com.example.ExecutorServiceExample"
mvn exec:java -Dexec.mainClass="com.example.CompletableFutureExample"
mvn exec:java -Dexec.mainClass="com.example.VirtualThreadsExample"
mvn exec:java -Dexec.mainClass="com.example.StreamAPIExample"
```

## 📚 Отличия Java LTS версий

### Java 8 (LTS) - Март 2014
- **Stream API** - функциональная обработка коллекций
- **Lambda выражения** - анонимные функции
- **CompletableFuture** - улучшенная версия Future
- **Optional** - обертка для nullable значений
- **Методы по умолчанию в интерфейсах**

### Java 11 (LTS) - Сентябрь 2018
- **HTTP Client** - новый HTTP клиент (java.net.http)
- **String методы**: `isBlank()`, `lines()`, `strip()`, `repeat()`
- **Files методы**: `readString()`, `writeString()`
- **`var` ключевое слово** - локальный вывод типов
- **Удаление модулей Java EE и CORBA**

### Java 17 (LTS) - Сентябрь 2021
- **Sealed Classes** - ограниченное наследование
- **Pattern Matching для instanceof**
- **Records** - упрощенные классы данных
- **Text Blocks** - многострочные строки
- **Улучшения в Switch выражениях**

### Java 21 (LTS) - Сентябрь 2023
- **Virtual Threads (Project Loom)** - легковесные потоки
- **Pattern Matching для Switch** - полная поддержка
- **Sequenced Collections** - упорядоченные коллекции
- **String Templates (Preview)** - шаблоны строк
- **Scoped Values (Preview)** - область видимости значений

### Java 25 (LTS) - Сентябрь 2025 (планируется)
- Будут добавлены финальные версии preview фич из Java 21-24
- Дальнейшие улучшения производительности

## 🔍 Основные концепции

### ExecutorService
- Управляет пулом потоков
- Позволяет отправлять задачи на выполнение
- Возвращает `Future` для получения результатов

### CompletableFuture
- Асинхронное программирование с цепочками вызовов
- Комбинирование нескольких Future
- Обработка исключений
- Методы: `thenApply()`, `thenCompose()`, `thenCombine()`, `allOf()`, `anyOf()`

### Virtual Threads
- Легковесные потоки (не привязаны к OS потокам)
- Можно создавать миллионы потоков
- Идеальны для I/O операций
- Создание: `Thread.ofVirtual()` или `Executors.newVirtualThreadPerTaskExecutor()`

### Stream API
- Функциональная обработка коллекций
- Операции: `filter()`, `map()`, `flatMap()`, `reduce()`, `collect()`
- Параллельные потоки: `parallelStream()`
- Ленивое выполнение (lazy evaluation)

## 📝 Примеры использования

### ExecutorService
```java
ExecutorService executor = Executors.newFixedThreadPool(3);
Future<String> future = executor.submit(() -> "Результат");
String result = future.get();
executor.shutdown();
```

### CompletableFuture
```java
CompletableFuture<String> future = CompletableFuture
    .supplyAsync(() -> "Данные")
    .thenApply(String::toUpperCase)
    .thenCompose(data -> CompletableFuture.supplyAsync(() -> data + " обработано"));
```

### Virtual Threads
```java
Thread virtualThread = Thread.ofVirtual().start(() -> {
    // Ваш код
});

// Или через ExecutorService
try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
    executor.submit(() -> {
        // Ваш код
    });
}
```

### Stream API
```java
List<String> result = list.stream()
    .filter(s -> s.length() > 5)
    .map(String::toUpperCase)
    .sorted()
    .collect(Collectors.toList());
```

## 🎯 Когда использовать что?

- **ExecutorService/Future**: Простые асинхронные задачи, контроль над пулом потоков
- **CompletableFuture**: Сложные цепочки асинхронных операций, комбинирование результатов
- **Virtual Threads**: Много I/O операций, высокий параллелизм, Java 21+
- **Stream API**: Обработка коллекций, функциональный стиль, параллельная обработка больших данных

## 📖 Дополнительные ресурсы

- [Oracle Java Documentation](https://docs.oracle.com/en/java/)
- [Java Concurrency in Practice](https://jcip.net/)
- [Baeldung Java Tutorials](https://www.baeldung.com/java-tutorial)

