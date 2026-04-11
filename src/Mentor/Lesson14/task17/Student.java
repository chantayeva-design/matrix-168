package Mentor.Lesson14.task17;

public class Student {
    String name;
    int age;
    double grade;

    public Student(String name, int age, double grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Ad: " + name + ", Yaş: " + age + ", Qiymət: " + grade;
    }
}
