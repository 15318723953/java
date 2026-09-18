public class pingpongAthleate extends athlete implements speakEnglish {
    public pingpongAthleate(String name, int age) {
        super(name, age);
    }

    @Override
    public void study() {
        System.out.println("我在学习乒乓球");
    }
    
    @Override
    public void speakEnglish() {
        System.out.println("我在讲英语");
    }
    
}
