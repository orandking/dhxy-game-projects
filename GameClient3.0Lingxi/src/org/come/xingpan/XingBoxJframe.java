package org.come.xingpan;

import org.come.until.FormsManagement;
import org.come.until.Music;

import javax.swing.*;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class XingBoxJframe extends JInternalFrame implements MouseListener {
    private XingBoxJpanel xingBoxJpanel;
    private int first_x;
    private int first_y;

    public static XingBoxJframe xingBoxJframe() {
        return (XingBoxJframe)FormsManagement.getInternalForm(126).getFrame();
    }

    public XingBoxJframe() {
        xingBoxJpanel=new XingBoxJpanel();
        this.setContentPane(this.xingBoxJpanel);
        this.setBorder(BorderFactory.createEmptyBorder());
        ((BasicInternalFrameUI)this.getUI()).setNorthPane((JComponent)null);
        this.setBounds(355, 200, 270,180);
        this.setOpaque(false);
        this.pack();
        this.setDefaultCloseOperation(3);
        this.setVisible(false);
        this.addMouseListener(this);
        this.addMouseMotionListener(new MouseMotionListener() {
            public void mouseMoved(MouseEvent e) {
            }
            public void mouseDragged(MouseEvent e) {
//                if (xingBoxJframe().isVisible()) {
//                    int x = e.getX() - xingBoxJframe().first_x;
//                    int y = e.getY() - xingBoxJframe().first_y;
//                    xingBoxJframe().setBounds(x + xingBoxJframe().getX(), y + xingBoxJframe().getY(), xingBoxJframe().getWidth(), xingBoxJframe().getHeight());
//                }

            }
        });
    }

    public void mouseClicked(MouseEvent e) {
    }

    public void mousePressed(MouseEvent e) {
        if (e.isMetaDown()) {
            FormsManagement.HideForm(126);
        } else {
            FormsManagement.Switchinglevel(126);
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

    public XingBoxJpanel getXingBoxJpanel() {
        return xingBoxJpanel;
    }

    public void setXingBoxJpanel(XingBoxJpanel xingBoxJpanel) {
        this.xingBoxJpanel = xingBoxJpanel;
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
