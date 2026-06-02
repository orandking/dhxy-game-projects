package org.come.until;

import java.awt.Adjustable;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.plaf.basic.BasicScrollBarUI;

import org.come.bean.ImgZoom;
import org.come.gltools.HuanPiConfig;

public class SrcollPanelUI extends BasicScrollBarUI {
    private Color frameColor = new Color(23, 11, 15);
    private Color tranColor = new Color(0, 0, 0, 0);
    private RenderingHints rh = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

    private JButton up, down;
    private ImageIcon[] upBtnIcons, downBtnIcons;

    private ImgZoom imgZoom;

    public SrcollPanelUI() {
        // TODO Auto-generated constructor stub
            imgZoom = CutButtonImage.cuts("inkImg/button/23.png", 6, 6, true);
    }

    @Override
    protected void configureScrollBarColors() {
        // 把手
        // thumbColor = Color.BLUE;
        // thumbHighlightColor = Color.BLUE;
        // thumbDarkShadowColor = Color.BLACK;
        // thumbLightShadowColor = Color.YELLOW;
        // 滑道
        // trackColor = new Color(255,255,255,0);
        // trackColor = Color.black;
        // trackColor = Color.RED;
        setThumbBounds(0, 0, 3, 10);
        trackHighlightColor = tranColor;
    }

    /** 设置滚动条的宽度 */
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
        c.setOpaque(false);
        // 判断滚动条是垂直的 还是水平的
        if (this.scrollbar.getOrientation() == Adjustable.VERTICAL) {
            // 设置画笔
            gp = new GradientPaint(0, 0, tranColor, trackBounds.width, 0, tranColor);
        } else if (this.scrollbar.getOrientation() == Adjustable.HORIZONTAL) {
            gp = new GradientPaint(0, 0, tranColor, trackBounds.height, 0, tranColor);
        }
        g2.setPaint(gp);
        // 填充Track
        g2.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);
        if (trackHighlight == BasicScrollBarUI.DECREASE_HIGHLIGHT) {
            this.paintDecreaseHighlight(g);
        } else if (trackHighlight == BasicScrollBarUI.INCREASE_HIGHLIGHT) {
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
        g2.addRenderingHints(rh);
//        g2.drawImage(CutButtonImage.getImage("inkImg/button/23.png", thumbBounds.width, thumbBounds.height).getImage(),
//                0, 0, thumbBounds.width, thumbBounds.height, 0, 0, thumbBounds.width, thumbBounds.height, null);
        imgZoom.drawScroll(g2,thumbBounds.width,thumbBounds.height);
    }

    /**
     * 创建滚动条上方的按钮
     */

    @Override
    protected JButton createDecreaseButton(int orientation) {
        try {
            upBtnIcons = CutButtonImage.cuts("inkImg/button/24.png");
        } catch (Exception e1) {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        }
        up = new JButton();
        up.setBorderPainted(false);
        up.setContentAreaFilled(false);
        up.setBorder(null);
        up.setBounds(0, 0, 8, 12);
        up.setIcon(upBtnIcons[0]);
        up.addMouseListener(new MouseListener() {

            @Override
            public void mouseReleased(MouseEvent e) {
                up.setIcon(upBtnIcons[1]);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                up.setIcon(upBtnIcons[2]);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                up.setIcon(upBtnIcons[0]);

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                up.setIcon(upBtnIcons[1]);

            }

            @Override
            public void mouseClicked(MouseEvent e) {

            }
        });
        return up;

    }

    /** 创建滚动条下方的按钮 */
    @Override
    protected JButton createIncreaseButton(int orientation) {
        try {
            downBtnIcons = CutButtonImage.cuts("inkImg/button/25.png");
        } catch (Exception e1) {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        }
        down = new JButton();
        down.setBorderPainted(false);
        down.setContentAreaFilled(false);
        down.setFocusable(false);
        down.setBorder(null);
        down.setBounds(0, 10, 8, 12);
        down.setIcon(downBtnIcons[0]);
        down.addMouseListener(new MouseListener() {

            @Override
            public void mouseReleased(MouseEvent e) {
                down.setIcon(downBtnIcons[1]);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                down.setIcon(downBtnIcons[2]);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                down.setIcon(downBtnIcons[0]);

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                down.setIcon(downBtnIcons[1]);

            }

            @Override
            public void mouseClicked(MouseEvent e) {

            }
        });
        return down;
    }
}
