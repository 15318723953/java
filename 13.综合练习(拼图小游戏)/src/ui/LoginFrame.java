package ui;

import javax.swing.*;

public class LoginFrame extends JFrame {
    public LoginFrame() {
        // 在创建登录界面时,同时给这个界面设置一些信息
        // 比如宽高,直接展示
        this.setSize(400, 430);
        // 设置游戏主界面的标题
        this.setTitle("拼图小游戏登录界面");
        // 设置游戏主界面在最上层
        this.setAlwaysOnTop(true);
        // 设置界面居中
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(3);
        this.setVisible(true);
    }
}
