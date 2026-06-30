package edu.hut.zh;

import java.io.*;

public class Case7_ObjectSerialization {
    public static void main(String[] args) {
        String file = "student.ser";
//file是序列化的文件,把对象转为这个文件
//        创建ObjectOutputStream对象
        try (
                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file));

        ) {
//            新建一个student对象
            Student s = new Student("张三", 18, "abc123");
//            将student对象的内容写到文件里
            oos.writeObject(s);
            System.out.println("对象序列化成功");
        } catch (IOException e) {
            System.out.println("error");
        }
        try (
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))
        ) {
//            创建ois对象.调用readObject方法,反序列化,反序列化出来的内容是Object类的,要强转成Student
            Student student = (Student) ois.readObject();
            System.out.println("反序列化");
            System.out.println(student);
//            密码使用了transient,显示null
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("error");
        }

    }
}
