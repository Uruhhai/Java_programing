package lab10.app;

import java.io.IOException;
import java.util.logging.ConsoleHandler;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class LoggerSetup {

    public static Logger configureLogger(String loggerName, String logFilePath) throws IOException {
        Logger logger = Logger.getLogger(loggerName);
        logger.setUseParentHandlers(false);
        // Логер приймає всі рівні, але обробники фільтрують їх по-різному
        logger.setLevel(Level.ALL);

        // 1. У консоль виводимо лише WARNING та SEVERE (попередження і помилки)
        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setLevel(Level.WARNING);
        consoleHandler.setFormatter(new SimpleFormatter());

        // 2. У текстовий файл пишемо INFO, WARNING, SEVERE (хід роботи + помилки),
        //    але повідомлення рівня FINE/FINEST не потраплять нікуди.
        FileHandler fileHandler = new FileHandler(logFilePath, true);
        fileHandler.setEncoding("UTF-8");
        fileHandler.setLevel(Level.INFO);
        fileHandler.setFormatter(new SimpleFormatter());

        logger.addHandler(consoleHandler);
        logger.addHandler(fileHandler);

        return logger;
    }
}