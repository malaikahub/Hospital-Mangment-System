package com.hr.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class Employee_Infodao {
    public static void main(String[] args) throws ClassNotFoundException {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection conn = null;
        try {
            conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "hr", "oracle");
        } catch (SQLException e) {
            e.printStackTrace();
        }

        PreparedStatement ps = null;
        try {
            ps = conn.prepareStatement("insert into EMPLOYEE_INFO (NAME, AGE, PHONE_NUMBER , SALARY, EMAIL, CNIC) values (?, ?, ?, ?, ?, ?)");
            ps.setString(1, "sania");
            ps.setInt(2, 20);
            ps.setString(3, "0376543729");
            ps.setInt(4, 20000);
            ps.setString(5, "sania@gmail.com");
            ps.setString(6, "340109764019");
        } catch (SQLException e) {
            e.printStackTrace();
        }

        int i = 0;
        try {
            i = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        if (i > 0) {
            System.out.println("success");
        } else {
            System.out.println("fail");
        }

        // Close resources
        try {
            if (ps != null) ps.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

	public static List<String[]> getEmployeeData() {
		// TODO Auto-generated method stub
		return null;
	}
}
