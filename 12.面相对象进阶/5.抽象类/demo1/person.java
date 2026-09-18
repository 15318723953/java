public abstract class person {

    private String name;
    private int age;

    public person() {
    }

    public person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public abstract void work();

    // 抽象类中可以没有抽象方法
    public void sleep() {
        System.out.println("睡觉");
    }

}
