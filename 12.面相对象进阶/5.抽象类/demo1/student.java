

public class student extends person {

    public student() {
    }
    public student(String name, int age) {
        super(name, age);
    }

    @Override
    public void work() {
        System.out.println("学生在学习");
    }

    
}
