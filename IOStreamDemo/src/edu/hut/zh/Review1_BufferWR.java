package edu.hut.zh;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class Review1_BufferWR {

    public static void main(String[] args) {
        String filename = "Review1_BufferWR.txt";

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename));
             BufferedReader br = new BufferedReader(new FileReader(filename))
        ) {
            bw.write("ABCDE");
            bw.write("\n");
            bw.write("FGHIJ");
            bw.flush();

            String line;
            byte[] buffer = new byte[1024];
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }


    }
}
