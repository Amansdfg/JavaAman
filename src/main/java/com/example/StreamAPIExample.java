package com.example;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Примеры использования Stream API
 * 
 * Stream API был добавлен в Java 8
 * Позволяет работать с коллекциями в функциональном стиле
 */
public class StreamAPIExample {

    public static void main(String[] args) {
        System.out.println("=== Stream API Примеры ===\n");
        
        example1_BasicStream();
        example2_FilterAndMap();
        example3_Collectors();
        example4_FlatMap();
        example5_Reduction();
        example6_ParallelStream();
        example7_AdvancedOperations();
    }

    /**
     * Пример 1: Базовые операции со Stream
     */
    public static void example1_BasicStream() {
        System.out.println("--- Пример 1: Базовые операции ---");
        
        List<String> names = Arrays.asList("Анна", "Борис", "Владимир", "Дарья", "Елена");
        
        // Фильтрация и вывод
        names.stream()
            .filter(name -> name.length() > 4)
            .forEach(System.out::println);
        
        System.out.println();
    }

    /**
     * Пример 2: filter, map, sorted
     */
    public static void example2_FilterAndMap() {
        System.out.println("--- Пример 2: filter, map, sorted ---");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Фильтруем четные числа, умножаем на 2, сортируем в обратном порядке
        List<Integer> result = numbers.stream()
            .filter(n -> n % 2 == 0)        // Только четные
            .map(n -> n * 2)                 // Умножаем на 2
            .sorted(Comparator.reverseOrder()) // Сортируем в обратном порядке
            .collect(Collectors.toList());
        
        System.out.println("Исходный список: " + numbers);
        System.out.println("Результат: " + result);
        System.out.println();
    }

    /**
     * Пример 3: Collectors - группировка и статистика
     */
    public static void example3_Collectors() {
        System.out.println("--- Пример 3: Collectors ---");
        
        List<Person> people = Arrays.asList(
            new Person("Анна", 25, "IT"),
            new Person("Борис", 30, "IT"),
            new Person("Владимир", 28, "HR"),
            new Person("Дарья", 25, "HR"),
            new Person("Елена", 32, "IT")
        );
        
        // Группировка по отделу
        Map<String, List<Person>> byDepartment = people.stream()
            .collect(Collectors.groupingBy(Person::getDepartment));
        
        System.out.println("Группировка по отделу:");
        byDepartment.forEach((dept, persons) -> {
            System.out.println(dept + ": " + persons);
        });
        
        // Средний возраст
        Double averageAge = people.stream()
            .collect(Collectors.averagingInt(Person::getAge));
        System.out.println("\nСредний возраст: " + averageAge);
        
        // Группировка с подсчетом
        Map<String, Long> countByDepartment = people.stream()
            .collect(Collectors.groupingBy(Person::getDepartment, Collectors.counting()));
        System.out.println("Количество по отделам: " + countByDepartment);
        System.out.println();
    }

    /**
     * Пример 4: flatMap - работа с вложенными коллекциями
     */
    public static void example4_FlatMap() {
        System.out.println("--- Пример 4: flatMap ---");
        
        List<List<Integer>> nestedList = Arrays.asList(
            Arrays.asList(1, 2, 3),
            Arrays.asList(4, 5),
            Arrays.asList(6, 7, 8, 9)
        );
        
        // Преобразуем вложенные списки в один плоский список
        List<Integer> flatList = nestedList.stream()
            .flatMap(List::stream)
            .collect(Collectors.toList());
        
        System.out.println("Вложенный список: " + nestedList);
        System.out.println("Плоский список: " + flatList);
        System.out.println();
    }

    /**
     * Пример 5: Reduction - reduce, min, max, sum
     */
    public static void example5_Reduction() {
        System.out.println("--- Пример 5: Reduction операции ---");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Сумма
        int sum = numbers.stream()
            .reduce(0, Integer::sum);
        System.out.println("Сумма: " + sum);
        
        // Или проще
        int sum2 = numbers.stream()
            .mapToInt(Integer::intValue)
            .sum();
        System.out.println("Сумма (альтернатива): " + sum2);
        
        // Максимум
        Optional<Integer> max = numbers.stream()
            .max(Integer::compareTo);
        max.ifPresent(m -> System.out.println("Максимум: " + m));
        
        // Произведение
        int product = numbers.stream()
            .reduce(1, (a, b) -> a * b);
        System.out.println("Произведение: " + product);
        System.out.println();
    }

    /**
     * Пример 6: Параллельные потоки
     */
    public static void example6_ParallelStream() {
        System.out.println("--- Пример 6: Параллельные потоки ---");
        
        List<Integer> numbers = IntStream.range(1, 1_000_000)
            .boxed()
            .collect(Collectors.toList());
        
        // Последовательная обработка
        long start1 = System.currentTimeMillis();
        long sum1 = numbers.stream()
            .mapToLong(Integer::longValue)
            .sum();
        long end1 = System.currentTimeMillis();
        System.out.println("Последовательная сумма: " + sum1);
        System.out.println("Время: " + (end1 - start1) + " мс");
        
        // Параллельная обработка
        long start2 = System.currentTimeMillis();
        long sum2 = numbers.parallelStream()
            .mapToLong(Integer::longValue)
            .sum();
        long end2 = System.currentTimeMillis();
        System.out.println("Параллельная сумма: " + sum2);
        System.out.println("Время: " + (end2 - start2) + " мс");
        System.out.println();
    }

    /**
     * Пример 7: Продвинутые операции
     */
    public static void example7_AdvancedOperations() {
        System.out.println("--- Пример 7: Продвинутые операции ---");
        
        List<String> words = Arrays.asList("Java", "Stream", "API", "Example", "Code");
        
        // distinct - уникальные элементы
        List<String> unique = words.stream()
            .distinct()
            .collect(Collectors.toList());
        System.out.println("Уникальные слова: " + unique);
        
        // limit и skip
        List<String> limited = words.stream()
            .skip(1)
            .limit(3)
            .collect(Collectors.toList());
        System.out.println("Пропустить 1, взять 3: " + limited);
        
        // anyMatch, allMatch, noneMatch
        boolean hasLongWord = words.stream()
            .anyMatch(w -> w.length() > 5);
        System.out.println("Есть длинное слово (>5 символов): " + hasLongWord);
        
        boolean allShort = words.stream()
            .allMatch(w -> w.length() < 10);
        System.out.println("Все слова короткие (<10 символов): " + allShort);
        
        // findFirst, findAny
        Optional<String> first = words.stream()
            .filter(w -> w.startsWith("S"))
            .findFirst();
        first.ifPresent(f -> System.out.println("Первое слово на 'S': " + f));
        System.out.println();
    }

    // Вспомогательный класс для примеров
    static class Person {
        private String name;
        private int age;
        private String department;

        public Person(String name, int age, String department) {
            this.name = name;
            this.age = age;
            this.department = department;
        }

        public String getName() { return name; }
        public int getAge() { return age; }
        public String getDepartment() { return department; }

        @Override
        public String toString() {
            return name + "(" + age + ")";
        }
    }
}

