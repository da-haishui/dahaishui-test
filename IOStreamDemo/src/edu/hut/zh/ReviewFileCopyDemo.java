package edu.hut.zh;

import java.io.*;

public class ReviewFileCopyDemo {
    public static void main(String[] args) {
        String source = ("test.jpg");
        String target = ("test_copy.jpg");
        copyFile(source, target);
    }

    public static void copyFile(String source, String target) {
        File src = new File(source);
        File tgt = new File(target);
        System.out.println(src.length() / 1024 + "kb");

        if (!src.exists()) {
            System.out.println("文件不存在");
            return;
        }

        try (
                FileInputStream fis = new FileInputStream(src);
                FileOutputStream fos = new FileOutputStream(target);
                BufferedInputStream bis = new BufferedInputStream(fis);
                BufferedOutputStream bos = new BufferedOutputStream(fos);
        ) {
            byte[] buffer = new byte[1024];
            int bytesRead = 0;
            while ((bytesRead = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, bytesRead);

            }
            System.out.println("文件复制成功");


        } catch (IOException e) {
            System.out.println("复制失败");
        }
    }

}
