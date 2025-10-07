package com.hr.dao;


	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.PreparedStatement;
	import java.sql.SQLException;
	import java.util.List;

	public class Roomdao {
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
	            ps = conn.prepareStatement("insert into ROOM( ROOM_NO, Availability , price, Bed_Type) values (?, ?, ?, ?)");
	            
	            ps.setInt(1, 25);
	            ps.setString(2, "available");
	            ps.setInt(3, 50000);
	            ps.setString(4, "Bed3");
	            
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



