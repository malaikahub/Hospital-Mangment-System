package com.hr.dao.logindao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class dischargepatientdao {
    public void deletePatientRecord(String patientId) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "hr", "oracle");
            PreparedStatement pstmt = conn.prepareStatement("DELETE FROM patient WHERE id = ?");
            pstmt.setString(1, patientId);
            pstmt.executeUpdate();
            conn.commit(); // Commit the changes
            System.out.println("Patient record deleted successfully!");
            pstmt.close();
            conn.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
