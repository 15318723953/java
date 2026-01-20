public class demo2 {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        int a = 0;
        a = a + 1;
        a = a + 2 - 1;
        a = a + 2 - 1;
        a = a - 1;
        a = a + 1;
        System.out.println(a);
        // 整数类型的变量取值范围
        /*
         * byte: 1 字节，取值范围 -128 到 127
         * short: 2 字节，取值范围 -32768 到 32767 
         * int: 4 字节，取值范围 -2147483648 到 2147483647
         * long: 8 字节，取值范围 -9223372036854775808 到 9223372036854775807
         */
        // byte b = 128; // 编译错误，byte 类型的变量取值范围是 -128 到 127
        byte b = 111;
        System.out.println(b);
        short s = 32767; // 编译通过，short 类型的变量取值范围是 -32768 到 32767
        System.out.println(s);
        int i = 2147483647; // 编译通过，int 类型的变量取值范围是 -2147483648 到 2147483647
        System.out.println(i);
        long l = 9223372036854775807L; // 编译通过，long 类型的变量取值范围是 -9223372036854775808 到 9223372036854775807如果要定义 long 类型的变量，需要在数字后面加上 L 或 l
        System.out.println(l);
        // 小数类型的变量取值范围
        /*
         * float: 4 字节，取值范围 -3.4028235E38 到 3.4028235E38
         * double: 8 字节，取值范围 -1.7976931348623157E308 到 1.7976931348623157E308
         */
        float f = 3.4028235E38F; // 编译通过，float 类型的变量取值范围是 -3.4028235E38 到 3.4028235E38
        System.out.println(f);
        double d = 1.7976931348623157E308; // 编译通过，double 类型的变量取值范围是 -1.7976931348623157E308 到 1.7976931348623157E308
        System.out.println(d);
        // 字符类型的变量取值范围
        
        char c = 'A'; 
        System.out.println(c);

        String name = "赵增兴";
        int age = 18;
        char sex = '男';
        double height = 1.75;
        System.out.println("姓名：" + name);
        System.out.println("年龄：" + age);
        System.out.println("性别：" + sex);
        System.out.println("身高：" + height);
    }
}
