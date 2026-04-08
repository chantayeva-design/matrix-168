package Mentor.Lesson11;

public class DepositThread implements Runnable{
    private final BankAccount account;

    public DepositThread(BankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(1000);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
        account.withdraw();
        System.out.println(Thread.currentThread().getName() + "deposit metod" + account.getBalance());
    }

}
