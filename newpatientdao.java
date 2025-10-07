package com.hr.dao.logindao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.hr.bean.addpatient;

public class newpatientdao {
    private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String USERNAME = "hr";
    private static final String PASSWORD = "oracle";

    public static void insertPatient(addpatient patient) {
        String query = "INSERT INTO patient (id, name, cnumber, gender, disease,room, mdeposited,admitdate) VALUES (?, ?, ?, ?,?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, patient.getId());
            pstmt.setString(2, patient.getName());
            pstmt.setInt(3, patient.getCnumber());
            pstmt.setString(4, patient.getGender());
            pstmt.setString(5, patient.getDisease());
            pstmt.setInt(6, patient.getRoom());
            pstmt.setDouble(7, patient.getMdeposited());
            pstmt.setDate(8,patient.getAdmitdate());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (pstmt != null) {
                    pstmt.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }}