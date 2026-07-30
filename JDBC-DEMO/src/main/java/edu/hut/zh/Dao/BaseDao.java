package edu.hut.zh.Dao;

import java.sql.*;

public class BaseDao {
    public PreparedStatement preparedStatement = null;
    public ResultSet resultSet = null;
    public Connection conn = null;

    public void closeAll() {
        try {
            if (resultSet != null) {
                resultSet.close();
            }
            if (preparedStatement != null) {
                preparedStatement.close();
            }
            if (conn != null) {
                conn.close();
            }


        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    //    连接数据库
    public void getConnection() {
//        Class.forName("com.mysql.cj.jdbc.Driver");

        try {
            String url = "jdbc:mysql://localhost:3306/school?useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true&useSSL=false";
            conn = DriverManager.getConnection(url, "root", "123456");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public ResultSet executeQuerySQL(String sql, Object... objects) {

        try {
            preparedStatement = conn.prepareStatement(sql);
            if (objects != null) {
                for (int i = 0; i < objects.length; i++) {
                    preparedStatement.setObject(i + 1, objects[i]);
                }
            }
            resultSet = preparedStatement.executeQuery();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return resultSet;
    }

    public int executeUpdateSQL(String sql, Object... objects) {
        int result = 0;
        try {
            preparedStatement = conn.prepareStatement(sql);
            if (objects != null) {
                for (int i = 0; i < objects.length; i++) {
                    preparedStatement.setObject(i + 1, objects[i]);
                }
            }
            result = preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

}
