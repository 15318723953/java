public class index {
    public static void main(String[] args) {
        interImpl interImpl = new interImpl();
        interImpl.method1();
        interImpl.method2();
        // 只可以在接口中调用静态方法,不能在实现类中调用
        inter.method3();
        // 报错
        // inter.method4();
    }
}
