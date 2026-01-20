public class ValueDemo1 {
    // public 公共的 static 静态的 void 无返回值 main 主方法程序的主入口 String[] args 字符串数组
    public static void main(String[] args) {
        // 输出语句
        System.out.println("s阿萨德!");
        System.out.println('a');
        System.out.println(123);
        System.out.println(12.3);
        System.out.println(true);
        System.out.println(false);
        // null不能直接打印
        System.out.println("null");
        System.out.println("s\t制表符");
        System.out.println("s\n换行符");
        // 变量
        // 数据类型:限定了变量能存储的类型
        // Bug修复: 将'string'改为'String'，因为在Java中，字符串类型是'String'，而不是'string'
        String name = "张三";
        double age = 18.0;
        boolean sex = true;
        int number = 10;
        // 原代码中 'Null' 类型错误，Java 中表示空值使用 'Object' 类型或 'null' 关键字本身
        Object nullValue = null;
        System.out.println(name);
        System.out.println(age);
        System.out.println(sex);
        System.out.println(number);
        int a = 10, b = 20, c = 30; // 同时声明多个变量并赋值
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
// \t 制表符,在打印的时候将前面的字符补齐到8或8的倍数 \n 换行符 \r 回车符 \b 退格符 \f 换页符 \' 单引号 \" 双引号 \\ 反斜杠
// \ 反斜杠
// "s阿萨德!" 字符串字面量,双引号包裹内容无限制 'a'字符字面量,有单引导包裹并且内容只能有一个, 123 整数字面量,无引导包裹的数字, 12.3
// 浮点数字面量,无引导包裹的小数, true 布尔值字面量,无引导包裹的布尔值, null 空值字面量,无引导包裹的空值,
// int 整数类型 double 浮点类型 String 字符串类型 boolean 布尔类型 Null 空类型
//