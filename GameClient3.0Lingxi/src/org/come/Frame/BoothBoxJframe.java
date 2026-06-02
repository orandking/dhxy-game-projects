package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.BoothBoxJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.tcpimg.UIUtils;

//extends JInternalFrame
public class BoothBoxJframe extends JInternalFrame implements MouseListener {

    // private BoothBoxJframe boothboxjframe;
    private BoothBoxJpanel boothboxjpanel;
    private int first_x, first_y;

    public static BoothBoxJframe getBoothboxjframe() {
        return (BoothBoxJframe) FormsManagement.getInternalForm(16).getFrame();
    }

    public BoothBoxJframe() throws Exception {
        super();
        boothboxjpanel = new BoothBoxJpanel(this);
        this.getContentPane().add(boothboxjpanel);

        this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
        ((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框

        this.setBounds(20, 70, 345, 427);
        // this.setType(Type.UTILITY);
        // this.setUndecorated(true); // 去掉窗体的标题栏
        setBackground(UIUtils.Color_BACK);
        this.pack();
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(false);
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
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        // 开启窗口音效
        Music.addyinxiao("关闭窗口.mp3");
        // 打开了窗体
        if (e.isMetaDown()) {// 检测鼠标右键单击
            FormsManagement.HideForm(15);
            FormsManagement.HideForm(16);
        } else {
            FormsManagement.Switchinglevel(16);
        }
        this.first_x = e.getX();
        this.first_y = e.getY();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    public BoothBoxJpanel getBoothboxjpanel() {
        return boothboxjpanel;
    }

    public void setBoothboxjpanel(BoothBoxJpanel boothboxjpanel) {
        this.boothboxjpanel = boothboxjpanel;
    };

}