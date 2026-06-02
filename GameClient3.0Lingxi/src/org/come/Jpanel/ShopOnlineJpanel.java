package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import org.come.model.Eshop;
import org.come.until.CutButtonImage;
import org.come.until.DeviceEshopUntil;

import com.tool.btn.TaoBaoBtn;
import com.tool.tcpimg.UIUtils;

public class ShopOnlineJpanel extends JPanel {

    /** 7-17-HGC-start */
    // private TaoBaoBtn[] menuLable = new TaoBaoBtn[6];
    /**
     * 珍品treasureMenuBtn<br>
     * 技能skillMenuBtn<br>
     * 神兽mythicalMenuBtn<br>
     * 仙器deviceMenuBtn<br>
     * 配饰baldricMenuBtn<br>
     * 积分integralMenuBtn<br>
     */
    private TaoBaoBtn treasureMenuBtn, skillMenuBtn, mythicalMenuBtn, deviceMenuBtn, baldricMenuBtn, integralMenuBtn;

    /** 7-17-HGC-end */
//    private GoodsMinJpanel[] goodsMinJpanels = new GoodsMinJpanel[10]; //
    private GoodsMinJpanel[] goodsMinJpanels = new GoodsMinJpanel[12]; //
    private TaoBaoBtn btnhp,// 首页
            btnep,// 末页
            btnsyy,// 上一页
            btnxyy;// 下一页
    private JLabel labpage; // 放置当前页数和总页数
    private int nowPage = 1; // 当前页数
    private int maxPage = 1; // 最大页码
    /** "珍品"-6, "技能"-7, "神兽"-8, "仙器"-9, "配饰"-10, "积分"-11 */
    private int shopType = 6;
    //积分
    private JLabel[] jifen=new JLabel[12];
    public ShopOnlineJpanel() {
        this.setPreferredSize(new Dimension(802, 538));
        this.setOpaque(false);
        this.setLayout(null);
        // 放置当前页数和总页数
        labpage = new JLabel("1/1", SwingConstants.CENTER);
        labpage.setForeground(Color.white);
        labpage.setBounds(425, 455, 65, 20);
        labpage.setFont(UIUtils.TEXT_FONT1);
        this.add(labpage);
        // 首页
        btnhp = new TaoBaoBtn("inkImg/cbg/shou.png", 1, "", 20, this);
        btnhp.setBounds(338, 455, 53, 20);
        this.add(btnhp);
        // 上一页
        btnsyy = new TaoBaoBtn("inkImg/cbg/btn1-left.png", 1, "", 21, this);
        btnsyy.setBounds(401, 455, 19, 20);
        this.add(btnsyy);
        // 下一页
        btnxyy = new TaoBaoBtn("inkImg/cbg/btn1-right.png", 1, "", 22, this);
        btnxyy.setBounds(500, 455, 19, 20);
        this.add(btnxyy);
        // 末页
        btnep = new TaoBaoBtn("inkImg/cbg/wei.png", 1, "", 23, this);
        btnep.setBounds(520, 455, 53, 20);
        this.add(btnep);
        for(int i=0;i<12;i++){
            jifen[i]=new JLabel();
            jifen[i].setIcon(CutButtonImage.getImage("inkImg/cbg/830_9_3.png", -1, -1));
            jifen[i].setVisible(false);
            this.add(jifen[i]);
        }
        getTreasureMenuBtn();
        getSkillMenuBtn();
        getMythicalMenuBtn();
        getDeviceMenuBtn();
        getBaldricMenuBtn();
        getIntegralMenuBtn();
        /** 7-17-HGC-end */
        getShopGoodsView(this, DeviceEshopUntil.getShopingMenuTreasures());
    }

