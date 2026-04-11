package Mentor.Lesson14.task14;

import java.util.Comparator;

public class CityNameComparator implements Comparator<City> {

    @Override
    public int compare(City c1, City c2) {
        return c1.name.compareTo(c2.name);
    }
}
