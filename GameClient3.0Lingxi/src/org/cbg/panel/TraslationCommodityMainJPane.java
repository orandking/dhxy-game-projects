package org.cbg.panel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import org.cbg.btn.CBGLijigoumaiBtn;
import org.cbg.btn.TrslationBtn;
import org.cbg.entity.Collection;
import org.cbg.frame.TraslationCommodityJFrame;
import org.cbg.frame.TrslationMainJframe;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.CutButtonImage;

import com.tool.btn.FormsOnOffBtn;
import com.tool.tcpimg.UIUtils;

public class TraslationCommodityMainJPane extends JPanel {

    /**
     * 图片 ,物品名,金额,收藏,收藏人数,收藏数字 ,添加好友，下单,立即购买
     */
    private JLabel tupian, wupinming, jine, shoucangrenshu, shoucangshuzi;
    private TrslationBtn shoucang, tianjiahaoyou;
    private CBGLijigoumaiBtn lijigoumai,xiadan;//藏宝阁下单
//     private JLabel lijigoumaiLa,xiadanLa;// ,
    private TraslationCommodityJFrame traslationCommodityJFrame;

    /**
     * 公示期的勾选以及提示文字
     */
    private JLabel quanxuankuang, gouxuan, increaseAmount;

    /**
     * 商品编号 , 卖家昵称, 卖家ID, 指定买家ID, 出售剩余时间,公示剩余时间
     */
    private JTextField number, nickname, sellerID, assignID, sellingtime, publicitytime;

    /**
     * 是否被收藏标识(0表示被收藏，1表示没有被收藏)
     */
    private int stateOrNo = 1;

    public TraslationCommodityMainJPane() {

        /**
         * 面板设置
         */
        this.setPreferredSize(new Dimension(312, 385));
        this.setOpaque(false);
        this.setLayout(null);

        /**
         * 组建初始化
         */
        tupian = new JLabel();
        wupinming = new JLabel("元气丹");
        jine = new JLabel("￥555.00元");
        shoucang = new TrslationBtn("inkImg/button/74.png", 1);
        shoucangrenshu = new JLabel("44 人收藏");
        tianjiahaoyou = new TrslationBtn("inkImg/button/16.png", 1);
        lijigoumai = new CBGLijigoumaiBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16,
                "下单", 1,this);
        xiadan = new CBGLijigoumaiBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16,
                "联系卖家",2 ,this);//藏宝阁下单
        number = new JTextField();
        nickname = new JTextField();
        sellerID = new JTextField();
        assignID = new JTextField();
        sellingtime = new JTextField();
        publicitytime = new JTextField();
        gouxuan = new JLabel();
        quanxuankuang = new JLabel();
//         lijigoumaiLa = new JLabel();
        FormsOnOffBtn guanbi = new FormsOnOffBtn("inkImg/button/1.png", 1, 79);
        increaseAmount = new JLabel("<html><body>同意支付<font color='#FF0000' >123121</font>元预定费</body></html>");
        /**
         * 组建设置位置和大小
         */
        tupian.setBounds(31 + 25 + 2, 53 - 12, 55, 53);
        wupinming.setBounds(97 + 22 + 2, 53 - 12, 100, 18);
        jine.setBounds(94 + 22 + 2, 73 - 12, 100, 18);
        shoucang.setBounds(235 + 22 + 2, 95 - 12, 28, 28);
        shoucangrenshu.setBounds(135 + 18 + 2, 105 - 17, 100, 18);
        tianjiahaoyou.setBounds(248 - 17 + 26 + 2, 191 - 11, 18, 18);
