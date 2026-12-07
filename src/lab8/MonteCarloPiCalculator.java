package lab8;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadLocalRandom;

public class MonteCarloPiCalculator {

    public record SimulationResult(double pi, int threads, long iterations, double elapsedMillis) {
    }

    public SimulationResult calculate(int threadCount, long totalIterations)
            throws InterruptedException, ExecutionException {
        if (threadCount < 1) {
            throw new IllegalArgumentException("Кількість потоків має бути >= 1.");
        }
        if (totalIterations < 1) {
            throw new IllegalArgumentException("Кількість ітерацій має бути >= 1.");
        }

        long baseIterationsPerThread = totalIterations / threadCount;
        long remainder = totalIterations % threadCount;

        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        List<Callable<Long>> tasks = new ArrayList<>(threadCount);

        for (int i = 0; i < threadCount; i++) {
            final long iterationsForThisWorker = baseIterationsPerThread + (i < remainder ? 1 : 0);
            tasks.add(() -> countPointsInsideCircle(iterationsForThisWorker));
        }

        long startTimeNanos = System.nanoTime();
        try {
            List<Future<Long>> futures = executor.invokeAll(tasks);

            long totalInsideCircle = 0L;
            for (Future<Long> future : futures) {
                totalInsideCircle += future.get();
            }

            long elapsedNanos = System.nanoTime() - startTimeNanos;
            double elapsedMillis = elapsedNanos / 1_000_000.0;
            double piEstimate = 4.0 * totalInsideCircle / totalIterations;

            return new SimulationResult(piEstimate, threadCount, totalIterations, elapsedMillis);
        } finally {
            executor.shutdown();
        }
    }

    private long countPointsInsideCircle(long iterations) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        long insideCircle = 0L;

        for (long i = 0; i < iterations; i++) {
            double x = random.nextDouble();
            double y = random.nextDouble();
            // Квадрат відстані до (0, 0): x^2 + y^2 <= 1^2 (без зайвого Math.sqrt)
            if (x * x + y * y <= 1.0) {
                insideCircle++;
            }
        }
        return insideCircle;
    }
}