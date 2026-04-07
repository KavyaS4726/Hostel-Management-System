package fee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
import db.DBConnection;

public class FeePayment {

    public void payFee(){

        Scanner sc = new Scanner(System.in);

        try{

            Connection con = DBConnection.getConnection();

            System.out.println("Student ID:");
            int studentId = sc.nextInt();

            // ✅ CHECK IF ALREADY PAID
            String checkSql = "SELECT * FROM fees WHERE student_id=? AND status='PAID'";
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setInt(1, studentId);

            ResultSet rs = checkPs.executeQuery();

            if(rs.next()){
                System.out.println("Fee already paid!");
                return;
            }

            System.out.println("Amount:");
            double amount = sc.nextDouble();

            System.out.println("Choose Payment Method:");
            System.out.println("1. Bank Account");
            System.out.println("2. UPI (GPay)");

            int method = sc.nextInt();

            boolean paymentSuccess = false;

            // 🔹 BANK PAYMENT
            if(method == 1){

                System.out.println("Enter Account Number:");
                String accNo = sc.next();

                // ✅ 11 digit check
                if(!accNo.matches("\\d{11}")){
                    System.out.println("Account number must be exactly 11 digits");
                    return;
                }

                System.out.println("Enter Password:");
                String pass = sc.next();

                if(pass.length() < 4){
                    System.out.println("Password must be at least 4 characters");
                    return;
                }

                paymentSuccess = true;
            }

            // 🔹 UPI PAYMENT
            else if(method == 2){

                System.out.println("Enter UPI ID:");
                String upi = sc.next();

                if(!upi.matches("[a-zA-Z0-9._]+@[a-zA-Z]+")){
                    System.out.println("Invalid UPI ID (example: kavya@okaxis)");
                    return;
                }

                System.out.println("Enter UPI PIN:");
                String pin = sc.next();

                if(!pin.matches("\\d{4}")){
                    System.out.println("UPI PIN must be 4 digits");
                    return;
                }

                paymentSuccess = true;
            }

            else{
                System.out.println("Invalid Payment Method");
                return;
            }

            // 🔥 SIMULATION
            System.out.println("Processing Payment...");
            Thread.sleep(2000);

            // ✅ SAVE TO DATABASE
            if(paymentSuccess){

                String sql = "INSERT INTO fees(student_id, amount, status) VALUES(?,?,?)";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, studentId);
                ps.setDouble(2, amount);
                ps.setString(3, "PAID");

                ps.executeUpdate();

                System.out.println("Payment Successful!");
            }

        } catch(Exception e){
            System.out.println(e);
        }
    }
}