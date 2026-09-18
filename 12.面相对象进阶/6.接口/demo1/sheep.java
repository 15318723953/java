public class sheep extends anmial {
    @Override
    public void eat() {
        System.out.println("羊在吃草");
    }
    public sheep() {
    }
    public sheep(String name, int age) {
        super(name, age);
    }
}
