package Lesson15;



public final class GiftCard extends Product {
     public double amount;

    GiftCard(long id, String name, double basePrice, String category, String sku, double amount) {
        super(id, name, basePrice, category, sku);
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
