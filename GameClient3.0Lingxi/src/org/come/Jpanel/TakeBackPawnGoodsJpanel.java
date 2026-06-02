package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import org.come.mouslisten.TakeBackGoodMouslisten;
import org.come.until.DDGoodUntil;
import org.come.until.FormsManagement;

import com.tool.btn.FormsOnOffBtn;
import com.tool.tcpimg.UIUtils;

public class TakeBackPawnGoodsJpanel extends JPanel implements MouseListener {

    private JLabel[] labgoods = new JLabel[42];// 用来放置典当的物品
    private TakeBackGoodMouslisten[] backGoodMouslistens = new TakeBackGoodMouslisten[42];
    
    private FormsOnOffBtn orderflag;

    // private JLabel labOne,//第一页按钮
    // labTwo;//第二页按钮

    private JLabel[] jabs = new JLabel[7];

    public TakeBackPawnGoodsJpanel() throws Exception {

        this.setPreferredSize(new Dimension(380, 439));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);
        //
        // JLabel label = new JLabel();
        // label.setIcon(CutButtonImage.cuts("img/xy2uiimg/8_jpg.button.btn_close.jpg")[0]);
        // label.setBounds(335, 0, 54, 15);
        // label.addMouseListener(this);
        // this.add(label);

        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 55);
        offBtn.setBounds(380 - 37, 10, 25, 25);
        this.add(offBtn);

        // 用来放置典当的物品
        for (int i = 0; i < 42; i++) {

            int row = i % 6;
            int col = i / 6;

            labgoods[i] = new JLabel();
            labgoods[i].setBounds(50 + row * 51, 33 + col * 51, 50, 50);
            this.add(labgoods[i]);
            backGoodMouslistens[i] = new TakeBackGoodMouslisten(i);
            labgoods[i].addMouseListener(backGoodMouslistens[i]);
        }

        ImageIcon imageIcon = new ImageIcon("inkImg/button/B162.png");

        // 第一页按钮

        for (int i = 0; i < jabs.length; i++) {
            jabs[i] = new JLabel();
            jabs[i].setBounds(47 + 41 * i, 396, 39, 23);
            jabs[i].setIcon(imageIcon);
            jabs[i].setBackground(UIUtils.Color_BACK);
            jabs[i].setText((i + 1) + "");
            jabs[i].addMouseListener(new fy(i + 1));
            jabs[i].setHorizontalTextPosition(SwingConstants.CENTER);
            jabs[i].setFont( i == 0 ? UIUtils.TEXT_FONT1B : UIUtils.TEXT_FONT1);
        	jabs[i].setForeground( i == 0 ? Color.YELLOW : Color.WHITE);
            this.add(jabs[i]);
        }
        
        // 理包
        orderflag = new FormsOnOffBtn("inkImg/button/19.png", 1, UIUtils.COLOR_YELLOW, "理", 805);
        orderflag.setBounds(47 + 41 * 7, 398, 19, 19);
        this.add(orderflag);
    }

    class fy implements MouseListener {
        private int y;

        public fy(int y) {
            super();
            this.y = y;
        }

        @Override
        public void mouseClicked(MouseEvent e) {
            // TODO Auto-generated method stub
        	for (int i = 0 ; i < jabs.length ; i++) {
        		if (y - 1 == i) {
        			jabs[i].setForeground(Color.YELLOW);
        			jabs[i].setFont(UIUtils.TEXT_FONT1B);
        		} else {
        			jabs[i].setForeground(Color.WHITE);
        			jabs[i].setFont(UIUtils.TEXT_FONT1);
        		}
        	}
        }

        @Override
        public void mousePressed(MouseEvent e) {
            // TODO Auto-generated method stub
        	
        }

        @Override
        public void mouseReleased(MouseEvent e) {
            // TODO Auto-generated method stub
            DDGoodUntil.ys = y;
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

    private ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // 技能
        if (icon == null)
            icon = new ImageIcon("inkImg/background/S74.png");

        g.drawImage(icon.getImage(), 0, 0, 380, 439, this);
        DDGoodUntil.draw(g, 50, 33);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseReleased(MouseEvent e) {

        FormsManagement.HideForm(55);

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    public JLabel[] getLabgoods() {
        return labgoods;
    }

    public void setLabgoods(JLabel[] labgoods) {
        this.labgoods = labgoods;
    }

}
