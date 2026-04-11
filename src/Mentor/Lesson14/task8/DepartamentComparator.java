package Mentor.Lesson14.task8;

import java.util.Comparator;

public class DepartamentComparator implements Comparator<Employee> {
    @Override
    public int compare(Employee e1, Employee e2) {
        return e1.departament.compareTo(e2.departament);
    }


}
