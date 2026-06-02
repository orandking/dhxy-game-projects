package org.come.Jpanel;

import com.tool.btn.BaptizeBtn;
import com.tool.btn.DazaoBtn;
import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.goodbtn;
import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;
import org.come.Frame.GameJframe;
import org.come.Frame.WorkshopRefiningJframe;
import org.come.Frame.ZhuFrame;
import org.come.bean.QualityClBean;
import org.come.bean.Skill;
import org.come.bean.zhuanyiBean;
import org.come.entity.Goodstable;
import org.come.entity.RefiningValue;
import org.come.mouslisten.TransmuteMouslisten;
import org.come.socket.GameClient;
import org.come.until.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ShuxingzhuanyiJpanel extends JPanel {
    private BigDecimal money1 = new BigDecimal(0);// 放置所需金额
    private BigDecimal xinayu =RoleData.getRoleData().getLoginResult().getCodecard();// 仙玉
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

    public ShuxingzhuanyiJpanel() throws Exception{
        // 键盘监听
        this.setLayout(null);
        this.setPreferredSize(new Dimension(392, 505));
        this.setOpaque(false);
        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 26);
        offBtn.setBounds(402 - 37, 10, 25, 25);
        this.add(offBtn);

        btnrights = new goodbtn[6];
        for (int i = 0; i < btnrights.length; i++) {
            btnrights[i] = new goodbtn("inkImg/button/40-" + (i+1) + ".png", 0, this, i);
            btnrights[i].setBounds(356, 280 + i * 35, 39, 31);
            this.add(btnrights[i]);
        }
        // 操作栏上的字
        topTitle = new JLabel[2];
        for (int i = 0; i < topTitle.length; i++) {
            topTitle[i] = new JLabel();
            topTitle[i].setHorizontalAlignment(SwingConstants.CENTER);
            topTitle[i].setFont(UIUtils.TEXT_FONT1);
            // topTitle[i].setOpaque(true);
            topTitle[i].setForeground(Color.white);
            if(i==0){
                topTitle[i].setText("副");
                topTitle[i].setBounds(37, 34, 56 + i * 34, 20);
            }else{
                topTitle[i].setText("主");
                topTitle[i].setBounds(261, 34, 56 + i * 34, 20);
            }
            this.add(topTitle[i]);
        }
        // 存放物品的表格1~26
        for (int i = 0; i < 26; i++) {
            GoodsListLabel[i] = new JLabel();
            transmuteMouslistens[i] = new TransmuteMouslisten(i, this);
            GoodsListLabel[i].addMouseListener(transmuteMouslistens[i]);
            if (i < 24) {
                GoodsListLabel[i].setBounds(19 + 31 + i % 6 * 51, 285 + i / 6 * 51, 48, 48);
                this.add(GoodsListLabel[i]);
            } else {
                if(i==24){
//                    GoodsListLabel[i].setBounds(43 + 12 + i % 6 * 76, 193, 55, 51);
                    GoodsListLabel[i].setBounds(54, 36, 55, 51);
                }
                if(i==25){
                    GoodsListLabel[i].setBounds(292, 36, 55, 51);
                }
                this.add(GoodsListLabel[i]);
            }
        }
        btndazao = new DazaoBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, "转移", UIUtils.TEXT_HY16,this);
        btndazao.setBounds(178, 156, 85, 24);
        this.add(btndazao);
        //属性位置
        jLabels = new JLabel[7];
        for (int i = 0; i < jLabels.length; i++) {
            jLabels[i] = new JLabel();
            if(i==0){
                jLabels[i].setBounds(155, 90, 13, 13);
            }else if(i==1){
                jLabels[i].setBounds(155, 118, 13, 13);
            }else if(i==2){
                jLabels[i].setBounds(155, 146, 13, 13);
            }else if(i==3){
                jLabels[i].setBounds(155, 174, 13, 13);
            }else if(i==4){
                jLabels[i].setBounds(155, 202, 13, 13);
            }else if(i==5){
                jLabels[i].setBounds(155, 230, 13, 13);
            } else if(i==6){
                jLabels[i].setBounds(155, 258, 13, 13);
            }
            jLabels[i].addMouseListener(new Gmouslisten(i));
            jLabels[i].setVisible(false);
            this.add(jLabels[i]);
        }
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (jiemianimg == null)
            jiemianimg = new ImageIcon("inkImg/background/S273.png");
        g.drawImage(jiemianimg.getImage(), 0, 0, 392, 505, this);
        if (shoptext) {
            // 判断属于几行几列
            int shop_x = goodPosition % 6;
            int shop_y = goodPosition / 6;
            g.setColor(new Color(209,6,2,48));
            g.fillRect(17 + 31 + shop_x * 51, 284 + shop_y * 51, 51, 51);
            g.drawLine(17 + 31 + shop_x * 51, 284 + shop_y * 51, 65 + 31 + shop_x * 51, 284 + shop_y * 51);// 左上横线
            g.drawLine(17 + 31 + shop_x * 51, 284 + shop_y * 51, 17 + 31 + shop_x * 51, 332 + shop_y * 51);// 左上竖线
            g.drawLine(65 + 31 + shop_x * 51, 285 + shop_y * 51, 65 + 31 + shop_x * 51, 332 + shop_y * 51);// 右下横线
            g.drawLine(17 + 31 + shop_x * 51, 332 + shop_y * 51, 65 + 31 + shop_x * 51, 332 + shop_y * 51);// 右下竖线
        }
