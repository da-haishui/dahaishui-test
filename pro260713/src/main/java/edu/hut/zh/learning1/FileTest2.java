package edu.hut.zh.learning1;

import java.io.File;
import java.io.IOException;

public class FileTest2 {
    public static void main(String[] args) throws IOException {
        String path = ".\\a\\a\\a.txt";
        File file = new File(path);
        System.out.println(file.getAbsolutePath());
        File file1 = new File(".\\b\\a\\a");
        System.out.println("是否为文件:" + file.isFile());
        System.out.println(file1.isDirectory());
//        System.out.println(file.exists());

        if (!file.exists()) {
            System.out.println("进入第一层if");
            if (file.isDirectory()) {
                System.out.println("创建目录:" + file.mkdirs());
            } else if (!file.isFile()) {
                if (!file.getParentFile().exists()) {
//                    File dir = new File(file.getParentFile().getAbsolutePath());
//                    System.out.println("是目录加文件结构,需要先创建目录再创建文件");
//                    System.out.println("创建目录:" + dir.mkdirs());
//                    System.out.println("创建文件:" + file.createNewFile());
                    file.getParentFile().mkdirs();
                    file.createNewFile();
                    System.out.println("创建成功");
                } else {
                    System.out.println("创建文件1:" + file.createNewFile());
                }

            }

        }
    }
}
