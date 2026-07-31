public class index {
    public static void main(String[] args) {
        // 创建子类对象
        Dog d = new Dog();
        d.setColor("黑色");
        d.setAge(2);
        Cat c = new Cat();
        c.setColor("灰颜色");
        c.setAge(3);
        // 创建人对象
        Person p = new Person();
        p.setName("老王");
        p.setAge(30);
        Person p1 = new Person();
        p1.setName("老李");
        p1.setAge(25);
        // 调用方法

        p.keepPet(d, "狗粮");
        p1.keepPet(c, "猫粮");
    }
}

public class Animal {
    // 定义属性
    private String color;
    private int age;

    // 定义方法
    public void setColor(String color) {
        this.color = color;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getColor() {
        return color;
    }

    public int getAge() {
        return age;
    }

    public void eat(String food) {
        System.out.println("动物的颜色是" + this.color + "，年龄是" + this.age + "，正在吃" + food);
    }

}

public class Person {
    private String name;
    private int age;

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void keepPet(Animal a, String food) {
        if (a instanceof Dog) {
            System.out
                    .println("年龄为" + this.getAge() + "的" + this.name + "养了只" + a.getColor() + "的" + a.getAge() + "岁的狗");
        } else if (a instanceof Cat) {
            System.out
                    .println("年龄为" + this.getAge() + "的" + this.name + "养了只" + a.getColor() + "的" + a.getAge() + "岁的猫");
        }
        a.eat(food);
        if (a instanceof Dog d) {
            d.lookHome();
        } else if (a instanceof Cat c) {
            c.catchMouse();
        }
    }

}

public class Dog extends Animal {
    public void eat(String food) {
        System.out.println(this.getAge() + "岁" + this.getColor() + "的狗两只前腿死死的抱住" + food + "猛吃");
    }

    public void lookHome() {
        System.out.println("狗的颜色是" + this.getColor() + "，年龄是" + this.getAge() + "，正在看家");
    }
}

public class Cat extends Animal {
    public void eat(String food) {
        System.out.println(this.getAge() + "岁" + this.getColor() + "的猫眯着眼睛侧着头吃" + food);
    }

    public void catchMouse() {
        System.out.println("猫的颜色是" + this.getColor() + "，年龄是" + this.getAge() + "，正在抓老鼠");
    }
}
