package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.FactionAngelPracticeJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.tcpimg.UIUtils;

/**
 * 帮派守护神修炼面板 编号:106
 * 
 * @author HGC<br>
 * @time 2020年1月15日 下午12:07:11<br>
 * @class 类名:FactionAngelPracticeJframe<br>
 */
public class FactionAngelPracticeJframe extends JInternalFrame implements MouseListener {

    private FactionAngelPracticeJpanel factionAngelPracticeJpanel;
    private int first_x, first_y;

    public static FactionAngelPracticeJframe getFactionAngelPracticeJframe() {
        return (FactionAngelPracticeJframe) FormsManagement.getInternalForm(106).getFrame();
    }

    public FactionAngelPracticeJframe() throws Exception {
        super();

        factionAngelPracticeJpanel = new FactionAngelPracticeJpanel();
        this.add(factionAngelPracticeJpanel);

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
            FormsManagement.HideForm(106);
        } else {
            FormsManagement.Switchinglevel(106);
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

    public FactionAngelPracticeJpanel getFactionAngelPracticeJpanel() {
        return factionAngelPracticeJpanel;
    }

    public void setFactionAngelPracticeJpanel(FactionAngelPracticeJpanel factionAngelPracticeJpanel) {
        this.factionAngelPracticeJpanel = factionAngelPracticeJpanel;
    }

}
