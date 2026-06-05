
import java.util.Arrays;

public class index {
    public static void main(String[] args) {
        // playGame();
        // playGame();
        // sum();
        // int result = sum(10, 20);
        // System.out.println(result);
        // System.out.println(isEqual(10, 10));
        // System.out.println(isEqual(10.0, 10.00));
        // System.out.println(isEqual((short) 100, 100));
        // System.out.println(isEqual(1000000000L, 1000000000L));
        int[] arr = { 1, 2, 3, 4, 5 };
        System.out.println(forArr(arr));
        max(arr);
        indexOf(arr, 3);
        copy(arr, 1, 3);
    }

    // 定义一个方法
    // public static void playGame(){
    // System.out.println("我在玩游戏");
    // System.out.println("开始");
    // System.out.println("结束");
    // }
    // public static void sum(){
    // int a = 10;
    // int b = 20;
    // int c = a+b;
    // System.out.println(c);
    // }
    // 方法的参数
    // public static int sum(int a, int b) {
    // int c = a + b;
    // return c;
    // }
    // 方法的重载 在同一个类中，方法名相同，参数不同
    // public static int sum(int a, int b) {
    // int c = a + b;
    // return c;
    // }
    // public static int sum(int a, int b, int c) {
    // int d = a + b + c;
    // return d;
    // }
    // public static boolean isEqual(int a, int b) {
    // return a == b;
    // }

    // public static boolean isEqual(double a, double b) {
    // return a == b;
    // }

    // public static boolean isEqual(short a, short b) {
    // return a == b;
    // }

    // public static boolean isEqual(long a, long b) {
    // return a == b;
    // }

    public static String forArr(int[] arr) {
        String str = "";
        for (int i = 0; i < arr.length; i++) {
            str += arr[i];
        }
        return str;
    }

    public static void max(int[] arr) {
        Arrays.sort(arr);
        System.out.println(arr[arr.length - 1]);
    }

    public static void indexOf(int[] arr, int num) {
        boolean flag = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
                flag = true;
                break;
            }
        }
        System.out.println(flag);
    }

    public static void copy(int[] arr, int start, int end) {
        int[] newArr = Arrays.copyOfRange(arr, start, end);
        System.out.println(forArr(newArr));
    }
}