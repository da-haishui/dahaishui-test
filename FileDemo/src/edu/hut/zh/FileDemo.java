package edu.hut.zh;

import java.io.File;

public class FileDemo {
    public static void main(String[] args) {

//        递归
//
        
        File file = new File("D:/Develop_code");
        printFile(file, 0);
    }

    /**
     * 打印文件信息
     *
     * @param file  文件名称
     * @param level 层次数(实际就是：第几次递归调用)
     */
    public static void printFile(File file, int level) {
        // 1.输出层次结构
        for (int i = 0; i < level; i++) {
            System.out.print("-");
        }
        // 2.输出文件或文件夹名称
        System.out.println(file.getName());
        // 3.遍历是否为文件夹
        if (file.isDirectory()) {
            // 4.获取文件中所有的子文件
            File[] files = file.listFiles();
            // 5.遍历所有子文件
            for (File f : files) {
                // 6.继续打印文件信息
                printFile(f, level + 1);
            }
        }
    }
}