package All.TasksForMe;

public abstract class PaymentMethod {
    double amount;
    double balance;

    abstract double pay(double amount);
}
