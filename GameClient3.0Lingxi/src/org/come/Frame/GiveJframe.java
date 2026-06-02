package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.GiveJpanel;
import org.come.until.FormsManagement;

import com.tool.tcpimg.UIUtils;

public class GiveJframe extends JInternalFrame implements MouseListener {

    private GiveJpanel givejpanel;
    private int first_x, first_y;// x、y坐标

    public static GiveJframe getGivejframe() {
        return (GiveJframe) FormsManagement.getInternalForm(12).getFrame();
    }

    public GiveJframe() throws Exception {
        super();

        givejpanel = new GiveJpanel();
        this.getContentPane().add(givejpanel);
        this.setBounds(50, 70, 100, 50);

        this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
        ((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框
        // 获取焦点
        this.setFocusable(true);

        this.pack();
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(false);
        this.setBackground(UIUtils.Color_BACK);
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
        // 打开了窗体
        if (e.isMetaDown()) {// 检测鼠标右键单击
            FormsManagement.HideForm(12);
        } else {
            FormsManagement.Switchinglevel(12);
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

    public GiveJpanel getGivejpanel() {
        return givejpanel;
    }

    public void setGivejpanel(GiveJpanel givejpanel) {
        this.givejpanel = givejpanel;
    };

}
