package edu.hut.zh;

public class StringDemo {
    public static void main(String[] args) {

        //String是不可变的,如下String创建了"abc",指向"abc",str2也是指向abc,其地址是一样的
        //str只是指向了"abc",并非真正拥有"abc"
        //创建str 指向"abc"
        String str = "abc";
        //        打印str的内容及地址
        System.out.println(str + "地址" + System.identityHashCode(str));
        //        str = "bcd";
        //        System.out.println(str + "地址" + System.identityHashCode(str));
        //        创建str2 指向"abc",可知str和str2地址一样
        String str2 = "abc";
        System.out.println(str2 + "地址" + System.identityHashCode(str2));
        //        此时改变只是改变str2的指向,"abc"对应的地址还是没变
        str2 = "bcd";
        System.out.println(str + "地址" + System.identityHashCode(str));
        System.out.println(str2 + "地址" + System.identityHashCode(str2));

    }
}
