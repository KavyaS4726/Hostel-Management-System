package auth;

import java.util.Scanner;

public class Login {

    Scanner sc = new Scanner(System.in);

    public boolean adminLogin() {

        System.out.println("Admin Username:");
        String user = sc.nextLine();

        System.out.println("Admin Password:");
        String pass = sc.nextLine();

        return user.equals("admin") && pass.equals("1234");
    }

    public boolean studentLogin() {

        System.out.println("Student Username:");
        String user = sc.nextLine();

        System.out.println("Student Password:");
        String pass = sc.nextLine();

        return user.equals("student") && pass.equals("1234");
    }
}