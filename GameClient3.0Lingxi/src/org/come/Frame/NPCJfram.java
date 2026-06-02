package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.BorderFactory;
import javax.swing.JInternalFrame;
import javax.swing.WindowConstants;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.NPCJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.tcpimg.UIUtils;

/**
 * @author 黄建彬
 * @date : 2017年12月1日 下午3:00:02
 * 
 *       用来展现npc信息面板
 */

public class NPCJfram extends JInternalFrame implements MouseListener {
    private NPCJpanel npcjpanel;

    // private NPCJfram npcJfram;

    public static NPCJfram getNpcJfram() {

        return (NPCJfram) FormsManagement.getInternalForm(27).getFrame();
    }

    public NPCJfram() {
        // 实例化
        npcjpanel = new NPCJpanel();
        // this.setBounds(0, 0, 500, 300);
        // this.getContentPane().add(npcjpanel);
        this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
        ((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框
        this.add(npcjpanel);
        this.setBounds(150, 200, 600, 200);
        this.pack();
        this.setBackground(UIUtils.Color_BACK);
        this.setVisible(false);
        this.addMouseListener(this);
        this.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    }

    public NPCJpanel getNpcjpanel() {
        return npcjpanel;
    }

    public void setNpcjpanel(NPCJpanel npcjpanel) {
        this.npcjpanel = npcjpanel;
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub
        // 开启窗口音效
        Music.addyinxiao("关闭窗口.mp3");
        // 打开了窗体
        if (e.isMetaDown()) {// 检测鼠标右键单击
            FormsManagement.HideForm(27);
        } else {
            FormsManagement.Switchinglevel(27);
        }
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

}
