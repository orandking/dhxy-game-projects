package org.come.Jpanel;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import com.tool.image.ImageMixDeal;
import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;
import org.come.model.Eshop;
import org.come.mouslisten.ZDCYMouslisten;
import org.come.until.CutButtonImage;
import org.come.until.DeviceEshopUntil;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.TaoBaoBtn;
import com.tool.btn.TextBtn;
import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;

/**
 * 商城主面板
 * <p>
 * Title : TaobaoCourtMainJpanel
 * </p>
 * 
 * @author : HGC
 * @date : 2019年7月17日 上午9:38:52
 * @version : 1.0.0
 */
public class TaobaoCourtMainJpanel extends JPanel {

    /** 7-17-HGC-start */
    // 充值1 商城2 锦绣3 限购4 周卡5 月卡6 基金7
    // private String[] menuNames = { "充值", "商城", "锦绣", "限购", "累充", "月卡", "基金"
    // };
    // /** 商城 锦绣 每日限购 周卡 月卡 充值 */
    // private TaoBaoBtn[] menuBtn = new TaoBaoBtn[7];
    /**
     * 商城shopMenuBtn<br>
     * 锦绣taobaoMenuBtn<br>
     * 限购restrictionMenuBtn<br>
     * 月卡 monthCardBtn<br>
     * VIPvipMenuBtn<br>
     * 飞行器shopFlyBtn<br>
     */
    private TaoBaoBtn shopMenuBtn, taobaoMenuBtn, restrictionMenuBtn, monthCardBtn, vipMenuBtn,shopFlyBtn;
    private JLabel jadeLab,chongzhiLab,jifenLab, // 仙玉背景框,充值金额背景框，积分背景框
            chongzhi,
            jifen,
            jadeNum; // 仙玉数量
    // 充值
    private TextBtn changeXY;
    /** 7-17-HGC-end */

    // private RoleOperationPanelBtn applyMenu;// 充值按钮
    private TaobaoCourtCardJpanel taobaoCourtCardJpanel;
    //搜索
    private TaoBaoBtn ssBtn;
    //搜索文字
    private JTextField srmc;
    public JLabel sosuimg;//搜索框
    public TaobaoCourtMainJpanel() {

        this.setPreferredSize(new Dimension(802, 538));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);
        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/cbg/guanbi.png", 1, 39);
        offBtn.setBounds(790 - 15, 5, 21, 21);
        this.add(offBtn);
        ssBtn = new TaoBaoBtn("inkImg/cbg/sumbtn.png", 1, "", 998, this);
        ssBtn.setBounds(705, 16, 17, 17);
        this.add(ssBtn);
        srmc = new JTextField();
        Font f = new Font("宋体", 0, 12);
        srmc.setFont(f);
        srmc.setForeground(new Color(200, 183, 141));
        srmc.setCaretColor(Color.white);
        srmc.setOpaque(false);
        srmc.setBorder(BorderFactory.createEmptyBorder());
        srmc.setBounds(606, 15, 120, 20);
        srmc.setBackground(new Color(200, 183, 141));
        this.add(srmc);
        sosuimg = new JLabel();
        sosuimg.setIcon(new ImageIcon("inkImg/cbg/suos.png"));
        sosuimg.setBounds(600, 15, 124, 20);
        this.add(sosuimg);
        // applyMenu = new RoleOperationPanelBtn("inkImg/button/2.png", 1, "充值",
        // null, null, null, null);
        // applyMenu.setBounds(219, 433, 85, 24);
        // this.add(applyMenu);
        taobaoCourtCardJpanel = new TaobaoCourtCardJpanel();
        // this.add(TaobaoCourtCardJpanel.getTaobaoCourtCardJpanel());

