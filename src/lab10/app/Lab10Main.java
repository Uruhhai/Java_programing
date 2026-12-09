package lab10.app;

import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;
import java.util.logging.Logger;

public class Lab10Main {

    public static void main(String[] args) {
        Logger logger;
        try {
            logger = LoggerSetup.configureLogger("lab10.app", "lab10_execution.log");
        } catch (IOException e) {
            System.err.println("Не вдалося ініціалізувати файл логів: " + e.getMessage());
            return;
        }

        logger.info("Запуск програми Lab10Main.");

        try (Scanner scanner = new Scanner(System.in)) {
            LocalizedConsoleView view = new LocalizedConsoleView(scanner, Locale.forLanguageTag("uk"));
            FileCipherService service = new FileCipherService(logger);

            boolean running = true;
            while (running) {
                view.printMenu();
                String choice = view.prompt("prompt.choice").trim();

                switch (choice) {
                    case "1" -> processFile(service, view, logger, true);
                    case "2" -> processFile(service, view, logger, false);
                    case "3" -> changeLanguage(view, logger);
                    case "0" -> {
                        running = false;
                        view.printLocalizedMessage("msg.exit");
                        logger.info("Користувач завершив роботу програми.");
                    }
                    default -> {
                        view.printLocalizedMessage("err.invalidMenu");
                        logger.warning("Користувач ввів невірний пункт меню: " + choice);
                    }
                }
            }
        }
    }

    private static void processFile(FileCipherService service, LocalizedConsoleView view,
                                    Logger logger, boolean encrypt) {
        String inputPath = view.prompt("prompt.inputFile").trim();
        String outputPath = view.prompt("prompt.outputFile").trim();
        String keyInput = view.prompt("prompt.keyChar");

        if (keyInput.isEmpty()) {
            view.printLocalizedMessage("err.emptyKey");
            logger.warning("Спроба виконати операцію з порожнім ключем.");
            return;
        }

        char key = keyInput.charAt(0);
        try {
            if (encrypt) {
                service.encryptFile(inputPath, outputPath, key);
                view.printLocalizedMessage("msg.encryptSuccess");
            } else {
                service.decryptFile(inputPath, outputPath, key);
                view.printLocalizedMessage("msg.decryptSuccess");
            }
        } catch (IOException e) {
            view.printLocalizedError("err.io", e.getMessage());
        }
    }

    private static void changeLanguage(LocalizedConsoleView view, Logger logger) {
        String langChoice = view.prompt("prompt.language").trim();
        if ("1".equals(langChoice)) {
            view.setLocale(Locale.forLanguageTag("uk"));
            view.printLocalizedMessage("msg.languageChanged");
            logger.info("Мову інтерфейсу змінено на українську (uk).");
        } else if ("2".equals(langChoice)) {
            view.setLocale(Locale.ENGLISH);
            view.printLocalizedMessage("msg.languageChanged");
            logger.info("Interface language changed to English (en).");
        } else {
            view.printLocalizedMessage("err.invalidMenu");
            logger.warning("Невірний вибір мови: " + langChoice);
        }
    }
}