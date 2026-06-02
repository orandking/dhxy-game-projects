package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.NedanJpanel;
import org.come.Jpanel.ZhuJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.tcpimg.UIUtils;

public class NedanJframe extends JInternalFrame implements MouseListener {

    private NedanJpanel nedanJpanel;
    private int first_x, first_y;// x、y坐标

    public static NedanJframe getNedanJframe() {
        return (NedanJframe) FormsManagement.getInternalForm(47).getFrame();
    }

    public NedanJframe() throws Exception {

        nedanJpanel = new NedanJpanel();

        this.getContentPane().add(nedanJpanel);

        this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
        ((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框

        this.setBounds(400, 100, 100, 100);// 设置窗口出现的位置
        this.pack();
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
        // 开启窗口音效
        Music.addyinxiao("关闭窗口.mp3");
        if (e.isMetaDown()) {// 检测鼠标右键单击
            FormsManagement.HideForm(47);
            // 清空选中的内丹
            ZhuJpanel.setNedangoods(null);
        } else {
            FormsManagement.Switchinglevel(47);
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

    public NedanJpanel getNedanJpanel() {
        return nedanJpanel;
    }

    public void setNedanJpanel(NedanJpanel nedanJpanel) {
        this.nedanJpanel = nedanJpanel;
    }

}
