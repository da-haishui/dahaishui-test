/**
 * Java基础语法综合测试题Demo
 * 涵盖第01-07章内容：JAVA入门、数据类型和运算符、流程控制、数组基础、面向对象基础、数组进阶、面向对象进阶
 */
public class JavaTestDemo {

    // ==================== 第01章 初识JAVA ====================

    /**
     * 【第01章】简答题
     */
    public static void ch01Questions() {
        System.out.println("===== 第01章 初识JAVA =====");

        // 题1：JDK、JRE、JVM的关系是什么？
        String answer1 = "JDK包含JRE，JRE包含JVM。JDK是开发工具包（含编译器javac），JRE是运行环境，JVM是虚拟机（执行字节码）。";

        // 题2：Java的跨平台原理是什么？
        String answer2 = "Java源码(.java)编译为字节码(.class)，字节码在JVM上运行。不同平台安装对应JVM即可运行同一份字节码，实现\"一次编译，到处运行\"。";

        // 题3：main方法的固定写法是什么？
        // 请补全下面的main方法声明
        // public _______ void _______(String[] args) { }
        // 答案：public static void main(String[] args) { }

        // 题4：Java中有哪三种注释？
        // ① // 单行注释
        // ② /* 多行注释 */
        // ③ /** 文档注释 */
    }

    /**
     * 【第01章】练习题：编写第一个Java程序，输出"Hello, Java!"
     */
    public static void ch01Exercise() {
        // 请在下方编写代码：输出"Hello, Java!"，print和println各用一次
        System.out.print("Hello, ");
        System.out.println("Java!");
    }


    // ==================== 第02章 数据类型和运算符 ====================

    /**
     * 【第02章】选择题
     */
    public static void ch02Questions() {
        System.out.println("===== 第02章 数据类型和运算符 =====");

        // 题1：以下哪个不是Java的基本数据类型？
        // A. int    B. float    C. String    D. boolean
        // 答案：C (String是引用类型)

        // 题2：byte类型的取值范围是？
        // A. 0~255    B. -128~127    C. -127~128    D. 0~127
        // 答案：B

        // 题3：以下标识符哪个不合法？
        // A. userName    B. _value    C. 2name    D. $price
        // 答案：C (不能以数字开头)

        // 题4：3*0.1 == 0.3 的结果是？
        // A. true    B. false    C. 编译错误
        // 答案：B (浮点数精度问题)
    }

    /**
     * 【第02章】读代码写结果
     */
    public static void ch02CodeReading() {
        // 题1：以下代码输出什么？
        int a = 5;
        int b = a++;  // b=5, a=6
        int c = ++a;  // a=7, c=7
        System.out.println("a=" + a + ", b=" + b + ", c=" + c);
        // 答案：a=7, b=5, c=7

        // 题2：以下代码输出什么？
        System.out.println(10 / 3);     // 答案：3
        System.out.println(10 % 3);     // 答案：1
        System.out.println(10 / 3.0);   // 答案：3.3333333333333335

        // 题3：强制类型转换
        double d = 3.99;
        int i = (int) d;
        System.out.println("i=" + i + ", d=" + d);
        // 答案：i=3, d=3.99

        // 题4：逻辑运算符
        int x = 3, y = 4;
        System.out.println(x > 2 && y++ > 4);  // false, y=5
        System.out.println(x > 4 && y++ > 4);  // false, y=5（短路，y++未执行）
        System.out.println("y=" + y);
        // 答案：false false y=5

        // 题5：三目运算符
        int score = 75;
        String result = score >= 60 ? "及格" : "不及格";
        System.out.println(result);  // 答案：及格

        // 题6：位运算
        System.out.println(3 << 2);  // 3*2^2 = 12
        System.out.println(6 >> 1);  // 6/2 = 3
        System.out.println(7 & 3);   // 111 & 011 = 011 = 3
        System.out.println(7 | 3);   // 111 | 011 = 111 = 7
        System.out.println(7 ^ 3);   // 111 ^ 011 = 100 = 4
    }

