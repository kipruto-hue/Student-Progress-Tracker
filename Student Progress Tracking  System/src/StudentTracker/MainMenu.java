/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StudentTracker;

/**
 *
 * @author DannyDen
 */
import java.util.Scanner;

public class MainMenu {
    
 public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===== Student Process Tracker Login =====");
        System.out.print("Username: ");
        String username = input.nextLine();
        System.out.print("Password: ");
        String password = input.nextLine();

        boolean isLoggedIn = Login.loginUser(username, password);
        if (isLoggedIn) {
            System.out.println("Login successful!");
            // show menu
            showMenu();
       // inside showMenu()
Scanner input = new Scanner(System.in);
int choice = input.nextInt();
input.nextLine(); // consume newline

if (choice == 1) {
    System.out.print("Course Title: ");
    String title = input.nextLine();
    System.out.print("Platform: ");
    String platform = input.nextLine();
    System.out.print("Completion Marks: ");
    int marks = input.nextInt();

                Course Course = new Course(title, platform, marks);
    Connection conn = DatabaseConnection.connect();
    try {
        PreparedStatement ps = conn.prepareStatement("INSERT INTO courses (title, platform, completion_marks) VALUES (?, ?, ?)");
        ps.setString(1, title);
        ps.setString(2, platform);
        ps.setInt(3, marks);
        ps.executeUpdate();
        System.out.println("Course added successfully!");
    } catch (SQLException e) {
        e.printStackTrace();
    }

    private static void showMenu() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}

