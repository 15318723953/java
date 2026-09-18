public class frog extends anmial {
    @Override
    public void eat() {
        System.out.println("青蛙在吃虫子");
    }

    public frog() {
    }

    public frog(String name, int age) {
        super(name, age);
    }
}
