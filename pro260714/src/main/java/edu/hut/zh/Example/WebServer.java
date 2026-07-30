package edu.hut.zh.Example;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class WebServer {
    private final ThreadPoolExecutor executor;
    private final AtomicInteger requestCount = new AtomicInteger(0);

    public WebServer() {
        // 模拟 Tomcat 线程池配置
        this.executor = new ThreadPoolExecutor(
                10,                        // 核心线程数
                50,                        // 最大线程数
                60, TimeUnit.SECONDS,      // 空闲线程存活时间
                new LinkedBlockingQueue<>(100), // 请求队列
                new ThreadFactory() {
                    private final AtomicInteger count = new AtomicInteger(1);

                    @Override
                    public Thread newThread(Runnable r) {
                        Thread t = new Thread(r, "http-worker-" + count.getAndIncrement());
                        t.setDaemon(false);
                        return t;
                    }
                },
                new ThreadPoolExecutor.CallerRunsPolicy() // 提交线程自己执行
        );
        // 启动监控线程
        startMonitor();
    }

    public static void main(String[] args) throws InterruptedException {
        WebServer server = new WebServer();

        // 模拟 200 个并发请求
        for (int i = 0; i < 200; i++) {
            server.handleRequest("GET /api/user?id=" + i);
            Thread.sleep(5); // 模拟请求到达间隔
        }

        // 等待所有请求处理完成
        Thread.sleep(10000);
        server.shutdown();
    }

    // 处理请求
    public void handleRequest(String request) {
        int id = requestCount.incrementAndGet();
        executor.submit(() -> {
            try {
                System.out.println(Thread.currentThread().getName() + " 处理请求 #" + id + ": " + request);
                // 模拟业务处理
                Thread.sleep(100 + (long) (Math.random() * 400));
                System.out.println(Thread.currentThread().getName() + " 完成请求 #" + id);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
    }

    // 监控线程池状态
    private void startMonitor() {
        new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    Thread.sleep(100);
                    System.out.println("\n=== 服务器状态 ===");
                    System.out.println("活跃线程: " + executor.getActiveCount());
                    System.out.println("核心线程: " + executor.getCorePoolSize());
                    System.out.println("最大线程: " + executor.getMaximumPoolSize());
                    System.out.println("当前线程: " + executor.getPoolSize());
                    System.out.println("队列长度: " + executor.getQueue().size());
                    System.out.println("完成任务: " + executor.getCompletedTaskCount());
                    System.out.println("总任务数: " + executor.getTaskCount());
                    System.out.println("=================\n");
                } catch (InterruptedException e) {
                    break;
                }
            }
        }).start();
    }

    // 关闭服务器
    public void shutdown() {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(30, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}