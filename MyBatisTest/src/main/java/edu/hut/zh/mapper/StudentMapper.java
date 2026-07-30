package edu.hut.zh.mapper;

import edu.hut.zh.entity.Student;

import java.util.List;
import java.util.Map;

public interface StudentMapper {

    int addStudentByMap(Map<String, Object> map);

    Student getStudentById(int id);

    List<Student> selectByClassId(int id);

    List<Map<String, Object>> selectStudentAll();

    int addStudentByList(List<Map<String, Object>> list);

    List<Student> selectStudentByCondition(Student student);

    int updateStudent(Student student);
}
