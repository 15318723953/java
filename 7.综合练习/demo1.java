import java.util.Arrays;
import java.util.Scanner;
import java.util.Random;

public class demo1 {
    public static void main(String[] args) {
        // input();
        // zhishu();
        // 验证码();
        // 打分();
        // String newNum = 数字加密();
        // System.out.println(newNum);
        // 数字解密(newNum);
        // 双色球();
        二维数组();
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

    public static void 打分() {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[6];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("请输入第" + (i + 1) + "个学生的成绩");
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        int[] arr1 = Arrays.copyOfRange(arr, 1, arr.length - 1);
        int sum = 0;
        for (int i = 0; i < arr1.length; i++) {
            sum += arr1[i];
        }
        System.out.println(sum / (arr1.length));
    }

    public static String 数字加密() {
        Scanner sc = new Scanner(System.in);
        // 先得到每位数,对数字加5,再对10取余,最后拼接反转
        int[] arr = new int[4];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
            arr[i] += 5;
            arr[i] %= 10;
        }
        String newNum = "";
        for (int i = arr.length - 1; i >= 0; i--) {
            newNum += arr[i];
        }
        return newNum;
    }

    public static void 数字解密(String newNum) {
        int[] arr = new int[4];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = Integer.parseInt(newNum.substring(i, i + 1));
            arr[i] -= 5;
            if (arr[i] < 0) {
                arr[i] += 10;
            }
        }
        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
        System.out.println(arr[0] + " " + arr[1] + " " + arr[2] + " " + arr[3]);
    }

    public static void 双色球() {
        Random random = new Random();
        int[] redArr = new int[6];
        for (int i = 0; i < redArr.length; i++) {
            redArr[i] = random.nextInt(33) + 1;
        }
        int blueNum1 = random.nextInt(16) + 1;
        System.out.println("中奖号码为红色:" + redArr[0] + " " + redArr[1] + " " + redArr[2] + " " + redArr[3] + " "
                + redArr[4] + " " + redArr[5] + " 蓝色:" + blueNum1);
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入您的红色号码");
        int[] arr = new int[6];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("请输入第" + (i + 1) + "个红色号码");
            arr[i] = sc.nextInt();
        }
        System.out.println("请输入您的蓝色号码");
        int blueNum2 = sc.nextInt();
        System.out.println("您的号码为红色:" + arr[0] + " " + arr[1] + " " + arr[2] + " " + arr[3] + " " + arr[4] + " "
                + arr[5] + " 蓝色:" + blueNum2);
        int redIn = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == redArr[i]) {
                redIn++;
            }
        }
        if (blueNum2 == blueNum1) {
            switch (redIn) {
                case 6:
                    System.out.println("您中了一等奖");
                    break;
                case 5:
                    System.out.println("您中了三等奖");
                    break;
                case 4:
                    System.out.println("您中了四等奖");
                    break;
                case 3:
                    System.out.println("您中了五等奖");
                    break;
                case 2:
                    System.out.println("您中了六等奖");
                    break;
                case 1:
                    System.out.println("您中了六等奖");
                    break;
                default:
                    System.out.println("您中了六等奖");
                    break;
            }
        } else {
            switch (redIn) {
                case 6:
                    System.out.println("您中了二等奖");
                    break;
                case 5:
                    System.out.println("您中了四等奖");
                    break;
                case 4:
                    System.out.println("您中了五等奖");
                    break;
                default:
                    System.out.println("您没有中奖");
                    break;
            }
        }
    }

    public static void 二维数组() {
        // int[][] arr = new int[3][3];
        int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
        for(int i = 0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }

}