    /**
     * 【第02章】练习题：使用Scanner获取用户输入的两个数，输出和差积商
     */
    public static void ch02Exercise() {
        java.util.Scanner input = new java.util.Scanner(System.in);
        System.out.print("请输入第一个数：");
        double num1 = input.nextDouble();
        System.out.print("请输入第二个数：");
        double num2 = input.nextDouble();

        System.out.println("和：" + (num1 + num2));
        System.out.println("差：" + (num1 - num2));
        System.out.println("积：" + (num1 * num2));
        System.out.println("商：" + (num1 / num2));
    }


    // ==================== 第03章 流程控制 ====================

    /**
     * 【第03章】选择题/判断题
     */
    public static void ch03Questions() {
        System.out.println("===== 第03章 流程控制 =====");

        // 题1：switch(表达式)中，表达式的数据类型不能是？
        // A. int    B. String    C. double    D. char
        // 答案：C（switch不支持double/float/long）

        // 题2：关于do-while循环，说法正确的是？
        // A. 先判断条件，再执行循环体
        // B. 循环体至少执行一次
        // C. 和while完全一样
        // 答案：B

        // 题3：break和continue的区别？
        // break：退出当前循环（或switch）
        // continue：跳过本次循环剩余代码，进入下一次循环判断

        // 题4：方法重载的条件（两同三不同）？
        // 两同：同一个类、同一个方法名
        // 三不同：参数类型不同、参数个数不同、参数顺序不同
    }

    /**
     * 【第03章】读代码写结果
     */
    public static void ch03CodeReading() {
        // 题1：以下代码输出什么？
        int num = 0;
        for (int i = 0; i < 5; i++) {
            if (i == 3) break;
            num += i;
        }
        System.out.println("num=" + num);
        // 答案：num=3（0+1+2，i=3时break跳出）

        // 题2：以下代码输出什么？
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            if (i == 2) continue;
            sum += i;
        }
        System.out.println("sum=" + sum);
        // 答案：sum=8（0+1+3+4，i=2时跳过）

