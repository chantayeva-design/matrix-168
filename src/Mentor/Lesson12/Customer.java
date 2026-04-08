package Mentor.Lesson12;

import Lesson23.Size;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class Customer {
    String name;
    int age;

     public Customer(String name, int age){
        this.name=name;
        this.age = age;
    }
@Size
    public String getName() {
        return name;
    }
    @Deprecated
public int getAge() {
        return age;
    }
    public void test(String a, int b) {
        System.out.println("Test method called: " + a + " " + b);
    }
    public String getMethod() throws IllegalAccessException, NoSuchMethodException {
        System.out.println(getName() +" " +getAge());
        return getName() + " " + getAge();
    }

    public static void printMethodsAndParametrCount (Class<?> clazz){
         Method [] methods = clazz.getDeclaredMethods();
         for (Method method:methods){
             System.out.println(method.getName()+"->"+method.getParameterCount());
         }
    }

    public static void printAnnotation(Class<?> clazz) {

        Method[] methods = clazz.getMethods();
        for (Method method : methods) {
            if (method.isAnnotationPresent(Deprecated.class)) {
                System.out.println(method.getName());
            }
        }
    }
    }




