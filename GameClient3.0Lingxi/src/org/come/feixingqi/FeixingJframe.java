package org.come.feixingqi;

import com.tool.tcpimg.UIUtils;
import org.come.until.FormsManagement;
import org.come.until.Music;
import javax.swing.*;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
public class FeixingJframe extends JInternalFrame implements MouseListener {
    private FeixingJPanel feixingJPanel;
    private int first_x,first_y;

    public static FeixingJframe getFeixingjframe() {
        return (FeixingJframe) FormsManagement.getInternalForm(401).getFrame();
    }

    public FeixingJframe() throws Exception {
        setBorder(BorderFactory.createEmptyBorder());
        ((BasicInternalFrameUI)getUI()).setNorthPane(null);
        feixingJPanel = new FeixingJPanel();
        setContentPane(feixingJPanel);
        setBackground(UIUtils.Color_BACK);
        setBounds(110, 70, 337, 450);
        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(false);
        addMouseListener(this);
        addMouseMotionListener(new MouseMotionListener() {
              public void mouseMoved(MouseEvent e) {}
              public void mouseDragged(MouseEvent e) {
                if (isVisible()) {
                  int x = e.getX() - first_x;
                  int y = e.getY() - first_y;
                  setBounds(x + getX(), y +getY(), getWidth(), getHeight());
                }
              }
        });
    }

    public void mouseClicked(MouseEvent e) {}
    public void mousePressed(MouseEvent e) {
        Music.addyinxiao("关闭窗口.mp3");
        if (e.isMetaDown()) {
            FormsManagement.HideForm(401);
        } else {
            FormsManagement.Switchinglevel(401);
        }
        this.first_x = e.getX();
        this.first_y = e.getY();
    }
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}

    public int getFirst_x() {
        return this.first_x;
    }

    public int getFirst_y() {
        return this.first_y;
    }

    public FeixingJPanel getFeixingJPanel() {
        return feixingJPanel;
    }

    public void setFeixingJPanel(FeixingJPanel feixingJPanel) {
        this.feixingJPanel = feixingJPanel;
    }

    public void setFirst_x(int first_x) {
        this.first_x = first_x;
    }

    public void setFirst_y(int first_y) {
        this.first_y = first_y;
    }
}
