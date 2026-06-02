
package org.come.jicun;

import com.tool.tcpimg.UIUtils;
import org.come.until.FormsManagement;
import org.come.until.MessagrFlagUntil;
import org.come.until.Music;

import javax.swing.*;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

//寄存
public class DepositListJframe extends JInternalFrame implements MouseListener {
    private DepositListJpanel depositListJpanel = new DepositListJpanel();
    private int first_x;
    private int first_y;

    public static DepositListJframe getDepositListJframe() {
        return (DepositListJframe)FormsManagement.getInternalForm(913).getFrame();
    }

    public DepositListJframe() {
        this.getContentPane().add(this.depositListJpanel);
        this.setBorder(BorderFactory.createEmptyBorder());
        ((BasicInternalFrameUI)this.getUI()).setNorthPane((JComponent)null);
        this.setBounds(100, 50, 230, 320);
        this.setBackground(UIUtils.Color_BACK);
        this.pack();
        this.setVisible(false);
        this.setDefaultCloseOperation(3);
        this.addMouseListener(this);
        this.addMouseMotionListener(new MouseMotionListener() {
            public void mouseMoved(MouseEvent e) {
                if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE13)) {
                    MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
                }
            }

            public void mouseDragged(MouseEvent e) {
                if (DepositListJframe.this.isVisible()) {
                    int x = e.getX() - DepositListJframe.this.first_x;
                    int y = e.getY() - DepositListJframe.this.first_y;
                    DepositListJframe.this.setBounds(x + DepositListJframe.this.getX(), y + DepositListJframe.this.getY(), DepositListJframe.this.getWidth(), DepositListJframe.this.getHeight());
                }

            }
        });
    }

    public void mouseClicked(MouseEvent e) {
    }

    public void mousePressed(MouseEvent e) {
        Music.addyinxiao("关闭窗口.mp3");
        if (e.isMetaDown()) {
            FormsManagement.HideForm(913);
        } else {
            FormsManagement.Switchinglevel(913);
        }

        this.first_x = e.getX();
        this.first_y = e.getY();
    }

    public void mouseReleased(MouseEvent e) {
    }

    public void mouseEntered(MouseEvent e) {
    }

    public void mouseExited(MouseEvent e) {
    }

    public DepositListJpanel getDepositListJpanel() {
        return depositListJpanel;
    }

    public void setDepositListJpanel(DepositListJpanel depositListJpanel) {
        this.depositListJpanel = depositListJpanel;
    }
}
