package org.cbg.panel;

import java.awt.Dimension;

import javax.swing.JPanel;

import org.cbg.btn.TrslationMainBtn;
import org.cbg.frame.TrslationMainJframe;
import org.come.until.CutButtonImage;

/**
 * 我要买面板
 * 
 * @author Administrator
 * 
 */
public class TraslationWantBuyJpanel extends JPanel {

    /**
     * 首页，大话币，道具，召唤兽，装备，灵宝，公示期，收藏
     */
    private TrslationMainBtn shouye, dahuabi, daoju, zhaohuansou, zhuangbei, lingbao, gongshiqi, shoucang;

    /**
     * 卡片布局
     */
    private TraslationWantBuyCardJapel traslationWantBuyCardJapel;

    public TraslationWantBuyJpanel() {
        this.setPreferredSize(new Dimension(590, 380));
        this.setLayout(null);
        this.setOpaque(false);
        traslationWantBuyCardJapel = new TraslationWantBuyCardJapel();
        this.add(traslationWantBuyCardJapel);
        shouye = new TrslationMainBtn("inkImg/button/B142.png", 1, 5, this);
        dahuabi = new TrslationMainBtn("inkImg/button/B127.png", 1, 6, this);
        daoju = new TrslationMainBtn("inkImg/button/B129.png", 1, 7, this);
        zhaohuansou = new TrslationMainBtn("inkImg/button/B149.png", 1, 8, this);
        zhuangbei = new TrslationMainBtn("inkImg/button/B153.png", 1, 9, this);
        lingbao = new TrslationMainBtn("inkImg/button/B137.png", 1, 10, this);
        gongshiqi = new TrslationMainBtn("inkImg/button/B131.png", 1, 11, this);
        shoucang = new TrslationMainBtn("inkImg/button/B139.png", 1, 12, this);

        shouye.setBounds(20, 0, 63, 26);
        dahuabi.setBounds(20 + 65, 0, 63, 26);
        daoju.setBounds(20 + 65 * 2, 0, 63, 26);
        zhaohuansou.setBounds(20 + 65 * 3, 0, 63, 26);
        zhuangbei.setBounds(20 + 65 * 4, 0, 63, 26);
        lingbao.setBounds(20 + 65 * 5, 0, 63, 26);
        gongshiqi.setBounds(20 + 65 * 6, 0, 63, 26);
        shoucang.setBounds(20 + 65 * 7, 0, 63, 26);

        this.add(shouye);
        this.add(dahuabi);
        this.add(daoju);
        this.add(zhaohuansou);
        this.add(zhuangbei);
        this.add(lingbao);
        this.add(gongshiqi);
        this.add(shoucang);

    }

