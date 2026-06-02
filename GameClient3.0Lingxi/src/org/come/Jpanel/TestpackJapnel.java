package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.come.Frame.MsgJframe;
import org.come.bean.LoginResult;
import org.come.bean.PathPoint;
import org.come.gltools.HuanPiConfig;
import org.come.mouslisten.GoodsMouslisten;
import org.come.mouslisten.TakeOffEquipmentMouslisten;
import org.come.socket.GameClient;
import org.come.until.FormsManagement;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.Util;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.GoodAndPetLockBtn;
import com.tool.btn.GoodPanelBtn;
import com.tool.btn.goodbtn;
import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;
import com.tool.role.RoleProperty;
import com.tool.tcp.NewPart;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.UIUtils;
import com.tool.time.TimeLimit;
//TODO 物品栏/道具栏
/**
 * @author 郑天宇
 * @date : 2017年11月20日 下午3:21:40
 */
public class TestpackJapnel extends JPanel {
	private static final long serialVersionUID = 2225114570635564998L;
	private List<ImageIcon> imgIconList = null;
    private GoodPanelBtn btnchangepwd,// 更改密码按钮
            btnunlock,// 解锁按钮
            xingpan,//星盘 313611232
            shou,//回收
            btnlock;// 加锁按钮
           
    private GoodAndPetLockBtn btngoodlock,// 单个物品加锁
            btngoodunlock;// 单个物品解锁
    
    private FormsOnOffBtn clearAll, orderflag;

    // 0武器 1头盔 2项链 3衣服 4护身符 5鞋子
    // * 6面具 7腰带 8披风 9挂件 10左戒指 11右戒指
    private JLabel[] choseGoodsJLabel = new JLabel[12];
    private TakeOffEquipmentMouslisten[] choseGoodsMouslistens = new TakeOffEquipmentMouslisten[12];
    private JLabel[] GoodsListLabel = new JLabel[24];// 用来存放24个物品表格
    private GoodsMouslisten[] goodsMouslistens = new GoodsMouslisten[24];// 用来存放24个物品的格子监听
    private boolean shoptext = false;// 判断是否显示预选框描述
    private int goodPosition;// 判断预选框的位置
    private JLabel labGemIntensify;// 宝石强化

    // 放置4个背包切换按钮
    private goodbtn[] btnrights;

    /**
     * 分配装备的位置
     * 
     * @throws Exception
     */
    public PathPoint path(int i) {
        // 0武器 1头盔 2项链 3衣服 4护身符 5鞋子
        // * 6面具 7腰带 8披风 9挂件 10左戒指 11右戒指
        switch (i) {
        case 0:
            i = 2;
            break;
        case 1:
            i = 1;
            break;
        case 2:
            i = 7;
            break;
        case 3:
            i = 3;
            break;
        case 4:
            i = 11;
            break;
        case 5:
            i = 5;
            break;
        case 6:
            i = 6;
            break;
        case 7:
            i = 10;
            break;
        case 8:
            i = 0;
            break;
        case 9:
            i = 4;
            break;
        case 10:
            i = 8;
            break;
        case 11:
            i = 9;
            break;
        default:
            break;
        }
        //皮肤切换 313611232
        if(HuanPiConfig.pifuType==1) {
            if (i < 6) {
                point.setX(50 + i % 2 * 55);
                point.setY(36 + i / 2 * 55);
            } else {
                point.setX(280 + (i - 6) % 2 * 55);
                point.setY(36 + (i - 6) / 2 * 55);
            }
        }else{
            if (i < 6) {
                point.setX(15 + i % 2 * 54);
                point.setY(32 + i / 2 * 55);
            } else {
                point.setX(242 + (i - 6) % 2 * 54);
                point.setY(41 + (i - 6) / 2 * 55);
            }
        }
        return point;
    }

    private PathPoint point;
    //皮肤切换 313611232
    private FormsOnOffBtn offBtn;

    public FormsOnOffBtn getOffBtn() {
        return offBtn;
    }

    public void setOffBtn(FormsOnOffBtn offBtn) {
        this.offBtn = offBtn;
    }

    public TestpackJapnel() throws Exception {

        this.setPreferredSize(new Dimension(412, 485));
        this.setBackground(UIUtils.Color_BACK);
        this.setLayout(null);
        // 关闭按钮事件
        offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 2);
        offBtn.setBounds(412 - 25, 0, 25, 25);
        this.add(offBtn);
        point = new PathPoint();
        // 初始化装备jlabel
        for (int i = 0; i < choseGoodsJLabel.length; i++) {

            choseGoodsJLabel[i] = new JLabel();
            PathPoint pathPoint = path(i);
            choseGoodsJLabel[i].setBounds(pathPoint.getX(), pathPoint.getY(), 50, 50);
            choseGoodsMouslistens[i] = new TakeOffEquipmentMouslisten(i);
            choseGoodsJLabel[i].addMouseListener(choseGoodsMouslistens[i]);
            this.add(choseGoodsJLabel[i]);
        }

