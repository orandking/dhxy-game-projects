package org.come.Frame;

import javax.swing.BorderFactory;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.DuelBoardJpanel;
import org.come.until.FormsManagement;
import org.come.until.ScrenceUntil;

import com.tool.tcpimg.UIUtils;

/**
 * 擂主赛积分排行榜
 * 
 * @author Administrator
 * 
 */
public class DuelBoardJframe extends JInternalFrame {

    private DuelBoardJpanel duelBoardJpanel;
    private int first_x, first_y;// x、y坐标

    public static DuelBoardJframe getDuelBoardJframe() {
        return (DuelBoardJframe) FormsManagement.getInternalForm(9).getFrame();
    }

    public DuelBoardJframe() throws Exception {
        super();

        duelBoardJpanel = new DuelBoardJpanel(this);
        this.getContentPane().add(duelBoardJpanel);
        this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
        ((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框

        this.setVisible(false);
        this.setBackground(UIUtils.Color_BACK);
        this.setBounds(ScrenceUntil.Screen_x - 210, 65 + 150, 500, 500);
        this.pack();
        // this.addMouseListener(this);

        // this.addMouseMotionListener(new MouseMotionListener() {// 判断窗口移动的位置
        //
        // @Override
        // public void mouseMoved(MouseEvent e) {
        //
        // }
        //
        // @Override
        // public void mouseDragged(MouseEvent e) {
        // if (getDuelBoardJframe().isVisible()) {
        // int x = e.getX() - first_x;
        // int y = e.getY() - first_y;
        //
        // getDuelBoardJframe().setBounds(x + getDuelBoardJframe().getX(), y +
        // getDuelBoardJframe().getY(),
        // getDuelBoardJframe().getWidth(), getDuelBoardJframe().getHeight());
        //
        // }
        //
        // }
        // });

    }

    // @Override
    // public void mouseClicked(MouseEvent e) {
    // }
    //
    // @Override
    // public void mousePressed(MouseEvent e) {
    // // 开启窗口音效
    // Music.addyinxiao("关闭窗口.mp3");
    // // 打开了窗体
    // if (e.isMetaDown()) {// 检测鼠标右键单击
    // FormsManagement.HideForm(9);
    // } else {
    // FormsManagement.Switchinglevel(9);
    // }
    // this.first_x = e.getX();
    // this.first_y = e.getY();
    //
    // }
    //
    // @Override
    // public void mouseReleased(MouseEvent e) {
    // }
    //
    // @Override
    // public void mouseEntered(MouseEvent e) {
    // }
    //
    // @Override
    // public void mouseExited(MouseEvent e) {
    // }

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

    public DuelBoardJpanel getDuelBoardJpanel() {
        return duelBoardJpanel;
    }

    public void setDuelBoardJpanel(DuelBoardJpanel duelBoardJpanel) {
        this.duelBoardJpanel = duelBoardJpanel;
    }

}
