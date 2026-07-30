package edu.hut.zh.demo;

import edu.hut.zh.entity.Classes;
import edu.hut.zh.mapper.ClassesMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Before;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;

public class classDemo {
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
    public void testGetClassById() {
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            ClassesMapper classesMapper = sqlSession.getMapper(ClassesMapper.class);
            System.out.println(classesMapper.getClassById(1));
        }
    }

    @Test
    public void testAddClass() {
        Classes cls = new Classes();
        cls.setId(4);
        cls.setName("Python");
        cls.setMaster("吴老师");
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            ClassesMapper classesMapper = sqlSession.getMapper(ClassesMapper.class);
            classesMapper.addClasses(cls);
            sqlSession.commit();
        }
    }

    @Test
    public void testUpdateClass() {
        Classes cls = new Classes();
        cls.setId(4);
        cls.setName("Python");
        cls.setMaster("张老师");

        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            ClassesMapper classesMapper = sqlSession.getMapper(ClassesMapper.class);
            classesMapper.updateClasses(cls);
            sqlSession.commit();
        }


    }

    @Test
    public void testDeleteClass() {
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            ClassesMapper classesMapper = sqlSession.getMapper(ClassesMapper.class);
            classesMapper.deleteClasses(4);
            sqlSession.commit();
        }
    }


}