//         xiadanLa.setBounds(50, 347, 58, 24);
        lijigoumai.setBounds(144 + 22 + 2, 347 - 12, 100, 26);
        number.setBounds(134 + 20 + 2, 168 - 12, 120, 18);
        nickname.setBounds(134 + 20 + 2, 192 - 12, 120, 18);
        sellerID.setBounds(134 + 20 + 2, 216 - 12, 120, 18);
        assignID.setBounds(134 + 20 + 2, 243 - 12, 120, 18);
        sellingtime.setBounds(134 + 20 + 2, 268 - 12, 120, 18);
        publicitytime.setBounds(134 + 20 + 2, 293 - 12, 120, 18);
        guanbi.setBounds(313 - 28 + 2, 3, 25, 25);
        gouxuan.setBounds(24 + 22 + 2, 138 - 12, 15, 15);
        quanxuankuang.setBounds(24 + 22 + 2, 138 - 12, 15, 15);
         xiadan.setBounds(30 + 22 + 2, 347 - 12, 100, 26);//藏宝阁下单
//         lijigoumaiLa.setBounds(154, 347, 100, 25);
        increaseAmount.setBounds(40 + 22, 138 - 14, 230, 18);
        /**
         * 组件透明化
         */
        tupian.setOpaque(false);
        wupinming.setOpaque(false);
        jine.setOpaque(false);
        shoucang.setOpaque(false);
        shoucangrenshu.setOpaque(false);
        tianjiahaoyou.setOpaque(false);
        lijigoumai.setOpaque(false);
        number.setOpaque(false);
        nickname.setOpaque(false);
        sellerID.setOpaque(false);
        assignID.setOpaque(false);
        sellingtime.setOpaque(false);
        publicitytime.setOpaque(false);
        gouxuan.setOpaque(false);
        quanxuankuang.setOpaque(false);
         xiadan.setOpaque(false);//藏宝阁下单
//         lijigoumaiLa.setOpaque(false);
        increaseAmount.setOpaque(false);
        /**
         * 组件边框透明化
         */
        lijigoumai.setBorder(null);
         xiadan.setBorder(null);//藏宝阁下单
        number.setBorder(null);
        nickname.setBorder(null);
        sellerID.setBorder(null);
        assignID.setBorder(null);
        sellingtime.setBorder(null);
        publicitytime.setBorder(null);
        increaseAmount.setBorder(null);

        /**
         * 组件修改字体
         */
        wupinming.setFont(new Font("宋体", Font.BOLD, 15));
        jine.setFont(new Font("宋体", Font.BOLD, 15));
        number.setFont(UIUtils.TEXT_FONT1);
        nickname.setFont(UIUtils.TEXT_FONT1);
        sellerID.setFont(UIUtils.TEXT_FONT1);
        assignID.setFont(UIUtils.TEXT_FONT1);
        sellingtime.setFont(UIUtils.TEXT_FONT);
        publicitytime.setFont(UIUtils.TEXT_FONT1);
        increaseAmount.setFont(UIUtils.TEXT_HY17);
        /**
         * 组件修改字体颜色
         */
        wupinming.setForeground(Color.BLACK);
        jine.setForeground(Color.red);
        shoucangrenshu.setForeground(Color.gray);
//         xiadanLa.setForeground(Color.yellow);
        number.setForeground(Color.white);
        nickname.setForeground(Color.white);
        sellerID.setForeground(Color.white);
        assignID.setForeground(Color.white);
        sellingtime.setForeground(Color.white);
        publicitytime.setForeground(Color.white);
//         lijigoumaiLa.setForeground(Color.yellow);
        increaseAmount.setForeground(new Color(187, 165, 75));
        /**
         * 组件设置图片
         */
        gouxuan.setIcon(null);
        quanxuankuang.setIcon(CutButtonImage.getImage("inkImg/button/14.png", 15, 15));

        /**
         * 组件设置名字
         */
        gouxuan.setName("1");

        /**
         * 组件设置内容居中
         */
        shoucangrenshu.setHorizontalAlignment(SwingConstants.RIGHT);

        /**
         * 组件设置内容不可修改
         */
        number.setEditable(false);
        nickname.setEditable(false);
        sellerID.setEditable(false);
        assignID.setEditable(false);
        sellingtime.setEditable(false);
        publicitytime.setEditable(false);

        /**
         * 面板添加组件
         */
        this.add(tupian);
        this.add(wupinming);
        this.add(jine);
        this.add(shoucang);
        this.add(shoucangrenshu);
        this.add(tianjiahaoyou);
        this.add(lijigoumai);
