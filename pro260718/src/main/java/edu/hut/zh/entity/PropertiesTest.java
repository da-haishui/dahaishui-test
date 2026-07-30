package edu.hut.zh.entity;

import java.io.FileInputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Properties;

public class PropertiesTest {
    static Properties prop = new Properties();

    public static void readProperties() {
        try (FileInputStream fis = new FileInputStream("object.properties")) {
            prop.load(fis);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void getBean() throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        String userStr = prop.getProperty("user");
        Class clazz = Class.forName("edu.hut.zh.entity.User");
        User user = (User) clazz.getDeclaredConstructor().newInstance();
    }

    public static void main(String[] args) {
        readProperties();
        System.out.println(prop.getProperty(""));

        prop.setProperty("", "");


    }
}
