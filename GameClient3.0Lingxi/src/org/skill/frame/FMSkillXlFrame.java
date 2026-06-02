package org.skill.frame;
import com.tool.tcpimg.UIUtils;
import org.come.until.FormsManagement;
import org.come.until.Music;
import org.skill.panel.FMSkillXlPanel;

import javax.swing.*;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class FMSkillXlFrame extends JInternalFrame implements MouseListener {
     private int first_x;
     private int first_y;
     private FMSkillXlPanel fmSkillXlPanel;

     public static FMSkillXlFrame getFMSkillXlFrame() {
         return (FMSkillXlFrame) FormsManagement.getInternalForm(603).getFrame();
     }
     public FMSkillXlFrame() {
         this.fmSkillXlPanel = new FMSkillXlPanel();
         add(this.fmSkillXlPanel);
         setBorder(BorderFactory.createEmptyBorder());
         ((BasicInternalFrameUI) getUI()).setNorthPane(null);
         setBounds(100, 100, 388, 374);
         setBackground(UIUtils.Color_BACK);
         setOpaque(false);
         setVisible(false);
         pack();
         addMouseMotionListener(new MouseMotionListener() {
             public void mouseMoved(MouseEvent e) {
             }

             public void mouseDragged(MouseEvent e) {
                 if (FMSkillXlFrame.this.isVisible()) {
                     int x = e.getX() - FMSkillXlFrame.this.first_x;
                     int y = e.getY() - FMSkillXlFrame.this.first_y;
                     FMSkillXlFrame.this.setBounds(x + FMSkillXlFrame.this.getX(), y + FMSkillXlFrame.this.getY(), FMSkillXlFrame.this.getWidth(), FMSkillXlFrame.this.getHeight());
                 }
             }
         });
         addMouseListener(this);
     }
     public void mouseClicked(MouseEvent e) {
     }
     public void mousePressed(MouseEvent e) {
         Music.addyinxiao("关闭窗口.mp3");
         if (e.isMetaDown()) {
             FormsManagement.HideForm(603);
         } else {
             FormsManagement.Switchinglevel(603);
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

     public FMSkillXlPanel getFmSkillXlPanel() {
         return this.fmSkillXlPanel;
     }

     public void setFmSkillXlPanel(FMSkillXlPanel fmSkillXlPanel) {
         this.fmSkillXlPanel = fmSkillXlPanel;
     }
 }
