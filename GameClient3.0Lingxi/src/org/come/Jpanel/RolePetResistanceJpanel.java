package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JPanel;

import com.tool.btn.FormsOnOffBtn;

public class RolePetResistanceJpanel extends JPanel {

    // 几个属性分类面板
    private FaShuKangXingJpanel[] shuXingJpanel = new FaShuKangXingJpanel[5];

    public RolePetResistanceJpanel() throws Exception {
        this.setBackground(Color.BLACK);
        this.setLayout(null);

        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/22.png", 1, 58);
        offBtn.setBounds(272, 0, 18, 18);
        this.add(offBtn);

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

    public FaShuKangXingJpanel[] getShuXingJpanel() {
        return shuXingJpanel;
    }

    public void setShuXingJpanel(FaShuKangXingJpanel[] shuXingJpanel) {
        this.shuXingJpanel = shuXingJpanel;
    }

}
