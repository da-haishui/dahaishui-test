package edu.hut.zh;

public class Dog extends Animal {
    public Dog(String name, String color, int age) {


        //子类继承了父类的所有属性,不能真正的减少属性
        //但是构造方法可以减少参数的传入,以type举例
        super(name, color, age, '哺乳动物');
//        如上,无法实现减少属性,但可以减少所传参数,而super因为父类需要传四个参数,故需要固定一个值传过去
    }

    @Override
    public void eat() {
        System.out.println("Dog Eat");

    }

    @Override
    public void makeSound() {
        System.out.println("www");
    }
}
