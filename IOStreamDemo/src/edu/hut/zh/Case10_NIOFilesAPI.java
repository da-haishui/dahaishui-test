package edu.hut.zh;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

public class Case10_NIOFilesAPI {
    public static void main(String[] args) {
        try {

            Path path = Paths.get("Case10_NIOFilesAPI.txt");
            // 1. 写入字符串（一行代码）
            String content = "使用 NIO.2 写入的内容\n第二行";
            Files.write(path, content.getBytes(StandardCharsets.UTF_8));
            System.out.println("写入成功");


            // 2. 读取所有行（适合小文件）
            List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
            System.out.println("文件内容:");
            lines.forEach(System.out::println);

            // 3. 复制文件
            Path path_copy = Paths.get("Case10_NIOFilesAPI_copy.txt");
            Files.copy(path, path_copy, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("复制成功");
//             4. 移动/重命名文件
            Path taskDir = Paths.get("Task");
            if (!Files.exists(taskDir)) {
                Files.createDirectory(taskDir);
            }
            Path target = taskDir.resolve(path_copy.getFileName());
            System.out.println(target);
            Files.move(path_copy, target, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("移动成功");

//            Path renamePath = Path.of("Case10_NIOFilesAPI.rename.txt");
//            Files.move(path_copy, renamePath, StandardCopyOption.REPLACE_EXISTING);
//            System.out.println("重命名成功");
//
//            boolean delete1 = Files.deleteIfExists(path_copy);
//            System.out.println("是否删除成功:" + delete1);
//            boolean delete2 = Files.deleteIfExists(renamePath);
//            System.out.println("是否删除成功:" + delete2);
//
//            Path dirPath = Path.of("my_directory");
//            if (!Files.exists(dirPath)) {
//                Files.createDirectory(dirPath);
//                System.out.println("目录创建成功");
//            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
