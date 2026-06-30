package edu.hut.zh;

import java.io.*;

public class Case6_ReadWriteDataTypes {
    public static void main(String[] args) {
        String dataFile = "data.dat";
//        InputStreamReader

        try (
                DataOutputStream dos = new DataOutputStream(new FileOutputStream(dataFile))
        ) {
            dos.writeInt(100);
            dos.writeDouble(3.1415926);
            dos.writeBoolean(true);
            dos.writeUTF("你好");
            System.out.println("数据写入完成");

        } catch (IOException e) {
            e.printStackTrace();
        }

        try (
                DataInputStream dis = new DataInputStream(new FileInputStream(dataFile));
        ) {
            System.out.println(dis.readInt());

            System.out.println(dis.readDouble());
            System.out.println(dis.readBoolean());
            System.out.println(dis.readUTF());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
