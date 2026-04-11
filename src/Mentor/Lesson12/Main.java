package Mentor.Lesson12;


import Mentor.Lesson12.Model.RegisterRequest;
import Mentor.Lesson12.Model.User;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import static Mentor.Lesson12.Customer.printMethodsAndParametrCount;
import static Mentor.Lesson12.Model.User.toJson;

public class

Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

//Customer customer = new Customer("kjkll", 30);
//       try {
//           Customer.printMethodsAndParametrCount(Customer.class);
//
//           Customer.printAnnotation(Customer.class);
//           System.out.println(customer.getClass().getName());
//
//
//           // invoke
//
//           Method testMethod = Customer.class.getMethod("test", String.class, int.class);
//           testMethod.invoke(customer, "Hello", 123);
//
//       } catch (Exception e) {
//           e.printStackTrace();

        //---------------------------------------------

//        User user = new User("Hllkm");
//        System.out.println(toJson(user));
////
//
//        //---------------------------
//
//        RegisterRequest request = new RegisterRequest();
//        request.username = null;
//        request.password = null;
//        try {
//            List<String> errors = RegisterRequest.validate(request);
//            System.out.println(errors);
//        } catch (IllegalAccessException e) {
//            System.out.println(e.getMessage());
//        }

        //-----------------------------

        List<User> users = List.of(
                new User("Elxan", 42),
                new User("Ali", 30)
        );

        ExcelTask ExcelWriter = null;
        ExcelTask.writeToExcel(users, "users.xlsx");
        ExcelTask.readExcel("data.xlsx");


    }

}


















































