public class basketballPlayer extends player {
    public basketballPlayer(String name, int age) {
        super(name, age);
    }
    
    @Override
    public void teach() {
        System.out.println("我在教篮球");
    }
}
