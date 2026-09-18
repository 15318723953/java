public class dog extends anmial {
    @Override
    public void eat() {
        System.out.println("狗在吃骨头");
    }
    public dog() {
    }
    public dog(String name, int age) {
        super(name, age);
    }
}
