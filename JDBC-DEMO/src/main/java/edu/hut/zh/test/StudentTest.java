package edu.hut.zh.test;

import edu.hut.zh.Dao.BaseDao;
import edu.hut.zh.entity.Student;

import java.sql.Date;
import java.sql.DriverManager;
import java.util.ArrayList;
import java.util.List;

public class StudentTest extends BaseDao {

    private static StudentTest student_test = new StudentTest();


    public static void main(String[] args) {
        //通过id查找用户
        Student student1 = student_test.selectByid(1);
        System.out.println(student1);
        //查找全部用户
        List<Student> studentList = student_test.selectAll();
        for (Student student : studentList) {
            System.out.println(student);
        }
        //更新用户
        int updateById = student_test.updateById(1, "zhangsan", 18, "M", new Date(2000 - 1 - 1), "zhangsan@gmail.com", 1, 99.5);
        System.out.println("成功修改了" + updateById + "条记录");
        //删除用户

        System.out.println("成功删除了" + student_test.deleteById(1) + "条记录");
        System.out.println("成功添加了" + student_test.addStudent(student1) + "条记录");

    }

    public Student selectByid(int id) {
        Student student = new Student();
        try {
            //启动驱动
            getConnection();
//            statement = coon.createStatement();
            String sql = "SELECT id,name,age,gender,birthday,email,class_id,score FROM student WHERE id=?";
            preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setObject(1, id);
//            System.out.println(sql);
//            resultSet = statement.executeQuery(sql);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {

                student.setId(resultSet.getInt("id"));
                student.setName(resultSet.getString("name"));
                student.setAge(resultSet.getInt("age"));
                student.setGender(resultSet.getString("gender"));
                student.setBirthday(resultSet.getDate("birthday"));
                student.setEmail(resultSet.getString("email"));
                student.setClass_id(resultSet.getInt("class_id"));
                student.setScore(resultSet.getDouble("score"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeAll();
        }

        return student;
    }

    public List<Student> selectAll() {
        getConnection();
        List<Student> studentList = new ArrayList<>();
        try {
            //启动驱动
//            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/school?useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true&useSSL=false";
            conn = DriverManager.getConnection(url, "root", "123456");
//            statement = coon.createStatement();
            String sql = "SELECT id,name,age,gender,birthday,email,class_id,score FROM student ";
            preparedStatement = conn.prepareStatement(sql);
//            preparedStatement.setObject(1, id);
//            System.out.println(sql);
//            resultSet = statement.executeQuery(sql);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                Student student = new Student();
                student.setId(resultSet.getInt("id"));
                student.setName(resultSet.getString("name"));
                student.setAge(resultSet.getInt("age"));
                student.setGender(resultSet.getString("gender"));
                student.setBirthday(resultSet.getDate("birthday"));
                student.setEmail(resultSet.getString("email"));
                student.setClass_id(resultSet.getInt("class_id"));
                student.setScore(resultSet.getDouble("score"));
                studentList.add(student);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeAll();
        }

        return studentList;
    }

    public int updateById(int id, String name, int age, String gender, Date birthday, String email, int class_id, Double score) {
        getConnection();
        List<Student> studentList = new ArrayList<>();
        int[] count = new int[]{0};
        try {
            String sql = "UPDATE student SET name=?, age=?, gender=?, birthday=?, email=?, class_id=?, score=? WHERE id=?";
            preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setObject(1, name);
            preparedStatement.setObject(2, age);
            preparedStatement.setObject(3, gender);
            preparedStatement.setObject(4, birthday);
            preparedStatement.setObject(5, email);
            preparedStatement.setObject(6, class_id);
            preparedStatement.setObject(7, score);
            preparedStatement.setObject(8, id);
//            System.out.println(sql);
//            resultSet = statement.executeQuery(sql);
            count[0] = preparedStatement.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeAll();
        }

        return count[0];
    }

    public int deleteById(int id) {
        getConnection();
        List<Student> studentList = new ArrayList<>();
        int[] count = new int[]{0};
        try {
            String sql = "DELETE FROM student  WHERE id=?";
            preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setObject(1, id);
//            System.out.println(sql);
//            resultSet = statement.executeQuery(sql);
            count[0] = preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeAll();
        }

        return count[0];
    }

    public int addStudent(Student student) {
        getConnection();
        List<Student> studentList = new ArrayList<>();
        int[] count = new int[]{0};
        try {
            String sql = "INSERT INTO student(id,name,age,gender,birthday,email,class_id,score) VALUES(?,?,?,?,?,?,?,?)";
            preparedStatement = conn.prepareStatement(sql);

            preparedStatement.setObject(1, student.getId());
            preparedStatement.setObject(2, student.getName());
            preparedStatement.setObject(3, student.getAge());
            preparedStatement.setObject(4, student.getGender());
            preparedStatement.setObject(5, student.getBirthday());
            preparedStatement.setObject(6, student.getEmail());
            preparedStatement.setObject(7, student.getClass_id());
            preparedStatement.setObject(8, student.getScore());
//            System.out.println(sql);
//            resultSet = statement.executeQuery(sql);
            count[0] = preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeAll();
        }
        return count[0];

    }
}
