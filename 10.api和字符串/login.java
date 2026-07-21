import java.util.Scanner;

public class login {
    static String name = "admin";
    static String password = "123456";

    public static void main(String[] args) {
       login();
    }

    public static void login() {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名");
        String name1 = sc.nextLine();
        System.out.println("请输入密码");
        String password1 = sc.nextLine();
        if (name1.equals(name1) && password1.equals(password)) {
            System.out.println("登录成功");
        } else {
            System.out.println("登录失败");
        }
    }
}
