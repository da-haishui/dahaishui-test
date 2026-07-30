package edu.hut.zh;

import edu.hut.zh.entity.Student;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Test {
    public static void main(String[] args) throws Exception {
        Map<String, Double> scores1 = new HashMap<>();
        scores1.put("语文", 88.5);
        scores1.put("数学", 92.0);
        scores1.put("英语", 85.5);
        Student stu1 = new Student("S001", "张三", 20, scores1);

        Map<String, Double> scores2 = new HashMap<>();
        scores2.put("语文", 76.0);
        scores2.put("数学", 83.5);
        scores2.put("英语", 90.0);
        Student stu2 = new Student("S002", "李四", 21, scores2);

        Map<String, Double> scores3 = new HashMap<>();
        scores3.put("语文", 95.5);
        scores3.put("数学", 88.0);
        scores3.put("英语", 92.5);
        Student stu3 = new Student("S003", "王五", 19, scores3);

        System.out.println(stu1);
        System.out.println(stu2);
        System.out.println(stu3);
        List<Student> students = new ArrayList<>();
        students.add(stu1);
        students.add(stu2);
        students.add(stu3);
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("students.ser"));

        try {
            oos.writeObject(students);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
