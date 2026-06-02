package org.come.shaung;

import com.tool.tcpimg.UIUtils;
import org.come.until.FormsManagement;
import org.come.until.Music;
import javax.swing.*;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;


public class Change_shuangJframe extends JInternalFrame implements MouseListener{
      private Change_shuangJpanel change_shuangjpanel;
      private int first_x;
      private int first_y;

      public static Change_shuangJframe getChange_shuangjframe() {
        return (Change_shuangJframe) FormsManagement.getInternalForm(120).getFrame();
      }
      public Change_shuangJframe() throws Exception {
        change_shuangjpanel = new Change_shuangJpanel(this);
        getContentPane().add(change_shuangjpanel);
        setBorder(BorderFactory.createEmptyBorder());
        ((BasicInternalFrameUI)getUI()).setNorthPane(null);
        setBounds(300, 150, 449, 316);
        pack();
        setDefaultCloseOperation(3);
        setVisible(false);
        setBackground(UIUtils.Color_BACK);
        addMouseListener(this);
        addMouseMotionListener(new MouseMotionListener() {
              public void mouseMoved(MouseEvent e) {}
              public void mouseDragged(MouseEvent e) {
                if (Change_shuangJframe.this.isVisible()) {
                  int x = e.getX() - Change_shuangJframe.this.first_x;
                  int y = e.getY() - Change_shuangJframe.this.first_y;
                  Change_shuangJframe.this.setBounds(x + Change_shuangJframe.this.getX(), y + Change_shuangJframe.this.getY(), Change_shuangJframe.this.getWidth(), Change_shuangJframe.this.getHeight());
                }
              }
            });
      }
      public void mouseClicked(MouseEvent e) {}
      public void mousePressed(MouseEvent e) {
        Music.addyinxiao("关闭窗口.mp3");
        if (e.isMetaDown()) {
          FormsManagement.HideForm(120);
        } else {
          FormsManagement.Switchinglevel(120);
        }
        this.first_x = e.getX();
        this.first_y = e.getY();
      }

      public void mouseReleased(MouseEvent e) {}
      public void mouseEntered(MouseEvent e) {}
      public void mouseExited(MouseEvent e) {}
      public Change_shuangJpanel getChange_shuangjpanel() {
        return this.change_shuangjpanel;
      }

      public void setChange_shuangjpanel(Change_shuangJpanel change_shuangjpanel) {
        this.change_shuangjpanel = change_shuangjpanel;
      }

      public int getFirst_x() {
        return this.first_x;
      }

      public void setFirst_x(int first_x) {
        this.first_x = first_x;
      }

      public int getFirst_y() {
        return this.first_y;
      }

      public void setFirst_y(int first_y) {
        this.first_y = first_y;
      }
}
