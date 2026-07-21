import java.util.ArrayList;

public class index {
    public static void main(String[] args) {
        // 数组和集合的区别
        // 数组是固定大小的，集合是可变大小的
        // 存储的元素类型不同，既可以存储基本数据类型（如 int、char），也可以存储引用类型（如集合）;集合：只能存储引用类型
      
        // 集合的使用
        // <>泛型 表示集合中存储的元素类型
        // 基础类型需要使用包装类
        // Integer int
        // Double double
        // Character char
        // Boolean boolean
        // Short short
        // Long long
        // Float float
        // Byte byte
        // Character char
        // Boolean boolean
        // Short short
        // Long long
        // Float float
        // Byte byte
        // Character char
        // Boolean boolean
        ArrayList<Integer> list = new ArrayList<>();
        // add 添加元素
        list.add(1);
        list.add(2);
        list.add(3);
        // size 获取集合的大小
        System.out.println(list.size());
        // get 获取元素
        System.out.println(list.get(0));
        // set 设置元素
        list.set(0, 100);
        // remove 删除元素
        list.remove(0);
        // clear 清空集合
        // list.clear();
        System.out.println(list);
        // 打印的是数据内容,而不是地址值
        System.out.println(list);
        ArrayList<String> list2 = new ArrayList<>();
        list2.add("a");
        list2.add("b");
        list2.add("c");
        System.out.println(list2);

        ArrayList<person> list3 = new ArrayList<>();
        list3.add(new person("张三", 18));
        list3.add(new person("李四", 20));
        System.out.println(list3);
        // for 循环遍历集合
        for (int i = 0; i < list3.size(); i++) {
            person p = list3.get(i);
            System.out.println(p.getName() + " " + p.getAge());
        }
        // for-each 循环遍历集合
        for (person p : list3) {
            System.out.println(p.getName() + " " + p.getAge());
        }
        phone p1 = new phone("小米", 1000);
        phone p2 = new phone("苹果", 8000);
        phone p3 = new phone("锤子", 2999);
        ArrayList<phone> list4 = new ArrayList<>();
        list4.add(p1);
        list4.add(p2);
        list4.add(p3);
        ArrayList<phone> list5 = new ArrayList<>();
        for (phone p : list4) {
            if(p.getPrice() < 3000){
                list5.add(p);
            }
        }
        for (phone p : list5) {
            System.out.println(p.getName() + " " + p.getPrice());
        }
    }
}
