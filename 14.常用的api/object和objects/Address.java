public class Address implements Cloneable {
    String city;
    String detail;

    public Address(String city, String detail) {
        this.city = city;
        this.detail = detail;
    }

    @Override
    public String toString() {
        return city + detail;
    }

    // 为什么这里要自己重写一遍 clone()?
    // Object.clone() 是 protected + native 的,外部类根本调不到,
    // 而且返回类型是 Object,调用方拿到还得强转。重写一次把它放开成 public + Address。
    // 另外 person.deepClone() 里要写 this.addr.clone(),就是靠这个方法拿到一份独立的 Address。
    @Override                    // 让编译器校验:确认真的覆盖了父类的方法,方法名/参数写错会直接编译报错
    public Address clone() {     // public:把父类的 protected 放宽,外部类才能调用
                                 // 返回 Address 而非 Object:协变返回类型,调用方不用强转
                                 // 不写 throws:把受检异常在方法内部消化,调用方不用 try-catch
        try {
            return (Address) super.clone(); // super.clone() 由 JVM 做"字段级复制",不调用构造函数;
                                            // 它按 Object 类型返回,所以必须强转成 Address
        } catch (CloneNotSupportedException e) {
            // super.clone() 内部会检查 this instanceof Cloneable,没实现就抛这个受检异常;
            // 本类第 1 行已经 implements Cloneable,所以这里永远执行不到。
            throw new AssertionError(e); // 真走到这里说明代码被改坏了,转成 Error 表明"逻辑上不该发生"
        }
    }
}