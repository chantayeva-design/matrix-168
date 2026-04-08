package Lesson28;

public class Customer implements Comparable<Customer>{
    private String name;
    private int age;

    public Customer(String name, int age) {
        this.name = name;
        this.age = age;
    }


    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }


    @Override
    public String toString() {
        return name + " (" + age + ")";
    }


    public int compareTo(Customer o) {
//        if(this.name!=0) {
//            return this.name.compareTo(o.name);


//        if (this.age>o.age) {
//            return 1;
//        } else if (this.age<o.age) {
//            return -1;
//        }else {
//            return 0;
//        }
        int result = this.name.compareTo(o.name);

        if (result != 0) {
            return result;
        }

        return Integer.compare(this.age, o.age);

    }


}
