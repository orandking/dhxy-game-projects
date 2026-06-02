package org.come.Frame;

import com.tool.tcpimg.UIUtils;
import org.come.Jpanel.GoodsCompoundJpanel;
import org.come.Jpanel.SummoningCompoundJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;

import javax.swing.*;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

/**
 * 物品兑换面板 编号:603  313611232
 *
 */
public class GoodsCompoundJframe extends JInternalFrame implements MouseListener {
    private GoodsCompoundJpanel goodsCompoundJpanel;
    private int first_x, first_y;// x、y坐标

    public static GoodsCompoundJframe getGoodsCompoundJframe() {
        return (GoodsCompoundJframe) FormsManagement.getInternalForm(603).getFrame();
    }

    public GoodsCompoundJframe() {
        super();
        goodsCompoundJpanel = new GoodsCompoundJpanel();
        this.add(goodsCompoundJpanel);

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
            FormsManagement.HideForm(603);
        } else {
            FormsManagement.Switchinglevel(603);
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

    public GoodsCompoundJpanel getGoodsCompoundJpanel() {
        return goodsCompoundJpanel;
    }

    public void setGoodsCompoundJpanel(GoodsCompoundJpanel goodsCompoundJpanel) {
        this.goodsCompoundJpanel = goodsCompoundJpanel;
    }
}
