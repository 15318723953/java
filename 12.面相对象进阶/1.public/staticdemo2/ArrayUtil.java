package staticdemo2;

import java.util.StringJoiner;

public class ArrayUtil {
    // 数组工具类:提供一些公共的方法,用于处理数组
    private ArrayUtil() {
    }
    public static String printArr(int[] arr) {
        StringJoiner sj = new StringJoiner(",", "[", "]");
        for (int i = 0; i < arr.length; i++) {
            sj.add(String.valueOf(arr[i]));
        }
        return sj.toString();
    }
    public static double getAerage(int[] arr) {
        double sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum / arr.length;
    }
}
