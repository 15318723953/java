public class dog extends anmial implements swim {
    @Override
    public void swim() {
        System.out.println("狗在狗刨");
    }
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
