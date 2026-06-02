package org.cbg.frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.cbg.panel.TraslationCommodityMainJPane;
import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.tcpimg.UIUtils;

/**
 * 商品详情界面
 * 
 * @author Administrator
 * 
 */
public class TraslationCommodityJFrame extends JInternalFrame implements MouseListener {
    private int first_x, first_y;// x、y坐标

    private TraslationCommodityMainJPane traslationCommodityMainJPane;

    public static TraslationCommodityJFrame getTraslationCommodityJFrame() {
        return (TraslationCommodityJFrame) FormsManagement.getInternalForm(79).getFrame();
    }

    public TraslationCommodityJFrame() {
        // TODO Auto-generated constructor stub
        super();
        traslationCommodityMainJPane = new TraslationCommodityMainJPane();
        this.getContentPane().add(traslationCommodityMainJPane);
        this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
        ((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框
        this.setBounds(400, 140, 286, 407);
        this.setVisible(false);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        // this.add(traslationCommodityMainJPane);
        this.pack();
        this.setBackground(UIUtils.Color_BACK);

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
        this.addMouseListener(this);

    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        // 开启窗口音效
        Music.addyinxiao("关闭窗口.mp3");
        if (e.isMetaDown()) {// 检测鼠标右键单击
            // 关闭窗口音效
            // Music.addyinxiao("关闭窗口.mp3");
            FormsManagement.HideForm(79);
        } else {
            FormsManagement.Switchinglevel(79);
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

    public TraslationCommodityMainJPane getTraslationCommodityMainJPane() {
        return traslationCommodityMainJPane;
    }

    public void setTraslationCommodityMainJPane(TraslationCommodityMainJPane traslationCommodityMainJPane) {
        this.traslationCommodityMainJPane = traslationCommodityMainJPane;
    }

}
