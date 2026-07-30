package edu.hut.zh.learning1;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

public class FileInputDemo {
    public static void main(String[] args) {
        File file = new File("poetry.txt");
        printFile(file);
    }

    public static void printFile(File file) {
        FileInputStream fis = null;
        InputStreamReader isr = null;
        try {
            fis = new FileInputStream(file);
            isr = new InputStreamReader(fis, "UTF-8");
            int line;
            while ((line = isr.read()) != -1) {
                System.out.print((char) line);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                fis.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }


    }
}
