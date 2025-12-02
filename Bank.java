import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Bank {

    private Lock lock = new ReentrantLock(true);

    private Condition condition = lock.newCondition();

    private double[] accounts = new double[6];

    public Bank() {
        for (int i = 0; i < accounts.length; i++) {
            this.accounts[i] = 1000;
        }
    }

    public void transfer(int from, int to, double amount) {

        try {
            lock.lock();

            while (amount > accounts[from])
                condition.await();

            accounts[from] = accounts[from] - amount;

            accounts[to] = accounts[to] + amount;

            System.out.println("Successfully transferred! from account: " + from + ", to: " + to + ", " + amount + " $");
            showBalance();

            condition.signalAll();

            // exception
//            System.out.println(accounts[101]);

        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }

    }

    public void showBalance() {
        double sum = 0;
        for (double account : accounts) {
            sum += account;
        }
        System.out.println("Bank balance: " + sum);
    }

    public void showAccounts() {
        for (double account : accounts) {
            System.out.println(account);
        }
    }
}