        // 题3：switch穿透
        int month = 3;
        switch (month) {
            case 3:
            case 4:
            case 5:
                System.out.println("春季");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("夏季");
                break;
            default:
                System.out.println("其他季节");
        }
        // 答案：春季
    }

    /**
     * 【第03章】练习题
     */
    public static void ch03Exercises() {
        // 练习1：输出1-100之间的所有质数
        System.out.print("1-100的质数：");
        for (int i = 2; i <= 100; i++) {
            boolean isPrime = true;
            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        // 练习2：打印九九乘法表
        System.out.println("九九乘法表：");
        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + "×" + i + "=" + (i * j) + "\t");
            }
            System.out.println();
        }
    }






    /**
     * 【第03章】方法重载练习
     * 定义一个方法getMax，能求两个int的最大值、三个int的最大值、两个double的最大值
     */
    public static int getMax(int a, int b) {
        return a > b ? a : b;
    }

    public static int getMax(int a, int b, int c) {
        return getMax(getMax(a, b), c);
    }

    public static double getMax(double a, double b) {
        return a > b ? a : b;
    }


    // ==================== 第04章 数组（基础） ====================

    /**
     * 【第04章】简答题
     */
    public static void ch04Questions() {
        System.out.println("===== 第04章 数组（基础） =====");

        // 题1：以下数组创建的语法哪些是正确的？
        // ① int[] arr = new int[5];          ✓
        // ② int arr[] = new int[5];          ✓
        // ③ int[] arr = {1, 2, 3};           ✓
        // ④ int[] arr = new int[]{1, 2, 3};  ✓
        // ⑤ int[] arr = new int[3]{1,2,3};   ✗（不能同时指定长度和内容）

        // 题2：数组默认值
        // int[] 的默认值为 0
        // double[] 的默认值为 0.0
        // boolean[] 的默认值为 false
        // String[] 的默认值为 null
        // char[] 的默认值为 ' '

        // 题3：栈(Stack)和堆(Heap)的区别？
        // 栈：存放局部变量，连续内存，自动释放，先进后出
        // 堆：存放对象/数组，不连续内存，GC回收，被所有线程共享
    }

    /**
     * 【第04章】读代码写结果
     */
    public static void ch04CodeReading() {
        // 题1：数组引用传递
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = arr1;
        arr2[2] = 33;
        System.out.println("arr1[2]=" + arr1[2]);
        // 答案：arr1[2]=33 (arr2和arr1指向同一个数组)

        // 题2：数组为null
        int[] arr3 = {1, 2, 3};
        int[] arr4 = arr3;
        arr3 = null;
        // System.out.println(arr3[2]); // 运行时错误：NullPointerException
        System.out.println("arr4[2]=" + arr4[2]); // arr4[2]=3
    }

    /**
     * 【第04章】练习题：数组常见操作
     */
    public static void ch04Exercises() {
        int[] arr = {5, 12, 90, 18, 77, 76, 45, 28, 59, 72};

        // 练习1：求数组最大值
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
        }
        System.out.println("最大值：" + max);

        // 练习2：反转数组（首尾交换）
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }
        System.out.print("反转后：");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();

        // 练习3：使用Arrays工具类排序
        int[] arr2 = {3, 5, 1, 7, 6, 2, 4};
        java.util.Arrays.sort(arr2);
        System.out.println("排序后：" + java.util.Arrays.toString(arr2));
        System.out.println("元素6的索引：" + java.util.Arrays.binarySearch(arr2, 6));
    }


    // ==================== 第05章 面向对象编程（基础） ====================

    /**
     * 【第05章】简答题
     */
    public static void ch05Questions() {
        System.out.println("===== 第05章 面向对象编程（基础） =====");

        // 题1：成员变量和局部变量的区别（5点）
        // ① 定义位置：成员变量在类中方法外；局部变量在方法/代码块中
        // ② 内存位置：成员变量在堆中；局部变量在栈中
        // ③ 生命周期：成员变量随对象存在；局部变量随方法执行完毕释放
        // ④ 默认值：成员变量有默认值；局部变量无默认值，必须初始化
        // ⑤ 修饰符：成员变量可用public/private/static等；局部变量只能用final

        // 题2：构造方法的特点？
        // ① 方法名与类名相同
        // ② 没有返回值类型
        // ③ 通过new关键字调用
        // ④ 若无自定义构造方法，系统默认提供无参构造
        // ⑤ 可以重载

        // 题3：this关键字的作用？
        // ① 区分同名的局部变量和成员变量
        // ② 调用本类的其他构造方法 this(...)
        // ③ 调用本类的成员方法

        // 题4：static修饰的变量和方法有什么特点？
        // ① 随类的加载而加载，优先于对象存在
        // ② 被所有对象共享
        // ③ 通过 类名.静态成员 来调用
        // ④ 静态方法中不能访问非静态成员（成员变量/成员方法/this）
    }

    /**
     * 【第05章】练习题：定义一个Student类
     */
    // -- Student类定义见下方 ch05StudentClass --

    /**
     * 【第05章】练习题：定义一个计算器类Calculator
     */
    // -- Calculator类定义见下方 ch05CalculatorClass --
}

// ==================== 分离的类定义 ====================

/**
 * 【第05章练习】Student类 - 演示封装、构造方法重载、this、static
 */
class Student {
    // 成员变量（private封装）
    private String name;
    private int age;
    // 静态变量（共享数据）
    private static String school = "优极限学堂";

    // 无参构造方法
    public Student() {}

    // 有参构造方法
    public Student(String name) {
        this.name = name;
    }

    // 有参构造方法 - 通过this调用其他构造方法
    public Student(String name, int age) {
        this(name);  // 调用上面的构造方法，必须在第一行
        this.age = age;
    }

    // getter/setter
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) {
        if (age < 0 || age > 130) {
            this.age = 0;
        } else {
            this.age = age;
        }
    }

    public static String getSchool() { return school; }
    public static void setSchool(String school) { Student.school = school; }

    // 成员方法
    public void study() {
        System.out.println(name + "在学习");
    }

    // 静态方法
    public static void showSchool() {
        // System.out.println(name); // 编译错误！静态方法不能访问成员变量
        System.out.println("学校：" + school);
    }
}

/**
 * 【第05章练习】Calculator类 - 演示成员变量、成员方法
 */
class Calculator {
    private String brand;  // 品牌
    private double size;   // 尺寸

    public Calculator() {}

    public Calculator(String brand, double size) {
        this.brand = brand;
        this.size = size;
    }

    // 加法
    public double add(double a, double b) {
        return a + b;
    }

    // 减法
    public double sub(double a, double b) {
        return a - b;
    }

