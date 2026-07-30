package edu.hut.zh.task3;

import java.util.*;
import java.util.stream.Collectors;

public class StudentManager {
    public static void main(String[] args) {

//        ArrayList<String> list = new ArrayList<String>();
// key: 学生姓名, value: 成绩列表
        Map<String, List<Integer>> studentGrades = new HashMap<>();
//        添加学生张三
        studentGrades.put("张三", new ArrayList<Integer>());
//        添加成绩,两个科目
        addStudentGrade(studentGrades, "张三", 90);
        addStudentGrade(studentGrades, "张三", 89);
//        直接打印studentGrade
        System.out.println(studentGrades);
//        调用查看学生平均分方法
        avgOfStudentGrades(studentGrades);
//        添加学生李四,只添加一门科目成绩
        studentGrades.put("李四", new ArrayList<>());
        addStudentGrade(studentGrades, "李四", 99);
//        查看当前studentGrade里面各学生成绩平均值
        avgOfStudentGrades(studentGrades);
//        找出平均分最高的学生并打印
        findMaxGradeStudent(studentGrades);

    }

    // 添加方法：添加学生成绩
    public static void addStudentGrade(Map<String, List<Integer>> studentGrades, String name, int grade) {
//如果不包含该学生,退出
        if (!studentGrades.containsKey(name)) {
            return;
        }
//        通过键查找对应的值,值是一个list对象
        List<Integer> list = studentGrades.get(name);
//        引用数据类型,直接对该数据进行修改,添加成绩
        list.add(grade);
    }

    // 添加方法：计算每个学生的平均分
    public static void avgOfStudentGrades(Map<String, List<Integer>> studentGrades) {
//        增强for遍历每一组数据,并调用avg方法计算平均分
        studentGrades.forEach((key, value) -> {
            System.out.println(key + "的平均分是" + avg(value));
        });
    }

    //传入一个list对象,遍历计算平均值
    public static double avg(List<Integer> list) {
        double sum = 0;
        for (Integer i : list) {
            sum += i;
        }
        return sum / list.size();
    }

    // 添加方法：找出成绩最高的学生
    public static void findMaxGradeStudent(Map<String, List<Integer>> studentGrades) {
//        定义一个字符串变量接受学生姓名
        String bestStudentName = null;
//        定义一个double变量接收平均分
        double avgGrade = 0.0;
//        创建一个Map对象,通过stream,把<学生名,一组成绩>转化为<学生名,平均分>的map对象
        Map<String, Double> studentAvgGrade = studentGrades.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, entry -> (avg(entry.getValue()))));
//        遍历该map对象,查找最大值
//        for (Map.Entry<String, Double> entry : studentAvgGrade.entrySet()) {
//            if (entry.getValue() > avgGrade) {
//                bestStudentName = entry.getKey();
//                avgGrade = entry.getValue();
//            }
//        }
//        System.out.println("成绩最高的学生为: " + bestStudentName + "  他的平均分为:" + avgGrade);
//        尝试stream,需要用entrySet方法把map对象转化为集合对象Set
//        Map.Entry是一个接口,这里并非将其实例化,只是接住对应的返回值
//        Map中的entry方法返回一个set对象,
        Map.Entry<String, Double> result = studentAvgGrade.entrySet().stream()
                .max(Map.Entry.comparingByValue()).orElse(null);
        try {
            System.out.println("成绩最高的学生为: " + result.getKey() + "  他的平均分为:" + result.getValue());
        } catch (Exception e) {
            e.printStackTrace();
        }


    }


}
