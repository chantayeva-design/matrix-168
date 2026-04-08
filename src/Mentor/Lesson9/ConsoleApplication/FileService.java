package Mentor.Lesson9.ConsoleApplication;

import java.io.*;

public class FileService {
    public void saveUsers(User[] users) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("users.csv"))) {

            for (int i = 0; i < users.length; i++) {
                User u = users[i];

                String line = u.getId() + "," +
                        u.getName() + "," +
                        u.getSurname() + "," +
                        u.getAge() + "," +
                        u.getPhoneNumber();

                writer.write(line);
                writer.newLine();
            }

            System.out.println("Users successfully saved to file.");

        } catch (IOException e) {
            System.out.println("Error while saving users to file!");
        }
    }


    public User[] loadUsers() {

        User[] users = new User[10];
        int size = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader("users.csv"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                String name = parts[1];
                String surname = parts[2];
                int age = Integer.parseInt(parts[3]);
                String phone = parts[4];

                User user = new User(name, surname, age, phone);


                if (size == users.length) {
                    users = resize(users);
                }

                users[size] = user;
                size++;
            }

            System.out.println("Users successfully loaded from file.");

        } catch (IOException e) {
            System.out.println("File not found or error while reading!");
        }


        User[] result = new User[size];
        for (int i = 0; i < size; i++) {
            result[i] = users[i];
        }

        return result;
    }


    private User[] resize(User[] oldArray) {
        User[] newArray = new User[oldArray.length * 2];

        for (int i = 0; i < oldArray.length; i++) {
            newArray[i] = oldArray[i];
        }

        return newArray;
    }
}
