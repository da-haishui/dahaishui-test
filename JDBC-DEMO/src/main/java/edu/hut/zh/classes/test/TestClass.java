package edu.hut.zh.classes.test;

import edu.hut.zh.classes.service.ClassServiceImpl;
import edu.hut.zh.demo.ClassService;

public class TestClass {
    public static void main(String[] args) {

        ClassServiceImpl classService = new ClassServiceImpl();
        classService.classAction();
    }
}
