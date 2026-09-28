package demo2;

public class index {
    public static void main(String[] args) {
        // 匿名内部类的书写格式
        // new 接口名() {
        //     @Override
        //     public void 方法名() {
        //         // 方法体
        //     }
        // };
        new Swim() {
            @Override
            public void swim() {
                System.out.println("我会游泳");
            }
        };
        
    }
}
