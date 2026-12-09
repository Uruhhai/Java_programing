package lab10.app;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.logging.Level;
import java.util.logging.Logger;

public class FileCipherService {
    private final Logger logger;

    public FileCipherService(Logger logger) {
        this.logger = logger;
    }

    public void encryptFile(String inputPath, String outputPath, char key) throws IOException {
        logger.fine("Підготовка буферів для шифрування (рівень FINE — не потрапить у файл і консоль).");
        logger.info("Початок шифрування файлу: " + inputPath + " -> " + outputPath);

        try (BufferedReader reader = new BufferedReader(new FileReader(inputPath, StandardCharsets.UTF_8));
             CipherFilterWriter writer = new CipherFilterWriter(
                     new BufferedWriter(new FileWriter(outputPath, StandardCharsets.UTF_8)), key)) {

            char[] buffer = new char[1024];
            int charsRead;
            while ((charsRead = reader.read(buffer)) != -1) {
                writer.write(buffer, 0, charsRead);
            }
            logger.info("Шифрування файлу успішно завершено: " + outputPath);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Помилка вводу-виводу під час шифрування файлу: " + inputPath, e);
            throw e;
        }
    }

    public void decryptFile(String inputPath, String outputPath, char key) throws IOException {
        logger.fine("Підготовка буферів для розшифрування (рівень FINE — відфільтрується).");
        logger.info("Початок розшифрування файлу: " + inputPath + " -> " + outputPath);

        try (CipherFilterReader reader = new CipherFilterReader(
                new BufferedReader(new FileReader(inputPath, StandardCharsets.UTF_8)), key);
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath, StandardCharsets.UTF_8))) {

            char[] buffer = new char[1024];
            int charsRead;
            while ((charsRead = reader.read(buffer)) != -1) {
                writer.write(buffer, 0, charsRead);
            }
            logger.info("Розшифрування файлу успішно завершено: " + outputPath);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Помилка вводу-виводу під час розшифрування файлу: " + inputPath, e);
            throw e;
        }
    }
}