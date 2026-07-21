import java.util.Random;
import java.util.StringJoiner;

public class index {
    public static void main(String[] args) {
        Random r = new Random();
        double d = r.nextDouble(100);
        System.out.println(d);
        // 字符串的创建方式
        String str = "hello world";
        String str1 = "Hello world";
        // 字符串的拼接
        String str2 = new String(str);
        str = "123";
        // == 基本数据类型比较的是值 引用数据类型比较的是地址
        System.out.println(str1 == str2);
        // 字符串比较方法
        // 完全一致 大小写敏感
        System.out.println(str1.equals(str2));
        // 忽略大小写
        System.out.println(str1.equalsIgnoreCase(str1));
        // 遍历字符串
        // for (int i = 0; i < str1.length(); i++) {
        // // charAt 获取字符串的指定索引的字符
        // System.out.println(str1.charAt(i));
        // }
        // 判断字符串中大写字母多少个,小写多少个
        int count = 0;
        int count1 = 0;
        for (int i = 0; i < str1.length(); i++) {
            char c = str1.charAt(i);
            // isUpperCase 判断是否是大写字母
            // isLowerCase 判断是否是小写字母
            if (Character.isUpperCase(c)) {
                count++;
            } else if (Character.isLowerCase(c)) {
                count1++;
            }
        }
        // 拼接字符串
        int[] arr = { 1, 2, 3, 4, 5 };
        String str3 = "";
        for (int i = 0; i < arr.length; i++) {
            if (i == 0) {
                str3 = "[" + str3 + arr[i] + ",";
            } else if (i == arr.length - 1) {
                str3 = str3 + arr[i] + "]";
            } else {
                str3 = str3 + arr[i] + ",";
            }

        }
        // System.out.println(str3);
        // 字符串翻转
        String str4 = "";
        for (int i = str3.length() - 1; i >= 0; i--) {
            str4 = str4 + str3.charAt(i);
        }
        System.out.println(str4);
        // 金额转换
        int d1 = 123456;
        String[] priceArr1 = { "零", "一", "二", "三", "四", "五", "六", "七", "八", "九" };
        String[] priceArr2 = new String[7];
        int index = 0;
        for (int i = 0; i < priceArr2.length; i++) {
            priceArr2[i] = "零";
        }
        while (d1 != 0) {
            int i = d1 % 10;
            priceArr2[index++] = priceArr1[i];
            d1 = d1 / 10;
        }
        ;
        for (int i = 0; i < priceArr2.length; i++) {
            System.out.println(priceArr2[i]);
        }
        String priceStr = priceArr2[priceArr2.length - 1] + "佰" + priceArr2[priceArr2.length - 2] + "拾"
                + priceArr2[priceArr2.length - 3] + "万" + priceArr2[priceArr2.length - 4] + "千"
                + priceArr2[priceArr2.length - 5] + "佰" + priceArr2[priceArr2.length - 6] + "拾"
                + priceArr2[priceArr2.length - 7] + "元";

        String phoneNum = "15318723953";
        phoneNum = phoneNum.substring(0, 3) + "****" + phoneNum.substring(7);
        System.out.println(phoneNum);
        // StringBuilder 字符串缓冲区
        StringBuilder sb = new StringBuilder(phoneNum);
        // 打印值是属性值不是地址值
        System.out.println(sb);
        // 提高拼接字符串的效率
        // StringBuilder的方法
        // append 拼接字符串
        sb.append("123");
        // insert 插入字符串
        sb.insert(3, "****");
        System.out.println(sb);
        // delete 删除字符串
        sb.delete(3, 7);
        System.out.println(sb);
        // replace 替换字符串
        sb.replace(3, 7, "****");
        System.out.println(sb);
        // reverse 反转字符串
        sb.reverse();
        System.out.println(sb);
        // toString 转换为字符串
        System.out.println(sb.toString());
        // 打印字符串的长度
        System.out.println(sb.length());
        // 打印容量值
        System.out.println(sb.capacity());

        // StringJoiner 字符串拼接器
        // 参数StringJoiner(",","{","}")
        // 第一个参数是分隔符
        // 第二个参数是前缀
        // 第三个参数是后缀
        StringJoiner sj = new StringJoiner(",", "{", "}");
        System.out.println(sb.toString());
    }
}