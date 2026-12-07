package lab7;

import java.util.Arrays;
import java.util.Objects;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.stream.IntStream;

public class LambdaTasksService {

    /**
     * Варіант 9: Знайти всі досконалі числа в діапазоні від 1 до maxLimit (включно).
     * Досконале число дорівнює сумі всіх своїх власних дільників (крім самого себе).
     */
    public int[] findPerfectNumbers(int maxLimit) {
        if (maxLimit < 1) {
            throw new IllegalArgumentException("Верхня межа діапазону має бути >= 1.");
        }

        // Лямбда-предикат для перевірки, чи є число досконалим
        IntPredicate isPerfect = number -> {
            if (number < 2) {
                return false;
            }
            int divisorsSum = IntStream.rangeClosed(1, number / 2)
                    .filter(divisor -> number % divisor == 0)
                    .sum();
            return divisorsSum == number;
        };

        return IntStream.rangeClosed(1, maxLimit)
                .filter(isPerfect)
                .toArray();
    }

    /**
     * Варіант 1 (резервний, якщо 0 в номері 30 трактується як 1):
     * Визначити рядки, довжина яких менша або більша за середню.
     *
     * @param lines       вхідний масив рядків
     * @param strictlyLess true — довжина менша за середню; false — більша за середню
     */
    public String[] filterStringsByAverageLength(String[] lines, boolean strictlyLess) {
        if (lines == null) {
            throw new IllegalArgumentException("Масив рядків не може бути null.");
        }

        double averageLength = Arrays.stream(lines)
                .filter(Objects::nonNull)
                .mapToInt(String::length)
                .average()
                .orElse(0.0);

        Predicate<String> lengthCondition = strictlyLess
                ? s -> s.length() < averageLength
                : s -> s.length() > averageLength;

        return Arrays.stream(lines)
                .filter(Objects::nonNull)
                .filter(lengthCondition)
                .toArray(String[]::new);
    }

    public double calculateAverageLength(String[] lines) {
        if (lines == null) {
            return 0.0;
        }
        return Arrays.stream(lines)
                .filter(Objects::nonNull)
                .mapToInt(String::length)
                .average()
                .orElse(0.0);
    }
}