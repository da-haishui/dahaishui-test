package edu.hut.zh.Example;

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class BatchDataProcessor {
    private final ThreadPoolExecutor executor;


    public BatchDataProcessor() {
        // CPU 密集型任务，线程数 = CPU 核心数 + 1
        int cpuCores = Runtime.getRuntime().availableProcessors();
        System.out.println(cpuCores);
        this.executor = new ThreadPoolExecutor(
                cpuCores,
                cpuCores + 1,
                60, TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(1000),
                new ThreadPoolExecutor.AbortPolicy()
        );
    }

    public static void main(String[] args) throws Exception {
        // 准备 10000 条数据

      
        List<RawData> dataList = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            dataList.add(new RawData(i, i * 10));
        }

        BatchDataProcessor processor = new BatchDataProcessor();
        long start = System.currentTimeMillis();

        List<ProcessedData> results = processor.processBatch(dataList);

        long end = System.currentTimeMillis();
        System.out.println("处理完成，共 " + results.size() + " 条数据，耗时: " + (end - start) + "ms");

        processor.shutdown();
    }

    // 批量处理数据
    public List<ProcessedData> processBatch(List<RawData> rawDataList) throws Exception {
        // 分割数据成多个子任务
        int batchSize = 100;
        List<List<RawData>> batches = new ArrayList<>();
        for (int i = 0; i < rawDataList.size(); i += batchSize) {
            int end = Math.min(i + batchSize, rawDataList.size());
            batches.add(rawDataList.subList(i, end));
        }

        // 并行处理每个批次
        List<Callable<List<ProcessedData>>> tasks = batches.stream()
                .map(batch -> (Callable<List<ProcessedData>>) () -> processBatchInternal(batch))
                .collect(Collectors.toList());

        // 执行所有任务
        List<Future<List<ProcessedData>>> futures = executor.invokeAll(tasks);

        // 合并结果
        List<ProcessedData> results = new ArrayList<>();
        for (Future<List<ProcessedData>> future : futures) {
            results.addAll(future.get());
        }

        return results;
    }

    // 处理单个批次
    private List<ProcessedData> processBatchInternal(List<RawData> batch) {
        return batch.stream()
                .map(this::processSingle)
                .collect(Collectors.toList());
    }

    // 处理单条数据
    private ProcessedData processSingle(RawData raw) {
        // 模拟复杂计算
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return new ProcessedData(raw.getId(), raw.getValue() * 2, "processed");
    }

    public void shutdown() {
        executor.shutdown();
    }

    // 数据类
    static class RawData {
        private final int id;
        private final int value;

        RawData(int id, int value) {
            this.id = id;
            this.value = value;
        }

        int getId() {
            return id;
        }

        int getValue() {
            return value;
        }
    }

    static class ProcessedData {
        private final int id;
        private final int result;
        private final String status;

        ProcessedData(int id, int result, String status) {
            this.id = id;
            this.result = result;
            this.status = status;
        }

        @Override
        public String toString() {
            return "ProcessedData{id=" + id + ", result=" + result + ", status='" + status + "'}";
        }
    }
}