package edu.hut.zh.task;

import java.io.*;
import java.nio.file.Path;

public class FileTask1 {
    public static void main(String[] args) throws IOException {
//          新建目录mydir
        String mydir = "mydir";
//        放在test文件夹中
        String source = "D://test";
//        创建文件hello.txt
        String fileName = "hello.txt";
//        拼接路径
        Path path = Path.of(source, mydir, fileName);
//路径转换为字符串,用于创建File对象
        System.out.println(path.toString());
        File file = new File(path.toString());
//        当file不存在,尝试创建文件
//        createFile(file);
        deleteFile(file);


    }

    public static void createFile(File file) throws IOException {
        if (!file.exists()) {
//            如果file是一个目录,则通过mkdirs()创建多层目录
            if (file.isDirectory()) {
                file.mkdirs();
            }
//            isFile,file对应的不是文件,或者说对应的文件不存在时会返回false
            else if (!file.isFile()) {
//                上面判断了吗\是否为目录,不是纯目录,先获取父路径创建对应目录
                file.getParentFile().mkdirs();
//                创建文件hello.txt
                file.createNewFile();
                System.out.println("文件创建成功");
            }
        }
        FileWriter fw = new FileWriter(file);
  /*      方法一,FileWriter对象直接写入
        try (fw;) {
            fw.write("hello");
        }*/
  /*      方法二,加一层BufferedWriter写入
        BufferedWriter bw = new BufferedWriter(fw);
        try (fw; bw) {
            bw.write("hello");
        }*/
/*        方法三,OutputStreamWriter,可以限定UTF-8
        OutputStreamWriter osw = new OutputStreamWriter(new FileOutputStream(file), "UTF-8");
        try (fw; osw) {
            osw.write("hello");
        }*/
//        三种都是字符流
//        第四种,字节流
        FileOutputStream fos = new FileOutputStream(file);
        try (fw; fos) {
//            字节流,需要把字符串转字符数组
            fos.write("hello".getBytes());
        }
    }

    public static void deleteFile(File file) {
//        判断是否递归到根目录,如果是,return
        if (file.toString().equals("D:\\")) {
            System.out.println("已到达根目录,退出");
            return;
        }
//        文件不存在可能是目录
        if (!file.exists()) {
            System.out.println("文件不存在");
            File temp = file.getParentFile();
            if (temp != null && temp.exists()) {
                deleteFile(temp);
            }

        }

//        如果是文件,删除该文件并检查同目录是否有其他文件
        if (file.isFile()) {
            if (file.delete()) {
                System.out.println("删除了文件:" + file.getAbsolutePath());
                File[] files = file.getParentFile().listFiles();
                if (files != null && files.length > 0) {
                    deleteFile(file.getParentFile());
                }
            }

        }
//file不存在,有可能是文件不存在,目录存在,也有可能是目录和文件都不存在
        if (file.isDirectory()) {
            File[] files = file.listFiles();
            if (files.length == 0) {
                file.delete();
            }
            if (files != null && files.length > 0) {
                for (File f : files) {
                    deleteFile(f);
                }
            }

        }
    }
}
