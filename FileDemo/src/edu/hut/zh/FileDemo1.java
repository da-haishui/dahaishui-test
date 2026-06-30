package edu.hut.zh;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class FileDemo1 {
    public static void main(String[] args) {
        File file1 = new File("aa.txt");
//        尝试创建aa.txt
        try {
            if (file1.createNewFile()) {
                System.out.println("File created");
            } else {
                System.out.println("File already exists");
            }

        } catch (IOException e) {
            System.out.println("失败");
        }
//        尝试查看file的部分方法
        if (file1.exists()) {
            System.out.println("File exists");
            System.out.println("可读:" + file1.canRead());
            System.out.println("大小" + file1.length());
        }

    }
}
