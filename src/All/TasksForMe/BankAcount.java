package All.TasksForMe;

public class BankAcount {
    private String userName;
    private double balance;

    BankAcount (String userName, double balance){
        this.userName=userName;
        this.balance=balance;
    }

    public String getUserName() {
        return userName;
    }

    public double getBalance() {
        return balance;
    }

    public void setUserName (String userName){
        this.userName=userName;
    }
    public void setBalance (double balance){
        if(balance<=0){
            throw new InvalidBalanceException("недостаточно денег");
        }
        this.balance=balance;
    }


    double deposit (double amount){
        if (amount<=0){
            throw new InvalidAmountException("invalid amout");
        }else{
            balance+=amount;
        }
        return balance;
    }

    double withdraw (double amount){
        if (amount<=0){
            throw  new InvalidAmountException("can not be 0 or < than 0");
        } else if (amount>balance) {
            throw new InvalidBalanceException("amount can not be > than balance");
        }else {
            return balance-=amount;
        }
    }


}
