package Lesson17.model;


public final class GiftCard extends Product {
     public double amount;

    GiftCard(long id, String name, double basePrice, String category, String sku, double amount, int stock) {
        super(id, name, basePrice, category, sku, stock);
        this.amount=amount;
    }


    double finalPrice(){
        return amount;
    }
    String label(){
        return "GiftCard: " + amount + " AZN";
    }


    public String getType(){
        return "GiftCard";
    }

}
