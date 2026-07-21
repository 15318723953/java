public class 文字格斗游戏 {
    public static void main(String[] args) {
        person p1 = new person("乔峰", 100, 10);
        person p2 = new person("鸠摩智", 100, 5);
        p1.attack(p2);
        p2.attack(p1);
        while (p1.health > 0 && p2.health > 0) {
            p1.attack(p2);
            if(p2.health <= 0) {
                System.out.println(p1.name + "赢了");
                break;
            }
            p2.attack(p1);
        }
    }
}
