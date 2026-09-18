// 抽象类的子类,要么重写抽象类的所有的抽象方法,要么子类也是抽象类
public abstract class teacher extends person {
    
    public teacher() {
    }
    public teacher(String name, int age) {
        super(name, age);
    }
    
}
