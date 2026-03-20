package com.attendance.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.attendance.db.DBConnection;
import com.attendance.model.Student;

public class AttendanceDAO {
	public void markAttendance(Student s) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO attendance(name, date, status) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, s.getName());
            ps.setString(2, s.getDate());
            ps.setString(3, s.getStatus());

            ps.executeUpdate();
            System.out.println("Attendance Marked Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Attendance
    public void viewAttendance() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM attendance");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("date") + " | " +
                    rs.getString("status")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Calculate Attendance %
    public void calculatePercentage(String name) {
        try {
            Connection con = DBConnection.getConnection();

            String totalQuery = "SELECT COUNT(*) FROM attendance WHERE name=?";
            String presentQuery = "SELECT COUNT(*) FROM attendance WHERE name=? AND status='Present'";

            PreparedStatement ps1 = con.prepareStatement(totalQuery);
            ps1.setString(1, name);
            ResultSet rs1 = ps1.executeQuery();
            rs1.next();
            int total = rs1.getInt(1);

            PreparedStatement ps2 = con.prepareStatement(presentQuery);
            ps2.setString(1, name);
            ResultSet rs2 = ps2.executeQuery();
            rs2.next();
            int present = rs2.getInt(1);

            if (total > 0) {
                double percentage = (present * 100.0) / total;
                System.out.println("Attendance Percentage: " + percentage + "%");
            } else {
                System.out.println("No records found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
