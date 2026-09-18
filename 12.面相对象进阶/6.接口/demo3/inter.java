
public interface inter {
    // jdk8中,接口中可以定义默认方法,也可以定义静态方法
    // jdk9中,接口中可以定义私有方法,也可以定义私有静态方法
    // 为什么要定义私有方法,私有静态方法
    // 1.为了解决接口升级问题.当接口升级之后,实现类必须重写接口中的所有方法,如果不重写,会报错
    // 2.jdk8定义默认方法格式为: public default 方法名() {
    // }
    // 3.私有方法,私有静态方法,只能在接口中调用,不能在实现类中调用
    // 示例: private void 私有方法() {
    // // 方法体体
    // }
    // 示例: private static void 私有静态方法() {
    // // 方法体体
    // }
    // 默认方法不是抽象方法,所有不强制被重写,如果被重写,重写的时候去掉default关键字
    // public可以被省略,default不能被省略
    // 如果实现了多个接口,多个接口中存在相同名字的默认方法,子类必须对该方法进行重新
    void method1();

    default void method2() {
        System.out.println("默认方法");
    }
    // 静态方法是不可以重新定义的
    static void method3() {
        System.out.println("静态方法");
    }
    // 私有方法,只能在接口内部中调用,不能在实现类中调用,不可以在外部调用
    // 静态私有方法,只能在接口中调用,不能在实现类中调用
    private void method4() {
        System.out.println("私有方法");
    }
}