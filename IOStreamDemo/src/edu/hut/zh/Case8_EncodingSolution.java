package edu.hut.zh;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class Case8_EncodingSolution {
    public static void main(String[] args) {
        String source = "Case8_EncodingSolution.txt";

        try (
                OutputStreamWriter osw = new OutputStreamWriter(new FileOutputStream(source), StandardCharsets.UTF_8)
        ) {
            osw.write("你好");
            osw.write("\n");
            osw.write("hello");
            System.out.println("写入成功");
        } catch (IOException e) {
            System.out.println("error");
        }

//        try (
//                InputStreamReader isr = new InputStreamReader(new FileInputStream(source), StandardCharsets.UTF_8);
//                BufferedReader br = new BufferedReader(isr)
//        ) {
//            int data;
//            while ((data = br.read()) != -1) {
//                System.out.print((char) data);
//            }
//
//        } catch (IOException e) {
//            System.out.println("error");
//        }

        try (
                InputStreamReader isr = new InputStreamReader(new FileInputStream(source), StandardCharsets.UTF_8);
                BufferedReader br = new BufferedReader(isr);
        ) {
            int data;
            while ((data = br.read()) != -1) {
                System.out.print((char) data);
            }
        } catch (IOException e) {
            System.out.println("!!!");
        }


    }
}
