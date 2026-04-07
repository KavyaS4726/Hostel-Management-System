package search;

import java.sql.*;
import java.util.Scanner;
import db.DBConnection;

public class SearchStudent {

    public void search(){

        Scanner sc = new Scanner(System.in);

        try{

            Connection con = DBConnection.getConnection();

            System.out.println("Enter Student ID:");
            int id = sc.nextInt();

            String sql="SELECT * FROM students WHERE id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,id);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                System.out.println(
                rs.getInt("id")+" "+
                rs.getString("name")+" "+
                rs.getString("course")+" "+
                rs.getString("phone"));

            }else {
             System.out.println("Student Not Found");
            }

        }catch(Exception e){
            System.out.println(e);
        }

    }
}
