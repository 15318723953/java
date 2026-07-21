public class index {
    public static void main(String[] args) {
        // shangpin p1 = new shangpin(1, "商品1", 100, 100);
        Shangpin[] arr = new Shangpin[3];
        arr[0] = new Shangpin(1, "商品1", 100, 100);
        arr[1] = new Shangpin(2, "商品2", 200, 200);
        arr[2] = new Shangpin(3, "商品3", 300, 300);
        System.out.println(arr[0].getName());
        // 创建Car对象
        Car[] arr2 = new Car[3];
        for (int i = 0; i < arr2.length; i++) {
            arr2[i] = new Car();
            arr2[i].showInfo();
        }
    }
}