    public void changeOrder() {
        TraslationWantBuyCardJapel traslationWantBuyCardJapel = TrslationMainJframe.getTrslationMainJframe().getTrslationMainJpanel().getTranslationMainCardJpanel().getTraslationWantBuyJpanel().getTraslationWantBuyCardJapel();
        traslationWantBuyCardJapel.getTraslationWantBuyDaojuJpanel().setShowOrder(0);
        traslationWantBuyCardJapel.getTraslationWantBuyDahuabiJpanel().setShowOrder(0);
        traslationWantBuyCardJapel.getTraslationWantBuyZhaohuanshouJpanel().setShowOrder(0);
        traslationWantBuyCardJapel.getTraslationWantBuyZhaungbeiJpanel().setShowOrder(0);
        traslationWantBuyCardJapel.getTraslationWantBuyLingbaoJpanel().setShowOrder(0);
        traslationWantBuyCardJapel.getTraslationWantBuyGongshiqiJpanel().setShowOrder(0);

        traslationWantBuyCardJapel.getTraslationWantBuyDaojuJpanel().getUpSort()
                .setIcon(CutButtonImage.getImage("img/xy2uiimg/↑(白色)w6,h11px.png", 6, 11));
        traslationWantBuyCardJapel.getTraslationWantBuyDaojuJpanel().getDownSort()
                .setIcon(CutButtonImage.getImage("img/xy2uiimg/↓(白色)w6,h11px.png", 6, 11));
        traslationWantBuyCardJapel.getTraslationWantBuyDahuabiJpanel().getUpSort()
                .setIcon(CutButtonImage.getImage("img/xy2uiimg/↑(白色)w6,h11px.png", 6, 11));
        traslationWantBuyCardJapel.getTraslationWantBuyDahuabiJpanel().getDownSort()
                .setIcon(CutButtonImage.getImage("img/xy2uiimg/↓(白色)w6,h11px.png", 6, 11));
        traslationWantBuyCardJapel.getTraslationWantBuyZhaohuanshouJpanel().getUpSort()
                .setIcon(CutButtonImage.getImage("img/xy2uiimg/↑(白色)w6,h11px.png", 6, 11));
        traslationWantBuyCardJapel.getTraslationWantBuyZhaohuanshouJpanel().getDownSort()
                .setIcon(CutButtonImage.getImage("img/xy2uiimg/↓(白色)w6,h11px.png", 6, 11));
        traslationWantBuyCardJapel.getTraslationWantBuyZhaungbeiJpanel().getSortUp()
                .setIcon(CutButtonImage.getImage("img/xy2uiimg/↑(白色)w6,h11px.png", 6, 11));
        traslationWantBuyCardJapel.getTraslationWantBuyZhaungbeiJpanel().getSortDown()
                .setIcon(CutButtonImage.getImage("img/xy2uiimg/↓(白色)w6,h11px.png", 6, 11));
        traslationWantBuyCardJapel.getTraslationWantBuyLingbaoJpanel().getUpSort()
                .setIcon(CutButtonImage.getImage("img/xy2uiimg/↑(白色)w6,h11px.png", 6, 11));
        traslationWantBuyCardJapel.getTraslationWantBuyLingbaoJpanel().getDownSort()
                .setIcon(CutButtonImage.getImage("img/xy2uiimg/↓(白色)w6,h11px.png", 6, 11));
        traslationWantBuyCardJapel.getTraslationWantBuyGongshiqiJpanel().getUpSort()
                .setIcon(CutButtonImage.getImage("img/xy2uiimg/↑(白色)w6,h11px.png", 6, 11));
        traslationWantBuyCardJapel.getTraslationWantBuyGongshiqiJpanel().getDownSort()
                .setIcon(CutButtonImage.getImage("img/xy2uiimg/↓(白色)w6,h11px.png", 6, 11));
    }

    public TrslationMainBtn getShouye() {
        return shouye;
    }

    public void setShouye(TrslationMainBtn shouye) {
        this.shouye = shouye;
    }

    public TrslationMainBtn getDahuabi() {
        return dahuabi;
    }

    public void setDahuabi(TrslationMainBtn dahuabi) {
        this.dahuabi = dahuabi;
    }

    public TrslationMainBtn getDaoju() {
        return daoju;
    }

    public void setDaoju(TrslationMainBtn daoju) {
        this.daoju = daoju;
    }

    public TrslationMainBtn getZhaohuansou() {
        return zhaohuansou;
    }

    public void setZhaohuansou(TrslationMainBtn zhaohuansou) {
        this.zhaohuansou = zhaohuansou;
    }

    public TrslationMainBtn getZhuangbei() {
        return zhuangbei;
    }

    public void setZhuangbei(TrslationMainBtn zhuangbei) {
        this.zhuangbei = zhuangbei;
    }

    public TrslationMainBtn getLingbao() {
        return lingbao;
    }

    public void setLingbao(TrslationMainBtn lingbao) {
        this.lingbao = lingbao;
    }

    public TrslationMainBtn getGongshiqi() {
        return gongshiqi;
    }

    public void setGongshiqi(TrslationMainBtn gongshiqi) {
        this.gongshiqi = gongshiqi;
    }

    public TrslationMainBtn getShoucang() {
        return shoucang;
    }

    public void setShoucang(TrslationMainBtn shoucang) {
        this.shoucang = shoucang;
    }

    public TraslationWantBuyCardJapel getTraslationWantBuyCardJapel() {
        return traslationWantBuyCardJapel;
    }

    public void setTraslationWantBuyCardJapel(TraslationWantBuyCardJapel traslationWantBuyCardJapel) {
        this.traslationWantBuyCardJapel = traslationWantBuyCardJapel;
    }
}
