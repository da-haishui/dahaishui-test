// demo/Main.java
package edu.hut.zh.demo;

import edu.hut.zh.framework.ApplicationContext;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("=== 启动容器 ===");
        ApplicationContext context = new ApplicationContext("edu.hut.zh.demo");

        System.out.println("\n=== 获取Bean ===");
        UserRepository repository = context.getBean(UserRepository.class);

        System.out.println("\n=== 模拟ORM查询 ===");
        User user = repository.findById(1L);
        System.out.println("查询结果: " + user);

        System.out.println("\n=== 生成SQL ===");
        User newUser = new User();
        newUser.setName("新用户");
        
        newUser.setAge(30);
        String sql = repository.save(newUser);
        System.out.println("生成的SQL: " + sql);
    }
}