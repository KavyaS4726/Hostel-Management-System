package allocation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
import db.DBConnection;

public class VacateRoom {

    public void vacate(){

        Scanner sc = new Scanner(System.in);

        try{

            Connection con = DBConnection.getConnection();

            System.out.println("Enter Student ID:");
            int studentId = sc.nextInt();

            // ✅ 1. Check if student has a room
            String checkSql = "SELECT room_id FROM allocations WHERE student_id=?";
            PreparedStatement ps1 = con.prepareStatement(checkSql);
            ps1.setInt(1, studentId);

            ResultSet rs = ps1.executeQuery();

            if(!rs.next()){
                System.out.println("❌ No room allocated for this student!");
                return;
            }

            int roomId = rs.getInt("room_id");

            // 🔢 Count BEFORE
            String countSql = "SELECT COUNT(*) FROM allocations WHERE room_id=?";
            PreparedStatement ps2 = con.prepareStatement(countSql);
            ps2.setInt(1, roomId);

            ResultSet rs2 = ps2.executeQuery();
            rs2.next();
            int before = rs2.getInt(1);

            // 🗑 2. Delete from allocations
            String delAlloc = "DELETE FROM allocations WHERE student_id=?";
            PreparedStatement ps3 = con.prepareStatement(delAlloc);
            ps3.setInt(1, studentId);
            ps3.executeUpdate();

            // 🗑 3. Delete from fees
            String delFee = "DELETE FROM fees WHERE student_id=?";
            PreparedStatement ps4 = con.prepareStatement(delFee);
            ps4.setInt(1, studentId);
            ps4.executeUpdate();

            // 🗑 4. Delete from complaints
            String delComp = "DELETE FROM complaints WHERE student_id=?";
            PreparedStatement ps5 = con.prepareStatement(delComp);
            ps5.setInt(1, studentId);
            ps5.executeUpdate();

            // 🗑 5. Delete from students
            String delStudent = "DELETE FROM students WHERE id=?";
            PreparedStatement ps6 = con.prepareStatement(delStudent);
            ps6.setInt(1, studentId);
            ps6.executeUpdate();

            // 🔢 Count AFTER
            PreparedStatement ps7 = con.prepareStatement(countSql);
            ps7.setInt(1, roomId);

            ResultSet rs3 = ps7.executeQuery();
            rs3.next();
            int after = rs3.getInt(1);

            int capacity = 4;
            int available = capacity - after;

            // ✅ OUTPUT
            System.out.println("\n✅ Student vacated and removed completely!");
            System.out.println("Room Number: " + roomId);
            System.out.println("Before: " + before + " students");
            System.out.println("Now: " + after + " students");
            System.out.println("Available Slots: " + available);

        } catch(Exception e){
            System.out.println(e);
        }
    }
}