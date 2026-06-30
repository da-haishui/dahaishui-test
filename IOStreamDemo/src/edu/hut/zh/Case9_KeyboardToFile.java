package edu.hut.zh;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class Case9_KeyboardToFile {
    public static void main(String[] args) {
        System.out.println("请输入内容,输入exit退出");

        try (
                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream("Case9_KeyboardToFile.txt", true), StandardCharsets.UTF_8));
//                BufferedWriter bw = new BufferedWriter(new FileWriter("Case9_KeyboardToFile.txt", true))
        ) {
            String line;
            while (!(line = br.readLine()).equalsIgnoreCase("exit")) {

                bw.write(line);
                bw.newLine();
                bw.flush();
                System.out.println("已保存:" + line);
            }
            System.out.println("程序结束");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
