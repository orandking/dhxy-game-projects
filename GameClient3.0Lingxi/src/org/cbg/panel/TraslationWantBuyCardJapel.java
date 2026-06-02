package org.cbg.panel;

import java.awt.CardLayout;
import java.awt.Dimension;

import javax.swing.JPanel;

public class TraslationWantBuyCardJapel extends JPanel {

    private CardLayout cardLayout;
    // 首页
    private TraslationWantBuyShouyeCardJpanel traslationWantBuyShouyeCardJpanel;

    // 大话币
    private TraslationWantBuyDahuabiJpanel traslationWantBuyDahuabiJpanel;
    // 道具
    private TraslationWantBuyDaojuJpanel traslationWantBuyDaojuJpanel;
    // 召唤兽
    private TraslationWantBuyZhaohuanshouJpanel traslationWantBuyZhaohuanshouJpanel;
    // 装备
    private TraslationWantBuyZhaungbeiJpanel traslationWantBuyZhaungbeiJpanel;
    // 灵宝
    private TraslationWantBuyLingbaoJpanel traslationWantBuyLingbaoJpanel;
    // 公示期
    private TraslationWantBuyGongshiqiJpanel traslationWantBuyGongshiqiJpanel;

    // 收藏
    private TraslationWantBuyShoucangJpanel traslationWantBuyShoucangJpanel;

    public void setTraslationWantBuyShouyeCardJpanel(TraslationWantBuyShouyeCardJpanel traslationWantBuyShouyeCardJpanel) {
        this.traslationWantBuyShouyeCardJpanel = traslationWantBuyShouyeCardJpanel;
    }

    public CardLayout getCardLayout() {
        return cardLayout;
    }

    public void setCardLayout(CardLayout cardLayout) {
        this.cardLayout = cardLayout;
    }

    public TraslationWantBuyShouyeCardJpanel getTraslationWantBuyShouyeCardJpanel() {
        return traslationWantBuyShouyeCardJpanel;
    }

    public void setTraslationWantBuyShouyeCardJpanel(TraslationWantBuyShouyeJpanel traslationWantBuyShouyeJpanel) {
        this.traslationWantBuyShouyeCardJpanel = traslationWantBuyShouyeCardJpanel;
    }

    public TraslationWantBuyDahuabiJpanel getTraslationWantBuyDahuabiJpanel() {
        return traslationWantBuyDahuabiJpanel;
    }

    public void setTraslationWantBuyDahuabiJpanel(TraslationWantBuyDahuabiJpanel traslationWantBuyDahuabiJpanel) {
        this.traslationWantBuyDahuabiJpanel = traslationWantBuyDahuabiJpanel;
    }

    public TraslationWantBuyDaojuJpanel getTraslationWantBuyDaojuJpanel() {
        return traslationWantBuyDaojuJpanel;
    }

    public void setTraslationWantBuyDaojuJpanel(TraslationWantBuyDaojuJpanel traslationWantBuyDaojuJpanel) {
        this.traslationWantBuyDaojuJpanel = traslationWantBuyDaojuJpanel;
    }

    public TraslationWantBuyZhaohuanshouJpanel getTraslationWantBuyZhaohuanshouJpanel() {
        return traslationWantBuyZhaohuanshouJpanel;
    }

    public void setTraslationWantBuyZhaohuanshouJpanel(
            TraslationWantBuyZhaohuanshouJpanel traslationWantBuyZhaohuanshouJpanel) {
        this.traslationWantBuyZhaohuanshouJpanel = traslationWantBuyZhaohuanshouJpanel;
    }

    public TraslationWantBuyZhaungbeiJpanel getTraslationWantBuyZhaungbeiJpanel() {
        return traslationWantBuyZhaungbeiJpanel;
    }

    public void setTraslationWantBuyZhaungbeiJpanel(TraslationWantBuyZhaungbeiJpanel traslationWantBuyZhaungbeiJpanel) {
        this.traslationWantBuyZhaungbeiJpanel = traslationWantBuyZhaungbeiJpanel;
    }

    public TraslationWantBuyLingbaoJpanel getTraslationWantBuyLingbaoJpanel() {
        return traslationWantBuyLingbaoJpanel;
    }

    public void setTraslationWantBuyLingbaoJpanel(TraslationWantBuyLingbaoJpanel traslationWantBuyLingbaoJpanel) {
        this.traslationWantBuyLingbaoJpanel = traslationWantBuyLingbaoJpanel;
    }

    public TraslationWantBuyGongshiqiJpanel getTraslationWantBuyGongshiqiJpanel() {
        return traslationWantBuyGongshiqiJpanel;
    }

    public void setTraslationWantBuyGongshiqiJpanel(TraslationWantBuyGongshiqiJpanel traslationWantBuyGongshiqiJpanel) {
        this.traslationWantBuyGongshiqiJpanel = traslationWantBuyGongshiqiJpanel;
    }

    public TraslationWantBuyShoucangJpanel getTraslationWantBuyShoucangJpanel() {
        return traslationWantBuyShoucangJpanel;
    }

    public void setTraslationWantBuyShoucangJpanel(TraslationWantBuyShoucangJpanel traslationWantBuyShoucangJpanel) {
        this.traslationWantBuyShoucangJpanel = traslationWantBuyShoucangJpanel;
    }

    public TraslationWantBuyCardJapel() {

        cardLayout = new CardLayout();
        this.setOpaque(false);
        this.setPreferredSize(new Dimension(590, 380));
        traslationWantBuyShouyeCardJpanel = new TraslationWantBuyShouyeCardJpanel();
        traslationWantBuyDahuabiJpanel = new TraslationWantBuyDahuabiJpanel();
        traslationWantBuyDaojuJpanel = new TraslationWantBuyDaojuJpanel();
        traslationWantBuyZhaohuanshouJpanel = new TraslationWantBuyZhaohuanshouJpanel();
        traslationWantBuyZhaungbeiJpanel = new TraslationWantBuyZhaungbeiJpanel();
        traslationWantBuyLingbaoJpanel = new TraslationWantBuyLingbaoJpanel();
        traslationWantBuyGongshiqiJpanel = new TraslationWantBuyGongshiqiJpanel();
        traslationWantBuyShoucangJpanel = new TraslationWantBuyShoucangJpanel();
        this.setLayout(cardLayout);
        this.add(traslationWantBuyShouyeCardJpanel, "shouye");
        this.add(traslationWantBuyDahuabiJpanel, "dahuabi");
        this.add(traslationWantBuyDaojuJpanel, "daoju");
        this.add(traslationWantBuyZhaungbeiJpanel, "zhuangbei");
        this.add(traslationWantBuyLingbaoJpanel, "lingbao");
        this.add(traslationWantBuyZhaohuanshouJpanel, "zhaohuanshou");
        this.add(traslationWantBuyGongshiqiJpanel, "gongshiqi");
        this.add(traslationWantBuyShoucangJpanel, "shoucang");
        this.setBounds(0, 27, 590, 380);

    }

}
