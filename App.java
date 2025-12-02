public class App {
    public static void main(String[] args) throws InterruptedException {
        Bank olmaBank = new Bank();

        Thread th1 = new Thread(() -> {
            try {
                Thread.sleep(1000);
                olmaBank.transfer(0, 1, 1000);
            } catch (InterruptedException e) {
            }
        });
        th1.setDaemon(true);
        th1.start();

        Thread th2 = new Thread(() -> {
            try {
                Thread.sleep(1000);
                olmaBank.transfer(0, 1, 1000);
            } catch (InterruptedException e) {
            }
        });
        th2.setDaemon(true);
        th2.start();

        Thread th3 = new Thread(() -> {
            try {
                Thread.sleep(5000);
                olmaBank.transfer(3, 0, 1000);
            } catch (InterruptedException e) {
            }
        });
        th3.setDaemon(true);
        th3.start();

        Thread th4 = new Thread(() -> {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
            }
        });
        th4.setDaemon(true);
        th4.start();

        System.out.println(Thread.activeCount());

        Thread.sleep(7000);

        olmaBank.showAccounts();

        olmaBank.showBalance();

    }
}
