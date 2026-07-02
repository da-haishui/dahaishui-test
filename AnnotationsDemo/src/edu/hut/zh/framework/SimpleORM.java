// framework/SimpleORM.java
package edu.hut.zh.framework;

import edu.hut.zh.annotation.Table;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class SimpleORM {
    // 根据实体生成INSERT语句
    public static String generateInsertSQL(Object entity) throws IllegalAccessException {
        Class<?> clazz = entity.getClass();

        // 获取表名
        Table table = clazz.getAnnotation(Table.class);
        if (table == null) {
            throw new RuntimeException("实体类缺少@Table注解");
        }
        String tableName = table.name();

        // 获取字段信息
        List<String> columns = new ArrayList<>();
        List<Object> values = new ArrayList<>();

        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);
            columns.add(field.getName());
            values.add(field.get(entity));
        }

        // 构建SQL (简单实现，不处理引号等)
        String columnsStr = String.join(", ", columns);
        String valuesStr = String.join(", ", values.stream().map(String::valueOf).toArray(String[]::new));

        return "INSERT INTO " + tableName + " (" + columnsStr + ") VALUES (" + valuesStr + ");";
    }

    // 模拟查询（泛型+反射）
    public static <T> T querySingle(Class<T> clazz, Object id) throws Exception {
        // 模拟从数据库查询数据
        T instance = clazz.getDeclaredConstructor().newInstance();

        // 模拟给字段赋值（实际会从ResultSet取数据）
        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);
            if (field.getName().equals("id")) {
                field.set(instance, id);
            } else if (field.getName().equals("name")) {
                field.set(instance, "模拟数据");
            } else if (field.getName().equals("age")) {
                field.set(instance, 25);
            }
        }
        return instance;
    }
}