
public class index {
    public static void main(String[] args) {
        // 创建对象(多态方式)
        // Fu f = new Zi()
        Animal a = new Dog();
        // 成员方法:结果为狗,看的是右侧子类
         // 编译看左边:javac编译的时候,会看左侧的父类中有没有这个方法,如果有,编译成功,没有则编译失败
         // 运行看右边:当java运行代码的时候,实际使用的是子类中的代码
        a.show();
        // 变量:结果是动物,看的是左侧父类
        // 编译看左边:javac编译的时候,会看左侧的父类中有没有这个变量,如果有,编译成功,没有则编译失败
        // 运行也看左边:java运行代码是,实际获取的就是左边父类的值
        System.out.println(a.name);
    }
}

public class Animal {
    // 定义属性
    String name = "动物";

    public void show() {
        System.out.println(this.name + "是一个动物");
    }
}

public class Dog extends Animal {
    // 定义属性
    String name = "狗";

    // 定义方法
    @Override
    public void show() {
        System.out.println(this.name + "是一个狗");
    }
}

public class Cat extends Animal {
    // 定义属性
    String name = "猫";

    // 定义方法
    @Override
    public void show() {
        System.out.println(this.name + "是一个猫");
    }
}