        /** 7-17-HGC-start */
        // for (int i = 0; i < menuBtn.length; i++) {
        // menuBtn[i] = new TaoBaoBtn("inkImg/button/6.png", 1, menuNames[i], i
        // + 1, this);
        // menuBtn[i].setBounds(60 + i * 72, 19, 70, 35);
        // menuBtn[i].setOpaque(false);
        // this.add(menuBtn[i]);
        // }
        // try {
        // menuBtn[1].setIcons(CutButtonImage.cuts("inkImg/button/5.png"));
        // } catch (Exception e) {
        // // TODO Auto-generated catch block
        // e.printStackTrace();
        // }
        getShopMenuBtn();//综合按钮
        getTaobaoMenuBtn();//锦绣按钮
        getRestrictionMenuBtn();//首页活动商品
        getShopFlyBtn();//飞行器
        getMonthCardBtn();//月卡按钮
        getVipMenuBtn();//vip按钮
        this.add(getJadeNum()); //仙玉数量
        this.add(getJadeLab()); //仙玉背景框
        this.add(getchongzhi()); //充值金额 313611232
        this.add(getChongzhiLab()); //充值金额
        this.add(getjifen()); //积分 313611232
        this.add(getJifenLab()); //积分数量

        getChangeXY();
        this.add(taobaoCourtCardJpanel);
        /** 7-17-HGC-end */
    }

    /**
     * 通过类别获得特效等的集合
     */
    public static List<Eshop> returnlEshops(int type) {
        List<Eshop> lEshops = new ArrayList<Eshop>();
        if (type == 11) {
            lEshops = DeviceEshopUntil.getShopingTX();
        } else if (type == 12) {
            lEshops = DeviceEshopUntil.getShopingZS();
        } else if (type == 13) {
            lEshops = DeviceEshopUntil.getShopingZJ();
        }
        return lEshops;
    }

    private ImageIcon icon;
    //背景图
    Sprite beijing = SpriteFactory.VloadSprite("inkImg/cbg/newtaobao.was", null);
    Sprite dongtai = SpriteFactory.VloadSprite("inkImg/cbg/dongt.was", null);
    Sprite xiuxiu = SpriteFactory.VloadSprite("inkImg/cbg/xiuxiu.was", null);
    Sprite logo = SpriteFactory.VloadSprite("inkImg/cbg/logo.was", null);
    Sprite btn = SpriteFactory.VloadSprite("inkImg/cbg/0688-127E02A8.was", null);
    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
//        if (icon == null) {
//            icon = new ImageIcon("inkImg/cbg/1.png");
//        }
//        g.drawImage(icon.getImage(), 0, 0, 802, 538, this);

        beijing.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        beijing.draw(g, 0, 0);
        dongtai.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        dongtai.draw(g, 20, 398);
        logo.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        logo.draw(g, 0, 0);
