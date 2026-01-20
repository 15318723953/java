
import java.util.Scanner;

public class scannerDemo {
    public static void main(String[] args) {
        // 创建一个扫描器对象，用于接收键盘数据
        Scanner sc = new Scanner(System.in);
        // 接受数据nextInt()方法,返回值是int类型
        System.out.println("请输入一个整数:");
        int i = sc.nextInt();
        System.out.println(i);

        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(a + b);
        
    }
}
