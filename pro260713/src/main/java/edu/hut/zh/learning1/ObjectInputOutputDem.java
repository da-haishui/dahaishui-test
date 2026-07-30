package edu.hut.zh.learning1;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ObjectInputOutputDem {
    public static void main(String[] args) throws Exception {
//    新建两个student对象
        Student student = new Student("张三", 4);
        Student student1 = new Student("李四", 5);
//        新建一个ArrayList用于存放两个student对象
        List<Student> students = new ArrayList<Student>();
        students.add(student);
        students.add(student1);
//新建输出流,将List对象序列化
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student.ser"));
        try (oos) {
            oos.writeObject(students);
            System.out.println("序列化成功");
        } catch (IOException e) {
            e.printStackTrace();
        }
//        新建输入流,将List对象反序列化,并强制转换成ArrayList<Student类型>,新建一个ArrayList对象接收,并打印
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student.ser"));
        try (ois) {
            ArrayList<Student> studentAll = (ArrayList<Student>) ois.readObject();
            studentAll.forEach(System.out::println);
            System.out.println("反序列化成功");
        }
    }
}
