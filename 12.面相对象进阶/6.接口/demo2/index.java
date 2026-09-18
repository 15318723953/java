public class index {
    public static void main(String[] args) {
        // 

        pingpongPlayer p = new pingpongPlayer("张三", 18);
        p.speakEnglish();
        pingpongAthleate a = new pingpongAthleate("李四", 18);
        a.speakEnglish();
        a.study();
        basketballAthlete b = new basketballAthlete("王五", 18);
        b.study();
        basketballPlayer p2 = new basketballPlayer("赵六", 18);
        p2.teach();
    }
}
