package All.TasksForMe;

public class Person {
    private String name;
    private int age;


    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("❗ возраст не может быть отрицательным");
        }
        this.age = age;
    }


    Person(String name, int age) {
        this.name = name;
        setAge(age);
    }

    void sayHello() {
        System.out.println("Hello, my name is " + name + ", I am " + age + " years old");
    }
}
