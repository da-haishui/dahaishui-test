package edu.hut.zh;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;

public class Review4_FileSearchTool {
    private static List<Path> list = new ArrayList<Path>();
    private static String keyWords;
    private static List<Path> ellist = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        String rootDir = ".";
        Path root = Paths.get(rootDir);
        keyWords = "Hello";

        Files.walkFileTree(root, new SimpleFileVisitor<Path>() {


            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {


                if (file.toString().endsWith(".java")) {
                    System.out.println(file.toAbsolutePath());
                    searchFile(file, keyWords);

                }

                return super.visitFile(file, attrs);
            }
        });
        System.out.println("找到" + list.size() + "个含keyword的文件");
        System.out.println("剩余" + ellist.size() + "个不含xxx二点java文件");
        list.forEach(System.out::println);

    }

    public static void searchFile(Path file, String keyWord) throws IOException {

        try (BufferedReader br = new BufferedReader(new FileReader(file.toString()))) {

            String line;

            int count = 0;
            boolean flag = false;

            while ((line = br.readLine()) != null) {
                count++;
                if (line.contains(keyWords)) {
                    flag = true;
                    System.out.println("在" + file + "文件的第" + count + "行出现了关键字:" + line);

                }
            }
            if (flag) {
                list.add(file);
            } else {
                ellist.add(file);
            }
        }

    }

}
