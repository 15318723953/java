import java.util.Scanner;
import java.util.Random;

public class demo {
    public static void main(String[] args) {
        // 数组的定义 静态初始化
        // 初始化之后数组的长度是确定的
        // int[] arr = { 1, 2, 3, 4, 5 };
        // int[] year = { 2023, 2024, 2025, 2026, 2027 };
        // String[] name = { "张三", "李四", "王五" };
        // double[] height = { 90.8, 85.5, 92.3 };
        // System.out.println(year); // 数组的地址值 [I@764c12b6
        // [I@764c12b6的含义
        // [ 代表是一个数组
        // I 代表是一个整数数组
        // @764c12b6 代表是一个地址值
        // System.out.println(name[0]); // 数组的地址值 [Ljava@764c12b6
        // for(int i = 0;i<name.length;i++){
        // System.out.println(name[i]);
        // }
        // int [] arr = {1
        // int [] arr = {1,2,3,4,5,6,7,8,9,10};
        // int count = 0;
        // for(int i = 0;i<arr.length;i++){
        // if(arr[i]%3 == 0){
        // count ++;
        // }
        // }
        // System.out.println(count);
        // 数组的动态初始化
        // int [] arr = new int[5];
        // System.out.println(arr[0]);
        // System.out.println(arr.length);
        // String [] name = new String[3];
        // name[0] = "张三";
        // System.out.println(name[0]);
        // System.out.println(name.length);
        // Scanner sc = new Scanner(System.in);
        // int[] arr = new int[5];
        // System.out.println("请输入5个整数");
        // for (int i = 0; i < arr.length; i++) {
        // System.out.println("请输入第" + (i + 1) + "个整数");
        // arr[i] = sc.nextInt();
        // }
        // int[] arr = { 1, 3, 5, 7, 8 };
        // int max = arr[0];
        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] > max) {
        // max = arr[i];
        // }
        // }
        // System.out.println(max);
        // int [] arr = new int[100];
        // int num = 0;
        // Random random = new Random();
        // for(int i = 0;i<arr.length;i++){
        // arr[i] = random.nextInt(100);
        // num += arr[i];
        // }
        // System.out.println(num);
        // System.out.println(num/arr.length);
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        // int arr1 [] = new int[10];
        // for(int i = 0;i<arr.length;i++){
        // arr1[i] = arr[arr.length-1-i];
        // }
        // for(int i = 0;i<arr1.length;i++){
        // System.out.print(arr1[i]);
        // }
        // for(int i = 0;i<arr.length/2;i++){
        // int temp = arr[i];
        // arr[i] = arr[arr.length-1-i];
        // arr[arr.length-1-i] = temp;
        // }
        // for(int i = 0;i<arr.length;i++){
        // System.out.print(arr[i]);
        // }
        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
        for(int i = 0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
    }
}
