package edu.hut.zh;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;

// 1. 定义注入注解
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface AutoWired {
}

// 2. 定义依赖类
class UserDao {
    public void save() {
        System.out.println("UserDao: 保存用户数据");
    }
}

// 3. 业务类（使用注解标记依赖）
class UserService {
    @AutoWired
    private UserDao userDao;

    public void doService() {
        if (userDao == null) {
            System.out.println("userDao未注入，将抛出异常！");
            return;
        }
        userDao.save();
    }
}

// 4. 依赖注入容器（核心）
class Container {
    public static <T> T createInstance(Class<T> clazz) throws Exception {
        T instance = clazz.getDeclaredConstructor().newInstance();

        // 扫描所有字段
        for (Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(AutoWired.class)) {
                // 打破封装
                field.setAccessible(true);

                // 创建依赖对象（简易实现，不考虑循环依赖）
                Object dependency = field.getType().getDeclaredConstructor().newInstance();

                // 注入
                field.set(instance, dependency);
                System.out.println("注入成功: " + field.getName() + " -> " + field.getType().getSimpleName());
            }
        }
        return instance;
    }
}

// 5. 测试
public class InjectDemo {
    public static void main(String[] args) throws Exception {
        UserService service = Container.createInstance(UserService.class);
        service.doService();
    }
}