//        Util.drawbangyu(g, 181, 65);
        Util.drawPrice(g, xinayu,181, 65);
        Util.drawPrice(g, money1, 181, 42);


        GoodsListFromServerUntil.draw(g, 19 + 31, 285 - 1);
        g.setColor(UIUtils.COLOR_HIHT);
        if (msg != null) {
            g.drawString(msg, 95, 24);
        }
        for (RefiningValue value : values) {
            value.draw(g,"");
        }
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

    public BigDecimal getXinayu() {
        return xinayu;
    }

    public void setXinayu(BigDecimal xinayu) {
        this.xinayu = xinayu;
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
    public JLabel[] jLabels;
    /** 显示 */
    public void show(String value, int leixing, int type, boolean is) {
        if(type==0){
            for (int i = 0; i < jLabels.length; i++) {
                jLabels[i].setIcon(null);
                jLabels[i].setVisible(true);
            }
        }
        msg = null;
        this.leixing = leixing;
        addValues(value, type, is);
    }

    /** 获取额外属性 */
    public void ew(QualityClBean clBean) {
        if (clBean.getType() == -2) {
            TH(clBean);
            String text = ZhuFrame.getZhuJpanel().getSendMes().getText();
            if (text.equals("")) {
                return;
            }
            String[] vs = text.split("\\|");
            if (!vs[0].equals("炼器")) {
                return;
            }
            for (int i = 1; i < vs.length; i++) {
                String[] v = vs[i].split("=");
                if (v.length == 1) {
                    if (clBean.getNewAttr().indexOf(vs[i]) != -1) {
                        return;
                    }
                } else {
                    if (Integer.parseInt(v[1]) <= getCount(clBean.getNewAttr(), v[0])) {
                        return;
                    }
                }
            }
            try {
                Thread.sleep(1200);
            } catch (Exception e) {
            }
            RefinersJpanel rJpanel = WorkshopRefiningJframe.getWorkshopRefiningJframe().getWorkshopRefiningJpanel()
                    .getCardJpanel().getRefinersJpanel();
            String v = rJpanel.detection();
            if (v.equals("炼器")) {
//                operBtn1.cao1(rJpanel.goods, rJpanel.money, 1);
            }
        } else if (clBean.getType() == 1) {
//            this.clBean = clBean;
            addValues(clBean.getNewAttr(), 1, false);
            String text = ZhuFrame.getZhuJpanel().getSendMes().getText();
            if (text.equals("")) {
                return;
            }
            String[] vs = text.split("\\|");
            if (!vs[0].equals("炼化")) {
                return;
            }
            for (int i = 1; i < vs.length; i++) {
                String[] v = vs[i].split("=");
                if (v.length == 1) {
                    if (clBean.getNewAttr().indexOf(vs[i]) != -1) {
                        return;
                    }
                } else {
                    if (Integer.parseInt(v[1]) <= getCount(clBean.getNewAttr(), v[0])) {
                        return;
                    }
                }
            }
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }
            RefiningEquiJpanel EJpanel = WorkshopRefiningJframe.getWorkshopRefiningJframe().getWorkshopRefiningJpanel()
                    .getCardJpanel().getEquiJpanel();
            String v = RefiningUtil.detection(EJpanel.goods, EJpanel.getType());
            if (v.equals("炼化装备") || v.equals("炼化仙器") || v.equals("炼化神兵")) {
//                operBtn1.cao1(EJpanel.goods, EJpanel.money, 4);
            }
        }
    }

    /** 字符串在另一个字符串出现的次数 */
    public static int getCount(String source, String sub) {
        int count = 0;
        int length = source.length() - sub.length();
        for (int i = 0; i < length; i++) {
            String sourceBak = source.substring(i, i + sub.length());
            int index = sourceBak.indexOf(sub);
            if (index != -1) {
                count++;
            }
        }
        return count;
    }
    public static String[] Extras = new String[] { "炼化属性", "炼器属性", "神兵属性", "套装属性", "宝石属性", "觉醒技", "五行属性"};
    public static String newExtra(String[] v, int type, String newEx) {
        StringBuffer buffer = new StringBuffer();
        for (int i = 0; i < v.length; i++) {
            if (v[i].startsWith(Extras[type])) {
                if (newEx != null && !newEx.equals("")) {
                    if (i != 0) {
                        buffer.append("|");
                    }
                    buffer.append(newEx);
                    newEx = null;
                }
            }else if(v[i].contains("转移次数")){
            } else {
                if (i != 0) {
                    buffer.append("|");
                }
                buffer.append(v[i]);
            }
        }
        if (newEx != null) {
            buffer.append("|");
            buffer.append(newEx);
        }
        return buffer.toString();
    }
    /** 替换属性 */
    public void TH(QualityClBean clBean) {
        Goodstable good = GoodsListFromServerUntil.getRgid(clBean.getRgid());
        if (good != null) {
            if (clBean.getType() == 2 || clBean.getType() == -2) {
                this.leixing = 1;
                good.setValue(newExtra(good.getValue().split("\\|"), 1, clBean.getNewAttr()));
//                addValues(clBean.getNewAttr(), 1, true);
            } else if (clBean.getType() == 1) {
                this.leixing = 0;
                good.setValue(newExtra(good.getValue().split("\\|"), 0, clBean.getNewAttr()));
//                addValues(clBean.getNewAttr(), 1, true);
            }
        } else {
//            addValues(null, 1, false);
        }

        this.clBean = null;
    }

    public QualityClBean clBean;
    public int leixing;// 面板类型是炼化还是炼器 0炼化 1炼器 2星卡重洗神通 3星卡重洗五行 4竞技称号炼化
    public List<RefiningValue> values = new ArrayList<>();

    /** 添加炼化属性 */
    public void addValues(String v, int type, boolean is) {
        int x = 35;
        if (type == 0) {// 现在物品属性
            for (int i = 0; i < jLabels.length; i++) {
                jLabels[i].setVisible(true);
            }
            clBean = null;
            values.clear();
            x = 31;
        } else if (type == 1) {// 右边属性
            x = 228;
        }
        if (v == null || v.equals("")) {
            return;
        }
        String[] vs = v.split("&");
        int size = 0;
        if (leixing == 0 || leixing == 1) {
            for (int i = leixing == 0 ? 1 : 2; i < vs.length; i++) {
                if (is) {
                    jLabels[size].setVisible(true);
                }
                String[] vss = vs[i].split("=");
                if (!vss[0].equals("特技")) {
                    RefiningValue value = new RefiningValue(x, 87 + size * 28, vss[0], vss[1]
                            + GoodsMsgJpanel.tianjia(vss[0]), is,type);
                    values.add(value);
                    size++;
                } else {
                    for (int j = 1; j < vss.length; j++) {
                        Skill skill = UserMessUntil.getSkillId(vss[j]);
                        if (skill != null) {
                            RefiningValue value = new RefiningValue(x, 87 + size * 28, vss[0], skill.getSkillname(), is,type);
                            values.add(value);
                            size++;
                        }
                    }
                }
            }
        }
        boolean is2 = false;
        if (type == 0) {
            if (leixing == 1) {
                for (int i = 0; i < jLabels.length; i++) {
                    if (jLabels[i].getIcon() != null && i >= values.size()) {
                        is2 = true;
                        ZhuFrame.getZhuJpanel().addPrompt2("请重新锁定");
                        break;
                    }
                }
            } else {
                is2 = true;
            }
        }
//        if (is2) {
//            for (int i = 0; i < jLabels.length; i++) {
//                jLabels[i].setIcon(null);
//            }
//        }
    }

    private ImageIcon icon;
    private ImageIcon iconTitle;
    private String msg;


    /** 位置点击 0取消 1是点击 */
    public void click(int p, int type) {
        int size = 0;
        for (int i = 0; i < jLabels.length; i++) {
            if (jLabels[i].getIcon() != null) {
                size++;
            }
        }
        if (type == 0) {
            if (jLabels[p].getIcon() != null) {
                jLabels[p].setIcon(null);
                size--;
            }
        } else {
            if (size > 0) {
                ZhuFrame.getZhuJpanel().addPrompt2("一次只能转移一条属性!");
                return;
            }
            if (jLabels[p].getIcon() == null) {
                jLabels[p].setIcon(CutButtonImage.getImage("inkImg/button/B88.png", -1, -1));
                size++;
            }
        }
        if (size == 0) {
            msg = null;
            money1=new BigDecimal(0);
        } else if (p == 0) {
            if (leixing == 0) {
                msg = "消耗5000仙玉转移第一条炼化属性";
                money1=new BigDecimal(5000);
            } else if (leixing == 1) {
                msg = "消耗2000仙玉锁定一条炼化属性";
            }
        } else if (p == 1) {
            if (leixing == 0) {
                msg = "消耗15000仙玉转移第二条炼化属性";
                money1=new BigDecimal(15000);
            } else if (leixing == 1) {
                msg = "消耗8000仙玉锁定二条炼化属性";
            }
        } else if (p == 2) {
            if (leixing == 0) {
                msg = "消耗50000仙玉转移第三条炼化属性";
                money1=new BigDecimal(50000);
            } else if (leixing == 1) {
                msg = "消耗14000仙玉锁定三条炼化属性";
            }
        }else if (p == 3) {
            if (leixing == 0) {
                msg = "消耗150000仙玉转移第四条炼化属性";
                money1=new BigDecimal(150000);
            } else if (leixing == 1) {
                msg = "消耗25000仙玉锁定四条炼化属性";
            }
        }else if (p == 4) {
            if (leixing == 0) {
                msg = "消耗250000仙玉转移第五条炼化属性";
                money1=new BigDecimal(250000);
            } else if (leixing == 1) {
                msg = "消耗25000仙玉锁定四条炼化属性";
            }
        }else if (p == 5) {
            if (leixing == 0) {
                msg = "消耗100000仙玉转移第一条特技";
                money1=new BigDecimal(100000);
            } else if (leixing == 1) {
                msg = "消耗25000仙玉锁定四条炼化属性";
            }
        }else if (p == 6) {
            if (leixing == 0) {
                msg = "消耗300000仙玉转移第二条特技";
                money1=new BigDecimal(300000);
            } else if (leixing == 1) {
                msg = "消耗25000仙玉锁定四条炼化属性";
            }
        }
    }

    /** 获取锁定值 */
    public Integer getlock() {
        Integer lock = null;
        int size = 0;
        for (int i = 0; i < jLabels.length; i++) {
            if (jLabels[i].getIcon() != null) {
//                lock += Math.pow(10, i);
//                size++;
                lock=i;
            }
        }
//        return lock * 10 + size;
        return lock;
    }

    public void ren(String v, int type, boolean is) {
        if (type == 0) {// 现在物品属性
            for (int i = 0; i < jLabels.length; i++) {
                jLabels[i].setVisible(false);
            }
            clBean = null;
           Iterator iterator= values.iterator();
           while (iterator.hasNext()){
             RefiningValue rv=(RefiningValue)iterator.next();
               if(rv.getType()==type){
                   iterator.remove();
               }
           }
        } else if (type == 1) {// 右边属性
            Iterator iterator= values.iterator();
            while (iterator.hasNext()){
                RefiningValue rv=(RefiningValue)iterator.next();
                if(rv.getType()==type){
                    iterator.remove();
                }
            }
        }
        if (v == null || v.equals("")) {
            return;
        }
//        for (int i = 0; i < jLabels.length; i++) {
//            jLabels[i].setIcon(null);
//        }
    }


    class Gmouslisten implements MouseListener {
        private int p;

        public Gmouslisten(int p) {
            super();
            this.p = p;
        }

        @Override
        public void mouseClicked(MouseEvent e) {
        }

        @Override
        public void mousePressed(MouseEvent e) {
            if (GameClient.lianhua == 0) {
                click(p, jLabels[p].getIcon() == null ? 1 : 0);
            }
        }

        @Override
        public void mouseReleased(MouseEvent e) {
        }

        @Override
        public void mouseEntered(MouseEvent e) {
        }

        @Override
        public void mouseExited(MouseEvent e) {
        }
    }
}