    private ImageIcon icon;
    //总金额背景和积分背景框 313611232
    private ImageIcon icon1;
    private ImageIcon icon2;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (icon == null) {
            icon = CutButtonImage.getImage("inkImg/cbg/topicon.png", 660, 30);
        }
        g.drawImage(icon.getImage(), 134, -1, 660, 29, this);

//        if (icon1 == null) {
//            icon1 = CutButtonImage.getImage("inkImg/background/S7.png", -1, -1);
//        }
//        g.drawImage(icon1.getImage(), 270, 365, 85, 19, this);
//        if (icon2 == null) {
//            icon2 = CutButtonImage.getImage("inkImg/background/S7.png", -1, -1);
//        }
//        g.drawImage(icon2.getImage(), 270, 385, 85, 19, this);
    }

    /** 初始化商品 */
    public void getShopGoodsView(ShopOnlineJpanel shopOnlineJpanel, List<Eshop> eshopList) {
//        maxPage = eshopList.size() % 10 == 0 ? eshopList.size() / 10 : eshopList.size() / 10 + 1;
//        labpage.setText(nowPage + "/" + maxPage);
//        for (int i = 10 * (nowPage - 1); i < 10 * nowPage; i++) {
//            int row = i / 5;
//            int rank = i % 5;
//            if (i >= eshopList.size()) {
//                break;
//            }
//            goodsMinJpanels[i] = new GoodsMinJpanel(eshopList.get(i));
//            goodsMinJpanels[i].setBounds(54 + rank * 120, 40 + row * 165, 114, 155);
//
//            shopOnlineJpanel.add(goodsMinJpanels[i]);
//        }
        maxPage = eshopList.size() % 12 == 0 ? eshopList.size() / 12 : eshopList.size() / 12 + 1;
        labpage.setText(nowPage + "/" + maxPage);
        for (int i = 12 * (nowPage - 1); i < 12 * nowPage; i++) {
            int row = i / 3;
            int rank = i % 3;
            if (i >= eshopList.size()) {
                break;
            }
            goodsMinJpanels[i] = new GoodsMinJpanel(eshopList.get(i));
            goodsMinJpanels[i].setBounds(145 + rank * 220, 35 + row * 105, 210, 110);//修改

            shopOnlineJpanel.add(goodsMinJpanels[i]);
        }
    }

    public void isShopGoods(int shopType) {

        this.shopType = shopType;
        /** "珍品"-6, "技能"-7, "神兽"-8, "仙器"-9, "配饰"-10, "积分"-11 */
        switch (shopType) {
        case 6:
            changeShopGoodsView(DeviceEshopUntil.getShopingMenuTreasures());
            break;
        case 7:
            changeShopGoodsView(DeviceEshopUntil.getShopingMenuSkillJpanel());
            break;
        case 8:
            changeShopGoodsView(DeviceEshopUntil.getShopingMenuGodBeastJpanel());
            break;
        case 9:
            changeShopGoodsView(DeviceEshopUntil.getShopingMenuFairyDeviceJpanel());
            break;
        case 10:
            changeShopGoodsView(DeviceEshopUntil.getShopingMenuAccessoriesJpanel());
            break;
        case 11:
            changeShopGoodsView(DeviceEshopUntil.getShopingMenuPreferentialTreatmentJpanel());
            break;
        default:
            break;
        }
    }

    /** 更换展示的商品 */
    public void changeShopGoodsView(List<Eshop> eshopList) {
//        for (int i = 0; i < goodsMinJpanels.length; i++) {
//            goodsMinJpanels[i].clearView();
//        }
//        maxPage = eshopList.size() % 10 == 0 ? eshopList.size() / 10 : eshopList.size() / 10 + 1;
//        labpage.setText(nowPage + "/" + maxPage);
//        int num = 0;
//        for (int i = 10 * (nowPage - 1); i < 10 * nowPage; i++) {
//            if (i >= eshopList.size()) {
//                break;
//            }
//            goodsMinJpanels[num].addEshopMessage(eshopList.get(i));
//            num++;
//        }
        for (int i = 0; i < goodsMinJpanels.length; i++) {
            goodsMinJpanels[i].clearView();
        }
        maxPage = eshopList.size() % 12 == 0 ? eshopList.size() / 12 : eshopList.size() / 12 + 1;
        labpage.setText(nowPage + "/" + maxPage);
        int num = 0;
        for (int i = 12 * (nowPage - 1); i < 12 * nowPage; i++) {
            if (i >= eshopList.size()) {
                break;
            }
            if(shopType==11){
                jifen[num].setVisible(true);
                jifen[num].setBounds(goodsMinJpanels[num].getX()+13,goodsMinJpanels[num].getY()+60,15,16);
            }else{
                jifen[num].setVisible(false);
            }
            goodsMinJpanels[num].addEshopMessage(eshopList.get(i));
            num++;
        }
    }

    public int getShopType() {
        return shopType;
    }

    public void setShopType(int shopType) {
        this.shopType = shopType;
    }

    public GoodsMinJpanel[] getGoodsMinJpanels() {
        return goodsMinJpanels;
    }

    public void setGoodsMinJpanels(GoodsMinJpanel[] goodsMinJpanels) {
        this.goodsMinJpanels = goodsMinJpanels;
    }

    public TaoBaoBtn getBtnhp() {
        return btnhp;
    }

    public void setBtnhp(TaoBaoBtn btnhp) {
        this.btnhp = btnhp;
    }

    public TaoBaoBtn getBtnep() {
        return btnep;
    }

    public void setBtnep(TaoBaoBtn btnep) {
        this.btnep = btnep;
    }

    public TaoBaoBtn getBtnsyy() {
        return btnsyy;
    }

    public void setBtnsyy(TaoBaoBtn btnsyy) {
        this.btnsyy = btnsyy;
    }

    public TaoBaoBtn getBtnxyy() {
        return btnxyy;
    }

    public void setBtnxyy(TaoBaoBtn btnxyy) {
        this.btnxyy = btnxyy;
    }

    public JLabel getLabpage() {
        return labpage;
    }

    public void setLabpage(JLabel labpage) {
        this.labpage = labpage;
    }

    public int getNowPage() {
        return nowPage;
    }

    public void setNowPage(int nowPage) {
        this.nowPage = nowPage;
    }

    public int getMaxPage() {
        return maxPage;
    }

    public void setMaxPage(int maxPage) {
        this.maxPage = maxPage;
    }

    public TaoBaoBtn getTreasureMenuBtn() {
        if (treasureMenuBtn == null) {
            treasureMenuBtn = new TaoBaoBtn("inkImg/cbg/btnzp1.png", 1, "", 10, this);
            treasureMenuBtn.setBounds(150, 0, 64, 28);
            this.add(treasureMenuBtn);
        }
        return treasureMenuBtn;
    }

    public void setTreasureMenuBtn(TaoBaoBtn treasureMenuBtn) {
        this.treasureMenuBtn = treasureMenuBtn;
    }

    public TaoBaoBtn getSkillMenuBtn() {
        if (skillMenuBtn == null) {
            skillMenuBtn = new TaoBaoBtn("inkImg/cbg/btnjn.png", 1, "", 11, this);
            skillMenuBtn.setBounds(150 + 1 * 66, 0, 64, 28);
            this.add(skillMenuBtn);
        }
        return skillMenuBtn;
    }

    public void setSkillMenuBtn(TaoBaoBtn skillMenuBtn) {
        this.skillMenuBtn = skillMenuBtn;
    }

    public TaoBaoBtn getMythicalMenuBtn() {
        if (mythicalMenuBtn == null) {
            mythicalMenuBtn = new TaoBaoBtn("inkImg/cbg/btnzhs.png", 1, "", 12, this);
            mythicalMenuBtn.setBounds(150 + 2 * 66, 0, 64, 28);
            this.add(mythicalMenuBtn);
        }
        return mythicalMenuBtn;
    }

    public void setMythicalMenuBtn(TaoBaoBtn mythicalMenuBtn) {
        this.mythicalMenuBtn = mythicalMenuBtn;
    }

    public TaoBaoBtn getDeviceMenuBtn() {
        if (deviceMenuBtn == null) {
            deviceMenuBtn = new TaoBaoBtn("inkImg/cbg/btnxq.png", 1, "", 13, this);
            deviceMenuBtn.setBounds(150 + 3 * 66, 0, 64, 28);
            this.add(deviceMenuBtn);
        }
        return deviceMenuBtn;
    }

    public void setDeviceMenuBtn(TaoBaoBtn deviceMenuBtn) {
        this.deviceMenuBtn = deviceMenuBtn;
    }

    public TaoBaoBtn getBaldricMenuBtn() {
        if (baldricMenuBtn == null) {
            baldricMenuBtn = new TaoBaoBtn("inkImg/cbg/btnps.png", 1, "", 14, this);
            baldricMenuBtn.setBounds(150 + 4 * 66, 0, 64, 28);
            this.add(baldricMenuBtn);
        }
        return baldricMenuBtn;
    }

    public void setBaldricMenuBtn(TaoBaoBtn baldricMenuBtn) {
        this.baldricMenuBtn = baldricMenuBtn;
    }

    public TaoBaoBtn getIntegralMenuBtn() {
        if (integralMenuBtn == null) {
            integralMenuBtn = new TaoBaoBtn("inkImg/cbg/btnjf.png", 1, "", 15, this);
            integralMenuBtn.setBounds(150 + 5 * 66, 0, 64, 28);
            this.add(integralMenuBtn);
        }
        return integralMenuBtn;
    }

    public void setIntegralMenuBtn(TaoBaoBtn integralMenuBtn) {
        this.integralMenuBtn = integralMenuBtn;
    }

}
