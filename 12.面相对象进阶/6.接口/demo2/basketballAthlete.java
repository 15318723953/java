public class basketballAthlete extends athlete {
    public basketballAthlete(String name, int age) {
        super(name, age);
    }
    
    @Override
    public void study() {
        System.out.println("我在学习篮球");
    }
}
