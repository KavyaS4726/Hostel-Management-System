package student;

import java.util.Scanner;

import registration.StudentRegistration;
import student.ViewStudents;
import search.SearchStudent;
import fee.FeePayment;
import complaint.ComplaintDAO;

public class StudentMenu {

    Scanner sc = new Scanner(System.in);

    public void menu(){

        while(true){

            System.out.println("\nSTUDENT MENU");
            System.out.println("1 Register Student");
            System.out.println("2 View Students");
            System.out.println("3 Search Student");
            System.out.println("4 Pay Fee");
            System.out.println("5 Add Complaint");
            System.out.println("6 Exit");

            int ch = sc.nextInt();

            switch(ch){

                case 1:
                    new StudentRegistration().register();
                    break;

                case 2:
                    new ViewStudents().view();
                    break;

                case 3:
                    new SearchStudent().search();
                    break;

                case 4:
                    new FeePayment().payFee();
                    break;

                case 5:
                    new ComplaintDAO().addComplaint();
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}
