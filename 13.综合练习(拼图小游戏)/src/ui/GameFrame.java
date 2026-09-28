package ui;

import javax.swing.*;
import java.awt.Image;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Arrays;
import java.util.Random;

public class GameFrame extends JFrame {
    // 成员变量:存放打乱后的游戏数据,initData 负责赋值,initImage 负责使用
    private int[][] gameImages = new int[4][4];

    public GameFrame() {
        // 初始化游戏主界面
        initGame();
        // 初始化菜单
        initMenu();
        // 初始化数据
        initData();
        // 初始化图片
        initImage();
        // 显示
        this.setVisible(true);
    }

    private void initGame() {
        // 设置游戏主界面的大小
        this.setSize(603, 680);
        // 设置游戏主界面的标题
        this.setTitle("拼图小游戏");
        // 设置游戏主界面在最上层
        this.setAlwaysOnTop(true);
        // 设置界面居中
        this.setLocationRelativeTo(null);
        // 设置关闭模式
        // 3 表示关闭时退出程序
        // 2 表示关闭时不退出程序，继续运行
        // 1 表示关闭时不退出程序，继续运行，但是不显示关闭按钮
        // 0 表示关闭时不退出程序，继续运行，但是不显示关闭按钮，也不显示关闭提示框
        this.setDefaultCloseOperation(3);
        // 取消默认的布局管理器
        this.setLayout(null);
    }

    private void initMenu() {
        // 初始话菜单
        // 创建菜单
        JMenuBar menuBar = new JMenuBar();
        // 创建菜单上的两个选项
        JMenu functionJMenu = new JMenu("功能");
        JMenu aboutJMenu = new JMenu("关于我们");
        // 创建选项下面的条目
        JMenuItem restartMenuItem = new JMenuItem("重新游戏");
        JMenuItem loginMenuItem = new JMenuItem("重新登录");
        JMenuItem closeMenuItem = new JMenuItem("关闭游戏");
        JMenuItem aboutMenuItem = new JMenuItem("公众号");
        // 将条目添加到菜单
        functionJMenu.add(restartMenuItem);
        functionJMenu.add(loginMenuItem);
        functionJMenu.add(closeMenuItem);
        aboutJMenu.add(aboutMenuItem);
        // 将菜单添加到菜单栏
        menuBar.add(functionJMenu);
        menuBar.add(aboutJMenu);
        // 将菜单栏添加到游戏主界面
        this.setJMenuBar(menuBar);
    }

    private void initData() {
        // 4x4 一共16个格子,15块图片编号1~15,空白格用0表示,所以数组长度是16
        int[] images = new int[16];
        for (int i = 0; i < 15; i++) {
            images[i] = i + 1;
        }
        Random random = new Random();
        for (int i = 0; i < 15; i++) {
            int randomIndex = random.nextInt(15);
            int temp = images[i];
            images[i] = images[randomIndex];
            images[randomIndex] = temp;
        }
        // 直接给成员变量 gameImages 赋值,不要重新声明局部变量
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                gameImages[i][j] = images[i * 4 + j];
            }
        }
    }

    private void initImage() {
        System.out.println(Arrays.deepToString(gameImages));
        for (int i = 0; i < gameImages.length; i++) {
            for (int j = 0; j < gameImages[i].length; j++) {
                // 跳过空白格
                if (gameImages[i][j] == 0) {
                    continue;
                }
                int num = gameImages[i][j];
                ImageIcon imageIcon = new ImageIcon(
                        "D:\\java\\13.综合练习(拼图小游戏)\\src\\image\\苹果_" + num + "_meitu.png");
                imageIcon.setImage(imageIcon.getImage().getScaledInstance(105, 105, Image.SCALE_SMOOTH));
                JLabel jLabel = new JLabel(imageIcon);
                // 设置图片的大小和位置:列号 j 决定 x,行号 i 决定 y
                jLabel.setBounds(j * 110, i * 110, 105, 105);
                // 添加点击事件
                // JLabel 只能用鼠标监听器 MouseListener,动作监听器 ActionListener 是给按钮/菜单用的
                jLabel.addMouseListener(new MouseListener() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        System.out.println("点击了图片" + num);
                        System.out.println(e);
                        exchangeMove(num);
                        
                    }
                    @Override
                    public void mouseExited(MouseEvent e) {
                    }
                    @Override
                    public void mouseEntered(MouseEvent e) {
                    }
                    @Override
                    public void mouseReleased(MouseEvent e) {
                    }
                    @Override
                    public void mousePressed(MouseEvent e) {
                    }
                });
                // 将图片添加到游戏主界面
                this.getContentPane().add(jLabel);
            }
        }

    }

    // 交换移动事件:把编号为num的图片移到相邻的空白格
    private void exchangeMove(int num) {
        // 找到num的坐标
        int numI = 0;
        int numJ = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (gameImages[i][j] == num) {
                    numI = i;
                    numJ = j;
                }
            }
        }
        // 判断上下左右四个格中是否有空白格
        // 必须先判断边界再访问数组,否则第一行/最后一行会数组越界
        int blankI = -1;
        int blankJ = -1;
        if (numI - 1 >= 0 && gameImages[numI - 1][numJ] == 0) {
            // 上
            blankI = numI - 1;
            blankJ = numJ;
        } else if (numI + 1 < 4 && gameImages[numI + 1][numJ] == 0) {
            // 下
            blankI = numI + 1;
            blankJ = numJ;
        } else if (numJ - 1 >= 0 && gameImages[numI][numJ - 1] == 0) {
            // 左
            blankI = numI;
            blankJ = numJ - 1;
        } else if (numJ + 1 < 4 && gameImages[numI][numJ + 1] == 0) {
            // 右
            blankI = numI;
            blankJ = numJ + 1;
        }
        // 找到空白格才交换:num去空白格的位置,原位置变成新的空白格
        if (blankI != -1) {
            gameImages[blankI][blankJ] = num;
            gameImages[numI][numJ] = 0;
            // 刷新界面:先移除旧图片,再重新加载,否则图片会不断叠加
            this.getContentPane().removeAll();
            initImage();
            this.getContentPane().repaint();
        }
    }
}
