package Lesson28.ProuctTask.model;


//import Lesson20.Enumlar.ProductCategory;

import Lesson28.ProuctTask.Enumlar.ProductCategory;

public final class GiftCard extends Product {
     public double amount;

    public GiftCard(long id, String name, double basePrice, ProductCategory category, String sku, double amount, int stock) {
        super(id, name, basePrice, category, sku, stock);
        this.amount=amount;
    }

    @Override
    public String toString() {
        return "Product{" +
                "sku='" + sku + '\'' +
                ", name='" + getName() + '\'' +
                ", finalPrice=" + finalPrice() +
                ", category=" + category +
                ", stock=" + stock +
                '}';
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
