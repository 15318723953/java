public class index {
    public static void main(String[] args) {
        // 为什么要使用接口
        // 接口是一种规则
        // 接口可以定义共性的方法和属性,所有的实现类都可以调用
        
        // 接口的定义
        // interface 接口名 {
        //     // 定义属性
        //     // 定义方法
        // }
        // 接口不能实例化
        // 接口和类之间是实现关系,通过implements关键字实现
        // 接口的子类,必须重写接口中的所有的方法,要么子类是抽象类
        // 接口可以单实现,也可以多实现
        // 示例: public class animal implements frog, sheep {
        //     @Override
        //     public void jump() {
        //         System.out.println("在跳跃");
        //     }
        //     @Override
        //     public void eat() {
        //         System.out.println("在吃草");
        //     }
        // }
        
        // 实现类还可以再继承一个类的同时实现多个接口
        // 示例: public class sheep extends anmial implements frog, sheep {
        //     @Override
        //     public void jump() {
        //         System.out.println("在跳跃");
        //     }
        //     @Override
        //     public void eat() {
        //         System.out.println("在吃草");
        //     }
        // }
        // 接口中成员的特点
        // 成员变量: 接口中的属性都是常量,不能被修改 默认修饰符public static final
        // 构造方法: 接口中不能定义构造方法
        // 方法: 接口中的方法都是抽象方法,不能有方法体 默认修饰符public abstract
        // jdk8中,接口中可以定义默认方法,也可以定义静态方法
        // jdk9中,接口中可以定义私有方法,也可以定义私有静态方法
        // 为什么要定义私有方法,私有静态方法
        // 1.为了解决接口升级问题.当接口升级之后,实现类必须重写接口中的所有方法,如果不重写,会报错
        // 2.jdk8定义默认方法格式为: public default 方法名() {
        // }
        // 3.私有方法,私有静态方法,只能在接口中调用,不能在实现类中调用
        // 示例: private void 私有方法() {
        //     // 方法体体
        // }
        // 示例: private static void 私有静态方法() {
        //     // 方法体体
        // }
        // 默认方法不是抽象方法,所有不强制被重写,如果被重写,重写的时候去掉default关键字
        // public可以被省略,default不能被省略
        // 如果实现了多个接口,多个接口中存在相同名字的默认方法,子类必须对该方法进行重新
        
        // 接口和类之间的关系
        // 类和类之间的关系
        // 继承关系,只能单继承,不能多继承
        // 接口和类之间的关系
        // 接口可以单实现,也可以多实现,还可以继承其他类
        // 接口和接口之间的关系
        // 接口可以继承其他接口,可以单继承也可以多继承


        // 不同接口方法重名,只需要重新一次就可以
       
        // 接口的多态
        // 接口的多态,是指接口的实现类,可以调用接口的方法,但是调用的是实现类的方法
        // 示例: public void jump() {
        //     System.out.println("在跳跃");
        // }
        // 示例: public void eat() {
        //     System.out.println("在吃草");
        // }
        // 适配器设计模式
        // 把一个类的接口转换成客户端期望的另一个接口，让原本接口不兼容、不能一起工作的类可以一起工作。
        

        dog d = new dog();
        d.swim();
        d.eat();
        frog f = new frog();
        f.swim();
        f.eat();
    }
}
