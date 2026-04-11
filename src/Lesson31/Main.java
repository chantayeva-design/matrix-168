package Lesson31;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;


public class Main {

    static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    static final String USER = "postgres";
    static final String PASSWORD = "Roditeli95";

    public static void main(String[] args) throws Exception {

        Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1 - Siyahı");
            System.out.println("2 - ID üzrə tap");
            System.out.println("3 - Əlavə et");
            System.out.println("4 - Update");
            System.out.println("5 - Sil");
            System.out.println("0 - Çıxış");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    listStudents(conn);
                    break;

                case 2:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    findStudent(conn, id);
                    break;

                case 3:
                    sc.nextLine(); // очистка
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Score: ");
                    int score = sc.nextInt();

                    addStudent(conn, name, score);
                    break;

                case 4:
                    System.out.print("ID: ");
                    int upId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New name: ");
                    String newName = sc.nextLine();

                    System.out.print("New score: ");
                    int newScore = sc.nextInt();

                    updateStudent(conn, upId, newName, newScore);
                    break;

                case 5:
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















