package org.come.Frame;

import com.tool.tcpimg.UIUtils;
import org.come.Jpanel.BatchUseGoodsJpanel;
import org.come.until.FormsManagement;

import javax.swing.*;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import java.awt.event.*;

public class BatchUseGoodsJframe extends JInternalFrame implements MouseListener {

    private int first_x, first_y;
    private BatchUseGoodsJpanel batchUseGoodsJpanel;
    public static BatchUseGoodsJframe getBatchUseGoodsJframe() {
        return (BatchUseGoodsJframe) FormsManagement.getInternalForm(912).getFrame();
    }
    public BatchUseGoodsJframe()  {
        this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
        ((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框
        batchUseGoodsJpanel = new BatchUseGoodsJpanel();
        this.setContentPane(batchUseGoodsJpanel);
        this.setBounds(300, 300, 196, 128);
        this.pack();
        this.setBackground(UIUtils.Color_BACK);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(false);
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


    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (e.isMetaDown()) {// 检测鼠标右键单击
            FormsManagement.HideForm(912);
        } else {
            FormsManagement.Switchinglevel(912);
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

    public BatchUseGoodsJpanel getBatchUseGoodsJpanel() {
        return batchUseGoodsJpanel;
    }

    public void setBatchUseGoodsJpanel(BatchUseGoodsJpanel batchUseGoodsJpanel) {
        this.batchUseGoodsJpanel = batchUseGoodsJpanel;
    }
}
