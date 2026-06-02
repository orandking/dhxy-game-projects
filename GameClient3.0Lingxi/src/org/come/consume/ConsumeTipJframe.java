package org.come.consume;

import org.come.until.FormsManagement;
import org.come.until.Music;
import org.come.xingpan.XingTipJframe;
import org.come.xingpan.XingTipJpanel;

import javax.swing.*;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class ConsumeTipJframe extends JInternalFrame implements MouseListener {
    ConsumeTipJpanel consumeTipJpanel;

    private int first_x, first_y;
    public static ConsumeTipJframe getConsumeTipJframe() {
        return (ConsumeTipJframe) FormsManagement.getInternalForm(128).getFrame();
    }

    public ConsumeTipJframe() {
        consumeTipJpanel=new ConsumeTipJpanel();
        this.setContentPane(this.consumeTipJpanel);
        this.setBorder(BorderFactory.createEmptyBorder());
        ((BasicInternalFrameUI)this.getUI()).setNorthPane((JComponent)null);
        this.setBounds(50, 50, 296, 198);
        this.setOpaque(false);
        this.pack();
        this.setDefaultCloseOperation(3);
        this.setVisible(false);
        addMouseListener(this);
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
        Music.addyinxiao("关闭窗口.mp3");
        if (e.isMetaDown()) {// 检测鼠标右键单击
            FormsManagement.HideForm(128);
        } else {
            FormsManagement.Switchinglevel(128);
        }
        this.first_x = e.getX();
        this.first_y = e.getY();
    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    public ConsumeTipJpanel getConsumeTipJpanel() {
        return consumeTipJpanel;
    }

    public void setConsumeTipJpanel(ConsumeTipJpanel consumeTipJpanel) {
        this.consumeTipJpanel = consumeTipJpanel;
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
