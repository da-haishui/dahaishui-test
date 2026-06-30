package edu.hut.zh;

import java.io.*;
import java.nio.file.Files;

public class FileBackupDemo {
    public static void main(String[] args) {
        String source = "large_video.mp4";
        String backup = "backup/" + source;
//        创建备份
        new File("backup").mkdirs();

        backupFile(source, backup);


    }

    public static void backupFile(String source, String backup) {
        File srcFile = new File(source);
        long totalSize = srcFile.length();
        long copySize = 0;
        long lastProgress = 0;


        if (!srcFile.exists()) {
            System.out.println("源文件不存在,错误");
            return;
        }
        System.out.println("开始备份文件:" + source);
        System.out.println("备份文件大小:" + formatSize(totalSize));
        System.out.println("目标路径:" + backup);

        try (
                FileInputStream fis = new FileInputStream(source);
                FileOutputStream fos = new FileOutputStream(backup);
                BufferedInputStream bis = new BufferedInputStream(fis, 65536);
                BufferedOutputStream bos = new BufferedOutputStream(fos, 65536)


        ) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, bytesRead);
                copySize += bytesRead;
                int progress = (int) (copySize * 100 / totalSize);
//                当进图条还在走,且每走5%,更新一次进度条
                if (progress != lastProgress && progress % 5 == 0) {
                    printProgress(progress);
//                    实时更新lastProgress,如果进入下一轮循环了,progress=lastProgress,说明进度没变,不更新进度条
                    lastProgress = progress;
                }


            }
            System.out.println("文件备份成功");
            System.out.println("已复制:" + formatSize(copySize));

        } catch (IOException e) {

            System.out.println("文件备份失败");
            ;
        }
    }

    public static void printProgress(int progress) {
        System.out.print("\r进度:[");
        int bar = progress / 5;
        for (int i = 1; i <= 20; i++) {
            if (i < bar) {
                System.out.print("=");
            } else if (i == bar) {
                System.out.print(">");
            } else {
                System.out.print(" ");
            }

        }
        System.out.print("]" + progress + "%");


    }

    public static String formatSize(long fileSize) {
        if (fileSize < 1024) {
            return fileSize + "B";
        } else if (fileSize < 1024 * 1024) {
            return String.format("%.2f KB", fileSize / 1024.0);

        } else if (fileSize < 1024 * 1024 * 1024) {
            return String.format("%.2f MB", fileSize / 1024 / 1024.0);
        } else {
            return String.format("%.2f MB", fileSize / 1024 / 1024.0);
        }
    }
}
