package Mentor.Lesson9.ConsoleApplication;

import Mentor.Lesson9.BalancePayment;
import Mentor.Lesson9.CouponPayment;
import Mentor.Lesson9.CreditCardPayment;
import Mentor.Lesson9.PaymentMethod;

import java.util.Random;
import java.util.Scanner;

public class

Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        UserService userService = new UserService();
        FileService fileService = new FileService();

        boolean running = true;

        while (running) {
            System.out.println("\n MENU ");
            System.out.println("1. Register new user");
            System.out.println("2. List users (from memory)");
            System.out.println("3. Save users to file");
            System.out.println("4. Load users from file");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    registerUser(scanner, userService);
                    break;
                case "2":
                    listUsers(userService);
                    break;
                case "3":
                    fileService.saveUsers(userService.getAll());
                    break;
                case "4":
                    User[] loaded = fileService.loadUsers();
                    for (User u : loaded) {
                        userService.register(u);
                    }
                    break;
                case "5":
                    running = false;
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid option. Try again!");
            }
        }

        scanner.close();
    }

    private static void registerUser(Scanner scanner, UserService userService) {
        boolean valid = false;
        String name = "", surname = "", phone = "";
        int age = 0;

        while (!valid) {
            try {
                System.out.print("Enter name: ");
                name = scanner.nextLine();
                if (name.isEmpty()) throw new IllegalArgumentException("Name cannot be empty");

                System.out.print("Enter surname: ");
                surname = scanner.nextLine();
                if (surname.isEmpty()) throw new IllegalArgumentException("Surname cannot be empty");

                System.out.print("Enter age: ");
                age = Integer.parseInt(scanner.nextLine());
                if (age < 1 || age > 120) throw new IllegalArgumentException("Age must be 1-120");

                System.out.print("Enter phone number: ");
                phone = scanner.nextLine();
                if (phone.isEmpty()) throw new IllegalArgumentException("Phone cannot be empty");

                valid = true;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        User user = new User(name, surname, age, phone);
        userService.register(user);
        System.out.println("User registered successfully!");
    }

    private static void listUsers(UserService userService) {
        if (userService.isEmpty()) {
            System.out.println("No users registered yet.");
            return;
        }

        System.out.println("\nID | Name | Surname | Age | Phone");
        System.out.println("------------------------------------");
        for (User u : userService.getAll()) {
            System.out.println(u.getId() + " | " + u.getName() + " | " +
                    u.getSurname() + " | " + u.getAge() + " | " + u.getPhoneNumber());
        }
}
}















