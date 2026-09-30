public class index {
    public static void main(String[] args) {
        // object类代表所有类的父类
        // 所有类的实例对象都继承自object类
        // 所以类的实例对象都有object类的方法

        // 例如: toString()
        // 用于将对象转换为字符串
        // 默认实现: 返回对象的内存地址
        Object obj = new Object();
        System.out.println(obj.toString());
        // equals() 方法 用于判断两个对象是否相等
        // 默认实现: 比较对象的内存地址是否相同等价
        System.out.println(obj.equals(obj));

        // clone() 方法 用于创建对象的拷贝
        // 注意: Object.clone() 是 protected 的,外部类不能直接调用,下面这行会编译报错
        // System.out.println(obj.clone());

        person p1 = new person("张三", 18, "男", new Address("北京", "朝阳区"));
        person p2 = p1.clone();
        System.out.println("p1 = " + p1);
        System.out.println("p2 = " + p2);
        // false: p2 是克隆出来的新对象,和 p1 不是同一个
        System.out.println("p1 == p2 ? " + (p1 == p2));

        // 浅拷贝的坑: 修改 p2 的 addr, p1 也跟着变了,因为两者共用同一个 Address
        System.out.println("--- 浅拷贝: 修改 p2.addr.city = 上海 ---");
        p2.addr.city = "上海";
        p2.arr[0] = 400;
        p2.name = "李四";
        System.out.println("p1 = " + p1);
        System.out.println("p2 = " + p2);

        // 深拷贝: 修改 p3 的 addr, p1 不受影响
        person p3 = p1.deepClone();
        System.out.println("--- 深拷贝: 修改 p3.addr.city = 广州 ---");
        p3.addr.city = "广州";
        p3.arr[0] = 500;
        System.out.println("p1 = " + p1);
        System.out.println("p3 = " + p3);

        // finalize() 方法 用于在对象被垃圾回收时调用
        // 默认实现: 空方法

    }
}