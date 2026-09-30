import java.math.BigInteger;
import java.util.Random;

public class BigInteger {
    public static void main(String[] args) {
        // BigInteger类是一个大整数类 
        BigInteger bi = new BigInteger(100,new Random());
        System.out.println(bi);
        // add() 方法 用于加法
        System.out.println(bi.add(new BigInteger("100")));
    }
}
