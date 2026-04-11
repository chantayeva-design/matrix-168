package Lesson24.model;


import Lesson20.Enumlar.ProductCategory;

public final class GiftCard extends Product {
     public double amount;

    public GiftCard(long id, String name, double basePrice, ProductCategory category, String sku, double amount, int stock) {
        super(id, name, basePrice, category, sku, stock);
        this.amount=amount;
    }


    public double finalPrice(){
        return amount;
    }

    String label(){
        return  category.name() + amount + " AZN";
    }


    public String getType(){
        return "GiftCard";
    }

}
