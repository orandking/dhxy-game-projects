package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.TradeJpanel;
import org.come.until.FormsManagement;

import com.tool.tcpimg.UIUtils;

//JInternalFrame
public class TradeJframe extends JInternalFrame implements MouseListener {
    // private TradeJframe tradejframe;
    private TradeJpanel tradejpanel;
    private int first_x, first_y;

    // private int usetime = 1;//物品可以使用的次数

    public static TradeJframe getTradejframe() {
        return (TradeJframe) FormsManagement.getInternalForm(15).getFrame();
    }

    public TradeJframe() throws Exception {
        super();
        tradejpanel = new TradeJpanel(this);
        // this.getContentPane().add(tradejpanel);
        this.setContentPane(tradejpanel);
        this.setBorder(BorderFactory.createEmptyBorder());
        ((BasicInternalFrameUI) this.getUI()).setNorthPane(null);
        this.setBackground(UIUtils.Color_BACK);
        this.setBounds(380, 70, 330, 450);// 设置窗口出现的位置
        this.pack();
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

    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub
        // 打开了窗体
        if (e.isMetaDown()) {// 检测鼠标右键单击
            FormsManagement.HideForm(15);
            FormsManagement.HideForm(16);
        } else {
            FormsManagement.Switchinglevel(15);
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

    public TradeJpanel getTradejpanel() {
        return tradejpanel;
    }

    public void setTradejpanel(TradeJpanel tradejpanel) {
        this.tradejpanel = tradejpanel;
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

    // public int getUsetime() {
    // return usetime;
    // }
    //
    //
    // public void setUsetime(int usetime) {
    // this.usetime = usetime;
    // }

}
