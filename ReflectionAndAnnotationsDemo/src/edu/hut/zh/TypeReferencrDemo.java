package edu.hut.zh;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

public class TypeReferencrDemo {
    public static void main(String[] args) {
        Type type = new TypeReference<List<Student>>() {
        }.getType();
        System.out.println(type);
    }

    public static abstract class TypeReference<T> {
        private final Type type;

        protected TypeReference() {
            // 1. 获取当前类的 Class 对象（子类是匿名内部类）
            Class<?> clazz = this.getClass();

            // 2. 获取父类的 Type（即 TypeReference<T>）
            Type superclass = clazz.getGenericSuperclass();

            // 3. 判断是否为参数化类型
            if (superclass instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) superclass;

                // 4. 获取泛型参数列表
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();

                // 5. 取出第一个泛型参数（就是 T）
                this.type = actualTypeArguments[0];
            } else {
                throw new RuntimeException("需要传递泛型参数");
            }
        }

        public Type getType() {
            return type;
        }
    }
}
