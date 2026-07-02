// demo/UserRepository.java
package edu.hut.zh.demo;

import edu.hut.zh.annotation.Autowired;
import edu.hut.zh.annotation.Component;
import edu.hut.zh.framework.SimpleORM;

@Component
public class UserRepository {

    @Autowired
    private User user;  // 演示注入

    public User findById(Long id) throws Exception {
        return SimpleORM.querySingle(User.class, id);
    }

    public String save(User user) throws Exception {
        return SimpleORM.generateInsertSQL(user);
    }
}