package report;

import java.sql.*;
import db.DBConnection;

public class ReportGenerator {

    public void report(){

        try{

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM students");

            System.out.println("STUDENT REPORT");

            while(rs.next()){

                System.out.println(
                rs.getInt("id")+" "+
                rs.getString("name")+" "+
                rs.getString("course"));

            }

        }catch(Exception e){
            System.out.println(e);
        }

    }
}