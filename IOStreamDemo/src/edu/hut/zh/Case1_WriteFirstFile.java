package edu.hut.zh;

import java.io.FileWriter;
import java.io.IOException;

public class Case1_WriteFirstFile {
    public static void main(String[] args) throws IOException {

//        FileWriter fw = new FileWriter("test.txt");
//        fw.write("第一行");
//        fw.write("\n");
//        fw.write("第二行");
////        数据先写入内存缓冲区，并没有立即写入磁盘文件,需要关闭文件才能写入
//        fw.close();
//        System.out.println("文件写入成功");

        try (FileWriter fw = new FileWriter("test.txt");) {
            fw.write("第一行");
            fw.write("\n");
            fw.write("第二行");
            System.out.println("写入成功");
        } catch (IOException e) {
            e.printStackTrace();
        }


    }
}
