package org.come.Jpanel;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.WorkshopRefiningBtn;
import com.tool.tcpimg.UIUtils;

import javax.swing.*;
import java.awt.*;

public class WorkshopRefiningJpanel extends JPanel {

    private WorkshopRefiningCardJpanel cardJpanel;

    private WorkshopRefiningBtn btnEqui,// 炼化装备
            btnAcc,// 炼化配饰
            btnRefiners,// 炼器
            btnSetsynthesis,// 套装合成
            btnGemRefinery;// 宝石炼化

    public WorkshopRefiningJpanel() {
        this.setPreferredSize(new Dimension(662, 520));
        cardJpanel = new WorkshopRefiningCardJpanel();
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);

        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 61);
        offBtn.setBounds(562 - 37, 10, 25, 25);
        this.add(offBtn);

        // 炼化装备
        btnEqui = new WorkshopRefiningBtn("inkImg/button/B92.png", 1, 1, cardJpanel, this);
        btnEqui.setBounds(55 + 0 * 87, 14, 85, 35);
        this.add(btnEqui);
        // 炼化配饰
        btnAcc = new WorkshopRefiningBtn("inkImg/button/B91.png", 1, 2, cardJpanel, this);
        btnAcc.setBounds(55 + 1 * 87, 14, 85, 35);
        this.add(btnAcc);
        // 炼器
        btnRefiners = new WorkshopRefiningBtn("inkImg/button/B95.png", 1, 3, cardJpanel, this);
        btnRefiners.setBounds(55 + 2 * 87, 14, 85, 35);
        this.add(btnRefiners);
        // 套装合成
        btnSetsynthesis = new WorkshopRefiningBtn("inkImg/button/B97.png", 1, 4, cardJpanel, this);
        btnSetsynthesis.setBounds(55 + 3 * 87, 14, 85, 35);
        this.add(btnSetsynthesis);
        // 装备打孔
        btnGemRefinery = new WorkshopRefiningBtn("inkImg/button/B312.png", 1, 5, cardJpanel, this);
        btnGemRefinery.setBounds(55 + 4 * 87, 14, 85, 35);
        this.add(btnGemRefinery);
        cardJpanel.setBounds(0, 0, 562, 520);
        this.add(cardJpanel);
    }

    private ImageIcon iconBack;

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        if (iconBack == null) {
            iconBack = new ImageIcon("inkImg/background/87.png");
        }
        g.drawImage(iconBack.getImage(), 0, 0, 562, 520, this);
    }

    public WorkshopRefiningCardJpanel getCardJpanel() {
        return cardJpanel;
    }

    public void setCardJpanel(WorkshopRefiningCardJpanel cardJpanel) {
        this.cardJpanel = cardJpanel;
    }

    public WorkshopRefiningBtn getBtnEqui() {
        return btnEqui;
    }

    public void setBtnEqui(WorkshopRefiningBtn btnEqui) {
        this.btnEqui = btnEqui;
    }

    public WorkshopRefiningBtn getBtnAcc() {
        return btnAcc;
    }



    public void setBtnAcc(WorkshopRefiningBtn btnAcc) {
        this.btnAcc = btnAcc;
    }

    public WorkshopRefiningBtn getBtnRefiners() {
        return btnRefiners;
    }

    public void setBtnRefiners(WorkshopRefiningBtn btnRefiners) {
        this.btnRefiners = btnRefiners;
    }

    public WorkshopRefiningBtn getBtnSetsynthesis() {
        return btnSetsynthesis;
    }

    public void setBtnSetsynthesis(WorkshopRefiningBtn btnSetsynthesis) {
        this.btnSetsynthesis = btnSetsynthesis;
    }

    public ImageIcon getIconBack() {
        return iconBack;
    }

    public void setIconBack(ImageIcon iconBack) {
        this.iconBack = iconBack;
    }

    public WorkshopRefiningBtn getBtnGemRefinery() {
        return btnGemRefinery;
    }

    public void setBtnGemRefinery(WorkshopRefiningBtn btnGemRefinery) {
        this.btnGemRefinery = btnGemRefinery;
    }

}
