package org.come.tianti;

import com.tool.tcpimg.UIUtils;
import org.come.until.FormsManagement;
import org.come.until.Music;

import javax.swing.*;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class LadderLotteryJframe extends JInternalFrame implements MouseListener {

    private LadderLotteryJpanel ladderLotteryJpanel;
    private int first_x, first_y;// x、y坐标


    public static LadderLotteryJframe getLadderLotteryJframe() {
        return (LadderLotteryJframe) FormsManagement.getInternalForm(606).getFrame();
    }

    public LadderLotteryJframe() {
        super();
        ladderLotteryJpanel = new LadderLotteryJpanel();
        this.getContentPane().add(ladderLotteryJpanel);


        this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
        ((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框

        this.setBounds(80, 50, 652, 446);// 设置窗口出现的位置
        this.setBackground(UIUtils.Color_BACK);
        this.pack();
        this.setVisible(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.addMouseListener(this);
        this.addMouseMotionListener(new MouseMotionListener() {// 判断窗口移动的位置

            @Override
            public void mouseMoved(MouseEvent e) {

            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (isVisible()) {
                    int x = e.getX() - first_x;
                    int y = e.getY() - first_y;
                    setBounds(x + getX(), y + getY(), getWidth(), getHeight());
                }
            }
        });

    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        // 关闭按钮
        // 开启窗口音效
        Music.addyinxiao("关闭窗口.mp3");
        // 打开了窗体
        if (e.isMetaDown()) {// 检测鼠标右键单击
            FormsManagement.HideForm(606);
        } else {
            FormsManagement.Switchinglevel(606);
        }
        this.first_x = e.getX();
        this.first_y = e.getY();
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {

    }

    public LadderLotteryJpanel getLadderLotteryJpanel() {
        return ladderLotteryJpanel;
    }

    public void setLadderLotteryJpanel(LadderLotteryJpanel ladderLotteryJpanel) {
        this.ladderLotteryJpanel = ladderLotteryJpanel;
    }

    public int getFirst_x() {
        return first_x;
    }

    public void setFirst_x(int first_x) {
        this.first_x = first_x;
    }

    public int getFirst_y() {
        return first_y;
    }

    public void setFirst_y(int first_y) {
        this.first_y = first_y;
    }
}
