package lab8;

import java.util.concurrent.ExecutionException;

public class ParallelMonteCarloPi {

    private static final long DEFAULT_ITERATIONS = 1_000_000_000L;

    public static void main(String[] args) {
        ConsoleResultView view = new ConsoleResultView();

        if (args.length != 1) {
            view.printError("Необхідно передати рівно один аргумент — кількість потоків. "
                    + "Приклад: java lab8.ParallelMonteCarloPi 8");
            return;
        }

        try {
            int threads = Integer.parseInt(args[0].trim());
            if (threads < 1) {
                throw new IllegalArgumentException("Кількість потоків має бути додатним цілим числом (>= 1).");
            }

            MonteCarloPiCalculator calculator = new MonteCarloPiCalculator();
            MonteCarloPiCalculator.SimulationResult result =
                    calculator.calculate(threads, DEFAULT_ITERATIONS);

            view.printResult(result);
        } catch (NumberFormatException e) {
            view.printError("Аргумент кількості потоків має бути цілим числом, отримано: '" + args[0] + "'.");
        } catch (IllegalArgumentException e) {
            view.printError(e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            view.printError("Обчислення було перервано.");
        } catch (ExecutionException e) {
            view.printError("Помилка під час виконання потоку: " + e.getCause().getMessage());
        }
    }
}