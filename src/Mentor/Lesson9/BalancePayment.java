package Mentor.Lesson9;

public class BalancePayment extends PaymentMethod {
    double balance;

    public BalancePayment(double balance) {
        this.balance = balance;
    }

    @Override
    public boolean pay(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println(amount + " AZN balansdan ödənildi. Yeni balans: " + balance);
            return true;
        } else {
            System.out.println("Balans kifayət etmir");
            return false;
        }

    }
}
