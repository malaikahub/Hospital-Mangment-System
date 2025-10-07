package com.hr.dao.logindao;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.hr.util.DBUtil;

public class logindao {
    public static void insert_login(String username, String password) throws Exception {
        String sql = "INSERT INTO login(username, password) VALUES (?, ?)";
        Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, username);
        ps.setString(2, password);
        ps.executeUpdate();
        conn.commit();
        ps.close();
        conn.close();
    }
}