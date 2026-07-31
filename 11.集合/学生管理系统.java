import java.util.Scanner;
import java.util.ArrayList;

public class 学生管理系统 {
    private static ArrayList<student> list = new ArrayList<>();

    public static void main(String[] args) {
        login();
    }

    private static final String ADD_STUDENT = "1";
    private static final String DELETE_STUDENT = "2";
    private static final String QUERY_STUDENT = "3";
    private static final String MODIFY_STUDENT = "4";
    private static final String EXIT_SYSTEM = "5";

    public static void login() {
        while (true) {
            System.out.println("------欢迎来到学生管理系统-------");
            System.out.println("1.添加学生");
            System.out.println("2.删除学生");
            System.out.println("3.查询学生");
            System.out.println("4.修改学生信息");
            System.out.println("5.退出系统");
            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();
            System.out.println("您选择的是：" + choice);
            switch (choice) {
                case ADD_STUDENT:
                    System.out.println("添加学生");
                    student s = setStudent();
                    boolean exists = false;
                    for (student st : list) {
                        if (st.getId() == s.getId()) {
                            System.out.println("该学生已存在");
                            exists = true;
                            break;
                        }
                    }
                    if (!exists) {
                        list.add(s);
                        System.out.println("添加学生成功");
                    }
                    break;
                case DELETE_STUDENT:
                    System.out.println("删除学生");
                    deleteStudent();
                    break;
                case QUERY_STUDENT:
                    System.out.println("查询学生");
                    queryStudent();
                    break;
                case MODIFY_STUDENT:
                    System.out.println("修改学生信息");
                    modifyStudent();
                    break;
                case EXIT_SYSTEM:
                    System.out.println("退出系统");
                    list.clear();
                    return; // 退出方法
                default:
                    System.out.println("输入错误");
                    break;
            }
        }
    }

    public static student setStudent() {
        Scanner sc = new Scanner(System.in);

        System.out.println("请输入学生ID");
        int id = sc.nextInt();
        System.out.println("请输入学生名称");
        String name = sc.next();
        System.out.println("请输入学生年龄");
        int age = sc.nextInt();
        System.out.println("请输入学生地址");
        String address = sc.next();
        student s = new student(id, name, age, address);
        return s;
    }

    public static void deleteStudent() {
        System.out.println("请输入要删除的学生ID");
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        student s = null;
        for (student st : list) {
            if (st.getId() == id) {
                s = st;
                break;
            }
        }
        if (s == null) {
            System.out.println("删除失败,没有该学生ID");
        } else {
            list.remove(s);
            System.out.println("删除成功");
        }
    }

    public static student queryStudent() {
        System.out.println("请输入要查询的学生ID");
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        student s = null;
        for (student st : list) {
            if (st.getId() == id) {
                s = st;
                break;
            }
        }
        if (s == null) {
            System.out.println("查询失败,没有该学生ID");
        } else {
            System.out.println("查询到的学生信息为：" + s.getId() + " " + s.getName() + " " + s.getAge() + " " + s.getAddress());
        }
        return s;
    }

    public static void modifyStudent() {
        System.out.println("请输入要修改的学生ID");
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        student s = null;
        for (student st : list) {
            if (st.getId() == id) {
                s = st;
                break;
            }
        }
        if (s == null) {
            System.out.println("修改失败,没有该学生ID");
        } else {
            System.out.println("请输入新的学生名称");
            String name = sc.next();
            System.out.println("请输入新的学生年龄");
            int age = sc.nextInt();
            System.out.println("请输入新的学生地址");
            String address = sc.next();
            s.setName(name);
            s.setAge(age);
            s.setAddress(address);
            System.out.println("修改成功");
        }
    }
}
