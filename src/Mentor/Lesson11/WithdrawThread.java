package Mentor.Lesson11;

public class WithdrawThread implements Runnable{
    private final BankAccount account;

    public WithdrawThread(BankAccount account) {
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
        System.out.println(Thread.currentThread().getName() + "withdraw metod" + account.getBalance());
    }

}
