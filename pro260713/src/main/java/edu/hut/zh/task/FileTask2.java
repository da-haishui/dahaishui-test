package edu.hut.zh.task;

import java.io.*;

public class FileTask2 {
    public static void main(String[] args) {
//        创建原图片地址(相对地址),以及复制图片地址(相对地址)
        String source = "photo.jpg";
        String target = "photo2.jpg";
        File sourceFile = new File(source);
        File targetFile = new File(target);
//        System.out.println("源文件绝对地址:" + sourceFile.getAbsoluteFile());
        try {
            copyFile(sourceFile, targetFile);
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    public static void copyFile(File source, File target) throws IOException {
//      第一种写法,bis和bos定义在try外,try(bis,bos),无法在方法内部处理异常,需要throws抛出去
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream(source));
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(target));
        try (bis; bos) {
            byte[] buf = new byte[1024];
            int len;
            while ((len = bis.read(buf)) != -1) {
                bos.write(buf, 0, len);

            }
            System.out.println("文件复制成功");
        }

/*第二种写法,定义在try块中
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(source));
             BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(target));) {
            byte[] buffer = new byte[1024];
            int len;
            while ((len = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, len);
            }
            System.out.println("文件复制成功");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("文件复制失败");
        }*/

    }
}
