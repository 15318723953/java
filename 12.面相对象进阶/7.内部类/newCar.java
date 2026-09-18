public class newCar { // 外部类
    String carName;
    int carAge;
    String carColor;

    public class Engine {
        String engineName;
        int engineAge;

        public void method() {
            System.out.println(carName);
            System.out.println(engineName);
        }
    }

    public void show() {
        System.out.println(carName);
        // 创建内部类对象，再访问其成员
        Engine e = new Engine();
        System.out.println(e.engineName);

    }
}
