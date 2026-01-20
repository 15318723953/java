
public class demo3 {
    public static void main(String[] args) {
        // 计算中的隐式转换
        // byte,short,char --> int --> long --> float --> double
        // 当byte,short,char三种类型的变量做运算时，结果为int型
        byte b1 = 2;
        byte b2 = 1;
        int b3 = b1 + b2;
        System.out.println(b3);
        // 当不同类型的数据混合运算时，结果为表达式中最大的数据类型
        int i1 = 1;
        float f1 = 1.0f;
        double d1 = 1.0;
        System.out.println(i1 + f1 + d1); // 3.0
        System.out.println(i1 + f1); // 2.0
        // 计算中的显示转换
        // 强制类型转换
        // 将一个取值范围大的数值或者变量赋值给另一个取值范围小的变量
        double d2 = 1.2;
        int f2 = (int) d2; // 强制类型转换
        System.out.println(f2);
        // 当相加中出现字符串时,会将其他类型的数据转换为字符串进行拼接
        System.out.println("123" + 1); // 1231
        System.out.println("123" + 1 + 2); // 12312
        System.out.println("123" + (1 + 2)); // 1233
        // 连续加的时候是从左往右进行的
        System.out.println(1 + 2 + "123"); // 3123\
        // 字符相加
        // 当字符与数字进行运算时,会将字符转换为对应的ASCII码值进行运算
        System.out.println('a' + 1); // 98
        System.out.println((char) ('a' + 1)); //
        // 自增运算符:++ 自减运算符:--
        // 赋值运算符
        // = += -= *= /= %= 底层都隐藏了强制类型转换
        int i2 = 1;
        i2 += 1; // i2 = i2 + 1;
        System.out.println(i2); // 2
        i2 *= 2; // i2 = i2 * 2;
        System.out.println(i2); // 4
        i2 %= 2; // i2 = i2 % 2;
        System.out.println(i2); // 0
        // 逻辑运算符
        // & | ! ^
        // 短路逻辑运算符 && || 当左边的表达式已经可以确定结果时,右边的表达式就不再执行
        int i3 = 1;
        int i4 = 2;
        System.out.println(i3 > i4 && i3 < i4); // false
        System.out.println(i3 > i4 || i3 < i4); // true
        // 三元运算符
        // 条件表达式 ? 表达式1 : 表达式2;
        // 如果条件表达式为true,则返回表达式1,否则返回表达式2
        int i5 = 1;
        int i6 = 2;
        int i7 = i5 > i6 ? i5 : i6;
        System.out.println(i7); // 2
        int h1 = 150;
        int h2 = 210;
        int h3 = 165;
        int h4 = h1 > h2 && h1 > h3 ? h1 : h2 > h3 ? h2 : h3;
        System.out.println(h4);
    }
}
