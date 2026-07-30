package edu.hut.zh.demo;

import edu.hut.zh.entity.Student;

import java.io.*;
import java.util.*;

public class StudentManage {

    //    创建scanner对象
    static Scanner scanner = new Scanner(System.in);
    //    创建ArrayList对象存储学生对象
    private static List<Student> students = new ArrayList<Student>();
    //    序列化存储路径
    private static String source = "students.ser";

    //序列化对象
    public static void serializationObj() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(source));) {
            oos.writeObject(students);
            System.out.println("对象序列化成功");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("对象序列化失败");
        }

    }

    //反序列化对象
    public static void deserializationObj() {

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(source));) {
            students = (List) ois.readObject();

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("反序列化失败");
        }

    }

    public static void addStuInfo() {
//新建一个student对象,后续通过set方法设置对应的内容
        Student stu = new Student();
        System.out.println("请输入学生id");
        String id = scanner.nextLine();
        stu.setId(id);
        System.out.println("请输入学生姓名");
        String name = scanner.nextLine();
        stu.setName(name);
        System.out.println("请输入学生年龄");
        int age = Integer.parseInt(scanner.nextLine());
        stu.setAge(age);
        Map<String, Double> scores = new HashMap();
        System.out.println("请输入要添加的科目,输入exit退出");
        while (true) {
            System.out.println("请输入科目名称");
            String subject;
            if ((subject = scanner.nextLine()).equals("exit")) {
                break;
            }
            System.out.println("请输入成绩");
            Double score;
            String temp;
            if ((temp = scanner.nextLine()).equals("exit")) {
                break;
            }
            score = Double.parseDouble(temp);
            scores.put(subject, score);
        }
        stu.setScores(scores);
//        在students添加student对象
        students.add(stu);
        System.out.println("添加成功");
//        每次修改students都序列化一次,存档
        serializationObj();

    }


    //打印所有学生信息
    public static void printAllInfo() {

        students.forEach(System.out::println);
    }

    //查找学生信息
    public static void findStuInfo() {
        System.out.println("请输入需要查找的学生的id");
        String id = scanner.nextLine();
        Boolean[] isExist = new Boolean[]{false};
        students.forEach(student -> {
            if (student.getId().equals(id)) {
                System.out.println(student);
                isExist[0] = true;
            }
        });
        if (!isExist[0]) {
            System.out.println("没找到该学生");
        }
    }

    public static void deleteStuInfo() {
        System.out.println("请输入要删除学生的ID");
        String id = scanner.nextLine();

//        students.removeIf(student -> id.equals(student.getId()));
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (id.equals(student.getId())) {
                iterator.remove();
            }
        }

/*        不能边遍历边删除元素;
        for (Student student : students) {
            if (id.equals(student.getId())) {
                students.remove(student);
            }
        }*/

        serializationObj();
    }

    public static void updateStuInfo() {
//        需要用的的数据有:学生id,用于查找对应的学生,Map中科目信息subject,以及需要修改的成绩
        System.out.println("请输入学生id");
        String id = scanner.nextLine();
        System.out.println("请输入需要修改成绩的科目");
        String subject = scanner.nextLine();
        System.out.println("请输入修改后的成绩");
        Double score = Double.parseDouble(scanner.nextLine());
//        设置标识符,是否找到对应科目,没找到就添加
        boolean[] isExist = {false};
//        遍历students,找到该id的学生
        students.forEach(student -> {


            if (id.equals(student.getId())) {
//                遍历该学生的成绩,找到对应科目并且修改
                for (Map.Entry entry : student.getScores().entrySet()) {
                    if (entry.getKey().equals(subject)) {
                        entry.setValue(score);
                        isExist[0] = true;
                    }
                }

            }

        });
//        没找到对应科目
        if (!isExist[0]) {
//            Map<String, Double> scores = new HashMap();
//            scores.put(subject, score);
            students.forEach(student -> {
                if (id.equals(student.getId())) {
                    student.getScores().put(subject, score);
                }
            });

        }

        serializationObj();
    }

    public static void printMethod() {
        System.out.println("===============学生信息管理系统================");
        System.out.println("请输入接下来的操作");
        System.out.println("输入1显示所有学员信息");
        System.out.println("输入2查询学员信息");
        System.out.println("输入3删除学员信息");
        System.out.println("输入4修改学员信息");
        System.out.println("输入5添加学员信息");
        System.out.println("输入0退出系统");
    }

    public static void studentManage() {


//        反序列化,将学生数据取出来用
        deserializationObj();
        while (true) {
            printMethod();
            System.out.println("请输入接下来的操作");
            String input = scanner.nextLine();
            if (input == null || input.trim().isEmpty()) {
                System.out.println("输入不能为空，请重新输入");
                continue;
            }
            int operation;
            try {
                operation = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("请输入有效的数字");
                continue;
            }
            switch (operation) {
                case 1:
                    StudentManage.printAllInfo();
                    break;
                case 2:
                    StudentManage.findStuInfo();
                    break;
                case 3:
                    StudentManage.deleteStuInfo();
                    break;
                case 4:
                    StudentManage.updateStuInfo();
                    break;
                case 5:
                    StudentManage.addStuInfo();
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("输入有误");
            }
        }

    }
}

