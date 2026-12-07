package lab8;

import java.util.Locale;

public class ConsoleResultView {

    public void printResult(MonteCarloPiCalculator.SimulationResult result) {
        // Locale.US гарантує крапку в числах з плаваючою комою та кому як роздільник тисяч (1,000,000,000)
        System.out.printf(Locale.US, "PI is %.5f%n", result.pi());
        System.out.printf(Locale.US, "THREADS %d%n", result.threads());
        System.out.printf(Locale.US, "ITERATIONS %,d%n", result.iterations());
        System.out.printf(Locale.US, "TIME %.2fms%n", result.elapsedMillis());
    }

    public void printError(String message) {
        System.err.println("Помилка: " + message);
    }
}