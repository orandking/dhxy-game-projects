package org.dh;

import com.tool.btn.FormsOnOffBtn;
import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;
import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.UIUtils;
import org.come.entity.Goodstable;
import org.come.until.CutButtonImage;
import org.come.until.ScrollUI;
import org.come.until.UserMessUntil;
import org.come.until.Util;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 物品合成面板 编号:90
 */
public class GoodsExchangeJpanel extends JPanel {
    private JScrollPane goodScrollPane1;
    private JTextArea srmc;//物品搜索
    private BigDecimal money;
    private JLabel needMoney;
    private JLabel moneyx;//当前金钱
    private GoodsExchangeBtn ssBtn;
    private GoodsExchangeBtn btnsurebuy;
    private GoodsExchangeBtn qbBtn,tzBtn,cwBtn,xqBtn,zhBtn;//选项卡按钮
    private String search = "";
    private int type = 0;
    private List<GoodsForGoodsBean> goodgodbean = new ArrayList();
    private GoodForGoodJpanel[] goodForGoodJpanel;
    private GoodsForDelGoodsJpanel goodsForDelGoodsJpanel;
    private JLabel selectIcon;
    private JLabel selectText;
    private JPanel jpa;
    private final JLabel[] needIcons = new JLabel[9];
    private final JLabel[] needCount = new JLabel[9];
    private final JLabel[] needCountText = new JLabel[9];
    static Sprite tcp = SpriteFactory.VloadSprite("resource/mouse/flicker.tcp", null);
    public GoodsExchangeJpanel() {
        setPreferredSize(new Dimension(622, 486));
        setLayout(null);
        this.setBackground(UIUtils.Color_BACK);
//        initJlabel();
        initGoodsListControl();
        initGoodsList();
    }

