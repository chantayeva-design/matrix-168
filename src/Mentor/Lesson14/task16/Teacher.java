package Mentor.Lesson14.task16;

public class Teacher {
    String name;
    String subject;
    int experienceYear;

    public Teacher(String name, String subject, int experienceYear) {
        this.name = name;
        this.subject = subject;
        this.experienceYear = experienceYear;
    }

    @Override
    public String toString() {
        return name + " - " + subject + " - " + experienceYear + " il";
    }
}
