package edu.hut.zh;

import java.io.*;

public class CopyImageDemo {
    public static void main(String[] args) {
        String source = "test.jpg";
        String target = "test1.jpg";
        copyImage(source, target);
    }

    public static void copyImage(String source, String target) {
        File sourceFile = new File(source);
        System.out.println(sourceFile.length() / 1024 + "kb");
        File targetFile = new File(target);

        try (
                FileInputStream fis = new FileInputStream(sourceFile);
                FileOutputStream fos = new FileOutputStream(targetFile);
                BufferedInputStream bis = new BufferedInputStream(fis);
                BufferedOutputStream bos = new BufferedOutputStream(fos);
        ) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, bytesRead);

            }
            System.out.println("复制完成");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
