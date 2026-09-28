import ui.GameFrame;
import ui.LoginFrame;
import ui.RegisterFrame;
public class App {
    public static void main(String[] args) {
        // 游戏打包exe的条件
        // 1.要包含图形化界面
        // 2.代码要打包
        // 3.静态资源
        // 4.jdk
        // 打包步骤
        // 1.将所有代码打包成一个压缩包,jar后缀的压缩包
        // 2.将jar包转换成exe
        // 3.将exe 图片 jdk整合在一起变成最终的exe安装包
        // 创建一个游戏的主界面
        GameFrame gameFrame = new GameFrame();
        // 创建登录界面
        // LoginFrame loginFrame = new LoginFrame();
        // 创建注册界面
        // RegisterFrame registerFrame = new RegisterFrame();
    }
    //  
}
