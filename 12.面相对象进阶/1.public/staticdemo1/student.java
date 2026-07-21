package staticdemo1;

public class student {
    // 成员变量
    private String name;
    private int age;
    private char sex;
      // static 静态变量 teacherName赋值之后所有对象都共享,并且可以直接从类名调用
    public static String teacherName;
  
    // 成员方法
    public student() {
    }

    public student(String name, int age, char sex) {
        this.name = name;
        this.age = age;
        this.sex = sex;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public char getSex(){
        return sex;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setAge(int age){
        this.age=age;
    }
    public void setSex(char sex){
        this.sex=sex;
    }
    public void study(){
        System.out.println("姓名："+name+"，年龄："+age+"，性别："+sex+"正在学习，老师："+teacherName);
    }
    // 静态方法
    // 多用在测试类和工具类中
    // 工具类:提供一些公共的方法,用于处理一些公共的任务
    // javabean类:描述一类的事物的类,比如学生类,老师类等
    // 测试类:用于测试javabean类的方法
    // javabean类很少使用静态方法,因为静态方法不能访问非静态属性,只能访问静态属性
    // 静态方法可以直接从类名调用,不需要创建对象
    // 静态方法中不能使用this关键字,不能使用非静态属性
    // 静态方法没有this关键字,只能使用静态,非静态可以访问所有
    public static void printTeacherName(){
        System.out.println("老师："+teacherName);
    }
}
