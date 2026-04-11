package Mentor.Lesson16;


import java.sql.*;
import java.util.Scanner;

import static Mentor.Lesson16.UserRepository.addUser;


public class Main {

    public static void main(String[] args) throws Exception {
        DBConfig.loadDriver();
        DBConfig.getConnection();

        Scanner sc = new Scanner(System.in);

        while (true) {


            System.out.println("1 - Əlavə et");
            System.out.println("2 - Update");
            System.out.println("3 - Sil");
            System.out.println("4 - Çıxış");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine(); // очистка
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Score: ");
                    int score = sc.nextInt();

                    addUser(name, su);
                    break;

                case 2:
                    System.out.print("ID: ");
                    int upId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New name: ");
                    String newName = sc.nextLine();

                    System.out.print("New score: ");
                    int newScore = sc.nextInt();

                    updateStudent(conn, upId, newName, newScore);
                    break;

                case 3:
                    System.out.print("ID: ");
                    int delId = sc.nextInt();
                    deleteStudent(conn, delId);
                    break;

                case 0:
                    return;
            }

        }
    }
    static void listStudents(Connection conn) throws Exception {
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM students");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                    rs.getInt("id") + " " +
                            rs.getString("name") + " " +
                            rs.getInt("score")
            );
        }
    }
    static void findStudent(Connection conn, int id) throws Exception {
        PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM students WHERE id = ?"
        );

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println(
                    rs.getInt("id") + " " +
                            rs.getString("name") + " " +
                            rs.getInt("score")
            );
        } else {
            System.out.println("Not found");
        }
    }
    static void addStudent(Connection conn, String name, int score) throws Exception {
        PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO students(name, score) VALUES(?, ?)"
        );

        ps.setString(1, name);
        ps.setInt(2, score);

        ps.executeUpdate();
        System.out.println("Added");
    }
    static void updateStudent(Connection conn, int id, String name, int score) throws Exception {
        PreparedStatement ps = conn.prepareStatement(
                "UPDATE students SET name = ?, score = ? WHERE id = ?"
        );

        ps.setString(1, name);
        ps.setInt(2, score);
        ps.setInt(3, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Updated");
        } else {
            System.out.println("Not found");
        }
    }
    static void deleteStudent(Connection conn, int id) throws Exception {
        PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM students WHERE id = ?"
        );

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Deleted");
        } else {
            System.out.println("Not found");
        }
    }
}















