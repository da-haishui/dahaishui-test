package edu.hut.zh;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

public class Review3_NIOFilesAPI {
    public static void main(String[] args) {
        try {

            Path path = Paths.get("Review3_NIOFilesAPI.txt");
            // 1. 写入字符串（一行代码）
            String content = "使用 NIO.2 写入的内容\n第二行";
            Files.write(path, content.getBytes(StandardCharsets.UTF_8));
            System.out.println("写入成功");

            // 2. 读取所有行（适合小文件）
            Files.readAllLines(path, StandardCharsets.UTF_8).forEach(System.out::println);
            // 3. 复制文件
            Path path_copy = Paths.get("Review3_NIOFilesAPI_copy.txt");
            Files.copy(path, path_copy, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("重命名成功");


//             4. 移动/重命名文件
//            重命名
            Path path_new = Paths.get("Review3_NIOFilesAPI_new.txt");

            Files.move(path_copy, path_new, StandardCopyOption.REPLACE_EXISTING);
//            移动
            Path target = Paths.get("TASK");
            if (!Files.exists(target)) {
                Files.createDirectory(target);
            }
            Path target_move = target.resolve(path_new);
//            System.out.println(target_move);
            Files.move(path_new, target_move, StandardCopyOption.REPLACE_EXISTING);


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
