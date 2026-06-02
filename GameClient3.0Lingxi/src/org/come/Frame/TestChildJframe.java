package org.come.Frame;

import com.tool.tcpimg.UIUtils;
import org.come.Jpanel.TestChildJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;

import javax.swing.*;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

/**
 * 小孩窗口
 */
public class TestChildJframe extends JInternalFrame implements MouseListener {

    // private TestChildJframe testChildJframe;
    private TestChildJpanel testChildJpanel;
    private int first_x, first_y;// x、y坐标

    public static TestChildJframe getTestChildJframe() {
        return (TestChildJframe) FormsManagement.getInternalForm(1).getFrame();
    }

    public TestChildJframe() throws Exception {
        super();
        testChildJpanel = new TestChildJpanel();
        this.add(testChildJpanel);
        this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
        ((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框
        this.setBounds(80, 100, 582, 375);// 设置窗口出现的位置
        testChildJpanel.setBounds(0, 0, 582, 375);// 设置主面板出现的位置
        this.pack();
        this.setBackground(UIUtils.Color_BACK);
        this.setVisible(false);
//        this.setLayout(null);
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
            FormsManagement.HideForm(1);
        } else {
            FormsManagement.Switchinglevel(1);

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

    public TestChildJpanel getTestChildJpanel() {
        return testChildJpanel;
    }

    public void setTestChildJpanel(TestChildJpanel testChildJpanel) {
        this.testChildJpanel = testChildJpanel;
    }

}
