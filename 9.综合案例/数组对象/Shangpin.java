   public class Shangpin {
    private int id;
    private String name;
    private int price;
    private int stock;

    // 构造方法 用于初始化对象的属性
    public Shangpin(int id, String name, int price, int stock) {
        // 有参构造方法
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public Shangpin() {
        // 空参构造方法
    }
    // get和set方法
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
}