        int Flag = 0, count = 1;// 用来标记行和列
        // 存放物品的表格1~24
        for (int i = 0; i < 24; i++) {
            GoodsListLabel[i] = new JLabel();
            goodsMouslistens[i] = new GoodsMouslisten(i);
            GoodsListLabel[i].addMouseListener(goodsMouslistens[i]);
            if ((Flag < 6) && (count == 1)) {
                GoodsListLabel[i].setBounds(47 + Flag * 51, 262, 49, 49);
                Flag++;// 用来标记行
                this.add(GoodsListLabel[i]);
            }
            if ((Flag < 6) && (count == 2)) {
                GoodsListLabel[i].setBounds(47 + Flag * 51, 313, 49, 49);
                Flag++;// 用来标记行
                this.add(GoodsListLabel[i]);
            }
            if ((Flag < 6) && (count == 3)) {
                GoodsListLabel[i].setBounds(47 + Flag * 51, 364, 49, 49);
                Flag++;// 用来标记行
                this.add(GoodsListLabel[i]);
            }
            if ((Flag < 6) && (count == 4)) {
                GoodsListLabel[i].setBounds(47 + Flag * 51, 415, 49, 49);
                Flag++;// 用来标记行
                this.add(GoodsListLabel[i]);

            } else if (Flag == 6) {
                Flag = 0;
                count++;
            }
        }

        // 修改密码按钮
        btnchangepwd = new GoodPanelBtn("inkImg/button/B60.png", 1, RoleData.getRoleData().getLoginResult().getPassword() != null ? "修改密码" : "设置密码");
        btnchangepwd.setBounds(170, 180, 92, 26);
        this.add(btnchangepwd);

      
        // 星录按钮
        btnlock = new GoodPanelBtn("inkImg/button/2.png", 1, "星录");
        btnlock.setBounds(343, 210, 36, 18);
        btnlock.setColors(UIUtils.COLOR_YELLOW);
        btnlock.setFont(UIUtils.TEXT_FONT);
        this.add(btnlock);
        // 解锁按钮
        btnunlock = new GoodPanelBtn("inkImg/button/2.png", 1, "解锁");
        btnunlock.setBounds(343, 233, 36, 18);
        btnunlock.setColors(UIUtils.COLOR_YELLOW);
        btnunlock.setFont(UIUtils.TEXT_FONT);
        this.add(btnunlock);

        //星盘 313611232
        xingpan = new GoodPanelBtn("inkImg/button/2.png", 1, "星盘");
        xingpan.setBounds(307, 210, 36, 18);
        xingpan.setColors(UIUtils.COLOR_YELLOW);
        xingpan.setFont(UIUtils.TEXT_FONT);
        this.add(xingpan);

        shou = new GoodPanelBtn("inkImg/button/2.png", 1, "回收");
        shou.setBounds(307, 233, 36, 18);
        shou.setColors(UIUtils.COLOR_YELLOW);
        shou.setFont(UIUtils.TEXT_FONT);
        this.add(shou);

        // 单个物品加锁按钮
        btngoodlock = new GoodAndPetLockBtn("inkImg/button/56.png", 1, 1);
        btngoodlock.setBounds(202, 233, 18, 18);
        this.add(btngoodlock);
        // 单个物品解锁按钮
        btngoodunlock = new GoodAndPetLockBtn("inkImg/button/57.png", 1, 2);
        btngoodunlock.setBounds(222, 233, 18, 18);
        this.add(btngoodunlock);
        // 清包
        clearAll = new FormsOnOffBtn("inkImg/button/g2.png", 1, UIUtils.COLOR_YELLOW, "清", 803);
        clearAll.setBounds(242, 233, 18, 18);
        this.add(clearAll);
        // 理包
        orderflag = new FormsOnOffBtn("inkImg/button/g2.png", 1, UIUtils.COLOR_YELLOW, "理", 804);
        orderflag.setBounds(262, 233, 18, 18);
        this.add(orderflag);

//        shou = new FormsOnOffBtn("inkImg/button/2.png", 1, UIUtils.COLOR_YELLOW, "回收", 810);
//        shou.setBounds(307, 233, 36, 18);
//        this.add(shou);



      

