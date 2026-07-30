package edu.hut.zh.learning1;

import java.io.*;

public class FileTest {
    public static void main(String[] args) throws IOException {
        File file = new File("FileTest.txt");
        System.out.println("文件名:" + file.getName());
        System.out.println("绝对路径:" + file.getAbsolutePath());
        System.out.println("是否是文件:" + file.isFile());
        System.out.println("是否是目录" + file.isDirectory());
        FileWriter fileWriter = new FileWriter(file);
        fileWriter.write("第一行");
        fileWriter.write("\n第二行");
        fileWriter.flush();
        FileReader fileReader = new FileReader(file);
        int line;
        while ((line = fileReader.read()) != -1) {
            System.out.print((char) line);
        }
    }
}
