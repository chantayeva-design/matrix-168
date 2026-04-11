package Mentor.Lesson11;

public class BankAccount {
    int balance = 1000;


    public void withdraw() {
        balance = balance - 300;
    }

    public void deposit() {
        balance = balance + 500;
    }

    public int getBalance() {
        return balance;
    }
}
