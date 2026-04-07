import java.util.Scanner;
import auth.Login;
import admin.AdminMenu;
import student.StudentMenu;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Login login = new Login();

        System.out.println("1. Admin Login");
        System.out.println("2. Student Login");

        int choice = sc.nextInt();

        if (choice == 1) {

            if (login.adminLogin()) {
                new AdminMenu().menu();
            } else {
                System.out.println("Invalid Admin Credentials");
            }

        } else if (choice == 2) {

            if (login.studentLogin()) {
                new StudentMenu().menu();
            } else {
                System.out.println("Invalid Student Credentials");
            }

        } else {
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}