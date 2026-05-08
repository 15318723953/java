import java.util.Scanner;
import java.util.Random;

public class demo1 {
    public static void main(String[] args) {
        // 顺序结构:从上往下执行
        // System.out.println("Hello World!");
        // System.out.println("1");
        // System.out.println("2");
        // 选择结构:根据条件选择执行
        // Scanner sc = new Scanner(System.in);
        // System.out.println("请输入一个整数:");
        // int a = sc.nextInt();
        // if(a > 5){
        // System.out.println("3");
        // }else{
        // System.out.println("4");
        // }
        // 分支结构:根据条件选择执行
        // int a = 10;
        // switch (a) {
        // case 1:
        // System.out.println("1");
        // break;
        // case 2:
        // System.out.println("2");
        // break;
        // case 10:
        // System.out.println("10");
        // break;
        // default:
        // break;
        // }
        // switch (a) {
        // case 1->{
        // System.out.println("1");
        // }
        // case 2 ->{
        // System.out.println("2");
        // }
        // case 10 ->{
        // System.out.println("10");
        // }
        // default ->{
        // System.out.println("default");
        // }
        // }
        // 循环结构:根据条件重复执行
        // for(int i = 5;i>=1;i--){
        // System.out.println(i);
        // }
        // 计算1-5相加的和
        // int num = 0;
        // for(int i = 1;i<=5;i++){
        // num += i;
        // }
        // System.out.println(num);
        // 计算1-100之间偶数的和
        // int num = 0;
        // for(int i = 1;i<=100;i++){
        // if(i%2 == 0){
        // num += i;
        // }
        // }
        // System.out.println(num);
        //
        // Scanner sc1 = new Scanner(System.in);
        // System.out.println("请输入第一个整数:");
        // int a1 = sc1.nextInt();
        // Scanner sc2 = new Scanner(System.in);
        // System.out.println("请输入第一个整数:");
        // int a2 = sc2.nextInt();
        // int num = 0;
        // for (int i = a1; i <= a2; i++) {
        // if (i % 3 == 0 && i % 5 == 0) {
        // num ++;
        // System.out.println(i);
        // }
        // }
        // System.out.println(num);
        // while循环
        // int a = 1;
        // while(a <= 100){
        // System.out.println(a);
        // a++;
        // }
        // for循环一般在已经知道循环次数的情况下使用
        // while循环一般在不知道循环次数的情况下使用
        // int a = 1;
        // int index = 0;
        // while(a <= 88444300){
        // System.out.println(a);
        // a = a * 2;
        // index++;
        // }
        // System.out.println(index);
        // 回文数练习
        // Scanner sc = new Scanner(System.in);
        // System.out.println("请输入一个整数:");
        // int a = sc.nextInt();
        // int oldNum = a;
        // int num = 0;
        // while(a > 0){
        // int ge = a % 10;
        // a = a / 10;
        // num = num * 10 + ge;
        // System.out.println(num);
        // }
        // if(oldNum == num){
        // System.out.println("是回文数");
        // }else{
        // System.out.println("不是回文数");
        // }
        //
        // 回文数练习2
        // Scanner sc = new Scanner(System.in);
        // System.out.println("请输入一个整数:");
        // int a1 = sc.nextInt();
        // Scanner sc2 = new Scanner(System.in);
        // System.out.println("请输入一个整数:");
        // int a2 = sc2.nextInt();
        // int index = 0;
        // while (a1 >= a2) {
        // a1 = a1 - a2;
        // index++;
        // }
        // System.out.println("a1 可以被 a2 整除的次数为：" + index);
        // System.out.println("a1 除以 a2 的余数为：" + a1);
        // do while循环 先执行后判断
        // int a = 1;
        // do{
        // System.out.println(a);
        // a++;
        // }while(a <= 100);
        // 无限循环
        // while(true){
        // System.out.println("无限循环");
        // }
        // do{
        // System.out.println("无限循环");
        // }while(true);
        // for (;;) {
        // System.out.println("无限循环");
        // }
        // 跳转控住语句
        // for(int i = 1;i<=5;i++){
        // if(i === 3){
        // // 跳出本次循环;开始下次循环
        // continue;
        // }
        // System.out.println("小老虎再吃第" + i + "个包子");
        // }
        // 逢七过
        // for (int i = 1; i <= 100; i++) {
        // if (i % 7 == 0 || i / 10 == 7 || i % 10 == 7) {
        // // 跳出循环;不执行下次循环
        // System.out.println("过");
        // continue;
        // }
        // System.out.println(i);
        // }
        // 平方根
        // Scanner sc = new Scanner(System.in);
        // System.out.println("请输入一个整数:");
        // int a = sc.nextInt();
        // System.out.println(a);
        // int index = 1;
        // while(index * index <= a){
        // index++;
        // }
        // System.out.println(index - 1);
        // 质数判断
        // Scanner sc = new Scanner(System.in);
        // System.out.println("请输入一个整数:");
        // int a = sc.nextInt();
        // int index = 2;
        // int num = 0;
        // while (index < a) {
        // if (a % index == 0) {
        // System.out.println(index);
        // num++;
        // break;
        // }
        // index++;
        // }
        // System.out.println(num);
        // if (num == 0) {
        // System.out.println("是质数");
        // } else {
        // System.out.println("不是质数");
        // }
        // 猜数字游戏
        // 加保底三次猜不中直接提示猜中
        int random = new Random().nextInt(100);
        int index = 0;
        while (true) {
            index++;
            System.out.println("请输入一个整数:");
            int guess = new Scanner(System.in).nextInt();
            if (index == 3) {
                System.out.println("恭喜你猜对了");
                break;
            }
            if (guess == random) {
                System.out.println("恭喜你猜对了");
                break;
            } else {

                if (guess > random) {
                    System.out.println("你猜的数字太大了");
                } else {
                    System.out.println("你猜的数字太小了");
                }
            }
        }
    }

}
