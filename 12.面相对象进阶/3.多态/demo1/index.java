public class index {
    public static void main(String[] args) {
        // 什么是多态:同类型的对象表现出不同的形态
        // 多态的前提
        // 1.继承
        // 2.重写
        // 多态调用成员的特点
        // 变量调用:编译看左边,运行也看左边
        // 方法调用:编译看左边,运行看右边
        // 多态的优势
        // 在多态形式下,右边对象可以实现解耦合,便于扩展和维护
        // 定义方法的时候,使用父类型作为参数,可以接受所有子类对象,便于书写代码
        // 多态的弊端
        // 不能调用子类的特有方法
        // 解决方案
        // 强制类型转换(子类)类名

        // 创建父类对象
        // 创建两个对象,并且调用register方法

        children c = new children();
        c.setName("李四");
        c.setAge(12);
        teacher t = new teacher();
        t.setName("王老师");
        t.setAge(30);
        register(c);
        register(t);

    }

    public static void register(person p) {
        p.show();
    }
}
