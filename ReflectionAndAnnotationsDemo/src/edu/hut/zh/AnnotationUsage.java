package edu.hut.zh;

@MyAnnotation(value = "测试类", priority = 1, tags = {"demo", "test"})
public class AnnotationUsage {

    public static void main(String[] args) {
        // @SuppressWarnings 压制未使用警告
        @SuppressWarnings("unused")
        int unused = 10;

        System.out.println("注解已标记，但还未被处理");
    }

    @MyAnnotation("方法上的注解")  // 如果只有value，可以省略属性名
    public void doSomething() {
        System.out.println("执行业务方法");
    }

    @Deprecated
    public void oldMethod() {
        System.out.println("已过时的方法");
    }
}