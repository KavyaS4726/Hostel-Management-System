package admin;

import java.util.Scanner;

import registration.StudentRegistration;
import student.ViewStudents;
import allocation.RoomAllocation;
import fee.FeePayment;
import complaint.ComplaintDAO;
import search.SearchStudent;
import report.ReportGenerator;

public class AdminMenu {

    Scanner sc = new Scanner(System.in);

    public void menu(){

        while(true){

            System.out.println("\nHOSTEL MANAGEMENT SYSTEM");
            System.out.println("1 Register Student");
            System.out.println("2 View Students");
            System.out.println("3 Allocate Room");
            System.out.println("4 Vacate Room");
            System.out.println("5 Search Student");
           
            System.out.println("6 Student Report");
            System.out.println("7 Exit");

            int ch = sc.nextInt();

            switch(ch){

                case 1:
                    new StudentRegistration().register();
                    break;

                case 2:
                    new ViewStudents().view();
                    break;

                case 3:
                    new RoomAllocation().allocate();
                    break;
                case 4:
                    new allocation.VacateRoom().vacate();   
                    break;
                case 5:
                    new SearchStudent().search();
                    break;

                case 6:
                    new ReportGenerator().report();
                    break;

                case 7:
                    System.exit(0);

            }

        }
    }
}