package org.come.xingpan;

import org.come.until.FormsManagement;
import org.come.until.Music;

import javax.swing.*;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class XingTipJframe extends JInternalFrame implements MouseListener {
    private XingTipJpanel xingTipJpanel;
    private int first_x;
    private int first_y;

    public static XingTipJframe getXingTipJframe() {
        return (XingTipJframe)FormsManagement.getInternalForm(127).getFrame();
    }

    public XingTipJframe() {
        xingTipJpanel=new XingTipJpanel();
        this.setContentPane(this.xingTipJpanel);
        this.setBorder(BorderFactory.createEmptyBorder());
        ((BasicInternalFrameUI)this.getUI()).setNorthPane((JComponent)null);
        this.setBounds(355, 200, 50,50);
        this.setOpaque(false);
        this.pack();
        this.setDefaultCloseOperation(3);
        this.setVisible(false);
        this.addMouseListener(this);
        this.addMouseMotionListener(new MouseMotionListener() {
            public void mouseMoved(MouseEvent e) {
            }
            public void mouseDragged(MouseEvent e) {
                if (isVisible()) {
                    int x = e.getX() - first_x;
                    int y = e.getY() - first_y;
                    setBounds(x + getX(), y + getY(), getWidth(), getHeight());
                }
            }
        });
    }

    public void mouseClicked(MouseEvent e) {
    }

    public void mousePressed(MouseEvent e) {
        if (e.isMetaDown()) {
            FormsManagement.HideForm(127);
        } else {
            FormsManagement.Switchinglevel(127);
        }
        Music.addyinxiao("关闭窗口.mp3");
        this.first_x = e.getX();
        this.first_y = e.getY();
    }

    public void mouseReleased(MouseEvent e) {
    }

    public void mouseEntered(MouseEvent e) {
    }

    public void mouseExited(MouseEvent e) {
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

    public XingTipJpanel getXingTipJpanel() {
        return xingTipJpanel;
    }

    public void setXingTipJpanel(XingTipJpanel xingTipJpanel) {
        this.xingTipJpanel = xingTipJpanel;
    }
}
