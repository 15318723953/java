public class index {
    public static void main(String[] args) {
        // 什么是包
        // 包是一个文件夹，用来管理隔帘不同功能的java类,方便后期维护
        // 包的命名规范：公司域名反写+包的作用,需要全部英文小写,见名知义 
        // 例如：com.baidu.imal.pet
        // 使用其他类的规则
        // 1. 使用同一个包的时候,不需要导包
        // 2. 使用java.lang包中的类,不需要导包
        // 3. 其他情况都需要导包 
        // 例如：import com.baidu.imal.pet.Dog;
        // 4. 如果同时使用两个包中的同名类,需要用全类名调用

        // final修饰符:最终的 不可改变的
        // 方法:不能被重写的方法
        // 例如:final void keepPet(Animal a, String food) {
        //     a.eat(food);
        // }
        // 类:不能被继承的类
        // 例如:final class Animal {
        //     // 定义属性
        //     private String color;
        //     private int age;
        // }
        // 变量:不能被重新赋值的变量为常量
        // 例如:final int a = 10;
        // final修饰的变量为基本数据类型:那么变量储存的值不能发生改变
        // final修饰的变量为引用数据类型:那么变量储存的地址不能发生改变,但是地址储存的对象可以发生改变

        // 权限修饰符
        // public:公共的,可以被其他类调用
        // default:默认的,只能被本包中的类调用
        // protected:受保护的,只能被本包中的类和子类调用
        // private:私有的,只能被本类调用

        // 代码块
        // 局部代码块:在方法中定义的代码块,只能在方法中调用,在局部代码块执行完之后,局部代码块中的变量会被销毁
        {
            System.out.println("局部代码块");
        }

        // 构造代码块:写在成员位置的代码块,把多个构造方法中重复的代码抽取出来,在创建本类对象时会优先于构造方法执行,用于初始化对象的属性
        // 静态代码块:通过static关键字修饰,随着类的加载而加载,并且自动触发,只执行一次
        // 业务场景:数据的初始化
        
    }
    {
        System.out.println("构造代码块");
    }
    static {
         System.out.println("静态代码块");
    }
}
