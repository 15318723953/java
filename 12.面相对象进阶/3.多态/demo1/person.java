public class person {
    // 定义属性
    private String name;
    private int age;

    // 定义方法
    public person() {
    }

    public person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // 定义方法
    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setAge(int age){
        this.age = age;
    }

    public void show() {
        System.out.println(name + "," + age);
    }
}
