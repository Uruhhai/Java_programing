package lab10.reflection;

import java.util.Scanner;

public class ReflectionStringMain {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            // 1. Рядок, ініціалізований як строковий літерал
            String literalString = "Початковий літерал";

            // 2. Рядок, введений з клавіатури
            System.out.print("Введіть початковий рядок з клавіатури: ");
            String keyboardString = scanner.nextLine();

            System.out.print("Введіть нове значення для заміни: ");
            String replacement = scanner.nextLine();

            System.out.println("\n--- ДО ЗМІНИ ЧЕРЕЗ РЕФЛЕКСІЮ ---");
            System.out.println("Літерал:          \"" + literalString + "\"");
            System.out.println("З клавіатури:     \"" + keyboardString + "\"");

            StringReflectionModifier.mutateString(literalString, replacement);
            StringReflectionModifier.mutateString(keyboardString, replacement);

            System.out.println("\n--- ПІСЛЯ ЗМІНИ ЧЕРЕЗ РЕФЛЕКСІЮ ---");
            System.out.println("Літерал:          \"" + literalString + "\"");
            System.out.println("З клавіатури:     \"" + keyboardString + "\"");

            // Демонстрація побічного ефекту String Pool для літералів:
            System.out.println("Перевірка літералу в String Pool: \"" + "Початковий літерал" + "\"");

        } catch (ReflectiveOperationException e) {
            System.err.println("Помилка доступу через рефлексію: " + e.getMessage());
            System.err.println("Підказка для Java 17+: додайте VM option: --add-opens java.base/java.lang=ALL-UNNAMED");
        }
    }
}