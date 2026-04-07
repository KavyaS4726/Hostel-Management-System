package registration;

import java.sql.*;
import java.util.Scanner;
import db.DBConnection;

public class StudentRegistration {

    public void register(){

        Scanner sc = new Scanner(System.in);

        try{

            Connection con = DBConnection.getConnection();

            System.out.println("Name:");
            String name = sc.nextLine();

            //Name validation
            if (!name.matches("[a-zA-Z]+")) {
                System.out.println("❌ Invalid Name! Only letters allowed.");
                return;
            }

            System.out.println("Course:");
            String course = sc.nextLine();

            System.out.println("Phone:");
            String phone = sc.nextLine();

            //Phone validation
            if (!phone.matches("\\d{10}")) {
                System.out.println("❌ Invalid Phone! Must be exactly 10 digits.");
                return;
            }

            //Duplicate phone check
            String checkSql = "SELECT * FROM students WHERE phone=?";
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setString(1, phone);

            ResultSet rs = checkPs.executeQuery();

            if(rs.next()){
                System.out.println("❌ Phone already exists!");
                return;
            }

            //Insert into DB
            String sql="INSERT INTO students(name,course,phone) VALUES(?,?,?)";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,name);
            ps.setString(2,course);
            ps.setString(3,phone);

            ps.executeUpdate();

            System.out.println("Student Registered");

        }catch(Exception e){
            System.out.println(e);
        }

    }
}