package lab10.app;

import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class LocalizedConsoleView {
    private static final String BUNDLE_BASE_NAME = "resources.location.messages";
    private final Scanner scanner;
    private ResourceBundle bundle;

    public LocalizedConsoleView(Scanner scanner, Locale initialLocale) {
        this.scanner = scanner;
        setLocale(initialLocale);
    }

    public void setLocale(Locale locale) {
        this.bundle = ResourceBundle.getBundle(BUNDLE_BASE_NAME, locale);
    }

    public void printMenu() {
        System.out.println("\n" + bundle.getString("menu.title"));
        System.out.println(bundle.getString("menu.encrypt"));
        System.out.println(bundle.getString("menu.decrypt"));
        System.out.println(bundle.getString("menu.language"));
        System.out.println(bundle.getString("menu.exit"));
    }

    public String prompt(String messageKey) {
        System.out.print(bundle.getString(messageKey));
        return scanner.nextLine();
    }

    public void printLocalizedMessage(String messageKey) {
        System.out.println(bundle.getString(messageKey));
    }

    public void printLocalizedError(String messageKey, String details) {
        System.out.println(bundle.getString(messageKey) + (details != null ? details : ""));
    }
}