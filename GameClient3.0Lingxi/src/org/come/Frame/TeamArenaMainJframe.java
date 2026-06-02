package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.TeamArenaMainJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.tcpimg.UIUtils;

/**
 * @author HGC<br>
 * @time 2020年4月21日 上午9:34:46<br>
 * @class 类名:TeamArenaMainJframe 组队竞技主面板 编号:108<br>
 */
public class TeamArenaMainJframe extends JInternalFrame implements MouseListener {

    private TeamArenaMainJpanel teamArenaMainJpanel;
    private int first_x, first_y;

    public static TeamArenaMainJframe getTeamArenaMainJframe() {
        return (TeamArenaMainJframe) FormsManagement.getInternalForm(108).getFrame();
    }

    public TeamArenaMainJframe() throws Exception {

        teamArenaMainJpanel = new TeamArenaMainJpanel();
        this.getContentPane().add(teamArenaMainJpanel);

        this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
        ((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框

        this.setBounds(40, 100, 676, 467);// 设置窗口出现的位置
        this.pack();
        this.setBackground(UIUtils.Color_BACK);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(false);
        addMouseListener(this);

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
        // 开启窗口音效
        Music.addyinxiao("关闭窗口.mp3");
        // 打开了窗体
//        if (e.isMetaDown()) {// 检测鼠标右键单击
//            FormsManagement.HideForm(108);
//        } else {
            FormsManagement.Switchinglevel(108);
//        }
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

    public TeamArenaMainJpanel getTeamArenaMainJpanel() {
        return teamArenaMainJpanel;
    }

    public void setTeamArenaMainJpanel(TeamArenaMainJpanel teamArenaMainJpanel) {
        this.teamArenaMainJpanel = teamArenaMainJpanel;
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
}
