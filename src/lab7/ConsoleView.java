package lab7;

import java.util.Arrays;
import java.util.Scanner;

public class ConsoleView {
    private final Scanner scanner;

    public ConsoleView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void printMenu() {
        System.out.println("\n=== Лабораторна робота 7 (Simple Tasks — Lambda) ===");
        System.out.println("1. [Варіант 9] Знайти всі досконалі числа від 1 до N");
        System.out.println("2. [Варіант 1] Рядки, довжина яких менша/більша за середню");
        System.out.println("0. Вихід");
    }

    public int promptInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть коректне ціле число.");
            }
        }
    }

    public String promptString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public void printPerfectNumbersResult(int limit, int[] perfectNumbers) {
        System.out.println("Досконалі числа в діапазоні [1.." + limit + "]: "
                + Arrays.toString(perfectNumbers));
    }

    public void printStringsFilterResult(double avg, boolean less, String[] result) {
        String mode = less ? "менша" : "більша";
        System.out.printf("Середня довжина рядків: %.2f%n", avg);
        System.out.println("Рядки, довжина яких " + mode + " за середню: "
                + Arrays.toString(result));
    }

    public void printMessage(String message) {
        System.out.println(message);
    }
}