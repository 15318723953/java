public class teacher extends person {
    // 定义方法
    @Override
    public void show(){
        System.out.println("老师的名字是"+getName()+"，年龄是"+getAge());
    }
}
