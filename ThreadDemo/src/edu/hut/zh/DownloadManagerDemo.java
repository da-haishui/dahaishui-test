package edu.hut.zh;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class DownloadManagerDemo {
    public static void main(String[] args) {


/**
 *
 * 任务数和队列以及线程之间的关系:
 * 任务数超过核心线程数与队列之和才会新建线程
 * 例如我核心线程数为3,最大线程为5,队列为5,当任务数等于8时,三个任务进线程,五个任务进队列排队
 * 任务数低于8同理,不会出发新建线程
 * 任务数大于8了,就开始引入新线程了
 *
 * */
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
        monitor.scheduleAtFixedRate(() -> manager.printStatus(), 2, 3, TimeUnit.SECONDS);

        manager.shutdown();
        monitor.shutdown();
        System.out.println("\n所有下载任务处理完毕");

    }

    static class DownloadTask implements Runnable {
        private String fileName;
        private int fileSize;

        public DownloadTask(String fileName, int fileSize) {
            this.fileName = fileName;
            this.fileSize = fileSize;
        }

        @Override
        public String toString() {
            return "DownloadTask{" +
                    "fileName='" + fileName + '\'' +
                    ", fileSize=" + fileSize +
                    '}';
        }

        @Override
        public void run() {
            String threadName = Thread.currentThread().getName();
            System.out.println(threadName + "开始下载:" + fileName + "(" + fileSize + "MB)");
            for (int i = 0; i <= 100; i += 20) {
                try {

                    System.out.println(threadName + " " + fileName + "下载进度:   " + i + "%");
                    Thread.sleep(fileSize * 100);
                } catch (InterruptedException e) {
                    System.out.println(threadName + " " + fileName + "下载被打断");
                    return;
                }


            }
            System.out.println(threadName + " " + fileName + "下载完成");
        }
    }

    static class DownloadManager {
        private ThreadPoolExecutor executor;

        private int totalTasks;

        DownloadManager(int totalTasks) {
            this.totalTasks = totalTasks;
            this.executor = new ThreadPoolExecutor(3, 5, 60, TimeUnit.SECONDS,

                    new LinkedBlockingQueue<>(4),
                    new ThreadFactory() {
                        private int count = 0;

                        @Override
                        public Thread newThread(Runnable r) {
                            return new Thread(r, "下载线程-" + (++count));
                        }
                    },
//                    new ThreadPoolExecutor.AbortPolicy()
                    new RejectedExecutionHandler() {
                        @Override
                        public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
                            System.err.println("❌️任务被拒绝:下载队列已满");
                            System.out.println(r.toString());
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

            System.out.println("\n线程池状态");
            System.out.println("活跃线程数:" + executor.getActiveCount());
            System.out.println("已完成任务数:" + executor.getCompletedTaskCount());
            System.out.println("队伍中等待数:" + executor.getQueue().size());
            System.out.println("\n=================");

        }

    }

}
