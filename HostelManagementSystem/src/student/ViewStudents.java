package student;

import java.sql.*;
import db.DBConnection;

public class ViewStudents {

    public void view(){

        try{

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM students");

            while(rs.next()){

                System.out.println(
                rs.getInt("id")+" "+
                rs.getString("name")+" "+
                rs.getString("course")+" "+
                rs.getString("phone"));

            }

        }catch(Exception e){
            System.out.println(e);
        }

    }
}
