public class pingpongPlayer extends player implements speakEnglish {
    public pingpongPlayer(String name, int age) {
        super(name, age);
    }   
    
    @Override
    public void teach() {
        System.out.println("我在教乒乓球");
    }
    
    @Override
    public void speakEnglish() {
        System.out.println("我在讲英语");
    }
}
