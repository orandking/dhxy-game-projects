package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.TeamPostMessageJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.tcpimg.UIUtils;

/**
 * 队伍发布信息主窗口 编号 ：19
 * 
 * @author HGC<br>
 * @time 2019年12月30日 上午9:27:45<br>
 * @class 类名:TeamPostMessageJframe<br>
 */
public class TeamPostMessageJframe extends JInternalFrame implements MouseListener {

    private TeamPostMessageJpanel teamPostMessageJpanel;
    private int first_x, first_y;// x、y坐标

    public static TeamPostMessageJframe getTeamPostMessageJframe() {
        return (TeamPostMessageJframe) FormsManagement.getInternalForm(19).getFrame();
    }

    public TeamPostMessageJframe() {
        teamPostMessageJpanel = new TeamPostMessageJpanel();
        this.add(teamPostMessageJpanel);
        this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
        ((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框

        this.setBounds(40, 100, 333, 348);// 设置窗口出现的位置

        this.pack();
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(false);
        addMouseListener(this);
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

    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        // 开启窗口音效
        Music.addyinxiao("关闭窗口.mp3");
        // 打开了窗体
        if (e.isMetaDown()) {// 检测鼠标右键单击
            FormsManagement.HideForm(19);
        } else {
            FormsManagement.Switchinglevel(19);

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

    public TeamPostMessageJpanel getTeamPostMessageJpanel() {
        return teamPostMessageJpanel;
    }

    public void setTeamPostMessageJpanel(TeamPostMessageJpanel teamPostMessageJpanel) {
        this.teamPostMessageJpanel = teamPostMessageJpanel;
    };

}
