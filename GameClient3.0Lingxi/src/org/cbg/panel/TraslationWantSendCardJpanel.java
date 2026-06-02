package org.cbg.panel;

import java.awt.CardLayout;

import javax.swing.JPanel;

/**
 * 我要卖卡片布局
 * 
 * @author Administrator
 * 
 */

public class TraslationWantSendCardJpanel extends JPanel {


    private CardLayout vcarCardLayout;

    /**
     * 寄售商品面板
     */
    private TraslationWantSendJishoushangpinJpanel traslationWantSendJishoushangpinJpanel;
    // 寄售金钱面板
    private TraslationWantSentjishoujinqianJpanel traslationWantSentjishoujinqianJpanel;

    // 已寄售品面板
    private TraslationWantSentYijishangpinJpanel traslationWantSentYijishangpinJpanel;

    public TraslationWantSendCardJpanel() {
        vcarCardLayout = new CardLayout();
        this.setLayout(vcarCardLayout);
        this.setBounds(0, 27, 590, 380);
        this.setOpaque(false);
        traslationWantSendJishoushangpinJpanel = new TraslationWantSendJishoushangpinJpanel();
        traslationWantSentjishoujinqianJpanel = new TraslationWantSentjishoujinqianJpanel();
        traslationWantSentYijishangpinJpanel = new TraslationWantSentYijishangpinJpanel();
        this.add(traslationWantSendJishoushangpinJpanel, "jishoushangpin");

        this.add(traslationWantSentjishoujinqianJpanel, "jishoujinqian");
        this.add(traslationWantSentYijishangpinJpanel, "yijishoupin");
    }

    public CardLayout getVcarCardLayout() {
        return vcarCardLayout;
    }

    public void setVcarCardLayout(CardLayout vcarCardLayout) {
        this.vcarCardLayout = vcarCardLayout;
    }

    public TraslationWantSendJishoushangpinJpanel getTraslationWantSendJishoushangpinJpanel() {
        return traslationWantSendJishoushangpinJpanel;
    }

    public void setTraslationWantSendJishoushangpinJpanel(
            TraslationWantSendJishoushangpinJpanel traslationWantSendJishoushangpinJpanel) {
        this.traslationWantSendJishoushangpinJpanel = traslationWantSendJishoushangpinJpanel;
    }

    public TraslationWantSentjishoujinqianJpanel getTraslationWantSentjishoujinqianJpanel() {
        return traslationWantSentjishoujinqianJpanel;
    }

    public void setTraslationWantSentjishoujinqianJpanel(
            TraslationWantSentjishoujinqianJpanel traslationWantSentjishoujinqianJpanel) {
        this.traslationWantSentjishoujinqianJpanel = traslationWantSentjishoujinqianJpanel;
    }

    public TraslationWantSentYijishangpinJpanel getTraslationWantSentYijishangpinJpanel() {
        return traslationWantSentYijishangpinJpanel;
    }

    public void setTraslationWantSentYijishangpinJpanel(
            TraslationWantSentYijishangpinJpanel traslationWantSentYijishangpinJpanel) {
        this.traslationWantSentYijishangpinJpanel = traslationWantSentYijishangpinJpanel;
    }

}
