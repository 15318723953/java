public class index { // 外部类
    // 什么是内部类
    // 内部类,是指在类中定义的类,可以访问外部类的所有成员,包括私有成员
    // 内部类的事物是外部类的一部分,内部类单独出现没有意义
    // 外部类使用内部类的方法和属性,需要先创建内部类的对象,再调用方法
    public static void main(String[] args) {
        newCar car = new newCar();
        car.carName = "奔驰";
        car.carAge = 10;
        car.carColor = "红色";
        car.show();
    }

}
