public class Phone {
    String name;
    int price;
    // private 私有化只能在当前类中使用
    // 针对私有化的变量需要增加get和set方法
    private String color;
    // 标准的javabean类
    // 1. 所有属性都是私有化的
    // 2. 所有属性都有对应的get和set方法
    // 3. 所有方法都是公有的
    // 4. 所有方法的参数都是对象类型
    // 5. 类名要见名知义
    // 构造方法 用于初始化对象的属性
    // 构造方法的名称必须和类的名称相同,不能有返回值,可以有参数
    // 构造方法可以有多个,但是只能有一个默认构造方法
    // 默认构造方法 用于初始化对象的属性
    // 成员变量:方法外的变量
    // 局部变量:方法内的变量
    // 局部变量的生命周期和方法的生命周期相同
    // 成员变量的生命周期和对象的生命周期相同
    public Phone() {
        // 空参构造方法
        // 如果没有写构造方法,虚拟机则会默认写一个空参构造方法
    }

    public Phone(String name, int price, String color) {
        // 带参构造方法 用于初始化对象的属性
        this.name = name;
        this.price = price;
        this.color = color;
    }

    public void call(String[] args) {
        System.out.println("打电话打电话打电话");
    }

    public void sendMessage(String[] args) {
        System.out.println("发短信发短信发短信");
    }

    public void playGame(String[] args) {
        System.out.println("玩游戏玩游戏玩游戏");
    }

    public void setColor(String color) {
        // this 区分成员变量和局部变量,如果成员变量和局部变量名相同,则需要使用this.成员变量名来区分
        // this代表调用者的地址值
        this.color = color;
    }

    public String getColor() {
        return color;
    }
    // 描述一类事物的类叫做 javabean 这种类没有main方法
    // 拥有main方法的类叫做测试类,可以调用javabean的方法,也可以调用其他类的方法

}