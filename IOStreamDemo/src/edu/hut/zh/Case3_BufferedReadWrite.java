package edu.hut.zh;

import java.io.*;
import java.sql.Timestamp;
import java.time.LocalTime;

public class Case3_BufferedReadWrite {
    public static void main(String[] args) {

//        写入
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("poetry.txt"))) {
            String timestamp = LocalTime.now().toString();
            bw.write("[" + timestamp + "]" + "床前明月光" + "\n");
            bw.write("[" + timestamp + "]" + "疑是地上霜" + "\n");
            bw.write("[" + timestamp + "]" + "举头望明月" + "\n");
            bw.write("[" + timestamp + "]" + "低头思故乡" + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }


//        输出

        try (BufferedReader br = new BufferedReader(new FileReader("poetry.txt"))) {
            String line;
//            readLine() 一次读一行，非常方便
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }


    }
}
