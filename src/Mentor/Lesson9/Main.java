package Mentor.Lesson9;

public class
Main {
    public static void main(String[] args) {


        PaymentMethod[] payments = new PaymentMethod[3];

        payments[0] = new CreditCardPayment();
        payments[1] = new BalancePayment(100);
        payments[2] = new CouponPayment(50);

        for (PaymentMethod payment : payments) {
            payment.pay(40);
        }

    }
}















