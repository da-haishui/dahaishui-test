package edu.hut.zh;

import java.io.*;

public class FileBackup {
    public static void main(String[] args) {
        String source = "large_video.mp4";
        String backup = "backup/" + source;

        // 创建备份目录
        new File("backup").mkdirs();

        // 执行备份
        backupFile(source, backup);
    }

    public static void backupFile(String source, String target) {
        File srcFile = new File(source);

        if (!srcFile.exists()) {
            System.out.println("源文件不存在！");
            return;
        }

        long totalSize = srcFile.length();
        long copiedSize = 0;
        int lastProgress = 0;

        try (
                FileInputStream fis = new FileInputStream(source);
                FileOutputStream fos = new FileOutputStream(target);
                BufferedInputStream bis = new BufferedInputStream(fis, 65536);   // 64KB缓冲
                BufferedOutputStream bos = new BufferedOutputStream(fos, 65536)
        ) {
            byte[] buffer = new byte[65536];
            int bytesRead;

            System.out.println("开始备份: " + source);
            System.out.println("文件大小: " + formatSize(totalSize));
            System.out.println("目标路径: " + target);
            System.out.println();

            while ((bytesRead = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, bytesRead);
                copiedSize += bytesRead;

                // 显示进度
                int progress = (int) ((copiedSize * 100) / totalSize);
                if (progress != lastProgress && progress % 5 == 0) {
                    printProgress(progress);
                    lastProgress = progress;
                }
            }
//为什么显式 flush() 是必要的？
//
//控制数据持久化时机：不依赖 close() 的隐式行为
//
//更早发现错误：flush() 时就能发现 IO 问题
//
//避免数据丢失：在异常发生前就确保数据安全
//
//代码可读性：明确表达"这里需要数据持久化"
//
//性能优化：可以在合适时机批量刷新，而不是等到文件关闭
            bos.flush();
            System.out.println();
            System.out.println("备份完成！");
            System.out.println("已复制: " + formatSize(copiedSize));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * 显示进度条
     */
    private static void printProgress(int progress) {
        System.out.print("\r进度: [");
        int bars = progress / 5;
        for (int i = 0; i < 20; i++) {
            if (i < bars) {
                System.out.print("=");
            } else if (i == bars) {
                System.out.print(">");
            } else {
                System.out.print(" ");
            }
        }
        System.out.print("] " + progress + "%");
    }

    /**
     * 格式化文件大小
     */
    private static String formatSize(long size) {
        if (size < 1024) return size + " B";
        if (size < 1024 * 1024) return String.format("%.2f KB", size / 1024.0);
        if (size < 1024 * 1024 * 1024) return String.format("%.2f MB", size / (1024.0 * 1024));
        return String.format("%.2f GB", size / (1024.0 * 1024 * 1024));
    }
}