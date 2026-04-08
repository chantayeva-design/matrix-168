package Mentor.Lesson16;

import java.sql.Connection;
import java.sql.PreparedStatement;



public class UserRepository {
//    String name;
//    static String surname;
//    int age;
//    String city;

    static void addUser(Connection conn, String name, String surname, int age, String city) throws Exception {

        PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO users (name, surname, age, city) VALUES(?, ?, ?, ?)"
        );

        ps.setString(1, name);
        ps.setString(2, surname);
        ps.setInt(3, age);
        ps.setString(4, city);

        ps.executeUpdate();
        System.out.println("Added");

    }
}