    public void initJlabel() {
        srmc = new JTextArea("");
        Font f = new Font("宋体", 0, 16);
        this.srmc.setFont(f);
        this.srmc.setForeground(Color.yellow);
        srmc.setCaretColor(Color.white);//输入框提示颜色
        this.srmc.setOpaque(false);
        this.srmc.setBounds(70, 82, 83, 18);
        this.add(this.srmc);


        /**
         * 当前游戏币
         */
//        money = new JLabel(new DecimalFormat().format(RoleData.getRoleData().getLoginResult().getGold().longValue()));
//        this.money.setFont(f);
//        this.money.setForeground(Color.yellow);
//        this.money.setOpaque(false);
//        this.money.setBounds(485, 441, 150, 18);
//        this.add(this.money);

        moneyx = new JLabel(new DecimalFormat().format(RoleData.getRoleData().getLoginResult().getCodecard().longValue()));
        this.moneyx.setFont(f);
        this.moneyx.setForeground(Color.yellow);
        this.moneyx.setOpaque(false);
        this.moneyx.setBounds(470, 395, 150, 18);//当前仙玉
        this.add(this.moneyx);


        /**================兑换物品栏第一行=============================*/
        JLabel need1 = new JLabel();
        ImageIcon image = CutButtonImage.getImage("inkimg/hongmu/exchange/9_3.png", 55, 55);
        need1.setIcon(image);
        need1.setForeground(Color.yellow);
        need1.setOpaque(false);
        need1.setBounds(423, 230, 55, 55);

        JLabel need2 = new JLabel();
        image = CutButtonImage.getImage("inkimg/hongmu/exchange/9_3.png", 55, 55);
        need2.setIcon(image);
        need2.setForeground(Color.yellow);
        need2.setOpaque(false);
        need2.setBounds(483, 230, 55, 55);

        JLabel need3 = new JLabel();
        image = CutButtonImage.getImage("inkimg/hongmu/exchange/9_3.png", 55, 55);
        need3.setIcon(image);
        need3.setForeground(Color.yellow);
        need3.setOpaque(false);
        need3.setBounds(543, 230, 55, 55);
/**===============兑换物品栏第二行==============================*/
        JLabel need4 = new JLabel();
        image = CutButtonImage.getImage("inkimg/hongmu/exchange/9_3.png", 55, 55);
        need4.setIcon(image);
        need4.setForeground(Color.yellow);
        need4.setOpaque(false);
        need4.setBounds(423, 285, 55, 55);

        JLabel need5 = new JLabel();
        image = CutButtonImage.getImage("inkimg/hongmu/exchange/9_3.png", 55, 55);
        need5.setIcon(image);
        need5.setForeground(Color.yellow);
        need5.setOpaque(false);
        need5.setBounds(483, 285, 55, 55);

        JLabel need6 = new JLabel();
        image = CutButtonImage.getImage("inkimg/hongmu/exchange/9_3.png", 55, 55);
        need6.setIcon(image);
        need6.setForeground(Color.yellow);
        need6.setOpaque(false);
        need6.setBounds(543, 285, 55, 55);
/**==================兑换物品栏第三栏===========================*/
        JLabel need7 = new JLabel();
        image = CutButtonImage.getImage("inkimg/hongmu/exchange/9_3.png", 55, 55);
        need7.setIcon(image);
        need7.setForeground(Color.yellow);
        need7.setOpaque(false);
        need7.setBounds(423, 340, 55, 55);

        JLabel need8 = new JLabel();
        image = CutButtonImage.getImage("inkimg/hongmu/exchange/9_3.png", 55, 55);
        need8.setIcon(image);
        need8.setForeground(Color.yellow);
        need8.setOpaque(false);
        need8.setBounds(483, 340, 55, 55);

        JLabel need9 = new JLabel();
        image = CutButtonImage.getImage("inkimg/hongmu/exchange/9_3.png", 55, 55);
        need9.setIcon(image);
        need9.setForeground(Color.yellow);
        need9.setOpaque(false);
        need9.setBounds(543, 340, 55, 55);
        /**=================兑换栏物品数量显示=============================*/


        Font ff = new Font("宋体", Font.PLAIN, 12);
        int[] xs = {458, 518, 578, 458, 518, 578,458, 518, 578};
        int[] ys = {230, 230, 230, 285, 285, 285,340, 340, 340};
        for (int ii = 0; ii < 9; ii++){
            needCount[ii] = new JLabel();
            needCount[ii].setForeground(Color.yellow);
            needCount[ii].setOpaque(false);
            needCount[ii].setFont(ff);
            needCount[ii].setBounds(xs[ii], ys[ii], 20, 20);

        }
        for (int ii = 0; ii < 9; ii++){
            needCountText[ii] = new JLabel("",JLabel.CENTER);
            needCountText[ii].setForeground(Color.yellow);
            needCountText[ii].setOpaque(false);
            needCountText[ii].setFont(ff);
            needCountText[ii].setBounds(xs[ii], ys[ii], 20, 20);
        }

        for (JLabel jLabel : needCountText){
            add(jLabel);
        }for (JLabel jLabel : needCountText){
            add(jLabel);
        }
        for (JLabel jLabel : needCount){
            add(jLabel);
        }
        /**=============兑换栏物品显示======================*/
        needIcons[0] = new JLabel();
        needIcons[0].setForeground(Color.yellow);
        needIcons[0].setOpaque(false);
        needIcons[0].setBounds(423, 230, 55, 55);
        needIcons[1] = new JLabel();
        needIcons[1].setForeground(Color.yellow);
        needIcons[1].setOpaque(false);
        needIcons[1].setBounds(483, 230, 55, 55);
        needIcons[2] = new JLabel();
        needIcons[2].setForeground(Color.yellow);
        needIcons[2].setOpaque(false);
        needIcons[2].setBounds(543, 230, 55, 55);
        needIcons[3] = new JLabel();
        needIcons[3].setForeground(Color.yellow);
        needIcons[3].setOpaque(false);
        needIcons[3].setBounds(423, 285, 55, 55);
        needIcons[4] = new JLabel();
        needIcons[4].setForeground(Color.yellow);
        needIcons[4].setOpaque(false);
        needIcons[4].setBounds(483, 285, 55, 55);
        needIcons[5] = new JLabel();
        needIcons[5].setForeground(Color.yellow);
        needIcons[5].setOpaque(false);
        needIcons[5].setBounds(543, 285, 55, 55);
        needIcons[6] = new JLabel();
        needIcons[6].setForeground(Color.yellow);
        needIcons[6].setOpaque(false);
        needIcons[6].setBounds(423, 340, 55, 55);
        needIcons[7] = new JLabel();
        needIcons[7].setForeground(Color.yellow);
        needIcons[7].setOpaque(false);
        needIcons[7].setBounds(483, 340, 55, 55);
        needIcons[8] = new JLabel();
        needIcons[8].setForeground(Color.yellow);
        needIcons[8].setOpaque(false);
        needIcons[8].setBounds(543, 340, 55, 55);

        for (JLabel needIcon : needIcons) {
            add(needIcon);
        }
        this.add(need1);
        this.add(need2);
        this.add(need3);
        this.add(need4);
        this.add(need5);
        this.add(need6);
        this.add(need7);
        this.add(need8);
        this.add(need9);

        needMoney = new JLabel();
        this.needMoney.setFont(f);
        this.needMoney.setForeground(Color.magenta);
        this.needMoney.setOpaque(false);
        this.needMoney.setBounds(470, 416, 128, 18);//消耗金钱
        this.add(this.needMoney);
        this.ssBtn = new GoodsExchangeBtn("inkImg/hongmu/goodse/-1_png.button.btn_xy.tcp", 1, "搜索", 1, UIUtils.COLOR_BTNPUTONG2,this);
        this.ssBtn.setBounds(265, 78, 85, 24);
        this.add(this.ssBtn);
        this.btnsurebuy = new GoodsExchangeBtn("inkImg/hongmu/goodse/1_png.button.btn_xy_1_副本.png", 1, "确认兑换", 2, UIUtils.COLOR_BTNPUTONG2, this);
        this.btnsurebuy.setBounds(475, 78, 90, 24);
        this.add(this.btnsurebuy);
        initBtn();
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/hongmu/goodse/30571.png", 1, 90);//关闭按钮
        offBtn.setBounds(600, 0, 23, 23);
        this.add(offBtn);
    }
    public void initGoodsListControl() {
        selectIcon = new JLabel();
        selectIcon.setBounds(423, 134, 50, 50);//代换取物品图标
//        ImageIcon image = CutButtonImage.getImage("img/item/12.png", 40, 40);
//        selectIcon.setIcon(image);
        this.add(selectIcon);
        selectText = new JLabel();
        Font f = new Font("行楷", 0, 12);
        selectText.setForeground(Color.yellow);
        selectText.setFont(f);
        selectText.setBounds(483, 137, 140, 40);
        this.add(selectText);
        this.initJlabel();
        this.goodsForDelGoodsJpanel = new GoodsForDelGoodsJpanel(this);
        this.goodsForDelGoodsJpanel.setPreferredSize(new Dimension(180, 600));
        jpa = new JPanel();
        jpa.setPreferredSize(new Dimension(160, 338));
        jpa.setOpaque(false);
        /**
         * 滚动条
         */
        goodScrollPane1 = new JScrollPane();
        goodScrollPane1.getVerticalScrollBar().setUnitIncrement(10);//滚动条加速
        goodScrollPane1.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        goodScrollPane1.getVerticalScrollBar().setUI(new ScrollUI());
        goodScrollPane1.getViewport().setOpaque(false);
        goodScrollPane1.setOpaque(false);
        goodScrollPane1.setBounds(26, 130, 370, 325);
        goodScrollPane1.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0)));
        goodScrollPane1.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        goodScrollPane1.getViewport().add(jpa);
        goodScrollPane1.validate();
        this.add(this.goodScrollPane1);

    }
    public void initGoodsList(){
        if (goodgodbean.size() <= 0) {
            ConcurrentHashMap<Integer, GoodsExchange> all = UserMessUntil.getAllGoodsExchange().getAllGoodsExchange();
            Iterator<Map.Entry<Integer, GoodsExchange>> entry = all.entrySet().iterator();
            while (entry.hasNext()){
                Map.Entry<Integer, GoodsExchange> e = entry.next();
                GoodsExchange goodsExchange = e.getValue();
                if (search.length() >0){
                    if (!goodsExchange.getGoodssname().contains(search)){
                        continue;
                    }
                }
                if (getType() != 0 && getType() != goodsExchange.getType())continue;
                GoodsForGoodsBean goodsBean = new GoodsForGoodsBean();
                goodsBean.setDelte(goodsExchange.getConsume());
                goodsBean.setGetGoods(goodsExchange.getGid()+"=1");
                goodsBean.setItemid(goodsExchange.getGid());
                goodsBean.setType(goodsExchange.getType());
                goodsBean.setGoodsExchange(goodsExchange);
                goodsBean.setNameString(goodsExchange.getGoodssname());
                goodsBean.setGetApplyGoods(new ArrayList() {{
                    add(UserMessUntil.getgoodstable(goodsExchange.getGid()));
                }});
                goodsBean.setDelGoodstables(new ArrayList() {{
                    String[] arr = goodsExchange.getConsume().split("\\|");
                    for (int j = 0; j < arr.length; j++) {
                        if (arr[j].startsWith("D"))continue;
                        String str = arr[j].substring(2);
                        BigDecimal id = BigDecimal.valueOf(Long.parseLong(str.split("=")[0]));
                        add(UserMessUntil.getgoodstable(id));
                    }
                }});
                goodgodbean.add(goodsBean);
            }
        }
        this.goodgodbean = goodgodbean;
        jpa.removeAll();
        this.goodForGoodJpanel = new GoodForGoodJpanel[goodgodbean.size()];

        jpa.setPreferredSize(new Dimension(160, Math.max((goodgodbean.size() + 1) * 47, 338)));//TODO 根据物品个数扩展轮动条
        for(int i = 0; i < goodgodbean.size(); ++i) {
            this.goodForGoodJpanel[i] = new GoodForGoodJpanel(goodgodbean.get(i));
            this.goodForGoodJpanel[i].setPreferredSize(new Dimension(355, 42));
            this.goodForGoodJpanel[i].addMouseListener(new GoodsForGoodsChooseGetMouslisten(this.goodForGoodJpanel, i, this.goodsForDelGoodsJpanel, goodgodbean.get(i), this));
            jpa.add(this.goodForGoodJpanel[i]);
        }
        JScrollBar jscrollBar = goodScrollPane1.getVerticalScrollBar();
        jscrollBar.setValue(jscrollBar.getMinimum());
        jpa.updateUI();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.drawImage((new ImageIcon("inkimg/hongmu/goodse/GoodsBack.png")).getImage(), 0, 0, 622, 486, this);

        tcp.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        tcp.draw(g, 424, 136);
        Util.drawMoney(g, 470, 450);
        if (money != null)
            Util.drawPrice(g, money, 407, 159);
    }
    public void initBtn(){
        if (this.qbBtn != null){
            remove(qbBtn);
        }
        this.qbBtn = new GoodsExchangeBtn("inkimg/hongmu/goodse/S653.png", 1, "", 3, this);//全部小按钮
        this.qbBtn.setBounds(20, 43, 95, 31);//38
        this.add(this.qbBtn);
        if (this.tzBtn != null){
            remove(tzBtn);
        }
        this.tzBtn = new GoodsExchangeBtn("inkimg/hongmu/goodse/S655.png", 1, "", 4, this);//装备小按钮
        this.tzBtn.setBounds(115, 43, 95, 31);
        this.add(this.tzBtn);
        if (this.cwBtn != null){
            remove(cwBtn);
        }
        this.cwBtn = new GoodsExchangeBtn("inkimg/hongmu/goodse/S657.png", 1, "", 5, this);//宠物小按钮
        this.cwBtn.setBounds(210, 43, 95, 31);
        this.add(this.cwBtn);
        if (this.xqBtn != null){
            remove(xqBtn);
        }
        this.xqBtn = new GoodsExchangeBtn("inkimg/hongmu/goodse/S659.png", 1, "", 6, this);//珍品小按钮
        this.xqBtn.setBounds(305, 43, 95, 31);
        this.add(this.xqBtn);
        if (this.zhBtn != null){
            remove(zhBtn);
        }
        this.zhBtn = new GoodsExchangeBtn("inkimg/hongmu/goodse/S661.png", 1, "", 7, this);//杂货小按钮
        this.zhBtn.setBounds(400, 43, 95, 31);
        this.add(this.zhBtn);
    }
    public JScrollPane getgoodScrollPane1() {
        return this.goodScrollPane1;
    }

    public void setgoodScrollPane1(JScrollPane goodScrollPane1) {
        this.goodScrollPane1 = goodScrollPane1;
    }

    public GoodsExchangeBtn getBtnsurebuy() {
        return this.btnsurebuy;
    }

    public void setBtnsurebuy(GoodsExchangeBtn btnsurebuy) {
        this.btnsurebuy = btnsurebuy;
    }


    public void setSearch(String search) {
        this.search = search;
    }

    public String getSearch() {
        return search;
    }

    public GoodsExchangeBtn getBtnssBtn() {
        return this.ssBtn;
    }

    public void setBtnss(GoodsExchangeBtn ssBtn) {
        this.ssBtn = ssBtn;
    }

    public GoodsExchangeBtn getBtnqbBtn() {
        return this.qbBtn;
    }

    public void setBtnqb(GoodsExchangeBtn qbBtn) {
        this.qbBtn = qbBtn;
    }

    public GoodsExchangeBtn getBtntzBtn() {
        return this.tzBtn;
    }

    public void setBtntz(GoodsExchangeBtn tzBtn) {
        this.tzBtn = tzBtn;
    }

    public GoodsExchangeBtn getBtncwBtn() {
        return this.cwBtn;
    }

    public void setBtncw(GoodsExchangeBtn cwBtn) {
        this.cwBtn = cwBtn;
    }

    public GoodsExchangeBtn getBtnxqBtn() {
        return this.xqBtn;
    }

    public void setBtnxq(GoodsExchangeBtn xqBtn) {
        this.xqBtn = xqBtn;
    }

    public GoodsExchangeBtn getBtnzhBtn() {
        return this.zhBtn;
    }

    public void setBtnzh(GoodsExchangeBtn zhBtn) {
        this.zhBtn = zhBtn;
    }

    public JScrollPane getGoodScrollPane1() {
        return this.goodScrollPane1;
    }

    public void setGoodScrollPane1(JScrollPane goodScrollPane1) {
        this.goodScrollPane1 = goodScrollPane1;
    }

    public JTextArea getSrmc() {
        return this.srmc;
    }

    public void setSrmc(JTextArea srmc) {
        this.srmc = srmc;
    }

    public GoodsExchangeBtn getSsBtn() {
        return this.ssBtn;
    }

    public void setSsBtn(GoodsExchangeBtn ssBtn) {
        this.ssBtn = ssBtn;
    }

    public GoodsExchangeBtn getQbBtn() {
        return this.qbBtn;
    }

    public void setQbBtn(GoodsExchangeBtn qbBtn) {
        this.qbBtn = qbBtn;
    }

    public GoodsExchangeBtn getTzBtn() {
        return this.tzBtn;
    }

    public void setTzBtn(GoodsExchangeBtn tzBtn) {
        this.tzBtn = tzBtn;
    }

    public GoodsExchangeBtn getCwBtn() {
        return this.cwBtn;
    }

    public void setCwBtn(GoodsExchangeBtn cwBtn) {
        this.cwBtn = cwBtn;
    }

    public GoodsExchangeBtn getXqBtn() {
        return this.xqBtn;
    }

    public void setXqBtn(GoodsExchangeBtn xqBtn) {
        this.xqBtn = xqBtn;
    }

    public GoodsExchangeBtn getZhBtn() {
        return this.zhBtn;
    }

    public void setZhBtn(GoodsExchangeBtn zhBtn) {
        this.zhBtn = zhBtn;
    }

    public List getGoodgodbean() {
        return this.goodgodbean;
    }

    public void setGoodgodbean(List goodgodbean) {
        this.goodgodbean = goodgodbean;
    }

    public GoodForGoodJpanel[] getGoodForGoodJpanel() {
        return this.goodForGoodJpanel;
    }

    public void setGoodForGoodJpanel(GoodForGoodJpanel[] goodForGoodJpanel) {
        this.goodForGoodJpanel = goodForGoodJpanel;
    }

    public GoodsForDelGoodsJpanel getGoodsForDelGoodsJpanel() {
        return this.goodsForDelGoodsJpanel;
    }

    public void setGoodsForDelGoodsJpanel(GoodsForDelGoodsJpanel goodsForDelGoodsJpanel) {
        this.goodsForDelGoodsJpanel = goodsForDelGoodsJpanel;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        initBtn();
        this.type = type;
        switch (type){
            case 0:
                remove(qbBtn);
                this.qbBtn = new GoodsExchangeBtn("inkimg/hongmu/goodse/S654.png", 1, "", 3, this);//全部大按钮
                this.qbBtn.setBounds(20, 36, 95, 38);//38
                this.add(this.qbBtn);
                break;
            case 1:
                remove(tzBtn);
                this.tzBtn = new GoodsExchangeBtn("inkimg/hongmu/goodse/S656.png", 1, "", 4, this);//装备大按钮
                this.tzBtn.setBounds(115, 36, 95, 38);
                this.add(this.tzBtn);
                break;
            case 2:
                remove(cwBtn);
                this.cwBtn = new GoodsExchangeBtn("inkimg/hongmu/goodse/S658.png", 1, "", 5, this);//宠物大按钮
                this.cwBtn.setBounds(210, 36, 95, 38);
                this.add(this.cwBtn);
                break;
            case 3:
                remove(xqBtn);
                this.xqBtn = new GoodsExchangeBtn("inkimg/hongmu/goodse/S660.png", 1, "", 6, this);//珍品大按钮
                this.xqBtn.setBounds(305, 36, 95, 38);
                this.add(this.xqBtn);
                break;
            case 4:
                remove(zhBtn);
                this.zhBtn = new GoodsExchangeBtn("inkimg/hongmu/goodse/S662.png", 1, "", 7, this);//杂货大按钮
                this.zhBtn.setBounds(400, 36, 95, 38);
                this.add(this.zhBtn);
                break;
        }
    }

    public JLabel getSelectIcon() {
        return selectIcon;
    }

    public JLabel getSelectText() {
        return selectText;
    }

    public JLabel getNeedMoney() {
        return needMoney;
    }

    public JLabel[] getNeedIcons() {
        return needIcons;
    }

    public JLabel[] getNeedCount() {
        return needCount;
    }

    public JLabel[] getNeedCountText() {
        return needCountText;
    }

    public BigDecimal getMoney() {
        return money;
    }

}
