package edu.hut.zh;

import java.io.*;

public class Review2_CopyImage {
    public static void main(String[] args) {

        String filename = "photo.jpg";
        String targetfilename = "photo_copy.jpg";
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("文件不存在");
            return;
        }

        try (FileInputStream fis = new FileInputStream(filename);
             FileOutputStream fos = new FileOutputStream(targetfilename);
             BufferedInputStream bis = new BufferedInputStream(fis);
             BufferedOutputStream bos = new BufferedOutputStream(fos)
        ) {


            byte[] buffer = new byte[1024];
            int bytesRead = 0;
            while ((bytesRead = bis.read(buffer)) != -1) {

                bos.write(buffer, 0, bytesRead);
            }
            System.out.println("复制成功");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
