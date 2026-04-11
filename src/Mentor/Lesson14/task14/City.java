package Mentor.Lesson14.task14;

public class City implements Comparable<City> {

    String name;
    int population;

    public City(String name, int population) {
        this.name = name;
        this.population = population;
    }

    @Override
    public int compareTo(City other) {
        return Integer.compare(this.population, other.population);
    }

    @Override
    public String toString() {
        return name + " " + population;
    }
}
