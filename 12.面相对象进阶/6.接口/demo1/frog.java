public class frog extends anmial implements swim {
    @Override
    public void eat() {
        System.out.println("青蛙在吃虫子");
    }
    @Override
    public void swim() {
        System.out.println("青蛙在蛙泳");
    }
    public frog() {
    }

    public frog(String name, int age) {
        super(name, age);
    }
}
