import java.util.Scanner;

public class demo4 {
    public static void main(String[] args) {
        // 实现输入两个数字,当数字相为6或者6的倍数时,输出true,否则输出false
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数字:");
        int num1 = sc.nextInt();
        System.out.println("请输入第二个数字:");
        int num2 = sc.nextInt();
        System.out.println(num1 == 6 || num2 == 6 || num1 + num2 == 6 || (num1 + num2) % 6 == 0);

        
    }
}
