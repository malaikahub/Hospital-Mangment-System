package com.hr.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.hr.bean.Department;

public class Departmentdao {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "hr", "oracle");
	PreparedStatement ps=conn.prepareStatement("insert into DEPARTMENT values('cs','03325436789')");
	ResultSet rs=ps.executeQuery();
	if(rs()) {
		Department dept=new Department();
		dept.setDepartment(rs.getString("Department"));
		dept.setPhone_no(rs.getInt("phone_no"));
	}
	int i=ps.executeUpdate();
	if(i>0) {
		System.out.println("success");
	}
	else{
		
			System.out.println("fail");
		
	}
	}

	private static boolean rs() {
		// TODO Auto-generated method stub
		return false;
	}

}
