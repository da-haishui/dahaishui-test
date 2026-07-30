package edu.hut.zh.learning1;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;

public class FileOutputDemo {
    public static void main(String[] args) {

        File file = new File("FileOutputDemo.txt");
        fileWrite(file, "输入的内容1");
    }

    public static void fileWrite(File file, String content) {
        try (FileOutputStream fos = new FileOutputStream(file)) {

            fos.write(content.getBytes());
            System.out.println("输入成功");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
