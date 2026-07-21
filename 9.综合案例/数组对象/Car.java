import java.util.Scanner;

public class Car {
    private String brand;
    private int price;
    private int color;
    public Car() {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入品牌:");
        brand = sc.nextLine();
        System.out.println("请输入价格:");
        price = sc.nextInt();
        System.out.println("请输入颜色:");
        color = sc.nextInt();
        this.brand = brand;
        this.price = price;
        this.color = color;
    }
    public void showInfo() {
        System.out.printf("品牌:%s,价格:%d,颜色:%d\n", this.brand, this.price, this.color);
    }
}
