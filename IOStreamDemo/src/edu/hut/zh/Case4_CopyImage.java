package edu.hut.zh;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Case4_CopyImage {
    public static void main(String[] args) {
        String source = "photo.jpg";
        String target = "photo_copy.jpg";
        try (
                FileInputStream fis = new FileInputStream(source);
                FileOutputStream fos = new FileOutputStream(target);
        ) {
//定义buffer缓冲区,一次读取1024字节,即1kb
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
//buffer	要写入的数据源（字节数组）
//0	从数组的第0个位置开始
//bytesRead	写入实际读取的字节数

                fos.write(buffer, 0, bytesRead);

            }
            System.out.println("图片复制成功");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
