package staticdemo1;

public class studentText {
    // 封装:对象代表什么就得封装对应的数据,并提供数据对应的行为
    public static void main(String[] args) {
        student s1 = new student("张三", 18, '男');
        s1.teacherName = "王老师";
        s1.setAge(19);
        s1.study();
        student s2 = new student("李四", 20, '女');
        // 非静态属性不赋值时teacherName为null
        // 静态属性赋值之后会将teacherName赋值给所有对象
        s2.teacherName = "李老师";
        s2.study();
        s1.study();
    }
}
