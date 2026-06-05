import java.util.Arrays;
import java.util.Scanner;

public class demo1 {
    public static void main(String[] args) {
        // input();
        // zhishu();
        验证码();
    }

    public static void input() {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入购买机票月份");
        int munth = sc.nextInt();
        System.out.println("请输入购买机票价格");
        double money = sc.nextDouble();
        System.out.println("请输入购买机票为头等舱或者经济舱");
        String type = sc.next();
        output(munth, money, type);
    }

    public static void output(int munth, double money, String type) {
        double newMoney = 0;
        if (munth >= 5 && munth <= 10) {
            if (type == "经济舱") {
                newMoney = money * 0.85;
            } else {
                newMoney = money * 0.9;
            }
        } else {
            if (type == "经济舱") {
                newMoney = money * 0.65;
            } else {
                newMoney = money * 0.7;
            }
        }
        System.out.println("您购买的机票价格为" + newMoney);
    }

    public static void zhishu() {
        int count = 0;
        for (int i = 100; i <= 200; i++) {
            boolean flag = true;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                count++;
            }
        }
        System.out.println(count);
    }

    public static void 验证码() {
        char[] chs = new char[52];
        for (int i = 0; i < chs.length; i++) {
            chs[i] = (char) (i + 65);
        }
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 0 };
        String yzm = "";
        for (int i = 0; i < 4; i++) {
            yzm += chs[(int) (Math.random() * chs.length)];
        }
        yzm += arr[(int) (Math.random() * arr.length)];
        System.out.println(yzm);
    }
}
