package demo1;

public class outer {
    int a = 10;
    static int b = 20;
    class inner {
        String innerName = "inner";
        int innerAge;
    }
    static class inner2 {
        String inner2Name;
        int inner2Age;
        public void method() {
            System.out.println("非静态方法");
            // 报错,需要先创建对象,再访问非静态变量
            //  System.out.println(a);
            outer o = new outer();
            System.out.println(o.a);
            System.out.println(b);
        }
        static void method2() {
            System.out.println("静态方法");
        }
    }
    public void method3() {
        System.out.println("非静态方法");
        int localAge = 100;
        class inner3 {
            String inner3Name = "inner3";
            int inner3Age;
            public void method4() {
                System.out.println(outer.this.a);
                System.out.println(localAge);
            }
        }
        inner3 o3 = new inner3();
        System.out.println(o3.inner3Name);
        System.out.println(this.a);
        System.out.println(localAge);
        o3.method4();
    }
}
