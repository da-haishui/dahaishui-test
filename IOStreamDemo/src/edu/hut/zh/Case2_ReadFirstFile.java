package edu.hut.zh;

import java.io.FileReader;
import java.io.IOException;

public class Case2_ReadFirstFile {
    public static void main(String[] args) throws IOException {

////        经典错误：每次循环调用了两次 fr.read()，导致只读取了部分字符。
////        while(fr.read()!=-1){
////        System.out.print((char)fr.read());
////        }
//
//        FileReader fr = new FileReader("test.txt");
////        fr读出来的是int类型,需要用char强转字符
//        int data;
//        while ((data = fr.read()) != -1) {
//            System.out.print((char) data);
//        }
////        必须关闭资源.否则会出现句柄耗尽,其他进程无法打开这个文件
//        fr.close();


//        建议用try-with-resource
        try (FileReader fr = new FileReader("test.txt")) {
            int data;
            while ((data = fr.read()) != -1) {
                System.out.print((char) data);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
