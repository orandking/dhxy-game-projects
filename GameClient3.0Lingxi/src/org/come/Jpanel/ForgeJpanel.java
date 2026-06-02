package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.math.BigDecimal;

import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import org.come.mouslisten.TransmuteMouslisten;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.Util;

import com.tool.btn.DazaoBtn;
import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.goodbtn;
import com.tool.tcpimg.UIUtils;

/**
 * @author 郑天宇
 * @date : 2017年12月17日 中午12:30
 */

// 打造面板
public class ForgeJpanel extends JPanel {

    private BigDecimal money1 = new BigDecimal(100000);// 放置所需金额
    private DazaoBtn btndazao;// 打造按钮
    private JList<String> listEquipment;
    private DefaultListModel<String> modelTrade, modelname;
    private Color fontcolor;// 列表中对象的名字颜色

    private JLabel[] topTitle; // 两个操作框上的字

    private ImageIcon jiemianimg;// 界面图片

    private JLabel[] GoodsListLabel = new JLabel[26];// 用来存放26个物品表格
    private String type = "我要炼器";// 合成类型
    private boolean shoptext = false;// 判断是否显示预选框描述
    private int goodPosition;// 判断预选框的位置

    private TransmuteMouslisten[] transmuteMouslistens = new TransmuteMouslisten[26];

    // 放置4个背包切换按钮
    private goodbtn[] btnrights;

    private int Flag = 0;
    private int count = 1;

    public ForgeJpanel() throws Exception {

        // 键盘监听
        this.setPreferredSize(new Dimension(402, 385));
        this.setLayout(null);
        this.setOpaque(false);
        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 26);
        offBtn.setBounds(402 - 37, 10, 25, 25);
        this.add(offBtn);

        btnrights = new goodbtn[6];
        for (int i = 0; i < btnrights.length; i++) {
            btnrights[i] = new goodbtn("inkImg/button/40-" + (i+1) + ".png", 0, this, i);
            btnrights[i].setBounds(356, 154 + i * 35, 39, 31);
            this.add(btnrights[i]);
        }
        // 操作栏上的字
        topTitle = new JLabel[2];
        for (int i = 0; i < topTitle.length; i++) {
            topTitle[i] = new JLabel();
            topTitle[i].setBounds(54 + i * 59, 38, 56 + i * 34, 20);
            topTitle[i].setHorizontalAlignment(SwingConstants.CENTER);
            topTitle[i].setFont(UIUtils.TEXT_FONT1);
            // topTitle[i].setOpaque(true);
            topTitle[i].setForeground(Color.white);
            topTitle[i].setText("1阶仙器");
            this.add(topTitle[i]);
        }
        // 存放物品的表格1~26
        for (int i = 0; i < 26; i++) {

            GoodsListLabel[i] = new JLabel();
            transmuteMouslistens[i] = new TransmuteMouslisten(i, this);
            GoodsListLabel[i].addMouseListener(transmuteMouslistens[i]);
            if (i < 24) {
                GoodsListLabel[i].setBounds(19 + 31 + i % 6 * 51, 153 + i / 6 * 51, 48, 48);
                this.add(GoodsListLabel[i]);
            } else {
                GoodsListLabel[i].setBounds(43 + 12 + i % 6 * 76, 61, 55, 51);
                this.add(GoodsListLabel[i]);
            }
        }

        btndazao = new DazaoBtn("inkImg/button/50.png", 1, UIUtils.COLOR_BTNPUTONG, "打造", UIUtils.TEXT_HY16, this);
        btndazao.setBounds(246, 123, 85, 24);
        this.add(btndazao);

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // 打造
        if (jiemianimg == null)
            jiemianimg = new ImageIcon("inkImg/background/S45.png");
        g.drawImage(jiemianimg.getImage(), 0, 0, 402, 385, this);