//        xiuxiu.updateToTime(ImageMixDeal.userimg.getTime(), 0);
//        xiuxiu.draw(g, 10, 434);
        g.setFont(UIUtils.TEXT_HURT2);
        g.setColor(new Color(187, 165, 75));
    }

    // public RoleOperationPanelBtn getApplyMenu() {
    // return applyMenu;
    // }
    //
    // public void setApplyMenu(RoleOperationPanelBtn applyMenu) {
    // this.applyMenu = applyMenu;
    // }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public TaobaoCourtCardJpanel getTaobaoCourtCardJpanel() {
        return taobaoCourtCardJpanel;
    }

    public void setTaobaoCourtCardJpanel(TaobaoCourtCardJpanel taobaoCourtCardJpanel) {
        this.taobaoCourtCardJpanel = taobaoCourtCardJpanel;
    }

    public TaoBaoBtn getShopMenuBtn() {
        if (shopMenuBtn == null) {
            shopMenuBtn = new TaoBaoBtn("inkImg/cbg/zonghe.png", 1, "", 2, this);
            shopMenuBtn.setBounds(23, 95, 110, 35);
            this.add(shopMenuBtn);
        }
        return shopMenuBtn;
    }

    public void setShopMenuBtn(TaoBaoBtn shopMenuBtn) {
        this.shopMenuBtn = shopMenuBtn;
    }

    public TaoBaoBtn getTaobaoMenuBtn() {
        if (taobaoMenuBtn == null) {
            taobaoMenuBtn = new TaoBaoBtn("inkImg/cbg/jinxiu.png", 1, "", 3, this);
            taobaoMenuBtn.setBounds(23, 60 + 2 * 35, 110, 35);
            this.add(taobaoMenuBtn);
        }
        return taobaoMenuBtn;
    }

    public void setTaobaoMenuBtn(TaoBaoBtn taobaoMenuBtn) {
        this.taobaoMenuBtn = taobaoMenuBtn;
    }

    public TaoBaoBtn getRestrictionMenuBtn() {
        if (restrictionMenuBtn == null) {
            restrictionMenuBtn = new TaoBaoBtn("inkImg/cbg/shouye.png", 1, "", 1, this);
            restrictionMenuBtn.setBounds(23, 60, 110, 35);
            this.add(restrictionMenuBtn);
//            restrictionMenuBtn.setVisible(false);
        }
        return restrictionMenuBtn;
    }
    public TaoBaoBtn getShopFlyBtn() {
        if (shopFlyBtn == null) {
            shopFlyBtn = new TaoBaoBtn("inkImg/cbg/Fly.png", 1, "", 4, this);
            shopFlyBtn.setBounds(23, 60 + 2 * 35, 110, 35);
            this.add(shopFlyBtn);
            shopFlyBtn.setVisible(false);
        }

        return shopFlyBtn;
    }

    public void setRestrictionMenuBtn(TaoBaoBtn restrictionMenuBtn) {
        this.restrictionMenuBtn = restrictionMenuBtn;
    }

    /** 展示仙玉背景框 */
    public JLabel getJadeLab() {
        if (jadeLab == null) {
            jadeLab = new JLabel();
            jadeLab.setIcon(CutButtonImage.getImage("inkImg/cbg/xianyu.png", -1, -1));
            jadeLab.setOpaque(false);
            jadeLab.setBounds(165, 15, 100, 19);
            jadeLab.addMouseListener(new ZDCYMouslisten(23));
        }
        return jadeLab;
    }
    /** 当前人物仙玉数量 */
    public JLabel getJadeNum() {
        if (jadeNum == null) {
            jadeNum = new JLabel(RoleData.getRoleData().getLoginResult().getCodecard() + "");
            jadeNum.setBounds(191, 17, 100, 15);
            jadeNum.setOpaque(false);
            jadeNum.setForeground(Color.white);
            jadeNum.setFont(UIUtils.TEXT_COM_FONT);
        }
        return jadeNum;
    }
    //充值金额背景框
    public JLabel getChongzhiLab() {
        if (chongzhiLab == null) {
            chongzhiLab = new JLabel();
            chongzhiLab.setIcon(CutButtonImage.getImage("inkImg/cbg/bangyu.png", -1, -1));
            chongzhiLab.setOpaque(false);
            chongzhiLab.setBounds(290-20, 15, 100, 19);
            chongzhiLab.addMouseListener(new ZDCYMouslisten(24));
        }
        return chongzhiLab;
    }
    public JLabel getchongzhi() {
        if (chongzhi == null) {
            chongzhi = new JLabel(RoleData.getRoleData().getLoginResult().getPaysum() + "");
            chongzhi.setBounds(316-20, 17, 100, 15);
            chongzhi.setOpaque(false);
            chongzhi.setForeground(Color.white);
            chongzhi.setFont(UIUtils.TEXT_COM_FONT);
        }
        return chongzhi;
    }
    //积分背景框
    public JLabel getJifenLab() {
        if (jifenLab == null) {
            jifenLab = new JLabel();
            jifenLab.setIcon(CutButtonImage.getImage("inkImg/cbg/jifen.png", -1, -1));
            jifenLab.setOpaque(false);
            jifenLab.setBounds(414-40, 15, 100, 19);
            jifenLab.addMouseListener(new ZDCYMouslisten(25));
        }
        return jifenLab;
    }
    public JLabel getjifen() {
        if (jifen == null) {
            jifen = new JLabel(+RoleData.getRoleData().getLoginResult().getMoney() + " ");
            jifen.setBounds(440-40, 17, 100, 15);
            jifen.setOpaque(false);
            jifen.setForeground(Color.white);
            jifen.setFont(UIUtils.TEXT_COM_FONT);
        }
        return jifen;
    }


    public void setChongzhi(JLabel chongzhi) {
        this.chongzhi = chongzhi;
    }


    public void setJifen(JLabel jifen) {
        this.jifen = jifen;
    }

    public void setJadeNum(JLabel jadeNum) {
        this.jadeNum = jadeNum;
    }

    public TextBtn getChangeXY() {
        if (changeXY == null) {
            // 充值按钮 (TextBtn 中 caozuo == 1)
            changeXY = new TextBtn("inkImg/button/2.png", 1, "充值", 1);
            changeXY.setBounds(190, 435, 34, 17);
//            this.add(changeXY);
        }
        return changeXY;
    }

    public void setChangeXY(TextBtn changeXY) {
        this.changeXY = changeXY;
    }

    public TaoBaoBtn getMonthCardBtn() {
        if (monthCardBtn == null) {
            monthCardBtn = new TaoBaoBtn("inkImg/cbg/monthly.png", 1, "", 6, this);
            monthCardBtn.setBounds(23,  60 + 3 * 35, 110, 36);
            this.add(monthCardBtn);
        }
        return monthCardBtn;
    }

    public void setMonthCardBtn(TaoBaoBtn monthCardBtn) {
        this.monthCardBtn = monthCardBtn;
    }

    public TaoBaoBtn getVipMenuBtn() {
        if (vipMenuBtn == null) {
            vipMenuBtn = new TaoBaoBtn("inkImg/cbg/VIP.png", 1, "", 7, this);
            vipMenuBtn.setBounds(23, 60 + 4 * 35, 110, 36);
//            this.add(vipMenuBtn);
        }
        return vipMenuBtn;
    }

    public void setVipMenuBtn(TaoBaoBtn vipMenuBtn) {

        this.vipMenuBtn = vipMenuBtn;
    }

    public void setShopFlyBtn(TaoBaoBtn shopFlyBtn) {
        this.shopFlyBtn = shopFlyBtn;
    }

    public void setJadeLab(JLabel jadeLab) {
        this.jadeLab = jadeLab;
    }

    public void setChongzhiLab(JLabel chongzhiLab) {
        this.chongzhiLab = chongzhiLab;
    }

    public void setJifenLab(JLabel jifenLab) {
        this.jifenLab = jifenLab;
    }

    public JLabel getChongzhi() {
        return chongzhi;
    }

    public JLabel getJifen() {
        return jifen;
    }

    public TaoBaoBtn getSsBtn() {
        return ssBtn;
    }

    public void setSsBtn(TaoBaoBtn ssBtn) {
        this.ssBtn = ssBtn;
    }

    public JTextField getSrmc() {
        return srmc;
    }

    public void setSrmc(JTextField srmc) {
        this.srmc = srmc;
    }

    public JLabel getSosuimg() {
        return sosuimg;
    }

    public void setSosuimg(JLabel sosuimg) {
        this.sosuimg = sosuimg;
    }

    public Sprite getBeijing() {
        return beijing;
    }

    public void setBeijing(Sprite beijing) {
        this.beijing = beijing;
    }

    public Sprite getDongtai() {
        return dongtai;
    }

    public void setDongtai(Sprite dongtai) {
        this.dongtai = dongtai;
    }

    public Sprite getXiuxiu() {
        return xiuxiu;
    }

    public void setXiuxiu(Sprite xiuxiu) {
        this.xiuxiu = xiuxiu;
    }

    public Sprite getLogo() {
        return logo;
    }

    public void setLogo(Sprite logo) {
        this.logo = logo;
    }

    public Sprite getBtn() {
        return btn;
    }

    public void setBtn(Sprite btn) {
        this.btn = btn;
    }
}
