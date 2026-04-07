package complaint;

import java.sql.*;
import java.util.Scanner;
import db.DBConnection;

public class ComplaintDAO {

    public void addComplaint(){

        Scanner sc = new Scanner(System.in);

        try{

            Connection con = DBConnection.getConnection();

            System.out.println("Student ID:");
            int sid = sc.nextInt();
            sc.nextLine();

            System.out.println("Complaint:");
            String msg = sc.nextLine();

            String sql="INSERT INTO complaints(student_id,message) VALUES(?,?)";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,sid);
            ps.setString(2,msg);

            ps.executeUpdate();

            System.out.println("Complaint Added");

        }catch(Exception e){
            System.out.println(e);
        }

    }
}