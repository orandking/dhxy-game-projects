package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.SummoningCompoundJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.tcpimg.UIUtils;

/**
 * 召唤兽合成面板 编号:36
 * 
 * @author HGC<br>
 * @time 2020年1月10日 下午1:57:34<br>
 * @class 类名:SummoningCompoundJframe<br>
 */
public class SummoningCompoundJframe extends JInternalFrame implements MouseListener {
    private SummoningCompoundJpanel summoningCompoundJpanel;
    private int first_x, first_y;// x、y坐标

    public static SummoningCompoundJframe getSummoningCompoundJframe() {
        return (SummoningCompoundJframe) FormsManagement.getInternalForm(36).getFrame();
    }

    public SummoningCompoundJframe() {
        super();
        summoningCompoundJpanel = new SummoningCompoundJpanel();
        this.add(summoningCompoundJpanel);

        this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
        ((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框

        this.setBounds(210, 170, 456, 372);// 设置窗口出现的位置
        this.setOpaque(false);
        this.pack();
        this.setBackground(UIUtils.Color_BACK);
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
    public void mouseClicked(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mousePressed(MouseEvent e) {
        // 关闭按钮
        // 开启窗口音效
        Music.addyinxiao("关闭窗口.mp3");
        // 打开了窗体
        if (e.isMetaDown()) {// 检测鼠标右键单击
            FormsManagement.HideForm(36);
        } else {
            FormsManagement.Switchinglevel(36);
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

    public SummoningCompoundJpanel getSummoningCompoundJpanel() {
        return summoningCompoundJpanel;
    }

    public void setSummoningCompoundJpanel(SummoningCompoundJpanel summoningCompoundJpanel) {
        this.summoningCompoundJpanel = summoningCompoundJpanel;
    }

}
