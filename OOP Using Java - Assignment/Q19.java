class Bank {
    private double balance;

    public Bank(double initialBalance) {
        this.balance = initialBalance;
    }

    public synchronized void deposit(String threadName, double amount) {
        System.out.printf("%s depositing %.2f...%n", threadName, amount);
        balance += amount;
        System.out.printf("%s completed deposit. Current balance: %.2f%n", threadName, balance);
    }

    public synchronized void withdraw(String threadName, double amount) {
        System.out.printf("%s attempting to withdraw %.2f...%n", threadName, amount);
        if (balance >= amount) {
            balance -= amount;
            System.out.printf("%s completed withdrawal. Current balance: %.2f%n", threadName, balance);
        } else {
            System.out.printf("%s failed: Insufficient balance (%.2f)%n", threadName, balance);
        }
    }

    public synchronized double getBalance() {
        return balance;
    }
}

public class Q19 {
    public static void main(String[] args) {
        Bank account = new Bank(5000.0);
        System.out.printf("Initial Balance: %.2f%n%n", account.getBalance());

        Thread t1 = new Thread(() -> {
            account.deposit("Deposit-Thread-1", 2000.0);
            account.withdraw("Deposit-Thread-1", 1000.0);
        });

        Thread t2 = new Thread(() -> {
            account.withdraw("Withdraw-Thread-2", 3000.0);
            account.deposit("Withdraw-Thread-2", 1500.0);
        });

        Thread t3 = new Thread(() -> {
            account.withdraw("Withdraw-Thread-3", 2500.0);
        });

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Thread interrupted: " + e.getMessage());
        }

        System.out.printf("%nFinal Consistent Balance: %.2f%n", account.getBalance());
    }
}