    // 显示计算器信息
    public void showInfo() {
        System.out.println("品牌：" + brand + "，尺寸：" + size + "寸");
    }
}


// ==================== 第06章 数组（进阶） ====================

/**
 * 【第06章】数组排序和查找算法
 */
class ArrayAdvanced {
    /**
     * 冒泡排序（升序）- 优化版
     */
    public static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            boolean flag = true; // 假设已排好
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    flag = false;
                }
            }
            if (flag) break; // 已排好，提前结束
        }
    }

    /**
     * 选择排序（升序）
     */
    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            }
        }
    }

    /**
     * 二分查找（数组必须有序）
     * @return 找到返回索引，未找到返回-1
     */
    public static int binarySearch(int[] arr, int value) {
        int min = 0;
        int max = arr.length - 1;
        while (min <= max) {
            int mid = (min + max) / 2;
            if (arr[mid] > value) {
                max = mid - 1;
            } else if (arr[mid] < value) {
                min = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

    /**
     * 线性查找
     */
    public static int seqSearch(int[] arr, int value) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) return i;
        }
        return -1;
    }

    // 测试
    public static void test() {
        System.out.println("===== 第06章 数组（进阶） =====");

        int[] arr1 = {3, 5, 1, 2, 4};
        bubbleSort(arr1);
        System.out.println("冒泡排序：" + java.util.Arrays.toString(arr1));

        int[] arr2 = {9, 3, 7, 1, 5};
        selectionSort(arr2);
        System.out.println("选择排序：" + java.util.Arrays.toString(arr2));

        int[] sortedArr = {0, 2, 4, 6, 8, 10, 12, 14, 16, 18};
        System.out.println("二分查找18：" + binarySearch(sortedArr, 18));
        System.out.println("二分查找7：" + binarySearch(sortedArr, 7));
    }
}


// ==================== 第07章 面向对象编程（进阶） ====================

/**
 * 【第07章】封装 - 访问修饰符
 */
class EncapsulationDemo {
    private String name;    // 本类可见
    int age;                // 本包可见(default)
    protected String email; // 本包+子类可见
    public String phone;    // 所有类可见
}

// ---------- 继承 ----------

/**
 * 父类 - 动物
 */
class Animal {
    private String name;

    public Animal() {}
    public Animal(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public void eat() {
        System.out.println(name + "在吃东西");
    }

    // final方法，子类不能重写
    public final void breathe() {
        System.out.println("呼吸中...");
    }
}

/**
 * 子类 - 狗（继承Animal）
 */
class Dog extends Animal {
    private String breed; // 品种

    public Dog() {}
    public Dog(String name, String breed) {
        super(name); // 调用父类有参构造，必须在第一行
        this.breed = breed;
    }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    // 重写父类的eat方法
    @Override
    public void eat() {
        super.eat(); // 调用父类的方法
        System.out.println("狗在啃骨头");
    }

    // 子类特有方法
    public void watchDoor() {
        System.out.println(getName() + "在看门");
    }

    // 重写toString
    @Override
    public String toString() {
        return "Dog[name=" + getName() + ", breed=" + breed + "]";
    }

    // 重写equals
    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (this == obj) return true;
        if (obj instanceof Dog) {
            Dog other = (Dog) obj;
            return this.getName().equals(other.getName())
                && this.breed.equals(other.breed);
        }
        return false;
    }
}

// ---------- 多态 ----------

/**
 * 多态演示
 */
class PolymorphismDemo {
    // 使用父类做形参，实参可以是任意子类
    public static void feed(Animal animal) {
        animal.eat(); // 动态绑定，调用实际对象的方法
    }

    public static void test() {
        System.out.println("===== 第07章 面向对象编程（进阶） =====");

        // 向上转型
        Animal a = new Dog("旺财", "金毛");
        a.eat(); // 调用Dog重写后的eat
        // a.watchDoor(); // 编译错误！父类引用不能调用子类特有方法

        // 向下转型
        if (a instanceof Dog) {
            Dog d = (Dog) a;
            d.watchDoor(); // 可以调用子类特有方法
        }

        // 多态：同一个方法，不同对象不同行为
        feed(new Dog("大黄", "土狗"));
        // 如果用Cat类：feed(new Cat("咪咪"));
    }
}

// ---------- 抽象类 ----------

