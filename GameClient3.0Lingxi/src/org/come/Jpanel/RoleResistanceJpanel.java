package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
//import java.awt.Rectangle;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import com.tool.btn.FormsOnOffBtn;

public class RoleResistanceJpanel extends JPanel {

    // 几个属性分类面板
    private FaShuKangXingJpanel[] shuXingJpanel;
    FormsOnOffBtn offBtn;
    public RoleResistanceJpanel() throws Exception {

        this.setBackground(new Color(0, 0, 0, 0));
        this.setLayout(null);
        // setSize(new Dimension(290, 450));
        offBtn = new FormsOnOffBtn("inkImg/button/22.png", 1, 8);
        offBtn.setBounds(272, 0, 18, 18);
        this.add(offBtn);
        // 实力化面板
        shuXingJpanel = new FaShuKangXingJpanel[5];
        int hight = 0;
        for (int i = 0; i < shuXingJpanel.length; i++) {
            shuXingJpanel[i] = new FaShuKangXingJpanel(i + 1);
            shuXingJpanel[i].setOpaque(false);
            shuXingJpanel[i].setBounds(0, hight, 290, 24);
            hight += shuXingJpanel[i].getHeight();
            this.add(shuXingJpanel[i]);
        }
        this.setPreferredSize(new Dimension(290, hight));
    }

    private ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // 技能
        if (icon == null)
            icon = new ImageIcon("img/xy2uiimg/kx_zj.png");

        g.drawImage(icon.getImage(), 0, 0, 290, 471, this);

    }

    public FaShuKangXingJpanel[] getShuXingJpanel() {
        return shuXingJpanel;
    }

    public void setShuXingJpanel(FaShuKangXingJpanel[] shuXingJpanel) {
        this.shuXingJpanel = shuXingJpanel;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public FormsOnOffBtn getOffBtn() {
        return offBtn;
    }

    public void setOffBtn(FormsOnOffBtn offBtn) {
        this.offBtn = offBtn;
    }
}
