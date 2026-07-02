package edu.hut.zh;

import java.util.concurrent.*;

public class DownloadManager1 {
    public static void main(String[] args) {
        DownloadManager manager = new DownloadManager(10);
        DownloadTask[] tasks = {
                new DownloadTask("图片1.jpg", 1),
                new DownloadTask("视频1.mp4", 5),
                new DownloadTask("文档1.pdf", 2),
                new DownloadTask("音乐1.mp3", 3),
                new DownloadTask("图片2.jpg", 1),
                new DownloadTask("视频2.mp4", 4),
                new DownloadTask("文档2.pdf", 2),
                new DownloadTask("音乐2.mp3", 3),
                new DownloadTask("软件1.exe", 6),
                new DownloadTask("压缩包1.zip", 8)
        };

        for (DownloadTask task : tasks) {
            manager.download(task);
        }
        ScheduledExecutorService monitor = Executors.newSingleThreadScheduledExecutor();
        monitor.scheduleAtFixedRate(manager::printStatus, 2, 3, TimeUnit.SECONDS);


        manager.shutdown();
        monitor.shutdown();
        System.out.println("所有任务执行完毕");

    }

    static class DownloadTask implements Runnable {
        private String fileName;
        private int fileSize;

        public DownloadTask(String fileName, int fileSize) {
            this.fileSize = fileSize;
            this.fileName = fileName;
        }

        @Override
        public void run() {
            String threadName = Thread.currentThread().getName();
            System.out.println(threadName + "开始下载:" + fileName + "(" + fileSize + "MB)");
            for (int i = 0; i <= 100; i += 20) {
                try {
                    System.out.println(threadName + "  " + fileName + "下载进度:" + i + "%");
                    Thread.sleep(fileSize * 100);

                } catch (InterruptedException e) {
                    System.out.println("文件下载中断");
                }

            }
            System.out.println(threadName + "  " + fileName + "下载完成");
        }
    }


    static class DownloadManager {
        private ThreadPoolExecutor executor;
        private int taskCount;

        public DownloadManager(int taskCount) {
            this.taskCount = taskCount;
            this.executor = new ThreadPoolExecutor(
                    3, 5, 60, TimeUnit.SECONDS
                    , new LinkedBlockingQueue<Runnable>()
                    , new ThreadFactory() {
                int count = 0;

                @Override
                public Thread newThread(Runnable r) {
                    return new Thread(r, "下载线程-" + ++count);

                }
            }, new RejectedExecutionHandler() {
                @Override
                public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
                    System.out.println("❌️任务被拒绝,下载队列已满");
                    System.out.println(r);
                }
            }

            );

        }

        public void download(DownloadTask task) {
            executor.execute(task);
        }

        public void shutdown() {
            executor.shutdown();
            try {
                if (!executor.awaitTermination(30, TimeUnit.SECONDS)) {
                    executor.shutdownNow();
                }
            } catch (InterruptedException e) {
                executor.shutdownNow();
            }
            System.out.println("下载管理器关闭");
        }

        public void printStatus() {
            System.out.println("线程池状态:");
            System.out.println("活跃线程数:" + executor.getActiveCount());
            System.out.println("已完成任务数:" + executor.getCompletedTaskCount());
            System.out.println("队伍中等待数:" + executor.getQueue().size());

        }

    }
}
