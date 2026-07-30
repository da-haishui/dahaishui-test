package edu.hut.zh.learning1;

import java.io.File;

public class walkFilesDemo {
    public static void main(String[] args) {
        String dir = ".";
        File dirFile = new File(dir);
        System.out.println("打印绝对路径" + dirFile.getAbsolutePath());
/*        测试listFiles()方法的效果:
        将当前目录的所有文件打包,返回一个File类型的数组
        File[] files = dirFile.listFiles();
        for (File file : files) {
            System.out.println(file.getAbsolutePath());
        }*/


        walkFiles(dirFile, 0);
    }

    public static void walkFiles(File dir, int level) {

        File[] files = dir.listFiles();
        if (files == null) {
            return;
        }
        for (File file : files) {
            if (file.isDirectory()) {
                for (int i = 0; i < level; i++) {
                    System.out.print("-");

                }
                System.out.println(file.getName());
                walkFiles(file, level + 1);
            } else {
                for (int i = 0; i < level; i++) {
                    System.out.print("-");
                }
                System.out.println("📄 " + file.getName() + " (" + file.length() + ")");
            }
        }

    }
}
