package Lesson13;

public class Parent {
    static String name;
    static int age;

    Parent(String name, int age) {
        this.name = name;
        this.age = age;
    }

//    public boolean equals(String name, int age) {
//        if (this.name == Parent.name && Parent.age == this.age) {
//            return true;
//        } else {
//            return false;
//        }
//    }


    public boolean equals(Object o) {
        if (this == o) return true;        // тот же объект
        if (!(o instanceof Parent)) return false;
        Parent other = (Parent) o;

        return this.age == other.age &&
                this.name.equals(other.name);
    }

}
