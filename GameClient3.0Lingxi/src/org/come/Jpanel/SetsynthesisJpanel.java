package org.come.Jpanel;

import javax.swing.JPanel;

import com.tool.btn.WorkshopRefiningBtn;

/**
 * @author Administrator 套装合成
 */
public class SetsynthesisJpanel extends JPanel {

    private SetsynthesisCardJpanel cardJpanel;

    /**
     * 字段名:labSynthesis 点击跳到合成界面<br>
     * 字段名:labWash 点击跳到洗炼界面<br>
     * 字段名:labUpgrade 点击跳到套装升级界面 <br>
     * 字段名:labJadeUp 点击跳到玉符升级界面<br>
     * 字段名:labTransfer 点击跳到拆解/转移界面 <br>
     */
    private WorkshopRefiningBtn labSynthesis,// 点击跳到合成界面
            labWash,// 点击跳到洗炼界面
            labUpgrade,// 点击跳到套装升级界面
            labJadeUp,// 点击跳到玉符升级界面
            labTransfer;// 点击跳到拆解/转移界面

    public SetsynthesisJpanel() {

        this.setLayout(null);
        this.setOpaque(false);
        cardJpanel = new SetsynthesisCardJpanel();
        cardJpanel.setBounds(47, 74, 490, 428);
        this.add(cardJpanel);

        /** 合成10 洗炼11 套装升级12 玉符升级13 拆解/转移 14 */
        // 点击跳到合成界面
        labSynthesis = new WorkshopRefiningBtn("inkImg/button/B101.png", 1, 10, this);
        labSynthesis.setBounds(45 + 0 * 98, 48, 96, 26);
        this.add(labSynthesis);
        // 点击跳到洗炼界面
        labWash = new WorkshopRefiningBtn("inkImg/button/B104.png", 1, 11, this);
        labWash.setBounds(47 + 1 * 98, 48, 96, 26);
        this.add(labWash);
        // 点击跳到套装升级界面
        labUpgrade = new WorkshopRefiningBtn("inkImg/button/B102.png", 1, 12, this);
        labUpgrade.setBounds(47 + 2 * 98, 48, 96, 26);
        this.add(labUpgrade);
        // 点击跳到玉符升级界面
        labJadeUp = new WorkshopRefiningBtn("inkImg/button/B106.png", 1, 13, this);
        labJadeUp.setBounds(47 + 3 * 98, 48, 96, 26);
        this.add(labJadeUp);
        // 点击跳到拆解/转移界面
        labTransfer = new WorkshopRefiningBtn("inkImg/button/B98.png", 1, 14, this);
        labTransfer.setBounds(47 + 4 * 98, 48, 96, 26);
        this.add(labTransfer);
    }

    public SetsynthesisCardJpanel getCardJpanel() {
        return cardJpanel;
    }

    public void setCardJpanel(SetsynthesisCardJpanel cardJpanel) {
        this.cardJpanel = cardJpanel;
    }

    /**
     * 字段名:labSynthesis 点击跳到合成界面
     * 
     * @return
     */
    public WorkshopRefiningBtn getLabSynthesis() {
        return labSynthesis;
    }

    public void setLabSynthesis(WorkshopRefiningBtn labSynthesis) {
        this.labSynthesis = labSynthesis;
    }

    /**
     * 字段名:labWash 点击跳到洗炼界面
     * 
     * @return
     */
    public WorkshopRefiningBtn getLabWash() {
        return labWash;
    }

    public void setLabWash(WorkshopRefiningBtn labWash) {
        this.labWash = labWash;
    }

    /**
     * 字段名:labUpgrade 点击跳到套装升级界面
     * 
     * @return
     */
    public WorkshopRefiningBtn getLabUpgrade() {
        return labUpgrade;
    }

    public void setLabUpgrade(WorkshopRefiningBtn labUpgrade) {
        this.labUpgrade = labUpgrade;
    }

    /**
     * 字段名:labJadeUp 点击跳到玉符升级界面
     * 
     * @return
     */
    public WorkshopRefiningBtn getLabJadeUp() {
        return labJadeUp;
    }

    public void setLabJadeUp(WorkshopRefiningBtn labJadeUp) {
        this.labJadeUp = labJadeUp;
    }

    /**
     * 字段名:labTransfer 点击跳到拆解/转移界面
     * 
     * @return
     */
    public WorkshopRefiningBtn getLabTransfer() {
        return labTransfer;
    }

    public void setLabTransfer(WorkshopRefiningBtn labTransfer) {
        this.labTransfer = labTransfer;
    }

}
