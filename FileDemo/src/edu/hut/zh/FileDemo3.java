package edu.hut.zh;

import java.io.File;

public class FileDemo3 {
    public static void main(String[] args) {
        File file1 = new File("bb.txt");
//        获取绝对路径
        System.out.println(file1.getAbsoluteFile());
//        获取文件名字
        System.out.println(file1.getName());
    }
}
