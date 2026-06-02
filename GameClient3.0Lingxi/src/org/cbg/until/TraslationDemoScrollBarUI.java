package org.cbg.until;

import java.awt.Adjustable;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Transparency;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JScrollPane;
import javax.swing.plaf.basic.BasicScrollBarUI;

/**
 * 自定义滚动条UI
 * 
 * @author Administrator
 * 
 */
public class TraslationDemoScrollBarUI extends BasicScrollBarUI {

    private JScrollPane jScrollPane;
    private JButton up, down;

    public TraslationDemoScrollBarUI() {
    }

    public TraslationDemoScrollBarUI(JScrollPane jScrollPane) {
        this.jScrollPane = jScrollPane;
        /**
         * 调节下拉框滚动速度
         */
        jScrollPane.getVerticalScrollBar().setUnitIncrement(30);
    }

    @Override
    protected void configureScrollBarColors() {

        // 把手
        // thumbColor = Color.BLUE;
        // thumbHighlightColor = Color.BLUE;
        // thumbDarkShadowColor = Color.BLACK;
        // thumbLightShadowColor = Color.YELLOW;
        // 滑道
        // trackColor = UIUtils.Color_BACK;
        // trackColor = Color.black;
        // trackColor = Color.RED;
        // setThumbBounds(0, 0, 3, 10);
        // trackHighlightColor = UIUtils.Color_BACK;

    }

    /**
     * 设置滚动条的宽度
     */

    @Override
    public Dimension getPreferredSize(JComponent c) {
        c.setPreferredSize(new Dimension(17, 0));
        return super.getPreferredSize(c);

    }

    // 重绘滑块的滑动区域背景
    @Override
    public void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {

        Graphics2D g2 = (Graphics2D) g;
        GradientPaint gp = null;
        // 判断滚动条是垂直的 还是水平的
        if (this.scrollbar.getOrientation() == Adjustable.VERTICAL) {
            // 设置画笔
            gp = new GradientPaint(0, 0, new Color(Transparency.TRANSLUCENT), trackBounds.width, 0, new Color(
                    Transparency.TRANSLUCENT));
        }

        if (this.scrollbar.getOrientation() == Adjustable.HORIZONTAL) {
            gp = new GradientPaint(0, 0, new Color(Transparency.TRANSLUCENT), trackBounds.height, 0, new Color(
                    Transparency.TRANSLUCENT));

        }
        g2.setPaint(gp);
        // 填充Track
        g2.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);

        if (trackHighlight == BasicScrollBarUI.DECREASE_HIGHLIGHT) {
            this.paintDecreaseHighlight(g);
        }
        if (trackHighlight == BasicScrollBarUI.INCREASE_HIGHLIGHT) {
            this.paintIncreaseHighlight(g);
        }

    }

    @Override
    protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {

        super.paintThumb(g, c, thumbBounds);
        // 把绘制区的x，y点坐标定义为坐标系的原点
        // 这句一定一定要加上啊，不然拖动就失效了
        g.translate(thumbBounds.x, thumbBounds.y);
        // 消除锯齿
        Graphics2D g2 = (Graphics2D) g;
        RenderingHints rh = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.addRenderingHints(rh);
        g2.drawImage(new ImageIcon("img/xy2uiimg/gundongtiao_副本_副本.png").getImage(), 0, 0, thumbBounds.width,
                thumbBounds.height, 0, 0, thumbBounds.width, thumbBounds.height, jScrollPane);
    }

    /**
     * 创建滚动条上方的按钮
     */

    @Override
    protected JButton createDecreaseButton(int orientation) {

        up = new JButton();
        up.setBorderPainted(false);
        up.setContentAreaFilled(false);
        up.setBorder(null);
        up.setBounds(0, 0, 19, 20);
        up.setIcon(new ImageIcon("img/xy2uiimg/42_png.button.btn_1(1).png"));
        up.addMouseListener(new MouseListener() {

            @Override
            public void mouseReleased(MouseEvent e) {
                up.setIcon(new ImageIcon("img/xy2uiimg/42_png.button.btn_1(2).png"));
            }

            @Override
            public void mousePressed(MouseEvent e) {
                up.setIcon(new ImageIcon("img/xy2uiimg/42_png.button.btn_1(3).png"));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                up.setIcon(new ImageIcon("img/xy2uiimg/42_png.button.btn_1(1).png"));

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                up.setIcon(new ImageIcon("img/xy2uiimg/42_png.button.btn_1(2).png"));

            }

            @Override
            public void mouseClicked(MouseEvent e) {

            }
        });
        return up;

    }

    /**
     * 创建滚动条下方的按钮
     */

    @Override
    protected JButton createIncreaseButton(int orientation) {

        down = new JButton();
        down.setBorderPainted(false);
        down.setContentAreaFilled(false);
        down.setFocusable(false);
        down.setBorder(null);
        down.setBounds(0, 30, 19, 20);
        down.setIcon(new ImageIcon("img/xy2uiimg/34_png.button.xy_vscroll$down(1).png"));
        down.addMouseListener(new MouseListener() {

            @Override
            public void mouseReleased(MouseEvent e) {
                down.setIcon(new ImageIcon("img/xy2uiimg/34_png.button.xy_vscroll$down(2).png"));
            }

            @Override
            public void mousePressed(MouseEvent e) {
                down.setIcon(new ImageIcon("img/xy2uiimg/34_png.button.xy_vscroll$down(3).png"));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                down.setIcon(new ImageIcon("img/xy2uiimg/34_png.button.xy_vscroll$down(1).png"));

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                down.setIcon(new ImageIcon("img/xy2uiimg/34_png.button.xy_vscroll$down(2).png"));

            }

            @Override
            public void mouseClicked(MouseEvent e) {

            }
        });
        return down;

    }

}
