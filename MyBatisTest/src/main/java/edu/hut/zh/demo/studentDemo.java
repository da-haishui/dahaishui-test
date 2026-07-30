package edu.hut.zh.demo;

import edu.hut.zh.entity.Classes;
import edu.hut.zh.entity.Student;
import edu.hut.zh.mapper.ClassesMapper;
import edu.hut.zh.mapper.StudentMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Before;
import org.junit.Test;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class studentDemo {

    String resource = "mybatis-config.xml";
    SqlSessionFactory sqlSessionFactory;

    @Before
    public void setUp() throws Exception {
        try (InputStream inputStream = Resources.getResourceAsStream(resource);
        ) {
            sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        }
    }

    @Test
    public void testAddClass() {

        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            Map<String, Object> map = new HashMap<>();
            map.put("name", "吴熠东");
            map.put("gender", "F");
            map.put("email", "aaa@qq.com");
            map.put("classId", 1);
            StudentMapper studentMapper = sqlSession.getMapper(StudentMapper.class);
            int cnt = studentMapper.addStudentByMap(map);
            sqlSession.commit();
            if (cnt > 0) {
                System.out.println("插入成功");
            } else {
                System.out.println("插入失败");
            }

        }
    }

    @Test
    public void testAddClassByList() {

        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            Map<String, Object> map = new HashMap<>();
            map.put("name", "吴熠东");
            map.put("gender", "F");
            map.put("email", "ccc@qq.com");
            map.put("classId", 1);
            Map<String, Object> map2 = new HashMap<>();
            map2.put("name", "张亮");
            map2.put("gender", "M");
            map2.put("email", "bbb@qq.com");
            map2.put("classId", 2);
            List<Map<String, Object>> list = new ArrayList<>();
            list.add(map);
            list.add(map2);
            StudentMapper studentMapper = sqlSession.getMapper(StudentMapper.class);
            int cnt = studentMapper.addStudentByList(list);
            sqlSession.commit();
            if (cnt > 0) {
                System.out.println("插入成功");
            } else {
                System.out.println("插入失败");
            }

        }
    }

    @Test
    public void selectStudentAll() {
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            List<Map<String, Object>> listMap = sqlSession.getMapper(StudentMapper.class).selectStudentAll();
            listMap.forEach(System.out::println);
        }

    }

    @Test
    public void selectStudentById() {
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            Student student = sqlSession.getMapper(StudentMapper.class).getStudentById(1);
            System.out.println(student);
        }

    }

    @Test
    public void updateStudent() {
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            Student student = new Student();
            student.setId(17);
            student.setName("张亮亮");
            student.setAge(22);
            sqlSession.getMapper(StudentMapper.class).updateStudent(student);
            sqlSession.commit();
            System.out.println(student);
        }

    }

    @Test
    public void selectStudentByCondition() {
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {

            Student student = new Student();
            student.setName("张");
            student.setAge(6);
            List<Student> list = sqlSession.getMapper(StudentMapper.class).selectStudentByCondition(student);
            list.forEach(System.out::println);

        }

    }


}
