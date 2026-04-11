package Lesson28.ProuctTask.model;

import Lesson28.ProuctTask.Enumlar.ProductCategory;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

//Filter
public class StreamTasks {
    public List<Product> inStockProducts(List<Product> products) {
        return products.stream()
                .filter(p -> p.getStock() > 0)
                .toList();
    }
    public List<ProductCategory> uniqueCategories(List<Product> products) {
        return products.stream()
                .map(Product::getCategory)
                .distinct()
                .toList();
    }
//Sorted
    public List<Product> topNExpensive(List<Product> products, int n) {
        return products.stream()
                .sorted((a, b) -> Double.compare(b.finalPrice(), a.finalPrice()))
                .limit(n)
                .toList();
    }
//GroupingBy
    public Map<ProductCategory, List<Product>> groupByCategory(List<Product> products) {
        return products.stream()
                .collect(Collectors.groupingBy(Product::getCategory));
    }
//PartitioningBy
    public Map<Boolean, List<Product>> partitionByExpensive(List<Product> products) {
        return products.stream()
                .collect(Collectors.partitioningBy(p -> p.finalPrice() > 200));
    }
    //Reduce
    public double totalFinalPrice(List<Product> products) {
        return products.stream()
                .map(Product::finalPrice)
                .reduce(0.0, Double::sum);
    }
    //OptionalMax
    public Optional<Product> maxPriced(List<Product> products) {
        return products.stream()
                .max(Comparator.comparing(Product::finalPrice));
    }
}
