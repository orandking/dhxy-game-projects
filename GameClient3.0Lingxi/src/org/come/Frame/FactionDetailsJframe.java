package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.FactionDetailsJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.tcpimg.UIUtils;

/**
 * 帮战战报面板 编号:49
 * 
 * @author HGC<br>
 * @time 2020年1月13日 下午2:02:12<br>
 * @class 类名:FactionDetailsJframe<br>
 */
public class FactionDetailsJframe extends JInternalFrame implements MouseListener {

    private FactionDetailsJpanel factionDetailsJpanel;
    private int first_x, first_y;

    public static FactionDetailsJframe getFactionDetailsJframe() {
        return (FactionDetailsJframe) FormsManagement.getInternalForm(49).getFrame();
    }

    public FactionDetailsJframe() throws Exception {
        super();

        factionDetailsJpanel = new FactionDetailsJpanel();
        this.add(factionDetailsJpanel);

        this.setBorder(BorderFactory.createEmptyBorder());
        ((BasicInternalFrameUI) this.getUI()).setNorthPane(null);
        this.setBackground(UIUtils.Color_BACK);
        this.setBounds(380, 170, 330, 450);// 设置窗口出现的位置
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
        // TODO Auto-generated method stub

    }

    @Override
    public void mousePressed(MouseEvent e) {
        // 开启窗口音效
        Music.addyinxiao("关闭窗口.mp3");
        // TODO Auto-generated method stub
        // 打开了窗体
        if (e.isMetaDown()) {// 检测鼠标右键单击
            FormsManagement.HideForm(49);
        } else {
            FormsManagement.Switchinglevel(49);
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

    public FactionDetailsJpanel getFactionDetailsJpanel() {
        return factionDetailsJpanel;
    }

    public void setFactionDetailsJpanel(FactionDetailsJpanel factionDetailsJpanel) {
        this.factionDetailsJpanel = factionDetailsJpanel;
    }

}
