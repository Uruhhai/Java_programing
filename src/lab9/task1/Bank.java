package lab9.task1;

import java.util.List;

public class Bank {

    public void transfer(Account from, Account to, int amount) {
        if (from == null || to == null) {
            throw new IllegalArgumentException("Рахунки не можуть бути null.");
        }
        if (amount <= 0 || from.getId() == to.getId()) {
            return;
        }

        // Упорядкування блокувань (Lock Ordering) за id рахунку унеможливлює deadlock
        Account firstLock = from.getId() < to.getId() ? from : to;
        Account secondLock = from.getId() < to.getId() ? to : from;

        synchronized (firstLock) {
            synchronized (secondLock) {
                if (from.getBalance() >= amount) {
                    from.withdraw(amount);
                    to.deposit(amount);
                }
            }
        }
    }

    public long calculateTotalBalance(List<Account> accounts) {
        long total = 0L;
        for (Account account : accounts) {
            synchronized (account) {
                total += account.getBalance();
            }
        }
        return total;
    }
}