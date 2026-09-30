public class person implements Cloneable { // 必须实现这个标记接口,否则 super.clone() 会抛异常
    String name;
    int age;
    String sex;
    // 引用类型字段,用来演示浅拷贝和深拷贝的区别
    Address addr;
    int[] arr;
    public person(String name, int age, String sex, Address addr) {
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.addr = addr;
        this.arr = new int[3];
        this.arr[0] = 100;
        this.arr[1] = 200;
        this.arr[2] = 300;
    }

    @Override
    public String toString() {
        return "name:" + name + ",age:" + age + ",sex:" + sex + ",addr:" + addr + ",arr:" + arr[0];
    }

    // 浅拷贝:super.clone() 复制的是字段的值,addr 复制的是地址
    // 所以两个 person 对象共用同一个 Address
    @Override
    public person clone() {
        try {
            return (person) super.clone();
        } catch (CloneNotSupportedException e) {
            // 已经实现了 Cloneable,这里不可能执行到
            throw new AssertionError(e);
        }
    }

    // 深拷贝:先克隆自己,再把所有引用类型字段(addr、arr)各自克隆一份
    public person deepClone() {
        try {
            person p = (person) super.clone();
            p.addr = this.addr.clone();
            // 数组同样是引用类型,super.clone() 只复制了数组的地址,必须再克隆一次内容
            // int[] 是基本类型数组,clone() 后元素就是独立的,不需要循环
            p.arr = this.arr.clone();
            return p;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}