/**
 * 抽象类 - 图形
 */
abstract class Shape {
    String name;

    public Shape(String name) {
        this.name = name;
    }

    // 抽象方法 - 子类必须实现
    public abstract double area();
    public abstract double perimeter();

    // 普通方法
    public void show() {
        System.out.println(name + "的面积：" + area() + "，周长：" + perimeter());
    }
}

/**
 * 圆形 - 实现抽象类
 */
class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super("圆形");
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }
}

/**
 * 矩形 - 实现抽象类
 */
class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        super("矩形");
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }
}

// ---------- 接口 ----------

/**
 * 接口 - 飞翔
 */
interface Flyable {
    // 全局静态常量
    double MAX_HEIGHT = 10000;

    // 抽象方法
    void fly();
    void land();

    // JDK8+ 默认方法
    default void showStatus() {
        System.out.println("飞行中，最大高度：" + MAX_HEIGHT);
    }

    // JDK8+ 静态方法
    static void check() {
        System.out.println("飞行检查完毕");
    }
}

/**
 * 接口 - 游泳
 */
interface Swimmable {
    void swim();
}

/**
 * 鸟类 - 实现多个接口
 */
class Bird implements Flyable, Swimmable {
    private String name;

    public Bird(String name) {
        this.name = name;
    }

    @Override
    public void fly() {
        System.out.println(name + "在天空飞翔");
    }

    @Override
    public void land() {
        System.out.println(name + "降落到地面");
    }

    @Override
    public void swim() {
        System.out.println(name + "在水面游泳");
    }
}

// ---------- 内部类 ----------

/**
 * 外部类 - 演示各种内部类
 */
class OuterClass {
    private String name = "外部类";
    private static String staticName = "外部类静态变量";

    // 1. 成员内部类
    class MemberInner {
        public void show() {
            System.out.println("成员内部类访问：" + name); // 可访问外部类成员
        }
    }

    // 2. 静态内部类
    static class StaticInner {
        public void show() {
            // System.out.println(name); // 编译错误，不能访问非静态成员
            System.out.println("静态内部类访问：" + staticName);
        }
    }

    // 3. 局部内部类（在方法中）
    public void localInnerTest() {
        final int num = 100;
        class LocalInner {
            public void show() {
                System.out.println("局部内部类：" + name + ", num=" + num);
            }
        }
        new LocalInner().show();
    }

    // 4. 匿名内部类
    public void anonymousInnerTest() {
        // 创建一个匿名子类
        Animal cat = new Animal("咪咪") {
            @Override
            public void eat() {
                System.out.println(getName() + "在吃鱼");
            }
        };
        cat.eat();
    }
}


// ==================== 综合测试入口 ====================

class TestRunner {
    public static void main(String[] args) {
        System.out.println("=========== Java基础语法综合测试Demo ===========\n");

        // 第01章
        JavaTestDemo.ch01Exercise();

        // 第03章
        JavaTestDemo.ch03Exercises();

        // 第04章
        JavaTestDemo.ch04Exercises();

        // 第06章
        ArrayAdvanced.test();

        // 第05章 - Student类
        System.out.println("\n===== 第05章 OOP基础 =====");
        Student stu = new Student("小明", 18);
        stu.study();
        Student.showSchool();

        Calculator calc = new Calculator("卡西欧", 5.5);
        calc.showInfo();
        System.out.println("3.5 + 2.1 = " + calc.add(3.5, 2.1));

        // 第07章 - 多态
        PolymorphismDemo.test();

        // 第07章 - 抽象类
        Shape circle = new Circle(5);
        Shape rect = new Rectangle(4, 6);
        circle.show();
        rect.show();

        // 第07章 - 接口
        Bird bird = new Bird("海鸥");
        bird.fly();
        bird.swim();
        Flyable.check();

        // 第07章 - 内部类
        System.out.println("\n===== 内部类演示 =====");
        OuterClass outer = new OuterClass();
        OuterClass.MemberInner memberInner = outer.new MemberInner();
        memberInner.show();

        OuterClass.StaticInner staticInner = new OuterClass.StaticInner();
        staticInner.show();

        outer.localInnerTest();
        outer.anonymousInnerTest();

        System.out.println("\n=========== 测试结束 ===========");
    }
}