//         this.add(lijigoumaiLa);
        this.add(number);
        this.add(nickname);
        this.add(sellerID);
        this.add(assignID);
        this.add(sellingtime);
        this.add(publicitytime);
        this.add(guanbi);
        this.add(gouxuan);
        this.add(quanxuankuang);
//         this.add(xiadanLa);
         this.add(xiadan);//藏宝阁下单
        this.add(increaseAmount);

        /**
         * 组件设置监听
         */
        shoucang.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    if (stateOrNo == 1) {
                        shoucang.setIcons(CutButtonImage.cuts("inkImg/button/74.png"));
                        stateOrNo = 0;
                    } else {
                        shoucang.setIcons(CutButtonImage.cuts("inkImg/button/73.png"));
                        stateOrNo = 1;
                    }
                } catch (Exception e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }

                TrslationBtn shoucangBtn = (TrslationBtn) TrslationMainJframe.getTrslationMainJframe().getShoucangBtn();
                shoucangBtn.setIcons(shoucang.getIcons());

                /**
                 * 藏宝阁收藏-取消 1、初始化Collection对象 2、添加角色ID，商品ID 3、根据标识转为对应的json字符串
                 * 4、提交给服务器
                 */
                Collection collection = new Collection();
                // collection.setRoleid(new BigDecimal(sellerID.getText()));
                // collection.setSaleid(new BigDecimal(number.getText()));
                String sendmes = Agreement.getAgreement().searchCollectionAgreement(number.getText());
                SendMessageUntil.toServer(sendmes);
            }
        });

        gouxuan.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                TraslationMyMessageJpanel traslationMyMessageJpanel = TrslationMainJframe.getTrslationMainJframe().getTrslationMainJpanel().getTranslationMainCardJpanel().getTraslationMyMessageJpanel();
                if (gouxuan.getName().equals("1")) {
                    gouxuan.setIcon(CutButtonImage.getImage("inkImg/button/13.png", 15, 15));
                    gouxuan.setName("0");
                    TrslationMainJframe.getTrslationMainJframe().setGoodsGouxuangeshu(
                            TrslationMainJframe.getTrslationMainJframe().getGoodsGouxuangeshu() + 1);
                    if (TrslationMainJframe.getTrslationMainJframe().getGoodsGouxuangeshu() == 10) {
                        traslationMyMessageJpanel.getGouxuan()
                                .setIcon(CutButtonImage.getImage("inkImg/button/13.png", -1, -1));
                        traslationMyMessageJpanel.getGouxuan().setName("0");
                    }
                } else {
                    gouxuan.setIcon(null);
                    gouxuan.setName("1");
                    TrslationMainJframe.getTrslationMainJframe().setGoodsGouxuangeshu(
                            TrslationMainJframe.getTrslationMainJframe().getGoodsGouxuangeshu() - 1);
                    if (TrslationMainJframe.getTrslationMainJframe().getGoodsGouxuangeshu() != 10) {
                        traslationMyMessageJpanel.getGouxuan().setIcon(null);
                        traslationMyMessageJpanel.getGouxuan().setName("1");
                    }
                }

            }
        });

    }

    public void setViewTrue(boolean boo) {
        gouxuan.setVisible(boo);
        quanxuankuang.setVisible(boo);
        increaseAmount.setVisible(boo);
    }

    /**
     * 清空面板内容
     */
    public void cleanNeirong() {
        tupian.setIcon(null);
        wupinming.setText("");
        jine.setText("");
        shoucangrenshu.setText("");
        number.setText("");
        nickname.setText("");
        sellerID.setText("");
        assignID.setText("");
        sellingtime.setText("");
        publicitytime.setText("");
    }

    private ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null) {
            icon = new ImageIcon("inkImg/background/39.png");
        }
        g.drawImage(icon.getImage(), 0, 0, 312, 385, this);
    }

    public JLabel getTupian() {
        return tupian;
    }

    public void setTupian(JLabel tupian) {
        this.tupian = tupian;
    }

    public JLabel getWupinming() {
        return wupinming;
    }

    public void setWupinming(JLabel wupinming) {
        this.wupinming = wupinming;
    }

    public JLabel getJine() {
        return jine;
    }

    public void setJine(JLabel jine) {
        this.jine = jine;
    }

    public JLabel getShoucangrenshu() {
        return shoucangrenshu;
    }

    public void setShoucangrenshu(JLabel shoucangrenshu) {
        this.shoucangrenshu = shoucangrenshu;
    }

    public JLabel getShoucangshuzi() {
        return shoucangshuzi;
    }

    public void setShoucangshuzi(JLabel shoucangshuzi) {
        this.shoucangshuzi = shoucangshuzi;
    }

    public TrslationBtn getShoucang() {
        return shoucang;
    }

    public void setShoucang(TrslationBtn shoucang) {
        this.shoucang = shoucang;
    }

    public TrslationBtn getTianjiahaoyou() {
        return tianjiahaoyou;
    }

    public void setTianjiahaoyou(TrslationBtn tianjiahaoyou) {
        this.tianjiahaoyou = tianjiahaoyou;
    }

    public int getStateOrNo() {
        return stateOrNo;
    }

    public void setStateOrNo(int stateOrNo) {
        this.stateOrNo = stateOrNo;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public TraslationCommodityJFrame getTraslationCommodityJFrame() {
        return traslationCommodityJFrame;
    }

    public void setTraslationCommodityJFrame(TraslationCommodityJFrame traslationCommodityJFrame) {
        this.traslationCommodityJFrame = traslationCommodityJFrame;
    }

    public JTextField getNumber() {
        return number;
    }

    public void setNumber(JTextField number) {
        this.number = number;
    }

    public JTextField getNickname() {
        return nickname;
    }

    public void setNickname(JTextField nickname) {
        this.nickname = nickname;
    }

    public JTextField getSellerID() {
        return sellerID;
    }

    public void setSellerID(JTextField sellerID) {
        this.sellerID = sellerID;
    }

    public JTextField getAssignID() {
        return assignID;
    }

    public void setAssignID(JTextField assignID) {
        this.assignID = assignID;
    }

    public JTextField getSellingtime() {
        return sellingtime;
    }

    public void setSellingtime(JTextField sellingtime) {
        this.sellingtime = sellingtime;
    }

    public JTextField getPublicitytime() {
        return publicitytime;
    }

    public void setPublicitytime(JTextField publicitytime) {
        this.publicitytime = publicitytime;
    }

    public CBGLijigoumaiBtn getLijigoumai() {
        return lijigoumai;
    }

    public void setLijigoumai(CBGLijigoumaiBtn lijigoumai) {
        this.lijigoumai = lijigoumai;
    }

    public JLabel getQuanxuankuang() {
        return quanxuankuang;
    }

    public void setQuanxuankuang(JLabel quanxuankuang) {
        this.quanxuankuang = quanxuankuang;
    }

    public JLabel getGouxuan() {
        return gouxuan;
    }

    public void setGouxuan(JLabel gouxuan) {
        this.gouxuan = gouxuan;
    }

    public JLabel getIncreaseAmount() {
        return increaseAmount;
    }

    public void setIncreaseAmount(JLabel increaseAmount) {
        this.increaseAmount = increaseAmount;
    }
    //藏宝阁下单
    public CBGLijigoumaiBtn getXiadan() {
        return xiadan;
    }

    public void setXiadan(CBGLijigoumaiBtn xiadan) {
        this.xiadan = xiadan;
    }
}