        if (shoptext) {
            // 判断属于几行几列
            int shop_x = goodPosition % 6;
            int shop_y = goodPosition / 6;
            g.setColor(new Color(209,6,2,48));
            g.fillRect(19 + 31 + shop_x * 51, 153 + shop_y * 51, 51, 51);
            g.drawLine(19 + 31 + shop_x * 51, 153 + shop_y * 51, 67 + 31 + shop_x * 51, 153 + shop_y * 51);// 左上横线
            g.drawLine(19 + 31 + shop_x * 51, 153 + shop_y * 51, 19 + 31 + shop_x * 51, 201 + shop_y * 51);// 左上竖线
            g.drawLine(67 + 31 + shop_x * 51, 154 + shop_y * 51, 67 + 31 + shop_x * 51, 201 + shop_y * 51);// 右下横线
            g.drawLine(19 + 31 + shop_x * 51, 201 + shop_y * 51, 67 + 31 + shop_x * 51, 201 + shop_y * 51);// 右下竖线
        }
        Util.drawMoney(g, 239 + 29, 104 - 11);
        Util.drawPrice(g, money1, 239 + 28, 63 - 6);

        GoodsListFromServerUntil.draw(g, 19 + 31, 153 - 1);
    }

    /**
     * 画出预选边框
     * 
     * @return
     */
    public void PaintingText(int goodPosition) {
        // 计算出物品描述的位置
        this.goodPosition = goodPosition;
        shoptext = true;
    }

    /**
     * 清除预选边框
     * 
     * @return
     */
    public void ClearText() {
        shoptext = false;
    }

    /** 清除合成物品 */
    public void remove() {
        TransmuteMouslisten.goods2[0] = null;
        TransmuteMouslisten.goods2[1] = null;
        GoodsListLabel[24].setIcon(null);
        GoodsListLabel[25].setIcon(null);
    }

    public JList<String> getListEquipment() {
        return listEquipment;
    }

    public void setListEquipment(JList<String> listEquipment) {
        this.listEquipment = listEquipment;
    }

    public DefaultListModel<String> getModelTrade() {
        return modelTrade;
    }

    public void setModelTrade(DefaultListModel<String> modelTrade) {
        this.modelTrade = modelTrade;
    }

    public DefaultListModel<String> getModelname() {
        return modelname;
    }

    public void setModelname(DefaultListModel<String> modelname) {
        this.modelname = modelname;
    }

    public Color getFontcolor() {
        return fontcolor;
    }

    public void setFontcolor(Color fontcolor) {
        this.fontcolor = fontcolor;
    }

    public JLabel[] getGoodsListLabel() {
        return GoodsListLabel;
    }

    public void setGoodsListLabel(JLabel[] goodsListLabel) {
        GoodsListLabel = goodsListLabel;
    }

    public int getFlag() {
        return Flag;
    }

    public void setFlag(int flag) {
        Flag = flag;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public boolean isShoptext() {
        return shoptext;
    }

    public void setShoptext(boolean shoptext) {
        this.shoptext = shoptext;
    }

    public int getGoodPosition() {
        return goodPosition;
    }

    public void setGoodPosition(int goodPosition) {
        this.goodPosition = goodPosition;
    }

    public TransmuteMouslisten[] getTransmuteMouslistens() {
        return transmuteMouslistens;
    }

    public void setTransmuteMouslistens(TransmuteMouslisten[] transmuteMouslistens) {
        this.transmuteMouslistens = transmuteMouslistens;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public DazaoBtn getBtndazao() {
        return btndazao;
    }

    public void setBtndazao(DazaoBtn btndazao) {
        this.btndazao = btndazao;
    }

    public ImageIcon getJiemianimg() {
        return jiemianimg;
    }

    public void setJiemianimg(ImageIcon jiemianimg) {
        this.jiemianimg = jiemianimg;
    }

    public goodbtn[] getBtnrights() {
        return btnrights;
    }

    public void setBtnrights(goodbtn[] btnrights) {
        this.btnrights = btnrights;
    }

    public BigDecimal getMoney1() {
        return money1;
    }

    public void setMoney1(BigDecimal money1) {
        this.money1 = money1;
    }

    public JLabel[] getTopTitle() {
        return topTitle;
    }

    public void setTopTitle(JLabel[] topTitle) {
        this.topTitle = topTitle;
    }

}
