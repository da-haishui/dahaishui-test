package edu.hut.zh;

import ch.qos.logback.classic.spi.EventArgUtil;
import edu.hut.zh.entity.Classes;
import edu.hut.zh.entity.Student;
import edu.hut.zh.mapper.ClassesMapper;
import edu.hut.zh.mapper.StudentMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.io.FileInputStream;
import java.io.InputStream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    @Test
    public void test() {
        System.out.println("111");
    }

//    public static void main(String[] args) {
//
//        String resource = "mybatis-config.xml";
//        InputStream inputStream = null;
//        SqlSessionFactory sqlSessionFactory = null;
//        SqlSession sqlSession = null;
//        try {
//            //导入mybatis配置文件
//            inputStream = Resources.getResourceAsStream(resource);
//            //启动一系列服务
//            sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
//            sqlSession = sqlSessionFactory.openSession();
////            StudentMapper studentMapper = sqlSession.getMapper(StudentMapper.class);
////            System.out.println(studentMapper.getStudentById(1));
////            //从数据库选择id为1的学生数据
////            Student student = (Student) sqlSession.selectOne("edu.hut.zh.mapper.StudentMapper.getStudentById", 1);
////            //打印输出信息
////            System.out.println(student);
//            //Class类再次测试,选择id为1的班级
////            Classes classes1 = (Classes) sqlSession.selectOne("edu.hut.zh.mapper.ClassesMapper.getClassById", 1);
////            System.out.println(classes1);
//            //尝试Insert 插入数据到数据库
//            Classes classes2 = new Classes();
//            classes2.setId(4);
//            classes2.setName("test");
//            classes2.setMaster("吴熠东");
////            插入数据
////            sqlSession.insert("edu.hut.zh.mapper.ClassesMapper.addClasses", classes2);
//            ClassesMapper classesMapper = sqlSession.getMapper(ClassesMapper.class);
////添加班级
////            classesMapper.addClasses(classes2);
////            删除班级
////            classesMapper.deleteClasses(4);
////            修改班级
//            classesMapper.updateClasses(classes2);
////            需要commit才能插入成功,否则session关闭则回滚
//            sqlSession.commit();
////            StudentMapper studentMapper = sqlSession.getMapper(StudentMapper.class);
////            Student student = studentMapper.getStudentById(1);
////            System.out.println(student);
//
//
//            StudentMapper studentMapper = sqlSession.getMapper(StudentMapper.class);
//            System.out.println(studentMapper.getStudentById(1));
//            System.out.println(studentMapper.selectByClassId(1));
//        } catch (Exception e) {
//            e.printStackTrace();
//        } finally {
//            if (sqlSession != null) {
//                sqlSession.close();
//            }
//        }
//    }
}
