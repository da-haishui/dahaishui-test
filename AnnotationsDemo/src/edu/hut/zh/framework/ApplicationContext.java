// framework/ApplicationContext.java
package edu.hut.zh.framework;

import edu.hut.zh.annotation.Autowired;
import edu.hut.zh.annotation.Component;

import java.io.File;
import java.lang.reflect.Field;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class ApplicationContext {
    private Map<Class<?>, Object> beanMap = new HashMap<>();
    private String basePackage;

    public ApplicationContext(String basePackage) throws Exception {
        this.basePackage = basePackage;
        scanAndCreateBeans();
        injectDependencies();
    }

    // 1. 扫描包并创建Bean实例
    private void scanAndCreateBeans() throws Exception {
        String path = basePackage.replace(".", "/");
        URL url = Thread.currentThread().getContextClassLoader().getResource(path);
        if (url == null) return;

        File dir = new File(url.getFile());
        for (File file : dir.listFiles()) {
            if (!file.getName().endsWith(".class")) continue;

            String className = basePackage + "." + file.getName().replace(".class", "");
            Class<?> clazz = Class.forName(className);

            // 检查是否有@Component注解
            if (clazz.isAnnotationPresent(Component.class)) {
                Object instance = clazz.getDeclaredConstructor().newInstance();
                beanMap.put(clazz, instance);
                System.out.println("注册Bean: " + clazz.getSimpleName());
            }
        }
    }

    // 2. 依赖注入（Autowired）
    private void injectDependencies() throws Exception {
        for (Object bean : beanMap.values()) {
            Class<?> clazz = bean.getClass();
            for (Field field : clazz.getDeclaredFields()) {
                if (field.isAnnotationPresent(Autowired.class)) {
                    field.setAccessible(true);
                    Object dependency = beanMap.get(field.getType());
                    if (dependency == null) {
                        throw new RuntimeException("找不到依赖: " + field.getType().getName());
                    }
                    field.set(bean, dependency);
                    System.out.println("注入属性: " + field.getName() + " -> " + field.getType().getSimpleName());
                }
            }
        }
    }

    public <T> T getBean(Class<T> clazz) {
        return (T) beanMap.get(clazz);
    }
}