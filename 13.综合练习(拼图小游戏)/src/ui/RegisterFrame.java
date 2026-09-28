package ui;

import javax.swing.*;

public class RegisterFrame extends JFrame {
    public RegisterFrame() {
        this.setSize(488, 500);
        // 设置游戏主界面的标题
        this.setTitle("拼图小游戏注册界面");
        // 设置游戏主界面在最上层
        this.setAlwaysOnTop(true);
        // 设置界面居中
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(3);
        this.setVisible(true);
    }
}
