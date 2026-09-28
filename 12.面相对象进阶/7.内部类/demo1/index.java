package demo1;

import demo1.outer.inner;

public class index {
    public static void main(String[] args) {
        // 成员内部类
        // 写在成员位置的,属于外部类的成员,并且不被static修饰,所以不能被外部类直接访问,被static修饰的为静态内部类,可以被外部类直接访问
        // 成员内部类可以被一些修饰符进行修饰,比如public,protected,default,static,private等
        // 成员内部类中在jdk16之前是不能定义静态变量
        // 获取成员内部类对象的两种方式
        // 1. 外部类编写方法,对外提供内部类对象
        // 2. 直接创建
        // 示例
        outer.inner oi = new outer().new inner();
        // 静态内部类只能方位外部类中静态变量和静态方法,如果想访问非静态的需要创建对象
        outer.inner2 o2 = new outer.inner2();
        o2.method();
        o2.method2();
        // 非静态内部类,可以直接访问外部类的成员,也可以访问方法内的局部变量
        outer o = new outer();
        o.method3();
        
    }
}
