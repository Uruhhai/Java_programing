package lab7;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            LambdaTasksService service = new LambdaTasksService();
            ConsoleView view = new ConsoleView(scanner);

            boolean running = true;
            while (running) {
                view.printMenu();
                int choice = view.promptInt("Оберіть пункт меню: ");

                try {
                    switch (choice) {
                        case 1 -> handleTask9(service, view);
                        case 2 -> handleTask1(service, view);
                        case 0 -> {
                            running = false;
                            view.printMessage("Роботу завершено.");
                        }
                        default -> view.printMessage("Невідомий пункт меню. Спробуйте ще раз.");
                    }
                } catch (IllegalArgumentException e) {
                    view.printMessage("Помилка вхідних даних: " + e.getMessage());
                }
            }
        }
    }

    private static void handleTask9(LambdaTasksService service, ConsoleView view) {
        int n = view.promptInt("Введіть верхню межу N (наприклад, 10000): ");
        int[] result = service.findPerfectNumbers(n);
        view.printPerfectNumbersResult(n, result);
    }

    private static void handleTask1(LambdaTasksService service, ConsoleView view) {
        int count = view.promptInt("Введіть кількість рядків: ");
        if (count <= 0) {
            throw new IllegalArgumentException("Кількість рядків має бути > 0.");
        }

        String[] lines = new String[count];
        for (int i = 0; i < count; i++) {
            lines[i] = view.promptString("Рядок [" + (i + 1) + "]: ");
        }

        int mode = view.promptInt("Фільтр (1 — менша за середню, 2 — більша за середню): ");
        if (mode != 1 && mode != 2) {
            throw new IllegalArgumentException("Оберіть 1 або 2.");
        }

        boolean strictlyLess = (mode == 1);
        double avg = service.calculateAverageLength(lines);
        String[] filtered = service.filterStringsByAverageLength(lines, strictlyLess);
        view.printStringsFilterResult(avg, strictlyLess, filtered);
    }
}