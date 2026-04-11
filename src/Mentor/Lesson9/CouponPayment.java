package Mentor.Lesson9;

public class CouponPayment extends PaymentMethod {
    double kuponMebleghi;

    public CouponPayment(double kuponMebleghi) {
        this.kuponMebleghi = kuponMebleghi;
    }

    @Override
    public boolean pay(double amount) {
        if (kuponMebleghi >= amount) {
            kuponMebleghi -= amount;
            System.out.println(amount + " AZN kuponla ödənildi. Qalan kupon: " + kuponMebleghi);
            return true;
        } else {
            System.out.println("Kupon kifayət etmir");
            return false;
        }

    }
}