        btnrights = new goodbtn[6];
        for (int i = 0; i < btnrights.length; i++) {
            btnrights[i] = new goodbtn("inkImg/button/40-" + (i+1) + ".png", 0, this, i);
            btnrights[i].setBounds(353, 263 + i * 35, 39, 31);
            this.add(btnrights[i]);
        }

        labGemIntensify = new JLabel();
        labGemIntensify.setBounds(165, 34, 32, 29);
        labGemIntensify.setIcon(GoodsListFromServerUntil.imgpath("gemIntensifyImg"));
        labGemIntensify.addMouseListener(new MouseListener() {

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseExited(MouseEvent e) {
                FormsManagement.HideForm(46);// 隐藏窗体
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                PathPoint point = GameJpanel.getGameJpanel().mousepath();
                MsgJframe.getJframe().getJapnel()
                        .zsGemIntensify(RoleProperty.getRoleProperty().getQhv(), point.getX(), point.getY());
            }

            @Override
            public void mouseClicked(MouseEvent e) {

            }
        });
        labGemIntensify.setOpaque(false);
        this.add(labGemIntensify);

    }

    /** 是否展示宝石炼化强化属性 */
    public void isShowGemImg(int lvl) {
        labGemIntensify.setVisible(lvl > 0);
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

    private ImageIcon icon = new ImageIcon("inkImg/background/S69.png");
    private ImageIcon beijing = new ImageIcon("inkImg/background/item-border.png");

    private NewPart part;
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // 道具栏
            g.drawImage(icon.getImage(), 0, 0, this);
        // 绘制人物动态图
        if (ImageMixDeal.userimg != null) {
        	long se=ImageMixDeal.userimg.getRoleShow().getSpecies_id().longValue();
        	if (GoodsListFromServerUntil.getChoseGoodsList()[0]!=null) {
        		long w=TimeLimit.good(Integer.parseInt(GoodsListFromServerUntil.getChoseGoodsList()[0].getSkin()));
                if(GameClient.roleType==0) {//0 新角色素材带光武 313611232
                    if (w != 0) {
//    				// 是否变身
//    				Limit limit=TimeLimit.getLimits().getLimit("童卡");
//    				if (limit==null) {
//    					limit=TimeLimit.getLimits().getLimit("变身卡");
//    				}
                        //TODO 获取光武皮肤
                        if (GoodsListFromServerUntil.NB == 5) {
                            //	if ((w==2&&se==20001)||(w==2&&se==20009)||(w==1&&se==20010)||(w==1&&se==21005)||(w==10&&se==21008)||(w==1&&se==22009)||(w==1&&se==23001)||(w==1&&se==24001)) {
                            w += 18;
                            //	}
                        }
                        se = (w << 32) | se;
                    }
                }
			}
            if (part == null) {
                part = SpriteFactory.createPart(se, 2, 1,null);
            } else {
//                part = SpriteFactory.setPart(part, 1,se+"");
                part = SpriteFactory.createPart(se, 2, 1,null);
            }
            //皮肤切换 313611232
            if(HuanPiConfig.pifuType==1){
                part.draw(g, 212, 160, 4, ImageMixDeal.userimg.getTime());
            }else{
                part.draw(g, 180, 160, 4, ImageMixDeal.userimg.getTime());//角色站立坐标
            }
        }
        //皮肤切换 313611232
        if(HuanPiConfig.pifuType==1) {
            if (shoptext) {
                // 判断属于几行几列
                int shop_x = goodPosition % 6;
                int shop_y = goodPosition / 6;
                g.drawImage(beijing.getImage(), 47 + shop_x * 51, 262 + shop_y * 51, this);
//                g.setColor(new Color(209, 6, 2, 48));
//                g.fillRect(47 + shop_x * 51, 262 + shop_y * 51, 51, 51);
//                g.drawLine(47 + shop_x * 51, 262 + shop_y * 51, 96 + shop_x * 51, 262 + shop_y * 51);// 左上横线/
//                g.drawLine(47 + shop_x * 51, 262 + shop_y * 51, 47 + shop_x * 51, 313 + shop_y * 51);// 左上竖线
//                g.drawLine(96 + shop_x * 51, 262 + shop_y * 51, 96 + shop_x * 51, 313 + shop_y * 51);// 右下横线
//                g.drawLine(47 + shop_x * 51, 313 + shop_y * 51, 96 + shop_x * 51, 313 + shop_y * 51);// 右下竖线
            }
            // 画物品的图片和数量
            GoodsListFromServerUntil.draw(g, 47, 262);
            GoodsListFromServerUntil.drawLock(g, this);
            LoginResult login = RoleData.getRoleData().getLoginResult();
            Util.drawPrice(g, login.getGold(), 82, 222);
            Util.drawPrice(g, login.getSavegold(), 82, 247);
        }else{
            if (this.shoptext) {
                int shop_x = this.goodPosition % 6;
                int shop_y = this.goodPosition / 6;
                g.drawImage(beijing.getImage(), 27 + shop_x * 51, 247 + shop_y * 51, this);
//                g.setColor(Color.red);
//                g.drawLine(27 + shop_x * 51, 247 + shop_y * 51, 77 + shop_x * 51, 247 + shop_y * 51);
//                g.drawLine(27 + shop_x * 51, 247 + shop_y * 51, 27 + shop_x * 51, 296 + shop_y * 51);
//                g.drawLine(77 + shop_x * 51, 247 + shop_y * 51, 77 + shop_x * 51, 296 + shop_y * 51);
//                g.drawLine(27 + shop_x * 51, 296 + shop_y * 51, 77 + shop_x * 51, 296 + shop_y * 51);
            }
            GoodsListFromServerUntil.draw(g, 27, 246);
            GoodsListFromServerUntil.drawLock(g, this);
            LoginResult login = RoleData.getRoleData().getLoginResult();
            Util.drawPrice(g, login.getGold(), 65, 215);//大话币位置
            Util.drawPrice(g, login.getSavegold(), 65, 235);
        }

    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public List<ImageIcon> getImgIconList() {
        return imgIconList;
    }

    public void setImgIconList(List<ImageIcon> imgIconList) {
        this.imgIconList = imgIconList;
    }

    public JLabel[] getGoodsListLabel() {
        return GoodsListLabel;
    }

    public void setGoodsListLabel(JLabel[] goodsListLabel) {
        GoodsListLabel = goodsListLabel;
    }

    public GoodsMouslisten[] getGoodsMouslistens() {
        return goodsMouslistens;
    }

    public void setGoodsMouslistens(GoodsMouslisten[] goodsMouslistens) {
        this.goodsMouslistens = goodsMouslistens;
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

    public GoodPanelBtn getBtnchangepwd() {
        return btnchangepwd;
    }

    public void setBtnchangepwd(GoodPanelBtn btnchangepwd) {
        this.btnchangepwd = btnchangepwd;
    }

    public GoodPanelBtn getBtnunlock() {
        return btnunlock;
    }

    public void setBtnunlock(GoodPanelBtn btnunlock) {
        this.btnunlock = btnunlock;
    }

    public GoodPanelBtn getBtnlock() {
        return btnlock;
    }

    public void setBtnlock(GoodPanelBtn btnlock) {
        this.btnlock = btnlock;
    }

    public goodbtn[] getBtnrights() {
        return btnrights;
    }

    public void setBtnrights(goodbtn[] btnrights) {
        this.btnrights = btnrights;
    }

    public JLabel getLabGemIntensify() {
        return labGemIntensify;
    }

    public void setLabGemIntensify(JLabel labGemIntensify) {
        this.labGemIntensify = labGemIntensify;
    }

    public JLabel[] getChoseGoodsJLabel() {
        return choseGoodsJLabel;
    }

    public void setChoseGoodsJLabel(JLabel[] choseGoodsJLabel) {
        this.choseGoodsJLabel = choseGoodsJLabel;
    }

    public TakeOffEquipmentMouslisten[] getChoseGoodsMouslistens() {
        return choseGoodsMouslistens;
    }

    public void setChoseGoodsMouslistens(TakeOffEquipmentMouslisten[] choseGoodsMouslistens) {
        this.choseGoodsMouslistens = choseGoodsMouslistens;
    }

    public GoodAndPetLockBtn getBtngoodlock() {
        return btngoodlock;
    }

    public void setBtngoodlock(GoodAndPetLockBtn btngoodlock) {
        this.btngoodlock = btngoodlock;
    }

    public GoodAndPetLockBtn getBtngoodunlock() {
        return btngoodunlock;
    }

    public void setBtngoodunlock(GoodAndPetLockBtn btngoodunlock) {
        this.btngoodunlock = btngoodunlock;
    }

    public FormsOnOffBtn getClearAll() {
        return clearAll;
    }

    public void setClearAll(FormsOnOffBtn clearAll) {
        this.clearAll = clearAll;
    }

    public FormsOnOffBtn getOrderflag() {
        return orderflag;
    }

    public void setOrderflag(FormsOnOffBtn orderflag) {
        this.orderflag = orderflag;
    }

    public GoodPanelBtn getXingpan() {
        return xingpan;
    }

    public void setXingpan(GoodPanelBtn xingpan) {
        this.xingpan = xingpan;
    }

    public GoodPanelBtn getShou() {
        return shou;
    }

    public void setShou(GoodPanelBtn shou) {
        this.shou = shou;
    }
}
