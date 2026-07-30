package edu.hut.zh.task;

import java.io.File;

public class Test {
    public static void main(String[] args) {
        String path = "D:\\test";

        File file = new File(path);
        File[] files = file.listFiles();
        System.out.println(files.length);
        System.out.println(file.exists());
        System.out.println(file.getParentFile().exists());
        System.out.println(file.getParentFile().isFile());
        System.out.println(file.getParentFile().isDirectory());
        System.out.println(file.getParentFile().toString());
        System.out.println(file.getParentFile() == null);
    }
}
