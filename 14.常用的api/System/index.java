public class index {
    public static void main(String[] args) {
            // system是一个工具类，提供了一些静态方法，用于操作系统
            // 例如：打印信息
            System.out.println("hello world");
            // 例如：获取系统时间
            System.out.println("当前系统时间为：" + System.currentTimeMillis());
            //结束程序 exit() 0表示正常退出，非0表示异常退出
            System.exit(0);
            // 数组拷贝 arraycopy( src, srcPos, dest, destPos, length) 方法 用于将一个数组的元素复制到另一个数组中
            // 参数：
            // src：源数组
            // srcPos：源数组的起始位置
            // dest：目标数组
            // destPos：目标数组的起始位置
            // length：要复制的元素个数
            int[] arr1 = {1, 2, 3, 4, 5};
            int[] arr2 = new int[5];
            System.arraycopy(arr1, 0, arr2, 0, arr1.length);
            for (int i = 0; i < arr2.length; i++) {
                System.out.println(arr2[i]);
            }
            

    }
}
