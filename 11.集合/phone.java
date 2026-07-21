public class phone {
    private String name;
    private int price;

    // 构造方法
    public phone(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public phone() {
    }

    // 方法
    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
