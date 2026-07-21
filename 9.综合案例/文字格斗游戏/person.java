public class person {
    String name;
    int health;
    int gongJiLI;
    public person(String name, int health, int gongJiLI) {
        this.name = name;
        this.health = health;
        this.gongJiLI = gongJiLI;
    }
    public void attack(person target) {
        target.health -= gongJiLI;
        System.out.printf("%s攻击了%s造成了%d点伤害,还剩%d点血量\n", name, target.name, gongJiLI, target.health);
        if (target.health <= 0) {
            System.out.println(target.name + "被攻击了" + gongJiLI + "点伤害,被杀死了");
        }
    }
}
