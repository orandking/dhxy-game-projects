package org.come.qiandao;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import javax.swing.*;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import org.come.until.FormsManagement;
import org.come.until.Music;

//签到 313611232
public class QianDaoJframe extends JInternalFrame implements MouseListener {
    private QianDaoJpanel qianDaoJpanel;
    private int first_x;
    private int first_y;

    public static QianDaoJframe qianDaoJframeJframe() {
        return (QianDaoJframe)FormsManagement.getInternalForm(125).getFrame();
    }

    public QianDaoJframe() {
        this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
        ((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框
        qianDaoJpanel=new QianDaoJpanel();
        this.setContentPane(qianDaoJpanel);
        this.setBounds(140, 140, 700, 500);
        this.pack();
        this.setOpaque(false);
        this.setVisible(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.addMouseListener(this);
        this.addMouseMotionListener(new MouseMotionListener() {

            @Override
            public void mouseMoved(MouseEvent e) {

            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (isVisible()) {
                    int x = e.getX() - first_x;
                    int y = e.getY() - first_y;
                    setBounds(x + getX(), y + getY(),getWidth(),getHeight());
                }
            }
        });
    }

    public void mouseClicked(MouseEvent e) {
    }

    public void mousePressed(MouseEvent e) {
        // 打开了窗体
        if (e.isMetaDown()) {
            FormsManagement.HideForm(125);
            // 开启窗口音效
            Music.addyinxiao("关闭窗口.mp3");
        } else {
            FormsManagement.Switchinglevel(125);
        }
        this.first_x = e.getX();
        this.first_y = e.getY();
    }

    public void mouseReleased(MouseEvent e) {
    }

    public void mouseEntered(MouseEvent e) {
    }

    public void mouseExited(MouseEvent e) {

    }


    public QianDaoJpanel getQianDaoJpanel() {
        return qianDaoJpanel;
    }

    public void setQianDaoJpanel(QianDaoJpanel qianDaoJpanel) {
        this.qianDaoJpanel = qianDaoJpanel;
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
