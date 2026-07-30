package edu.hut.zh;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Case12_FileSearchDemo {
    private static List<Path> results = new ArrayList<Path>();
    private static String searchKeyword;
    private static int count = 0;

    public static void main(String[] args) {
        Path rootDir = Path.of(".");
        searchKeyword = "Hello";
        System.out.println("在 " + rootDir + " 中搜索包含 '" + searchKeyword + "' 的文件...");
//        System.out.println(rootDir.toString());
//        System.out.println(rootDir.getFileName());
        try {
//            try (
//                    Stream<Path> paths = Files.walk(rootDir)
//            ) {
//                paths.filter(Files::isRegularFile)
//                        .filter(path -> path.toString().endsWith(".txt"))
//                        .forEach(path -> searchInFile(path));
//
//            }
//
//            try (
//                    Stream<Path> paths2 = Files.walk(rootDir)
//            ) {
//                paths2.filter(Files::isRegularFile)
//                        .filter(path -> path.toString().endsWith(".java"))
//                        .forEach(path -> searchInFile(path));
//
//            }

            // 方式2：使用 Files.walkFileTree (更底层控制)

            Files.walkFileTree(rootDir, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {

//                    (file.toString().endsWith(".txt")) ||
                    if ((file.toString().endsWith(".java"))) {
                        searchInFile(file);
                        count++;
                    }
//                    return;
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException {
                    System.out.println("所有目录遍历完成！");
                    return super.postVisitDirectory(dir, exc);
                }

                @Override
                public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
                    System.out.println("进入目录" + dir);
                    return super.preVisitDirectory(dir, attrs);
                }
            });
            // 输出结果
            System.out.println("\n找到 " + results.size() + " 个包含关键词的文件：");
            results.forEach(System.out::println);
            System.out.println("找到" + count + "个java文件");
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            // 清理内存
            results.clear();
            results = null;
            // 建议垃圾回收
            System.gc();
        }

    }

    private static void searchInFile(Path path) {

        try (
                BufferedReader br = Files.newBufferedReader(path, StandardCharsets.UTF_8);
        ) {
            String line;
            int lineNum = 0;
            boolean found = false;
            StringBuilder builder = new StringBuilder();

            while ((line = br.readLine()) != null) {
                lineNum++;
                if (line.contains(searchKeyword)) {
                    found = true;
                    builder.append("第").append(lineNum).append("行:").append(line.trim()).append("\n");
                }


            }
            if (found) {
                results.add(path);
                System.out.println("\n===" + path + "===");
                System.out.println(builder);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
