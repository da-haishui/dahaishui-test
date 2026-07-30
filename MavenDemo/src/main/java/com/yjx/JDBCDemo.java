package com.yjx;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCDemo {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/jdbc_demo?useSSL=false&serverTimezone=UTC";
        String username = "root";
        String password = "123456";

//        Connection conn = null;
//        Statement stmt = null;
//        ResultSet rs = null;
        String sql = "select * from user";
        try (
                Connection conn = DriverManager.getConnection(url, username, password);
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql);
        ) {
            System.out.println(rs);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
