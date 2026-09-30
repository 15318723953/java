
public class index {
    public static void main(String[] args) {
        // runtime类代表当前虚拟机的运行环境
        // 获取当前虚拟机的运行环境对象
        Runtime runtime = Runtime.getRuntime();
        
        // exit() 方法 用于退出当前虚拟机
        // System.exit(0);
        // availableProcessors() 方法 用于获取当前虚拟机的可用处理器数量
        System.out.println(runtime.availableProcessors());
        // maxMemory() 方法 用于获取虚拟机最多能使用的内存上限(默认约为物理内存的1/4),单位字节
        System.out.println(runtime.maxMemory()/1024/1024);

        // totalMemory() 方法 用于获取虚拟机当前已向操作系统申请到的内存总量,单位字节
        System.out.println(runtime.totalMemory()/1024/1024);
        // freeMemory() 方法 用于获取已申请内存中还未被使用的部分,单位字节
        System.out.println(runtime.freeMemory()/1024/1024);
        // 运行cmd命令
        // Runtime.exec(String) 从 JDK 18 起已过时,官方推荐用 ProcessBuilder 代替
        // 注意:ProcessBuilder 不会按空格拆分参数,程序名和每个参数要单独传
        try {
            // new ProcessBuilder("notepad.exe").start();
            取消关机计划:new ProcessBuilder("shutdown", "-a").start();
            // new ProcessBuilder("shutdown", "-s", "-t", "3600").start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
