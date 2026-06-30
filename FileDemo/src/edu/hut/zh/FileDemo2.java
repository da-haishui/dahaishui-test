package edu.hut.zh;

import java.io.File;
import java.io.IOException;

public class FileDemo2 {
    public static void main(String[] args) throws IOException {
//        尝试创建文件与文件夹;
        File file1 = new File("bb.txt");
        File file2 = new File("testFolder");
//尝试一:都用mkdir,创建了一个bb.txt的文件夹,一个testFolder的文件夹
//        file1.mkdir();
//        file2.mkdir();
//        尝试二:直接使用,并打印返回结果,是检查异常,过不了编译,直接不执行
//        System.out.println(file1.createNewFile());
//        System.out.println(file2.createNewFile());

//        尝试三,使用try两个返回都是true.并且创建成功,
//        其中第一个创建的是txt文件,第二个是不带后缀的文件
//
//        try {
//            System.out.println(file1.createNewFile());
//            System.out.println(file2.createNewFile());
//        } catch (IOException e) {
//            System.out.println("error");
//        }
//        总之createNewFile()创建文件,mkdir()创建文件夹
        System.out.println(file1.createNewFile());
        System.out.println(file2.mkdir());
//        System.out.println(file1.delete());
//        System.out.println(file2.delete());

    }
}
