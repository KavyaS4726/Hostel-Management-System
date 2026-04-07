package allocation;

import java.sql.*;
import java.util.Scanner;
import db.DBConnection;

public class RoomAllocation {

    public void allocate(){

        Scanner sc = new Scanner(System.in);

        try{

            Connection con = DBConnection.getConnection();

            System.out.println("Enter Student ID:");
            int sid = sc.nextInt();

            // ✅ 1. CHECK STUDENT EXISTS
            String checkStudent = "SELECT * FROM students WHERE id=?";
            PreparedStatement ps0 = con.prepareStatement(checkStudent);
            ps0.setInt(1, sid);

            ResultSet rs0 = ps0.executeQuery();

            if(!rs0.next()){
                System.out.println("❌ Student not found!");
                return;
            }

            // ✅ 2. CHECK IF ALREADY ALLOCATED
            String checkAlloc = "SELECT * FROM allocations WHERE student_id=?";
            PreparedStatement ps1 = con.prepareStatement(checkAlloc);
            ps1.setInt(1, sid);

            ResultSet rs1 = ps1.executeQuery();

            if(rs1.next()){
                System.out.println("❌ Student already has a room!");
                return;
            }

            int assignedRoom = -1;

            // 🔁 3. CHECK ROOMS 1–20
            for(int room = 1; room <= 20; room++){

                String countSql = "SELECT COUNT(*) FROM allocations WHERE room_id=?";
                PreparedStatement ps2 = con.prepareStatement(countSql);
                ps2.setInt(1, room);

                ResultSet rs2 = ps2.executeQuery();
                rs2.next();

                int count = rs2.getInt(1);

                if(count < 4){
                    assignedRoom = room;
                    System.out.println("Room " + room + " available ("
                            + count + "/4 occupied)");
                    break;
                }
            }

            // ✅ 4. ASSIGN ROOM
            if(assignedRoom != -1){

                String insertSql = "INSERT INTO allocations(student_id,room_id) VALUES(?,?)";
                PreparedStatement ps3 = con.prepareStatement(insertSql);

                ps3.setInt(1, sid);
                ps3.setInt(2, assignedRoom);

                ps3.executeUpdate();

                System.out.println("Room Allocated Successfully!");
                System.out.println("Room Number: " + assignedRoom);
                System.out.println("Available Slots: " + (4 - (getCount(con, assignedRoom))));

            } else {
                System.out.println("❌ No rooms available!");
            }

        } catch(Exception e){
            System.out.println(e);
        }
    }

    // 🔥 HELPER METHOD (clean code)
    private int getCount(Connection con, int roomId) throws Exception{

        String sql = "SELECT COUNT(*) FROM allocations WHERE room_id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, roomId);

        ResultSet rs = ps.executeQuery();
        rs.next();

        return rs.getInt(1);
    }
} 