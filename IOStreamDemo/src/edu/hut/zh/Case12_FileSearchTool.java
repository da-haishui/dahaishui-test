package edu.hut.zh;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.*;
import java.util.stream.*;

public class Case12_FileSearchTool {
    private static List<Path> results = new ArrayList<>();
    private static String searchKeyword;

    public static void main(String[] args) {
        String rootDir = ".";  // 当前目录
        searchKeyword = "Hello";  // 要搜索的关键词

        System.out.println("在 " + rootDir + " 中搜索包含 '" + searchKeyword + "' 的文件...");

        try {
            // 方式1：使用 Files.walk() 遍历
//            try (Stream<Path> paths = Files.walk(Paths.get(rootDir))) {
//                paths
//                        .filter(Files::isRegularFile)
//                        .filter(path -> path.toString().endsWith(".txt"))
//                        .forEach(path -> searchInFile(path));
//            }

            // 方式2：使用 Files.walkFileTree (更底层控制)
            Files.walkFileTree(Paths.get(rootDir), new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                    if (file.toString().endsWith(".java") || file.toString().endsWith(".txt")) {
                        searchInFile(file);
                    }
                    return FileVisitResult.CONTINUE;
                }
            });

            // 输出结果
            System.out.println("\n找到 " + results.size() + " 个包含关键词的文件：");
            results.forEach(System.out::println);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void searchInFile(Path path) {
        try (BufferedReader reader = Files.newBufferedReader(path,
                StandardCharsets.UTF_8)) {
            String line;
            int lineNum = 0;
            boolean found = false;
            StringBuilder context = new StringBuilder();

            while ((line = reader.readLine()) != null) {
                lineNum++;
                if (line.contains(searchKeyword)) {
                    found = true;
                    context.append("  行 ").append(lineNum).append(": ")
                            .append(line.trim()).append("\n");
                }
            }

            if (found) {
                results.add(path);
                System.out.println("\n=== " + path + " ===");
                System.out.println(context);
            }

        } catch (IOException e) {
            // 跳过无法读取的文件
        }
    }
}