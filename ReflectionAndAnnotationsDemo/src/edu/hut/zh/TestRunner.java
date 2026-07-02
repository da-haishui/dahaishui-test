package edu.hut.zh;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

// 1. 定义测试注解
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Test {
    int order() default 0;  // 执行顺序
}

// 2. 测试类
class CalculatorTest {
    @Test(order = 1)
    public void testAdd() {
        System.out.println("执行加法测试");
    }

    @Test(order = 2)
    public void testSubtract() {
        System.out.println("执行减法测试");
    }

    public void notTest() {
        System.out.println("这个方法不是测试方法");
    }
}

// 3. 测试运行器（核心逻辑）
public class TestRunner {
    public static void main(String[] args) throws Exception {
        Class<?> clazz = CalculatorTest.class;
        Object instance = clazz.getDeclaredConstructor().newInstance();

        // 收集所有带@Test注解的方法
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) {
            if (method.isAnnotationPresent(Test.class)) {
                Test test = method.getAnnotation(Test.class);
                System.out.println("执行测试 (order=" + test.order() + "): " + method.getName());
                method.invoke(instance);  // 调用测试方法
                System.out.println("-------------------");
            }
        }
    }
}