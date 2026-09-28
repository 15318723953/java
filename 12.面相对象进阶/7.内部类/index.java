public class index { // 外部类
    // 什么是内部类
    // 内部类,是指在类中定义的类,可以访问外部类的所有成员,包括私有成员
    // 内部类的事物是外部类的一部分,内部类单独出现没有意义
    // 外部类使用内部类的方法和属性,需要先创建内部类的对象,再调用方法
    // 成员内部类
    // 写在成员位置的,属于外部类的成员,并且不被static修饰,所以不能被外部类直接访问,被static修饰的为静态内部类,可以被外部类直接访问
    // 成员内部类可以被一些修饰符进行修饰,比如public,protected,default,static,private等
    // 成员内部类中在jdk16之前是不能定义静态变量
    // 示例
    // public class newCar { // 外部类
    //     String carName;
    //     int carAge;
    //     String carColor;
    //     public class Engine {
    //         String engineName;
    //         int engineAge;
    //         public void method() {
    //             System.out.println(carName);
    //             System.out.println(engineName);
    //         }
    //     }
    //     public void show() {
    //         System.out.println(carName);
    //         // 创建内部类对象，再访问其成员
    //         Engine e = new Engine();
    //         System.out.println(e.engineName);
    //     }
    // }
    // 静态内部类只能方位外部类中静态变量和静态方法,如果想访问非静态的需要创建对象
    // 局部内部类,是指在方法中定义的类,只能在方法中使用,不能被外部类直接访问,可以直接访问外部类的成员,也可以访问方法内的局部变量
    
    // 匿名内部类本质是哪个就是隐藏了名字的内部类
    public static void main(String[] args) {
        newCar car = new newCar();
        car.carName = "奔驰";
        car.carAge = 10;
        car.carColor = "红色";
        car.show();
    }

}
