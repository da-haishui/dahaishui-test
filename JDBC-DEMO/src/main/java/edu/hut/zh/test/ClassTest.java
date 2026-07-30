package edu.hut.zh.test;

import edu.hut.zh.Dao.BaseDao;

import java.sql.SQLException;
import java.util.Scanner;

public class ClassTest extends BaseDao {
    Scanner scanner = new Scanner(System.in);

    public static void printAction() {
        System.out.println(
                "    // 1. 查看所有班级信息\n" +
                        "    // 2. 查看指定编号班级信息\n" +
                        "    // 3. 修改班级信息\n" +
                        "    // 4. 添加班级信息\n" +
                        "    // 5. 删除班级信息\n" +
                        "    // 6. 退出");
    }

    // 班级管理
    // 1. 查看所有班级信息
    public void getClassAll() {
        getConnection();
        String sql = "select * from class";
        try {
            preparedStatement = conn.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                System.out.println(resultSet.getInt("id") + "\t" + resultSet.getString("name") + "\t" + resultSet.getString("master"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            closeAll();
        }
    }

    // 2. 查看指定编号班级信息
    public void getClassById() {
        System.out.println("请输入要查找的班级ID");
        int id = Integer.parseInt(scanner.nextLine());
        //连接数据库
        getConnection();
        //编写sql语句
        String sql = "select * from class where id = ?";

        try {
            preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setObject(1, id);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                System.out.println(resultSet.getInt("id") + "\t" + resultSet.getString("name") + "\t" + resultSet.getString("master"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            closeAll();
        }

    }

    // 3. 修改班级信息
    public void updateClassById() {
        System.out.println("请输入要修改的班级编号：");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.println("请输入修改后的班级名称：");
        String name = scanner.nextLine();
        System.out.println("请输入修改后的班级班主任：");
        String master = scanner.nextLine();
        getConnection();
        String sql = "update class set name = ?, master = ? where id = ?";
        try {
            preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setObject(1, name);
            preparedStatement.setObject(2, master);
            preparedStatement.setObject(3, id);
            if (preparedStatement.executeUpdate() > 0) {
                System.out.println("修改成功");
            } else {
                System.out.println("修改失败");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            closeAll();
        }
    }

    // 4. 添加班级信息
    public void addClass() {
        System.out.println("请输入要添加的班级编号：");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.println("请输入添加的班级名称：");
        String name = scanner.nextLine();
        System.out.println("请输入添加的班级班主任：");
        String master = scanner.nextLine();
        int[] count = {0};
        getConnection();
        String sql = "insert into class (id, name, master) values (?, ?, ?)";
        try {
            preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setObject(1, id);
            preparedStatement.setObject(2, name);
            preparedStatement.setObject(3, master);
            count[0] = preparedStatement.executeUpdate();
            if (count[0] > 0) {
                System.out.println("成功添加了" + count[0] + "条数据");
            } else {
                System.out.println("添加失败");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            closeAll();
        }

    }

    // 5. 删除班级信息
    public int deleteClassById() {
        System.out.println("请输入要删除的班级编号：");
        int id = Integer.parseInt(scanner.nextLine());
        int[] count = {0};
        getConnection();
        String sql = "delete from class where id = ?";
        try {
            preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setObject(1, id);
            count[0] = preparedStatement.executeUpdate();
            if (count[0] > 0) {
                System.out.println("成功删除了" + count[0] + "条数据");
            } else {
                System.out.println("删除失败");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            closeAll();
        }
        return count[0];
    }

    public void classAction() {
        while (true) {
            printAction();
            System.out.println("请输入你的选择：");
            switch (scanner.nextLine()) {
                case "1":
                    getClassAll();
                    break;
                case "2":
                    getClassById();
                    break;
                case "3":
                    updateClassById();
                    break;
                case "4":
                    addClass();
                    break;
                case "5":
                    deleteClassById();
                    break;
                case "6":
                    return;
                default:
                    System.out.println("输入错误，请重新输入");
            }
        }
    }
    // 6. 退出


}
