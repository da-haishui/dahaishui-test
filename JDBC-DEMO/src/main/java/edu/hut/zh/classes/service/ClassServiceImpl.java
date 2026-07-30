package edu.hut.zh.classes.service;

import edu.hut.zh.classes.dao.ClassDao;
import edu.hut.zh.classes.dao.ClassDaoImpl;
import edu.hut.zh.entity.Class;

import java.util.List;
import java.util.Scanner;

public class ClassServiceImpl {
    ClassDao classDao = new ClassDaoImpl();
    Scanner scanner = new Scanner(System.in);

    public static void printAction() {
        System.out.println(
                "    // 1. 查看所有班级信息\n" +
                        "    // 2. 查看指定编号班级信息\n" +
                        "    // 3. 修改班级信息\n" +
                        "    // 4. 添加班级信息\n" +
                        "    // 5. 删除班级信息\n" +
                        "    // 6. 退出");
    }

    /*
     * 查询所有班级
     * */
    public List<Class> queryAll() {
        return classDao.getClassAll();
    }

    /*
     * 通过id查询班级
     * */
    public Class queryById(int id) {
        return classDao.getClassById(id);
    }

    /*
     * 更改班级信息*/
    public int updateClass(Class c) {
        return classDao.updateClassById(c);
    }

    /*
     * 添加班级
     * */
    public int addClass(Class c) {
        return classDao.addClass(c);
    }

    public int deleteClass(int id) {
        return classDao.deleteClassById(id);
    }

    public void classAction() {
        while (true) {
            printAction();
            System.out.println("请输入你的选择：");
            switch (scanner.nextLine()) {
                case "1":
                    queryAll();
                    break;
                case "2":
                    queryById(1);
                    break;
                case "3":
                    updateClass(new Class());
                    break;
                case "4":
                    addClass(new Class());
                    break;
                case "5":
                    System.out.println(deleteClass(1));
                    break;
                case "6":
                    return;
                default:
                    System.out.println("输入错误，请重新输入");
            }
        }
    }

}
