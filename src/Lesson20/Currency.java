package Lesson20;

public enum Currency {
    AZN(1), USD(1.7), EUR(2);
    private final double rate;

    Currency(double rate) {
        this.rate=rate;
    }
    public double convert (Currency currency, double amount) {
        double toAzn = this.rate*amount;
        double result = toAzn/currency.rate;
        return result;
    }


}
