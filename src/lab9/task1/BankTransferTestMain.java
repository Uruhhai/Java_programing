package lab9.task1;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

public class BankTransferTestMain {

    private static final int ACCOUNTS_COUNT = 100;
    private static final int TRANSFER_THREADS = 3000;
    private static final int MAX_INITIAL_BALANCE = 10_000;
    private static final int MAX_TRANSFER_AMOUNT = 1_000;

    public static void main(String[] args) throws InterruptedException {
        Bank bank = new Bank();
        List<Account> accounts = new ArrayList<>(ACCOUNTS_COUNT);

        for (int i = 0; i < ACCOUNTS_COUNT; i++) {
            int initialBalance = ThreadLocalRandom.current().nextInt(100, MAX_INITIAL_BALANCE + 1);
            accounts.add(new Account(i, initialBalance));
        }

        long initialTotal = bank.calculateTotalBalance(accounts);
        System.out.println("Кількість рахунків: " + ACCOUNTS_COUNT);
        System.out.println("Початкова сума грошей у банку: " + initialTotal);

        ExecutorService executor = Executors.newFixedThreadPool(TRANSFER_THREADS);
        CountDownLatch startGate = new CountDownLatch(1);
        CountDownLatch doneGate = new CountDownLatch(TRANSFER_THREADS);

        for (int i = 0; i < TRANSFER_THREADS; i++) {
            executor.submit(() -> {
                try {
                    // Усі потоки стартують одночасно для максимальної конкуренції
                    startGate.await();
                    ThreadLocalRandom random = ThreadLocalRandom.current();

                    int fromIdx = random.nextInt(ACCOUNTS_COUNT);
                    int toIdx = random.nextInt(ACCOUNTS_COUNT);
                    int amount = random.nextInt(1, MAX_TRANSFER_AMOUNT + 1);

                    bank.transfer(accounts.get(fromIdx), accounts.get(toIdx), amount);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    doneGate.countDown();
                }
            });
        }

        startGate.countDown();
        doneGate.await();
        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        long finalTotal = bank.calculateTotalBalance(accounts);
        boolean hasNegativeBalance = accounts.stream().anyMatch(acc -> acc.getBalance() < 0);

        System.out.println("Кінцева сума грошей у банку:   " + finalTotal);
        System.out.println("Суми збігаються: " + (initialTotal == finalTotal));
        System.out.println("Є рахунки з від'ємним балансом: " + hasNegativeBalance);
    }
}