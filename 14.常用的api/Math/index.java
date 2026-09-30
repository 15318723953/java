public class index {
    public static void main(String[] args) {
        // 是一个用来数学计算的工具类
        // 私有化构造方法,所有的方法都是静态的
        // abs() 绝对值
        // ceil() 向上取整
        // floor() 向下取整
        // round() 四舍五入
        // max() 最大值
        // min() 最小值
        // pow() 幂
        // sqrt() 平方根
        // log() 自然对数
        // log10() 十进制对数
        // exp() 指数
        // pow() 幂
        // random() 随机数
        // 5位水仙花数
        // 5位水仙花数是指一个5位数，它的每个数字的5次方的和等于它本身
        int num = 0;
        for (int i = 10000; i < 99999; i++) {
            int ge = i % 10;
            int shi = i / 10 % 10;
            int bai = i / 100 % 10;
            int qian = i / 1000 % 10;
            int wan = i / 10000;
            if (Math.pow(ge, 5) + Math.pow(shi, 5) + Math.pow(bai, 5) + Math.pow(qian, 5) + Math.pow(wan, 5) == i) {
                System.out.println(i);
                num++;
            }
        }
        System.out.println(num);

    }

}