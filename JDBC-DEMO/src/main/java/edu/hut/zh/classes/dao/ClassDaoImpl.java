package edu.hut.zh.classes.dao;

import edu.hut.zh.Dao.BaseDao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import edu.hut.zh.entity.Class;

public class ClassDaoImpl extends BaseDao implements ClassDao {


    Scanner scanner = new Scanner(System.in);


    // 班级管理
    // 1. 查看所有班级信息
    @Override
    public List<Class> getClassAll() {
        List<Class> classList = new ArrayList<Class>();
        getConnection();
        String sql = "select * from class";
        try {

            resultSet = executeQuerySQL(sql, null);
            while (resultSet.next()) {
                Class c = new Class();
                c.setId(resultSet.getInt("id"));
                c.setName(resultSet.getString("name"));
                c.setMaster(resultSet.getString("master"));
                classList.add(c);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            closeAll();
        }
        return classList;
    }

    // 2. 查看指定编号班级信息
    @Override
    public Class getClassById(int id) {
        Class clazz = null;
        //连接数据库
        getConnection();
        //编写sql语句
        String sql = "select * from class where id = ?";
        try {
            resultSet = executeQuerySQL(sql, id);
            while (resultSet.next()) {
                clazz = new Class();
                clazz.setId(resultSet.getInt("id"));
                clazz.setName(resultSet.getString("name"));
                clazz.setMaster(resultSet.getString("master"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            closeAll();
        }
        return clazz;
    }

    // 3. 修改班级信息
    @Override
    public int updateClassById(Class clazz) {
        int[] count = {0};
        getConnection();
        String sql = "update class set name = ?, master = ? where id = ?";
        count[0] = executeUpdateSQL(sql, clazz.getName(), clazz.getMaster(), clazz.getId());
        closeAll();
        return count[0];
    }

    // 4. 添加班级信息
    @Override
    public int addClass(Class clazz) {
        int[] count = {0};
        getConnection();
        String sql = "insert into class (id, name, master) values (?, ?, ?)";
        try {


            count[0] = executeUpdateSQL(sql, clazz.getId(), clazz.getName(), clazz.getMaster());
            if (count[0] > 0) {
                System.out.println("成功添加了" + count[0] + "条数据");
            } else {
                System.out.println("添加失败");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            closeAll();
        }
        return count[0];
    }

    // 5. 删除班级信息
    @Override
    public int deleteClassById(int id) {
        int[] count = {0};
        getConnection();
        String sql = "delete from class where id = ?";
        try {

            count[0] = executeUpdateSQL(sql, id);
            if (count[0] > 0) {
                System.out.println("成功删除了" + count[0] + "条数据");
            } else {
                System.out.println("删除失败");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            closeAll();
        }
        return count[0];
    }


}
