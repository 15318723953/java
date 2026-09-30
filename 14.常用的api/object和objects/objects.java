import java.util.Objects;

public class objects {
    public static void main(String[] args) {
        // objects类是一个工具类
        // equals() 方法 用于判断两个对象是否相等
        System.out.println(Objects.equals(obj, obj));
        // isNull() 方法 用于判断对象是否为 null
        System.out.println(Objects.isNull(obj));
        // nonNull() 方法 用于判断对象是否不为 null
        System.out.println(Objects.nonNull(obj));
    }
}
