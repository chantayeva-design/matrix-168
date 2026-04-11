package Mentor.Lesson10;

public enum Meals {
    RED_MEAT(5), POULTRY(10), SEAFOOD(3);
    private final double weight;

    Meals(double weight) {
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }
}
