package org.come.xingpan;

import com.tool.btn.FormsOnOffBtn;
import com.tool.image.ImageMixDeal;
import com.tool.role.BaseXingpans;
import com.tool.role.RoleData;
import com.tool.role.RoleProperty;
import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.UIUtils;
import org.come.Frame.MsgJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.GameJpanel;
import org.come.bean.LoginResult;
import org.come.bean.PathPoint;
import org.come.bean.PrivateData;
import org.come.bean.Skill;
import org.come.entity.Goodstable;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserMessUntil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

/**
 * 星盘主面板
 * <p>
 * Title : JpanelXingCardMain
 * </p>
 *
 * @author : HGC
 * @date : 2019年8月6日 上午10:38:11
 * @version : 1.0.0
 */
public class JpanelXingCardMain extends JPanel {

    /**
     * cardBackImg星盘背景图<br>
     * cardImg星图技能图标<br>
     * lockBtn 拥有魂值<br>
     *
     * materialsImgs消耗材料图片<br>
     * radioOneImg单选第一个<br>
     * radioTwoImg单选第二个<br>
     * consumeOneLab消耗栏第一个<br>
     * consumeTwoLab消耗栏第二个<br>
     * starArryBackImg星阵边框<br>
     * starArryImg星阵图片<br>
     */
    private JLabel cardBackImg, cardImg, materialsImgs, radioOneImg, radioTwoImg, consumeOneLab,cardImgMb,
            consumeTwoLab, starArryImg,lockBtn,xpwenzi1,xpwenzi2,xpwenzi3,xpwenzi4,xpwenzi5,xpwenzi6;

    /**
     * lockBtn锁图标11<br>
     * unlockBtn解锁图标12<br>
     * attributeMenuBtn星图按钮1<br>
     * recastMenuBtn强化按钮2<br>
     * cultivateBtn洗练按钮3<br>
     * upgradeBtn星魂按钮4<br>
     * redoBtn屬性按钮5<br>
     * lianStarBtn分解按钮6<br>
     * caozuoBtn坤按钮20<br>天巧 天哭 天暴 天慧 天牢 天牢 8
     * joinBtn艮按钮21<br> 	天损  天罪 天竟 天剑 天寿 7
     * fetchBtn坎按钮22<br>	天退 天究 天微  天杀 天异 6
     * soulBackBtn巽按钮23<br> 天速  天空 天佑  天暗 5
     * exchangeBtn震按钮24<br>天捷 天立 天伤  天孤 天满 4
     * supplementBtn离按钮25<br> 天富 天贵  天英  天威 3
     * deleteBtn兑按钮26<br> 天猛 天雄  天勇 天闲 2
     * transferBtn乾按钮27<br> 天机 天罡 天魁 1
     */
    private BtnStarCard  unlockBtn, attributeMenuBtn, recastMenuBtn, cultivateBtn, lianStarBtn, upgradeBtn,
            redoBtn, caozuoBtn, joinBtn, fetchBtn, soulBackBtn, exchangeBtn, supplementBtn, deleteBtn, transferBtn,dazhaoBtn;

    /**
     * materialsLab拥有材料12个格子<br>
     * starCardLab拥有材料24个格子<br>
     */
    private JLabel[] materialsLab,gemBackImg, gemImg;


    /**
     * 大菜单项标识 <br>
     * 1星图菜单按钮标识<br>
     * 2强化菜单按钮标识<br>
     * 3洗练<br>
     */
    private int bigType = 1;

    /**
     * 星盘标识<br>
     * 1-8 8个星盘<br>
     * 默认1<br>
     */
    private int radioType = 1;

    /** 当前选中的星卡Id */
    private BigDecimal chooseStarCardId;
    /** 当前选中的材料Id */
    private BigDecimal chooseMaterialsId;

    /** 消耗金钱 */
    private JLabel money;

    private long materialType = 0;

    //点亮坐标
//    JLabel dianliang1,dianliang2,dianliang3,dianliang4,dianliang5,dianliang6;
    JLabel[] dianliang;
    public JpanelXingCardMain() {
        setPreferredSize(new Dimension(700, 425));
        setOpaque(false);
        setLayout(null);

        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 122);
        offBtn.setBounds(600, 10, 25, 25);
        this.add(offBtn);
        //八卦
        test();
        //闪星
        shanxing();
        //星魂点亮
        dianliang();
        //流光1
        test1();
        /** 添加组件 */
        //强化
        getGemImg();//实际等级 强化
        getGemBackImg();//全部等级 强化
        getRadioTwoImg();//道具图标
        getRadioOneImg(); //道具数量



        //星图
        getCardImg();//技能图标
        //星魂文字名
        getXpwenzi1();
        getXpwenzi2();
        getXpwenzi3();
        getXpwenzi4();
        getXpwenzi5();
        getXpwenzi6();
        //闪电连线
        shandian();
        //炼化
        getConsumeOneLab();//炼化属性
        getConsumeTwoLab();//炼化属性2
        getMaterialsImgs();//显示消耗
        getLockBtn();//实际拥有

        //激活按钮 强化 洗练按钮
        getLianStarBtn();
        //8个背景图
        getCardBackImg(); //背景图8 按钮切换背景
        //1-8 卦象按钮
        getCaozuoBtn();//8
        getJoinBtn();//7
        getFetchBtn();//6
        getSoulBackBtn();//5
        getExchangeBtn();//4
        getSupplementBtn();//3
        getDeleteBtn();//2
        getTransferBtn();//1
        //大招
        getDazhaoBtn();
        //其他按钮 b381-385
        getAttributeMenuBtn();
        getRecastMenuBtn();
        getCultivateBtn();
        getUpgradeBtn();
        getRedoBtn();




        getUnlockBtn();
        changeBigMenuLeftView1(1);//首次打开显示星图
        updateData();
    }
    String[] names=new String[]{"天巧","天笨","天暴","天慧","天牢","天败","天损","天罪","天竟","天剑","天寿","天退","天究","天微","天杀","天异"
            ,"天速","天空","天佑","天暗","天捷","天立","天伤","天孤","天满","天富","天责","天英","天威","天猛","天雄","天勇","天闲","天机","天罡","天魁"};
    int[] x={400,408,258,328,270,318,289,338,314,394,376,408,320,258,275,363,350,299,260,280,347,427,363,369,313,400,374,309,317,407,362,276,269,395,307,275};
    int[] y={139,178,210,198,170,132,219,226,188,158,110,135,228,245,185,110,225,250,196,120,249,190,177,126,126,267,197,155,106,139,196,251,200,190,230,158};
    private void dianliang() {
        dianliang=new JLabel[36];
        for (int i = 0; i < dianliang.length; i++) {
            dianliang[i] = new JLabel();
            dianliang[i].setIcon(icon2);
            dianliang[i].addMouseListener(new MListener(i,names[i]));
            dianliang[i].setBounds(x[i], y[i], 20 ,20);
            this.add(dianliang[i]);
        }
    }

    //处理激活按钮
    public void updateData() {
        try {
            PrivateData data = RoleData.getRoleData().getPrivateData();
            String[] vs = data.getSkill("X");
            Skill skill = UserMessUntil.getskill1(getCardImg().getText());
            if(vs==null || skill==null){
                getCardImgMb().setBounds(getCardImg().getBounds());
                getLianStarBtn().setText(getBigType()==2?"强化":getBigType()==3?"洗练":"激活");
                if(getBigType()==1)
                    getCardImgMb().setIcon(CutButtonImage.getImage("img/soaringSkill/蒙版w34,h34.png", 50, 50));
                else
                    getCardImgMb().setIcon(null);
                getLianStarBtn().setColors(UIUtils.COLOR_BTNPUTONG);
                getLianStarBtn().setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
            }
            if (vs != null && skill != null) {
                for (int i = 0; i < vs.length; i++) {
                    if (vs[i].startsWith(skill.getSkillid())) {
                        getCardImgMb().setIcon(null);
                        getLianStarBtn().setText(getBigType()==2?"强化":getBigType()==3?"洗练":"已激活");
                        getLianStarBtn().setColors(UIUtils.COLOR_BTNPUTONG);
                        getLianStarBtn().setIcon(null);
                        getLianStarBtn().setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                        return;
                    }else{
                        getCardImgMb().setBounds(getCardImg().getBounds());
                        if(getBigType()==1)
                            getCardImgMb().setIcon(CutButtonImage.getImage("img/soaringSkill/蒙版w34,h34.png", 50, 50));
                        else
                            getCardImgMb().setIcon(null);
                        getLianStarBtn().setText(getBigType()==2?"强化":getBigType()==3?"洗练":"激活");
                        getLianStarBtn().setColors(UIUtils.COLOR_BTNPUTONG);
                        getLianStarBtn().setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                    }
                }
            }
        }catch (Exception e){
            System.out.println(e);
        }
    }

    Sprite shanxin=SpriteFactory.VloadSprite("resource/bang/XPBackTX.tcp", null);
    JLabel sx ;
    private void shanxing() {
        if(sx==null) {
            sx = new JLabel() {
                @Override
                protected void paintComponent(Graphics g) {
                    shanxin.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                    shanxin.draw(g, 150, 135);
                }
            };
            sx.setBounds(200,70, 290, 290);
            this.add(sx);
        }
    }

    Sprite xinpanTX1=SpriteFactory.VloadSprite("resource/bang/XPJH1.tcp", null);
    Sprite xinpanTX2=SpriteFactory.VloadSprite("resource/bang/XPJH5.tcp", null);
    Sprite xinpanTX3=SpriteFactory.VloadSprite("resource/bang/XPJH4.tcp", null);
    Sprite xinpanTX4=SpriteFactory.VloadSprite("resource/bang/XPJH3.tcp", null);
    Sprite xinpanTX5=SpriteFactory.VloadSprite("resource/bang/XPJH2.tcp", null);
    Sprite xinpanTX6=SpriteFactory.VloadSprite("resource/bang/XPJH6.tcp", null);
    Sprite xinpanTX7=SpriteFactory.VloadSprite("resource/bang/XPJH7.tcp", null);
    Sprite xinpanTX8=SpriteFactory.VloadSprite("resource/bang/XPJH8.tcp", null);
    JLabel tx1 ;
    private void test1() {
        if(tx1==null) {
            tx1 = new JLabel() {
                @Override
                protected void paintComponent(Graphics g) {
                    if(radioType==8) {
                        xinpanTX1.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                        xinpanTX1.draw(g, 97, 15);
                    }else if(radioType==1){
                        xinpanTX2.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                        xinpanTX2.draw(g, 97, 15);
                    }else if(radioType==2){
                        xinpanTX3.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                        xinpanTX3.draw(g, 97, 15);
                    }else if(radioType==3){
                        xinpanTX4.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                        xinpanTX4.draw(g, 97, 15);
                    }else if(radioType==4){
                        xinpanTX5.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                        xinpanTX5.draw(g, 97, 15);
                    }else if(radioType==5){
                        xinpanTX6.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                        xinpanTX6.draw(g, 97, 15);
                    }else if(radioType==6){
                        xinpanTX7.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                        xinpanTX7.draw(g, 97, 15);
                    }else if(radioType==7){
                        xinpanTX8.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                        xinpanTX8.draw(g, 97, 15);
                    }
                }
            };
//            tx1.setBounds(180, 10, 290, 290);
            this.add(tx1);
        }
    }



    /**
     * 大菜单项切换面板
     *1:星图,2:强化,3:炼化
     * @param
     */
    public void changeBigMenuLeftView1(int type) {
        bigType = type;
        if(bigType==1){
            getLianStarBtn().setVisible(false);
        }else{
            getLianStarBtn().setVisible(true);
        }
        viewRecastMenuBtn(bigType == 2?true:false);
        viewAttributeMenuBtn(bigType == 1?true:false);
        viewCultivateBtn(bigType == 3?true:false);
    }

    /**
     * 主页星图显示
     *
     * @param
     */
    public void viewAttributeMenuBtn(boolean type) {
        cardImg.setVisible(type);
        xpwenzi1.setVisible(false);
        xpwenzi2.setVisible(false);
        xpwenzi3.setVisible(false);
        xpwenzi4.setVisible(false);
        xpwenzi5.setVisible(false);
        xpwenzi6.setVisible(false);
        for(JLabel jl:dianliang){
            jl.setVisible(false);
        }
        if(type){
            getCardBackImg().setIcon(CutButtonImage.getImage("inkImg/button/xpbj"+(9-radioType)+".png", 250, 250));
        }else{
            getCardBackImg().setIcon(CutButtonImage.getImage("inkImg/background/xpbj"+(9-radioType)+".png", 250, 250));
        }
        if (radioType==8) {
            xpwenzi1.setText("天魁");
            xpwenzi1.setBounds(270, 140, 40 ,20);
            xpwenzi2.setText("天罡");
            xpwenzi2.setBounds(308, 210, 40 ,20);
            xpwenzi3.setText("天机");
            xpwenzi3.setBounds(400, 175, 40 ,20);
            xpwenzi1.setVisible(type);
            xpwenzi2.setVisible(type);
            xpwenzi3.setVisible(type);
            extracted(33, 35, type);
            //流光特效
            tx1.setBounds(180, 10, 290, 290);
            //技能图标位置
            cardImg.setBounds(325, 105, 50, 50);
            cardImgMb.setBounds(325, 105, 50, 50);
        }else if(radioType==4) {
            xpwenzi1.setText("天暗");
            xpwenzi1.setBounds(300, 110, 40 ,20);
            xpwenzi2.setText("天佑");
            xpwenzi2.setBounds(258, 180, 40 ,20);
            xpwenzi3.setText("天空");
            xpwenzi3.setBounds(297, 230, 40 ,20);
            xpwenzi4.setText("天速");
            xpwenzi4.setBounds(348, 206, 40 ,20);
            xpwenzi1.setVisible(type);
            xpwenzi2.setVisible(type);
            xpwenzi3.setVisible(type);
            xpwenzi4.setVisible(type);
            extracted(16, 19, type);
            tx1.setBounds(307, 20, 290, 290);
            cardImg.setBounds(380, 125, 50, 50);
            cardImgMb.setBounds(380, 125, 50, 50);
        }else if(radioType==3) {
            xpwenzi1.setText("天异");
            xpwenzi1.setBounds(355, 92, 40 ,20);
            xpwenzi2.setText("天杀");
            xpwenzi2.setBounds(274, 165, 40 ,20);
            xpwenzi3.setText("天微");
            xpwenzi3.setBounds(253, 225, 40 ,20);
            xpwenzi4.setText("天究");
            xpwenzi4.setBounds(320, 210, 40 ,20);
            xpwenzi5.setText("天退");
            xpwenzi5.setBounds(405, 115, 40 ,20);
            xpwenzi1.setVisible(type);
            xpwenzi2.setVisible(type);
            xpwenzi3.setVisible(type);
            xpwenzi4.setVisible(type);
            xpwenzi5.setVisible(type);
            extracted(11, 15, type);
            tx1.setBounds(378, 120, 290, 290);
            cardImg.setBounds(410, 180, 50, 50);
            cardImgMb.setBounds(410, 180, 50, 50);
        }else if(radioType==2) {
            xpwenzi1.setText("天寿");
            xpwenzi1.setBounds(350, 105, 40 ,20);
            xpwenzi2.setText("天剑");
            xpwenzi2.setBounds(390, 142, 40 ,20);
            xpwenzi3.setText("天竟");
            xpwenzi3.setBounds(310, 170, 40 ,20);
            xpwenzi4.setText("天罪");
            xpwenzi4.setBounds(337, 210, 40 ,20);
            xpwenzi5.setText("天损");
            xpwenzi5.setBounds(285, 200, 40 ,20);
            xpwenzi1.setVisible(type);
            xpwenzi2.setVisible(type);
            xpwenzi3.setVisible(type);
            xpwenzi4.setVisible(type);
            xpwenzi5.setVisible(type);
            extracted(6, 10, type);
            tx1.setBounds(312, 245, 290, 290);
            //技能图标位置
            cardImg.setBounds(380, 245, 50, 50);
            cardImgMb.setBounds(380, 245, 50, 50);
        }else if(radioType==1) {
            xpwenzi1.setText("天败");
            xpwenzi1.setBounds(314, 112, 40 ,20);
            xpwenzi2.setText("天牢");
            xpwenzi2.setBounds(267, 152, 40 ,20);
            xpwenzi3.setText("天慧");
            xpwenzi3.setBounds(325, 180, 40 ,20);
            xpwenzi4.setText("天暴");
            xpwenzi4.setBounds(257, 192, 40 ,20);
            xpwenzi5.setText("天笨");
            xpwenzi5.setBounds(406, 160, 40 ,20);
            xpwenzi6.setText("天巧");
            xpwenzi6.setBounds(397, 120, 40 ,20);
            xpwenzi1.setVisible(type);
            xpwenzi2.setVisible(type);
            xpwenzi3.setVisible(type);
            xpwenzi4.setVisible(type);
            xpwenzi5.setVisible(type);
            xpwenzi6.setVisible(type);
            extracted(0, 5, type);
            tx1.setBounds(195, 323, 290, 290);
            //技能图标位置
            cardImg.setBounds(325, 245, 50, 50);
            cardImgMb.setBounds(325, 245, 50, 50);
        }else if(radioType==5) {
            xpwenzi1.setText("天满");
            xpwenzi1.setBounds(290, 115, 40 ,20);
            xpwenzi2.setText("天孤");
            xpwenzi2.setBounds(350, 110, 40 ,20);
            xpwenzi3.setText("天伤");
            xpwenzi3.setBounds(360, 155, 40 ,20);
            xpwenzi4.setText("天立");
            xpwenzi4.setBounds(420, 170, 40 ,20);
            xpwenzi5.setText("天捷");
            xpwenzi5.setBounds(345, 230, 40 ,20);
            xpwenzi1.setVisible(type);
            xpwenzi2.setVisible(type);
            xpwenzi3.setVisible(type);
            xpwenzi4.setVisible(type);
            xpwenzi5.setVisible(type);
            extracted(20, 24, type);
            tx1.setBounds(88, 250, 290, 290);
            cardImg.setBounds(275, 245, 50, 50);
            cardImgMb.setBounds(275, 245, 50, 50);
        }else if(radioType==6) {
            xpwenzi1.setText("天威");
            xpwenzi1.setBounds(315, 90, 40 ,20);
            xpwenzi2.setText("天英");
            xpwenzi2.setBounds(285, 160, 40 ,20);
            xpwenzi3.setText("天贵");
            xpwenzi3.setBounds(373, 175, 40 ,20);
            xpwenzi4.setText("天富");
            xpwenzi4.setBounds(400, 247, 40 ,20);
            xpwenzi1.setVisible(type);
            xpwenzi2.setVisible(type);
            xpwenzi3.setVisible(type);
            xpwenzi4.setVisible(type);
            extracted(25, 28, type);
            tx1.setBounds(62, 132, 290, 290);
            cardImg.setBounds(250, 190, 50, 50);
            cardImgMb.setBounds(250, 190, 50, 50);
        }else if(radioType==7) {
            xpwenzi1.setText("天闲");
            xpwenzi1.setBounds(265, 180, 40 ,20);
            xpwenzi2.setText("天勇");
            xpwenzi2.setBounds(275, 235, 40 ,20);
            xpwenzi3.setText("天雄");
            xpwenzi3.setBounds(360, 177, 40 ,20);
            xpwenzi4.setText("天猛");
            xpwenzi4.setBounds(400, 120, 40 ,20);
            xpwenzi1.setVisible(type);
            xpwenzi2.setVisible(type);
            xpwenzi3.setVisible(type);
            xpwenzi4.setVisible(type);
            extracted(29, 32, type);
            tx1.setBounds(84, 22, 290, 290);
            cardImg.setBounds(280, 125, 50, 50);
            cardImgMb.setBounds(280, 125, 50, 50);
        }
    }

    private void extracted(int x, int x1, boolean type) {
        LoginResult loginResult = RoleData.getRoleData().getLoginResult();
        for (int i = 0; i < dianliang.length; i++) {
            if (i >= x && i <= x1) {
                dianliang[i].setVisible(type);
                if (loginResult.getXingpans() != null) {
                    String[] vv = loginResult.getXingpans().split("\\|");
                    for (int j = 0; j < vv.length; j++) {
                        String[] vvv = vv[j].split("_");
                        if (vvv[0].equals(radioType + "")) {
                            String[] vvvv = vvv[1].split("=");
                            for (int u = 0; u < vvvv.length; u++) {
                                dianliang[Integer.valueOf(vvvv[u]) - 1].setIcon(icon1);
                            }
                        }
                    }
                }
                Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(51000+i));
                int goodNum = GoodsListFromServerUntil.getGoodNum(goodstable.getGoodsid());
                if(goodNum>0){
                    if(dianliang[i].getIcon()!=icon1){
                        dianliang[i].setIcon(icon3);
                    }
                }
            }
        }
    }

    /**
     * 主页强化显示
     *  true false
     */
    public void viewRecastMenuBtn(boolean type) {
        radioOneImg.setVisible(false);
        radioTwoImg.setVisible(false);
        for (int v = 0; v < 15; v++) {
            gemImg[v].setVisible(false);
        }
        radioOneImg.setText("暂未激活");
        radioOneImg.setVisible(type);
        Vector<BaseXingpans> xingpansVector = RoleProperty.getRoleProperty().xingpanVector;
        int number=6;
        if(radioType==2||radioType==3||radioType==5)number=5;
        if(radioType==4||radioType==6||radioType==7)number=4;
        if(radioType==8)number=3;
        for (int z = 0; z < xingpansVector.size(); z++) {
            BaseXingpans baseXingpans = xingpansVector.get(z);
            if (baseXingpans.getBh()==radioType&&baseXingpans.getExp().split("=").length==number) {
                int vvvv=baseXingpans.getXs();
                int shul = 1;
                for (int v = 0; v < vvvv; v++) {
                    gemImg[v].setVisible(type);
                }
                if(vvvv==0||vvvv==5||vvvv==10) {
                    shul = 1;
                }else if(vvvv==1||vvvv==6||vvvv==11) {
                    shul = 2;
                }else if(vvvv==2||vvvv==7||vvvv==12) {
                    shul = 3;
                }else if(vvvv==3||vvvv==8||vvvv==13) {
                    shul = 4;
                }else if(vvvv==4||vvvv==9||vvvv==14) {
                    shul = 5;
                }
                if(vvvv<5) {
                    radioTwoImg.setIcon(CutButtonImage.getImage("img/item/xplansj.png", 60, 60));
                    radioTwoImg.setText("99001");
                    Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(99001));
                    int goodNum = GoodsListFromServerUntil.getGoodNum(goodstable.getGoodsid());
                    radioOneImg.setText(goodNum+"/"+shul);
                }else if(vvvv<10) {
                    radioTwoImg.setIcon(CutButtonImage.getImage("img/item/xplvsj.png", 60, 60));
                    radioTwoImg.setText("99002");
                    Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(99002));
                    int goodNum = GoodsListFromServerUntil.getGoodNum(goodstable.getGoodsid());
                    radioOneImg.setText(goodNum+"/"+shul);
                }else if(vvvv<15) {
                    radioTwoImg.setIcon(CutButtonImage.getImage("img/item/xphsj.png", 60, 60));
                    radioTwoImg.setText("99003");
                    Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(99003));
                    int goodNum = GoodsListFromServerUntil.getGoodNum(goodstable.getGoodsid());
                    radioOneImg.setText(goodNum+"/"+shul);
                }else if(vvvv >= 15){
                    radioTwoImg.setIcon(CutButtonImage.getImage("img/item/xphsj.png", 60, 60));
                    radioTwoImg.setText("99003");
                    radioOneImg.setText("强化已满");
                }
                radioOneImg.setVisible(type);
                radioTwoImg.setVisible(type);
            }
        }
        for (int i = 0; i < gemBackImg.length; i++) {
            gemBackImg[i].setVisible(type);
        }

    }

    /**
     * 炼化页面显示
     *
     * @param type
     */
    public void viewCultivateBtn(boolean type) {
        lockBtn.setVisible(false);
        money.setVisible(false);
        materialsImgs.setVisible(false);
        consumeOneLab.setText("");
        consumeTwoLab.setText("");
        materialsImgs.setText("暂未激活");
        materialsImgs.setVisible(type);
        int number=6;
        if(radioType==2||radioType==3||radioType==5)number=5;
        if(radioType==4||radioType==6||radioType==7)number=4;
        if(radioType==8)number=3;
        Vector<BaseXingpans> xingpansVector = RoleProperty.getRoleProperty().xingpanVector;
        for (int z = 0; z < xingpansVector.size(); z++) {
            BaseXingpans baseXingpans = xingpansVector.get(z);
            if (baseXingpans.getBh()==radioType&&baseXingpans.getExp().split("=").length==number) {
                String shuk=baseXingpans.getKey();//当前属性名
                double shuy=baseXingpans.getKeyValue();//当前属性数值
                String shuk1=baseXingpans.getKey1();//当前属性名
                double shuy1=baseXingpans.getKeyValue1();//当前属性数值
                consumeOneLab.setText(shuk+": "+String.format("%.2f",shuy));
                consumeTwoLab.setText(shuk1+": "+String.format("%.2f",shuy1));
                consumeOneLab.setVisible(type);
                consumeTwoLab.setVisible(type);

                //消耗
                materialsImgs.setText("消耗魂值: "+(radioType*10));
                BigDecimal big = RoleData.getRoleData().getLoginResult().getScoretype("魂值") != null ? RoleData
                        .getRoleData().getLoginResult().getScoretype("魂值")
                        : new BigDecimal(0);
                lockBtn.setText("拥有魂值: "+big.toString());
                lockBtn.setVisible(type);
                money.setVisible(type);
            }
        }

    }

    /**服务器刷新面板*/
    public void serverRefreshView(BaseXingpans baseXingpans){
        int vvv = baseXingpans.getXs();
        int vvvv = baseXingpans.getBh();
        if (vvvv == radioType&&bigType==2) {
            for (int v = 0; v < vvv; v++) {
                gemImg[v].setVisible(true);
            }
            int shul = 1;
            if(vvvv==0||vvvv==5||vvvv==10) {
                shul = 1;
            }else if(vvvv==1||vvvv==6||vvvv==11) {
                shul = 2;
            }else if(vvvv==2||vvvv==7||vvvv==12) {
                shul = 3;
            }else if(vvvv==3||vvvv==8||vvvv==13) {
                shul = 4;
            }else if(vvvv==4||vvvv==9||vvvv==14) {
                shul = 5;
            }
            if(vvvv<5) {
                radioTwoImg.setIcon(CutButtonImage.getImage("img/item/xplansj.png", 60, 60));
                radioTwoImg.setText("99001");
                Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(99001));
                int goodNum = GoodsListFromServerUntil.getGoodNum(goodstable.getGoodsid());
                radioOneImg.setText(goodNum+"/"+shul);
            }else if(vvvv<10) {
                radioTwoImg.setIcon(CutButtonImage.getImage("img/item/xplvsj.png", 60, 60));
                radioTwoImg.setText("99002");
                Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(99002));
                int goodNum = GoodsListFromServerUntil.getGoodNum(goodstable.getGoodsid());
                radioOneImg.setText(goodNum+"/"+shul);
            }else if(vvvv<15) {
                radioTwoImg.setIcon(CutButtonImage.getImage("img/item/xphsj.png", 60, 60));
                radioTwoImg.setText("99003");
                Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(99003));
                int goodNum = GoodsListFromServerUntil.getGoodNum(goodstable.getGoodsid());
                radioOneImg.setText(goodNum+"/"+shul);
            }else if(vvvv >= 15){
                radioTwoImg.setText("强化已满");
            }

        }

        consumeOneLab.setText(baseXingpans.getKey()+": "+String.format("%.2f", baseXingpans.getKeyValue()));
        consumeTwoLab.setText(baseXingpans.getKey1()+": "+String.format("%.2f", baseXingpans.getKeyValue1()));
        changeBigMenuLeftView1(bigType);

    }


    private ImageIcon iconBack;
    private ImageIcon iconLeft;
    private ImageIcon iconRight;
    // 名字背景
    private ImageIcon iconName;
    // 线
    private ImageIcon iconWire;



    public ImageIcon getIconBack() {
        return iconBack;
    }

    public void setIconBack(ImageIcon iconBack) {
        this.iconBack = iconBack;
    }

    public ImageIcon getIconLeft() {
        return iconLeft;
    }

    public void setIconLeft(ImageIcon iconLeft) {
        this.iconLeft = iconLeft;
    }

    public ImageIcon getIconRight() {
        return iconRight;
    }

    public void setIconRight(ImageIcon iconRight) {
        this.iconRight = iconRight;
    }

    public ImageIcon getIconName() {
        return iconName;
    }

    public void setIconName(ImageIcon iconName) {
        this.iconName = iconName;
    }

    public ImageIcon getIconWire() {
        return iconWire;
    }

    public void setIconWire(ImageIcon iconWire) {
        this.iconWire = iconWire;
    }


    public JLabel getCardBackImg() {
        if (cardBackImg == null) {
            cardBackImg = new JLabel();
            cardBackImg.setBounds(227, 70, 274, 274);
            cardBackImg.setIcon(CutButtonImage.getImage("inkImg/button/xpbj8.png", 250, 250));
            // cardBackImg.setOpaque(false);
            this.add(cardBackImg);
        }
        return cardBackImg;
    }
    long ll=0;
    public void test() {
        if(taiji1==null) {
            taiji1 = new JLabel() {
                @Override
                protected void paintComponent(Graphics g) {
                    if(ll<1600){
                        taiji.updateToTime(ll+=28, 0);
                        taiji.draw(g, 150, 135);
                    }
                }
            };
            taiji1.setBounds(200, 70, 290, 290);
            this.add(taiji1);
        }
    }
    private Sprite x186=SpriteFactory.VloadSprite("resource/bang/line/星盘8-6.was", null);
    private Sprite x185=SpriteFactory.VloadSprite("resource/bang/line/星盘8-5.was", null);
    private Sprite x184=SpriteFactory.VloadSprite("resource/bang/line/星盘8-4.was", null);
    private Sprite x183=SpriteFactory.VloadSprite("resource/bang/line/星盘8-3.was", null);
    private Sprite x182=SpriteFactory.VloadSprite("resource/bang/line/星盘8-2.was", null);
    private Sprite x181=SpriteFactory.VloadSprite("resource/bang/line/星盘8-1.was", null);
    private Sprite x271=SpriteFactory.VloadSprite("resource/bang/line/星盘7-1.was", null);
    private Sprite x272=SpriteFactory.VloadSprite("resource/bang/line/星盘7-2.was", null);
    private Sprite x273=SpriteFactory.VloadSprite("resource/bang/line/星盘7-3.was", null);
    private Sprite x274=SpriteFactory.VloadSprite("resource/bang/line/星盘7-4.was", null);
    private Sprite x275=SpriteFactory.VloadSprite("resource/bang/line/星盘7-5.was", null);

    private Sprite x361=SpriteFactory.VloadSprite("resource/bang/line/星盘6-1.was", null);
    private Sprite x362=SpriteFactory.VloadSprite("resource/bang/line/星盘6-2.was", null);
    private Sprite x363=SpriteFactory.VloadSprite("resource/bang/line/星盘6-3.was", null);
    private Sprite x364=SpriteFactory.VloadSprite("resource/bang/line/星盘6-4.was", null);
    private Sprite x365=SpriteFactory.VloadSprite("resource/bang/line/星盘6-5.was", null);
    private Sprite x366=SpriteFactory.VloadSprite("resource/bang/line/星盘6-6.was", null);

    private Sprite x451=SpriteFactory.VloadSprite("resource/bang/line/星盘5-1.was", null);
    private Sprite x452=SpriteFactory.VloadSprite("resource/bang/line/星盘5-2.was", null);
    private Sprite x453=SpriteFactory.VloadSprite("resource/bang/line/星盘5-3.was", null);
    private Sprite x541=SpriteFactory.VloadSprite("resource/bang/line/星盘4-1.was", null);
    private Sprite x542=SpriteFactory.VloadSprite("resource/bang/line/星盘4-2.was", null);
    private Sprite x543=SpriteFactory.VloadSprite("resource/bang/line/星盘4-3.was", null);
    private Sprite x544=SpriteFactory.VloadSprite("resource/bang/line/星盘4-4.was", null);

    private Sprite x631=SpriteFactory.VloadSprite("resource/bang/line/星盘3-1.was", null);
    private Sprite x632=SpriteFactory.VloadSprite("resource/bang/line/星盘3-2.was", null);
    private Sprite x633=SpriteFactory.VloadSprite("resource/bang/line/星盘3-3.was", null);

    private Sprite x721=SpriteFactory.VloadSprite("resource/bang/line/星盘2-1.was", null);
    private Sprite x722=SpriteFactory.VloadSprite("resource/bang/line/星盘2-2.was", null);
    private Sprite x723=SpriteFactory.VloadSprite("resource/bang/line/星盘2-3.was", null);
    private Sprite x724=SpriteFactory.VloadSprite("resource/bang/line/星盘2-4.was", null);

    private Sprite x811=SpriteFactory.VloadSprite("resource/bang/line/星盘1-1.was", null);
    private Sprite x812=SpriteFactory.VloadSprite("resource/bang/line/星盘1-2.was", null);
    public void shandian() {
        if(shand==null) {
            shand = new JLabel() {
                @Override
                protected void paintComponent(Graphics g) {
                    if(bigType==1) {
                        if (radioType == 1) {
                            //1, 天巧:0 天笨:1 星盘8-5.was
                            if (dianliang[0].getIcon().equals(icon1) && dianliang[1].getIcon().equals(icon1)) {
                                x185.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x185.draw(g, 217, 100);
                            }
                            //天爆:2 天牢:4    星盘8-3.was
                            if (dianliang[2].getIcon().equals(icon1) && dianliang[4].getIcon().equals(icon1)) {
                                x183.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x183.draw(g, 77, 132);
                            }
                            //天慧:3 天牢:4	  星盘8-2.was
                            if (dianliang[3].getIcon().equals(icon1) && dianliang[4].getIcon().equals(icon1)) {
                                x182.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x182.draw(g, 107, 125);
                            }
                            //天败:5 天牢:4    星盘8-1.was
                            if (dianliang[5].getIcon().equals(icon1) && dianliang[4].getIcon().equals(icon1)) {
                                x181.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x181.draw(g, 107, 91);
                            }
                            //天败:5 天巧:0    星盘8-6.was
                            if (dianliang[5].getIcon().equals(icon1) && dianliang[0].getIcon().equals(icon1)) {
                                x186.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x186.draw(g, 168, 75);
                            }
                            //天慧:3 天笨:1    星盘8-4.was
                            if (dianliang[1].getIcon().equals(icon1) && dianliang[3].getIcon().equals(icon1)) {
                                x184.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x184.draw(g, 176, 132);
                            }
                        }
                        if (radioType == 2) {
                            // 天剑:9 天寿:10   星盘7-1.was
                            if (dianliang[9].getIcon().equals(icon1) && dianliang[10].getIcon().equals(icon1)) {
                                x271.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x271.draw(g, 197, 83);
                            }
                            //天剑:9 天竟:8    星盘7-2.was
                            if (dianliang[9].getIcon().equals(icon1) && dianliang[8].getIcon().equals(icon1)) {
                                x272.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x272.draw(g, 162, 116);
                            }
                            // 天损:6 天竟:8    星盘7-3.was
                            if (dianliang[6].getIcon().equals(icon1) && dianliang[8].getIcon().equals(icon1)) {
                                x273.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x273.draw(g, 112, 152);
                            }
                            //天竟:8 天罪:7    星盘7-4.was
                            if (dianliang[7].getIcon().equals(icon1) && dianliang[8].getIcon().equals(icon1)) {
                                x274.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x274.draw(g, 138, 155);
                            }
                            //天剑:9 天罪:7    星盘7-5.was
                            if (dianliang[7].getIcon().equals(icon1) && dianliang[9].getIcon().equals(icon1)) {
                                x275.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x275.draw(g, 179, 135);
                            }
                        }
                        if (radioType == 3) {
                            if (dianliang[13].getIcon().equals(icon1) && dianliang[14].getIcon().equals(icon1)) {
                                x363.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x363.draw(g, 78, 155);
                            }
                            if (dianliang[12].getIcon().equals(icon1) && dianliang[14].getIcon().equals(icon1)) {
                                x362.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x362.draw(g, 103, 152);
                            }
                            if (dianliang[12].getIcon().equals(icon1) && dianliang[13].getIcon().equals(icon1)) {
                                x364.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x364.draw(g, 110, 175);
                            }
                            if (dianliang[11].getIcon().equals(icon1) && dianliang[15].getIcon().equals(icon1)) {
                                x366.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x366.draw(g, 190, 63);
                            }
                            if (dianliang[14].getIcon().equals(icon1) && dianliang[15].getIcon().equals(icon1)) {
                                x361.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x361.draw(g, 129, 88);
                            }
                            if (dianliang[11].getIcon().equals(icon1) && dianliang[12].getIcon().equals(icon1)) {
                                x365.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x365.draw(g, 172, 127);
                            }
                        }
                        if (radioType == 4) {
                            if (dianliang[18].getIcon().equals(icon1) && dianliang[19].getIcon().equals(icon1)) {
                                x451.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x451.draw(g, 80, 100);
                            }
                            if (dianliang[18].getIcon().equals(icon1) && dianliang[17].getIcon().equals(icon1)) {
                                x452.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x452.draw(g, 93, 167);
                            }
                            if (dianliang[16].getIcon().equals(icon1) && dianliang[17].getIcon().equals(icon1)) {
                                x453.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x453.draw(g, 137, 177);
                            }
                        }
                        if (radioType == 5) {
                            if (dianliang[23].getIcon().equals(icon1) && dianliang[24].getIcon().equals(icon1)) {
                                x541.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x541.draw(g, 147, 67);
                            }
                            if (dianliang[23].getIcon().equals(icon1) && dianliang[22].getIcon().equals(icon1)) {
                                x542.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x542.draw(g, 177, 95);
                            }
                            if (dianliang[21].getIcon().equals(icon1) && dianliang[22].getIcon().equals(icon1)) {
                                x543.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x543.draw(g, 202, 124);
                            }
                            if (dianliang[21].getIcon().equals(icon1) && dianliang[20].getIcon().equals(icon1)) {
                                x544.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x544.draw(g, 197, 163);
                            }
                        }
                        if (radioType == 6) {
                            if (dianliang[28].getIcon().equals(icon1) && dianliang[27].getIcon().equals(icon1)) {
                                x631.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x631.draw(g, 124, 75);
                            }
                            if (dianliang[26].getIcon().equals(icon1) && dianliang[27].getIcon().equals(icon1)) {
                                x632.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x632.draw(g, 150, 115);
                            }
                            if (dianliang[26].getIcon().equals(icon1) && dianliang[25].getIcon().equals(icon1)) {
                                x633.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x633.draw(g, 200, 175);
                            }
                        }
                        if (radioType == 7) {
                            if (dianliang[29].getIcon().equals(icon1) && dianliang[30].getIcon().equals(icon1)) {
                                x724.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x724.draw(g, 195, 110);
                            }
                            if (dianliang[31].getIcon().equals(icon1) && dianliang[30].getIcon().equals(icon1)) {
                                x722.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x722.draw(g, 135, 162);
                            }
                            if (dianliang[32].getIcon().equals(icon1) && dianliang[30].getIcon().equals(icon1)) {
                                x723.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x723.draw(g, 123, 137);
                            }
                            if (dianliang[32].getIcon().equals(icon1) && dianliang[31].getIcon().equals(icon1)) {
                                x721.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x721.draw(g, 82, 165);
                            }
                        }
                        if (radioType == 8) {
                            if (dianliang[34].getIcon().equals(icon1) && dianliang[35].getIcon().equals(icon1)) {
                                x811.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x811.draw(g, 102, 134);
                            }
                            if (dianliang[34].getIcon().equals(icon1) && dianliang[33].getIcon().equals(icon1)) {
                                x812.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                                x812.draw(g, 162, 150);
                            }
                        }
                    }
                }
            };
            shand.setBounds(200, 70, 290, 290);
            this.add(shand);
        }
    }
    public Sprite getTaiji() {
        return taiji;
    }

    public void setTaiji(Sprite taiji) {
        this.taiji = taiji;
    }

    public void setCardBackImg(JLabel cardBackImg) {
        this.cardBackImg = cardBackImg;
    }

    public JLabel getLockBtn() {
        if (lockBtn == null) {
            lockBtn = new JLabel();
            lockBtn.setBounds(290, 260, 150 ,20);
            lockBtn.setOpaque(false);
            lockBtn.setVisible(false);
            lockBtn.setForeground(Color.white);
            lockBtn.setFont(UIUtils.TEXT_BOLD_FONT);
            this.add(lockBtn);
        }
        return lockBtn;
    }

    public void setLockBtn(JLabel lockBtn) {
        this.lockBtn = lockBtn;
    }

    public BtnStarCard getUnlockBtn() {
//        if (unlockBtn == null) {
//            unlockBtn = new BtnStarCard("inkImg/button/57.png", 1, "", 12, this);
//            unlockBtn.setBounds(38 + 47 + 25 + 25, 68 + 217 - 15 + 7, 18, 18);
//            this.add(unlockBtn);
//        }
        return unlockBtn;
    }

    public void setUnlockBtn(BtnStarCard unlockBtn) {
        this.unlockBtn = unlockBtn;
    }
    //	星图
    public BtnStarCard getAttributeMenuBtn() {
        if (attributeMenuBtn == null) {
            attributeMenuBtn = new BtnStarCard("inkImg/button/B381.png", 1, "", 1, this);
            attributeMenuBtn.setBounds(121, 124, 34, 65);
            this.add(attributeMenuBtn);
        }
        return attributeMenuBtn;
    }

    public void setAttributeMenuBtn(BtnStarCard attributeMenuBtn) {
        this.attributeMenuBtn = attributeMenuBtn;
    }
    //强化
    public BtnStarCard getRecastMenuBtn() {
        if (recastMenuBtn == null) {
            recastMenuBtn = new BtnStarCard("inkImg/button/B382.png", 1, "", 2, this);
            recastMenuBtn.setBounds(121, 188, 34, 52);
            this.add(recastMenuBtn);
        }
        return recastMenuBtn;
    }

    public void setRecastMenuBtn(BtnStarCard recastMenuBtn) {
        this.recastMenuBtn = recastMenuBtn;
    }
    //洗练
    public BtnStarCard getCultivateBtn() {
        if (cultivateBtn == null) {
            cultivateBtn = new BtnStarCard("inkImg/button/B383.png", 1, "", 3, this);
            cultivateBtn.setBounds(121, 240, 34, 67);
            this.add(cultivateBtn);
        }
        return cultivateBtn;
    }

    public void setCultivateBtn(BtnStarCard cultivateBtn) {
        this.cultivateBtn = cultivateBtn;
    }

    public BtnStarCard getLianStarBtn() {
        if (lianStarBtn == null) {
            lianStarBtn = new BtnStarCard("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "激活", 6, this);
            lianStarBtn.setBounds(320, 300, 65, 24);
            this.add(lianStarBtn);
        }
        return lianStarBtn;
    }

    public void setLianStarBtn(BtnStarCard lianStarBtn) {
        this.lianStarBtn = lianStarBtn;
    }

    public BtnStarCard getUpgradeBtn() {
        if (upgradeBtn == null) {
            upgradeBtn = new BtnStarCard("inkImg/button/B384.png", 1, "", 4, this);
            upgradeBtn.setBounds(545,58, 30, 136);
            this.add(upgradeBtn);
        }
        return upgradeBtn;
    }

    public void setUpgradeBtn(BtnStarCard upgradeBtn) {
        this.upgradeBtn = upgradeBtn;
    }

    public BtnStarCard getRedoBtn() {
        if (redoBtn == null) {
            redoBtn = new BtnStarCard("inkImg/button/B385.png", 1, "", 5, this);
            redoBtn.setBounds(545, 225, 30, 136);
            this.add(redoBtn);
        }
        return redoBtn;
    }

    public void setRedoBtn(BtnStarCard redoBtn) {
        this.redoBtn = redoBtn;
    }

    public int getStarCardType() {
        return bigType;
    }

    public void setStarCardType(int starCardType) {
        this.bigType = starCardType;
    }

    public JLabel getCardImgMb() {
        return cardImgMb;
    }

    public void setCardImgMb(JLabel cardImgMb) {
        this.cardImgMb = cardImgMb;
    }

    public JLabel getCardImg() {
        if (cardImg == null) {
            cardImg = new JLabel();
            cardImg.setBounds(325, 245, 50, 50);
            cardImg.setIcon(CutButtonImage.getImage("img/soaringSkill/40×40/23001.png", 50, 50));
            cardImg.setOpaque(false);
            cardImg.setText("源源不绝");
            cardImgMb=new JLabel();
            cardImgMb.setOpaque(false);
            PrivateData data = RoleData.getRoleData().getPrivateData();
            String[] vs = data.getSkill("X");
            Skill skill = UserMessUntil.getskill1(cardImg.getText());
            //星盘技能 激活后去掉蒙版 313611232
            try{
                if(vs==null || skill==null){
                    cardImgMb.setBounds(325, 245, 50, 50);
                    cardImgMb.setIcon(CutButtonImage.getImage("img/soaringSkill/蒙版w34,h34.png", 50, 50));
                    lianStarBtn.setText("激活");
                    lianStarBtn.setColors(UIUtils.COLOR_BTNPUTONG);
                    lianStarBtn.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                }
                if (vs != null && skill != null) {
                    for (int i = 0; i < vs.length; i++) {
                        if (vs[0].startsWith(skill.getSkillid())) {
                            cardImgMb.setIcon(null);
                            lianStarBtn.setColors(UIUtils.COLOR_BTNPUTONG1);
                            lianStarBtn.setText("已激活");
                            lianStarBtn.setIcon(null);
                            lianStarBtn.setIcons(null);
                        }else{
                            cardImgMb.setBounds(325, 245, 50, 50);
                            cardImgMb.setIcon(CutButtonImage.getImage("img/soaringSkill/蒙版w34,h34.png", 50, 50));
                            lianStarBtn.setText("激活");
                            lianStarBtn.setColors(UIUtils.COLOR_BTNPUTONG);
                            lianStarBtn.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                        }
                    }
                }
            }catch (Exception e){
            }
            cardImg.addMouseListener(new MouseAdapter() {

                @Override
                public void mouseEntered(MouseEvent e) {
                    if (cardImg.isVisible()) {
                        Skill skill = UserMessUntil.getskill1(cardImg.getText());
                        if (skill == null) {
                            return;
                        }
                        MsgJframe.getJframe().getJapnel().SM2(skill);
                    }
                }
                @Override
                public void mousePressed(MouseEvent e) {
//                    ChooseNum = num;
//                    if(ChooseNum!= -1&&isB()) {
                        FormsManagement.showForm(126);
                        XingBoxJframe xingBoxJframe = XingBoxJframe.xingBoxJframe();
                        xingBoxJframe.getXingBoxJpanel().setSourceType(1);
                        xingBoxJframe.setBounds(JframeXingCardMain.getJframeSummonEquipMain().getBounds().x+230,JframeXingCardMain.getJframeSummonEquipMain().getBounds().y+130,270,180);
                        xingBoxJframe.getXingBoxJpanel().getOffBtn().setBounds(210,5,25,25);
                        xingBoxJframe.getXingBoxJpanel().setText1x(35);
                        xingBoxJframe.getXingBoxJpanel().setText1y(100);
                        xingBoxJframe.getXingBoxJpanel().setText2x(35);
                        xingBoxJframe.getXingBoxJpanel().setText2y(125);
                        xingBoxJframe.getXingBoxJpanel().setChooseNum(ChooseNum);
                        xingBoxJframe.getXingBoxJpanel().setText1("消耗银两");
                        xingBoxJframe.getXingBoxJpanel().setText2("拥有银两");
                        xingBoxJframe.getXingBoxJpanel().initbtn(JframeXingCardMain.getJframeSummonEquipMain().getBounds().x+230,JframeXingCardMain.getJframeSummonEquipMain().getBounds().y+130,65, 24);

//                    }
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    FormsManagement.HideForm(46);
                }

            });
            this.add(cardImgMb);
            this.add(cardImg);
        }
        return cardImg;
    }

    public void setCardImg(JLabel cardImg) {
        this.cardImg = cardImg;
    }



    public JLabel getMaterialsImgs() {
        if(money==null) {
            money = new JLabel("消耗金额:2000000");
            money.setForeground(Color.white);
            money.setFont(UIUtils.TEXT_NAME_FONT);
            money.setBounds(278, 215, 150, 20);
            money.setVisible(false);
            add(money);
        }
        if (materialsImgs == null) {
            materialsImgs = new JLabel("", SwingConstants.CENTER);
            materialsImgs.setBounds(270, 235, 150 ,20);
            materialsImgs.setOpaque(false);
            materialsImgs.setVisible(false);
            materialsImgs.setForeground(Color.white);
            materialsImgs.setFont(UIUtils.TEXT_NAME_FONT);
            materialsImgs.setText("");
            this.add(materialsImgs);
        }
        return materialsImgs;
    }

    public void setMaterialsImgs(JLabel materialsImgs) {
        this.materialsImgs = materialsImgs;
    }

    public JLabel getRadioOneImg() {
        if (radioOneImg == null) {
            radioOneImg = new JLabel();
            radioOneImg.setBounds(330, 170, 100, 20);
            radioOneImg.setOpaque(false);
            radioOneImg.setForeground(Color.yellow);
            radioOneImg.setFont(UIUtils.TEXT_HY16);
            radioOneImg.setVisible(false);
            //radioOneImg.setIcon(CutButtonImage.getImage("inkImg/button/B118.png", 7, 7));

            if(radioTwoImg.getText().contains("99001")) {
                Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(99001));
                int goodNum = GoodsListFromServerUntil.getGoodNum(goodstable.getGoodsid());
                radioOneImg.setText(goodNum+"/1");
            }else if(radioTwoImg.getText().contains("99002")) {
                Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(99002));
                int goodNum = GoodsListFromServerUntil.getGoodNum(goodstable.getGoodsid());
                radioOneImg.setText(goodNum+"/1");
            }else if(radioTwoImg.getText().contains("99003")) {
                Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(99003));
                int goodNum = GoodsListFromServerUntil.getGoodNum(goodstable.getGoodsid());
                radioOneImg.setText(goodNum+"/1");
            }

//            radioOneImg.addMouseListener(new MouseAdapter() {
//                @Override
//                public void mousePressed(MouseEvent e) {
//                    changeRadioView(1);
//                }
//            });
            this.add(radioOneImg);
        }
        return radioOneImg;
    }

    public void setRadioOneImg(JLabel radioOneImg) {
        this.radioOneImg = radioOneImg;
    }

    public JLabel getRadioTwoImg() {
        if (radioTwoImg == null) {
            radioTwoImg = new JLabel();
            radioTwoImg.setBounds(320, 120, 60, 60);
            radioTwoImg.setOpaque(false);
            radioTwoImg.setVisible(false);
            radioTwoImg.setText("99001");
            radioTwoImg.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {//mouseEntered 鼠标对准
                    Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(radioTwoImg.getText()));
                    if (goodstable != null) {
                        ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
                    }
                }
                @Override
                public void mouseExited(MouseEvent e) {//鼠标移开
                    FormsManagement.HideForm(24);
                }
            });
            this.add(radioTwoImg);
        }
        return radioTwoImg;
    }

    public void setRadioTwoImg(JLabel radioTwoImg) {
        this.radioTwoImg = radioTwoImg;
    }
    //炼化文字
    public JLabel getConsumeOneLab() {
        if (consumeOneLab == null) {
            consumeOneLab = new JLabel();
            consumeOneLab.setBounds(280, 160, 180, 16);
            consumeOneLab.setForeground(Color.yellow);
            consumeOneLab.setFont(UIUtils.TEXT_HY14);
            consumeOneLab.setOpaque(false);
            //consumeOneLab.setVisible(false);
            consumeOneLab.setText("");
            this.add(consumeOneLab);
        }
        return consumeOneLab;
    }

    public void setConsumeOneLab(JLabel consumeOneLab) {
        this.consumeOneLab = consumeOneLab;
    }

    public JLabel getConsumeTwoLab() {
        if (consumeTwoLab == null) {
            consumeTwoLab = new JLabel();
            consumeTwoLab.setBounds(280, 190, 180, 16);
            consumeTwoLab.setForeground(Color.yellow);
            consumeTwoLab.setFont(UIUtils.TEXT_HY14);
            consumeTwoLab.setOpaque(false);
            // consumeTwoLab.setVisible(false);
            consumeTwoLab.setText("");
            this.add(consumeTwoLab);
        }
        return consumeTwoLab;
    }

    public void setConsumeTwoLab(JLabel consumeTwoLab) {
        this.consumeTwoLab = consumeTwoLab;
    }

    public int getBigType() {
        return bigType;
    }

    public void setBigType(int bigType) {
        this.bigType = bigType;
    }



    public JLabel[] getMaterialsLab() {
        if (materialsLab == null) {
            materialsLab = new JLabel[12];
            for (int i = 0; i < materialsLab.length; i++) {
                materialsLab[i] = new JLabel();
                materialsLab[i].setBounds(42 + 25 + i % 6 * 51, 297 - 15 + i / 6 * 51, 50, 50);
                materialsLab[i].setOpaque(false);
                materialsLab[i].addMouseListener(new MouseListenerMaterials(i, this));
                this.add(materialsLab[i]);
            }
        }
        return materialsLab;
    }

    public void setMaterialsLab(JLabel[] materialsLab) {
        this.materialsLab = materialsLab;
    }

    public int getRadioType() {
        return radioType;
    }

    public void setRadioType(int radioType) {
        this.radioType = radioType;
    }

    public BigDecimal getChooseStarCardId() {
        return chooseStarCardId;
    }

    public void setChooseStarCardId(BigDecimal chooseStarCardId) {
        this.chooseStarCardId = chooseStarCardId;
    }

    public BigDecimal getChooseMaterialsId() {
        return chooseMaterialsId;
    }

    public void setChooseMaterialsId(BigDecimal chooseMaterialsId) {
        this.chooseMaterialsId = chooseMaterialsId;
    }

    public JLabel getMoney() {
        return money;
    }

    public void setMoney(JLabel money) {
        this.money = money;
    }

    public BtnStarCard getCaozuoBtn() {
        if (caozuoBtn == null) {
            caozuoBtn = new BtnStarCard("inkImg/button/xpan8.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 20,
                    this);
            caozuoBtn.setBounds(290, 334, 138, 65);
//            caozuoBtn.setVisible(false);
            caozuoBtn.addMouseListener(new MouseListener() {
                @Override
                public void mouseClicked(MouseEvent e) {
                }
                @Override
                public void mousePressed(MouseEvent e) {

                }
                @Override
                public void mouseReleased(MouseEvent e) {
                }
                @Override
                public void mouseEntered(MouseEvent e) {
                    MsgJframe.getJframe().getJapnel().shuoming("#Y坤(地)卦#r#W激活所需#Y天巧星,天哭星,天暴星,天慧星,天牢星,天败星#r#W激活后获得技能#Y-源源不绝");
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    FormsManagement.HideForm(46);
                }
            });
            this.add(caozuoBtn);
        }
        return caozuoBtn;
    }

    public void setCaozuoBtn(BtnStarCard caozuoBtn) {
        this.caozuoBtn = caozuoBtn;
    }

    public BtnStarCard getJoinBtn() {
        if (joinBtn == null) {
            joinBtn = new BtnStarCard("inkImg/button/xpan7.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 21,
                    this);
            joinBtn.setBounds(407, 260, 114, 115);
            joinBtn.addMouseListener(new MouseListener() {
                @Override
                public void mouseClicked(MouseEvent e) {
                }
                @Override
                public void mousePressed(MouseEvent e) {

                }
                @Override
                public void mouseReleased(MouseEvent e) {
                }
                @Override
                public void mouseEntered(MouseEvent e) {
                    MsgJframe.getJframe().getJapnel().shuoming("#Y艮(山)卦#r#W激活所需#Y天损星,天罪星,天竟星,天剑星,天寿星#r#W激活后获得技能#Y-幻影迷踪");
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    FormsManagement.HideForm(46);
                }
            });
            this.add(joinBtn);
        }
        return joinBtn;
    }

    public void setJoinBtn(BtnStarCard joinBtn) {
        this.joinBtn = joinBtn;
    }

    public BtnStarCard getFetchBtn() {
        if (fetchBtn == null) {
            fetchBtn = new BtnStarCard("inkImg/button/xpan6.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "",
                    22, this);
            fetchBtn.setBounds(475, 135, 65, 137);
            fetchBtn.addMouseListener(new MouseListener() {
                @Override
                public void mouseClicked(MouseEvent e) {
                }
                @Override
                public void mousePressed(MouseEvent e) {

                }
                @Override
                public void mouseReleased(MouseEvent e) {
                }
                @Override
                public void mouseEntered(MouseEvent e) {
                    MsgJframe.getJframe().getJapnel().shuoming("#Y坎(水)卦#r#W激活所需#Y天退星,天究星,天微星,天杀星,天异星#r#W激活后获得技能#Y-力击八方");
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    FormsManagement.HideForm(46);
                }
            });
            this.add(fetchBtn);
        }
        return fetchBtn;
    }

    public void setFetchBtn(BtnStarCard fetchBtn) {
        this.fetchBtn = fetchBtn;
    }

    public BtnStarCard getSoulBackBtn() {
        if (soulBackBtn == null) {
            soulBackBtn = new BtnStarCard("inkImg/button/xpan5.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "",
                    23, this);
            soulBackBtn.setBounds(402, 36, 115, 113);
            soulBackBtn.addMouseListener(new MouseListener() {
                @Override
                public void mouseClicked(MouseEvent e) {
                }
                @Override
                public void mousePressed(MouseEvent e) {

                }
                @Override
                public void mouseReleased(MouseEvent e) {
                }
                @Override
                public void mouseEntered(MouseEvent e) {
                    MsgJframe.getJframe().getJapnel().shuoming("#Y巽(风)卦#r#W激活所需#Y天速星,天空星,天佑星,天暗星#r#W激活后获得技能#Y-荆棘束身");
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    FormsManagement.HideForm(46);
                }
            });
            this.add(soulBackBtn);
        }
        return soulBackBtn;
    }

    public void setSoulBackBtn(BtnStarCard soulBackBtn) {
        this.soulBackBtn = soulBackBtn;
    }

    public BtnStarCard getExchangeBtn() {
        if (exchangeBtn == null) {
            exchangeBtn = new BtnStarCard("inkImg/button/xpan4.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, "", 24,
                    this);
            exchangeBtn.setBounds(188, 265, 114, 116);
            exchangeBtn.addMouseListener(new MouseListener() {
                @Override
                public void mouseClicked(MouseEvent e) {
                }
                @Override
                public void mousePressed(MouseEvent e) {

                }
                @Override
                public void mouseReleased(MouseEvent e) {
                }
                @Override
                public void mouseEntered(MouseEvent e) {
                    MsgJframe.getJframe().getJapnel().shuoming("#Y震(雷)卦#r#W激活所需#Y天捷星,天立星,天伤星,天孤星,天满星#r#W激活后获得技能#Y-神清气爽");
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    FormsManagement.HideForm(46);
                }
            });
            this.add(exchangeBtn);
        }
        return exchangeBtn;
    }

    public void setExchangeBtn(BtnStarCard exchangeBtn) {
        this.exchangeBtn = exchangeBtn;
    }

    public BtnStarCard getSupplementBtn() {
        if (supplementBtn == null) {
            supplementBtn = new BtnStarCard("inkImg/button/xpan3.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, "",
                    25, this);
            supplementBtn.setBounds(160, 147, 65, 140);
            supplementBtn.addMouseListener(new MouseListener() {
                @Override
                public void mouseClicked(MouseEvent e) {
                }
                @Override
                public void mousePressed(MouseEvent e) {

                }
                @Override
                public void mouseReleased(MouseEvent e) {
                }
                @Override
                public void mouseEntered(MouseEvent e) {
                    MsgJframe.getJframe().getJapnel().shuoming("#Y离(火)卦#r#W激活所需#Y天富星,天贵星,天英星,天威星#r#W激活后获得技能#Y-清者自清");
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    FormsManagement.HideForm(46);
                }
            });
            this.add(supplementBtn);
        }
        return supplementBtn;
    }

    public void setSupplementBtn(BtnStarCard supplementBtn) {
        this.supplementBtn = supplementBtn;
    }



    public long getMaterialType() {
        return materialType;
    }

    public void setMaterialType(long materialType) {
        this.materialType = materialType;
    }



    public JLabel getStarArryImg() {
        if (starArryImg == null) {
            starArryImg = new JLabel();
            starArryImg.setBounds(227 + 25, 345 - 15, 47, 47);
            starArryImg.setOpaque(false);
            this.add(starArryImg);
        }
        return starArryImg;
    }

    public void setStarArryImg(JLabel starArryImg) {
        this.starArryImg = starArryImg;
    }

    public BtnStarCard getDeleteBtn() {
        if (deleteBtn == null) {
            deleteBtn = new BtnStarCard("inkImg/button/xpan2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, "", 26,
                    this);
            deleteBtn.setBounds(180, 46, 114, 113);
            deleteBtn.addMouseListener(new MouseListener() {
                @Override
                public void mouseClicked(MouseEvent e) {
                }
                @Override
                public void mousePressed(MouseEvent e) {

                }
                @Override
                public void mouseReleased(MouseEvent e) {
                }
                @Override
                public void mouseEntered(MouseEvent e) {
                    MsgJframe.getJframe().getJapnel().shuoming("#Y兑(泽)卦#r#W激活所需#Y天猛星,天雄星,天勇星,天闲星#r#W激活后获得技能#Y-知耻后勇");
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    FormsManagement.HideForm(46);
                }
            });
            this.add(deleteBtn);
        }
        return deleteBtn;
    }

    public void setDeleteBtn(BtnStarCard deleteBtn) {
        this.deleteBtn = deleteBtn;
    }

    public BtnStarCard getDazhaoBtn(){
        if(dazhaoBtn==null){

        }
        return dazhaoBtn;
    }
    public BtnStarCard getTransferBtn() {
        if (transferBtn == null) {
            transferBtn = new BtnStarCard("inkImg/button/xpan1.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, "", 27,
                    this);
            transferBtn.setBounds(277, 23, 135, 61);
            transferBtn.addMouseListener(new MouseListener() {
                @Override
                public void mouseClicked(MouseEvent e) {
                }
                @Override
                public void mousePressed(MouseEvent e) {

                }
                @Override
                public void mouseReleased(MouseEvent e) {
                }
                @Override
                public void mouseEntered(MouseEvent e) {
                    MsgJframe.getJframe().getJapnel().shuoming("#Y乾(天)卦#r#W激活所需#Y天机星,天罡星,天魁星#r#W激活后获得技能#Y-甘霖瑞雪");
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    FormsManagement.HideForm(46);
                }
            });
            this.add(transferBtn);
        }
        return transferBtn;
    }



    public void setTransferBtn(BtnStarCard transferBtn) {
        this.transferBtn = transferBtn;
    }
    public JLabel[] getGemBackImg() {
        if (gemBackImg == null) {
            gemBackImg = new JLabel[15];
            for (int i = 0; i < gemBackImg.length; i++) {
                gemBackImg[i] = new JLabel();
                gemBackImg[i].setBounds(260 +(i * 13), 206, 10, 16);
                gemBackImg[i].setOpaque(false);
//                gemBackImg[i].addMouseListener(new MouseListenerStarCardMain(i, this));
                gemBackImg[i].setIcon(CutButtonImage.getImage("inkImg/background/S190.png", -1, -1));
                this.add(gemBackImg[i]);
            }

        }
        return gemBackImg;
    }

    public void setGemBackImg(JLabel[] gemBackImg) {
        this.gemBackImg = gemBackImg;
    }
    public JLabel[] getGemImg( ) {
        if (gemImg == null) {
            gemImg = new JLabel[15];
            for (int v = 0; v < gemImg.length; v++) {
                gemImg[v] = new JLabel();
                gemImg[v].setBounds(260 +(v * 13), 207, 8, 14);
                gemImg[v].setOpaque(false);
//                gemImg[v].addMouseListener(new MouseListenerStarCardMain(v, this));
                gemImg[v].setIcon(CutButtonImage.getImage("inkImg/background/S189.png", -1, -1));
                gemImg[v].setVisible(false);
                this.add(gemImg[v]);
            }
        }

        return gemImg;
    }

    public void setGemImg(JLabel[] gemImg) {
        this.gemImg = gemImg;
    }

    //太极
    private Sprite taiji=SpriteFactory.VloadSprite("resource/bang/XPBackYY.tcp", null);
    private JLabel taiji1;//八卦套
    private JLabel shand;//
    private ImageIcon icon1 = CutButtonImage.getImage("inkImg/background/S294.png", 22, 22);//亮
    private ImageIcon icon2 = CutButtonImage.getImage("inkImg/background/S296.png", 22, 22);//空
    private ImageIcon icon3 = CutButtonImage.getImage("inkImg/background/S295.png", 22, 22);//红


    @Override
    protected void paintComponent(Graphics g) {
        // TODO 画笔
        super.paintComponent(g);

        if (iconBack == null) {
            iconBack = new ImageIcon("inkImg/background/S280.png");
        }
        g.drawImage(iconBack.getImage(), 0, 0, 700, 425, this);
        g.setColor(Color.white);
        g.setFont(UIUtils.TEXT_FONT1);
    }
    Font font =UIUtils.TEXT_FONT1;
    public JLabel getXpwenzi1() {
        if (xpwenzi1 == null) {
            xpwenzi1 = new JLabel();
            xpwenzi1.setBounds(290, 100, 60 ,20);
            xpwenzi1.setOpaque(false);
            xpwenzi1.setVisible(false);
            xpwenzi1.setForeground(Color.white);
            xpwenzi1.setFont(font);
            this.add(xpwenzi1);
        }
        return xpwenzi1;
    }

    public void setXpwenzi1(JLabel xpwenzi1) {
        this.xpwenzi1 = xpwenzi1;
    }
    public JLabel getXpwenzi2() {
        if (xpwenzi2 == null) {
            xpwenzi2 = new JLabel();
            xpwenzi2.setBounds(290, 100, 60 ,20);
            xpwenzi2.setOpaque(false);
            xpwenzi2.setVisible(false);
            xpwenzi2.setForeground(Color.white);
            xpwenzi2.setFont(font);
            this.add(xpwenzi2);
        }
        return xpwenzi2;
    }

    public void setXpwenzi2(JLabel xpwenzi2) {
        this.xpwenzi2 = xpwenzi2;
    }
    public JLabel getXpwenzi3() {
        if (xpwenzi3 == null) {
            xpwenzi3 = new JLabel();
            xpwenzi3.setBounds(290, 100, 60 ,20);
            xpwenzi3.setOpaque(false);
            xpwenzi3.setVisible(false);
            xpwenzi3.setForeground(Color.white);
            xpwenzi3.setFont(font);
            this.add(xpwenzi3);
        }
        return xpwenzi3;
    }

    public void setXpwenzi3(JLabel xpwenzi3) {
        this.xpwenzi3 = xpwenzi3;
    }
    public JLabel getXpwenzi4() {
        if (xpwenzi4 == null) {
            xpwenzi4 = new JLabel();
            xpwenzi4.setBounds(290, 100, 60 ,20);
            xpwenzi4.setOpaque(false);
            xpwenzi4.setVisible(false);
            xpwenzi4.setForeground(Color.white);
            xpwenzi4.setFont(font);
            this.add(xpwenzi4);
        }
        return xpwenzi4;
    }

    public void setXpwenzi4(JLabel xpwenzi4) {
        this.xpwenzi4 = xpwenzi4;
    }
    public JLabel getXpwenzi5() {
        if (xpwenzi5 == null) {
            xpwenzi5 = new JLabel();
            xpwenzi5.setBounds(290, 100, 60 ,20);
            xpwenzi5.setOpaque(false);
            xpwenzi5.setVisible(false);
            xpwenzi5.setForeground(Color.white);
            xpwenzi5.setFont(font);
            this.add(xpwenzi5);
        }
        return xpwenzi5;
    }

    public void setXpwenzi5(JLabel xpwenzi5) {
        this.xpwenzi5 = xpwenzi5;
    }
    public JLabel getXpwenzi6() {
        if (xpwenzi6 == null) {
            xpwenzi6 = new JLabel();
            xpwenzi6.setBounds(290, 100, 60 ,20);
            xpwenzi6.setOpaque(false);
            xpwenzi6.setVisible(false);
            xpwenzi6.setForeground(Color.white);
            xpwenzi6.setFont(font);
            this.add(xpwenzi6);
        }
        return xpwenzi6;
    }

    public void setXpwenzi6(JLabel xpwenzi6) {
        this.xpwenzi6 = xpwenzi6;
    }
    public long getLl() {
        return ll;
    }

    public void setLl(long ll) {
        this.ll = ll;
    }
    private int ChooseNum = -1;
    class MListener implements MouseListener {
        private int num;
        private String name;
        public MListener(int num,String name) {
            super();
            this.num = num;
            this.name = name;
        }
        @Override
        public void mouseClicked(MouseEvent e) {

        }
        @Override
        public void mousePressed(MouseEvent e) {
            ChooseNum = num;
            if(ChooseNum!= -1&&isB()) {
                FormsManagement.showForm(126);
                XingBoxJframe xingBoxJframe = XingBoxJframe.xingBoxJframe();
                xingBoxJframe.getXingBoxJpanel().setSourceType(0);
                xingBoxJframe.setBounds(JframeXingCardMain.getJframeSummonEquipMain().getBounds().x+230,JframeXingCardMain.getJframeSummonEquipMain().getBounds().y+130,270,180);
                xingBoxJframe.getXingBoxJpanel().getOffBtn().setBounds(210,5,25,25);
                xingBoxJframe.getXingBoxJpanel().setText1x(35);
                xingBoxJframe.getXingBoxJpanel().setText1y(100);
                xingBoxJframe.getXingBoxJpanel().setText2x(35);
                xingBoxJframe.getXingBoxJpanel().setText2y(125);
                xingBoxJframe.getXingBoxJpanel().setChooseNum(ChooseNum);
                xingBoxJframe.getXingBoxJpanel().setText1("消耗银两");
                xingBoxJframe.getXingBoxJpanel().setText2("拥有银两");
                xingBoxJframe.getXingBoxJpanel().initbtn(JframeXingCardMain.getJframeSummonEquipMain().getBounds().x+230,JframeXingCardMain.getJframeSummonEquipMain().getBounds().y+130,65, 24);

            }
        }

        @Override
        public void mouseReleased(MouseEvent e) {

        }

        @Override
        public void mouseEntered(MouseEvent e) {
            if(isB()){
                Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(51000+num));
                int goodNum = GoodsListFromServerUntil.getGoodNum(goodstable.getGoodsid());
                if(goodNum>0){
                    MsgJframe.getJframe().getJapnel().FM("需镶嵌星魂:", name+"(可镶嵌)","#Y");
                }else{
                    MsgJframe.getJframe().getJapnel().FM("需镶嵌星魂:", name,"#R");
                }

            }
        }

        /**
         * false:激活了,true:未激活
         * @return
         */
        private boolean isB() {
            boolean b=true;
            LoginResult loginResult = RoleData.getRoleData().getLoginResult();
            if (loginResult.getXingpans()!=null) {
                String[] vv = loginResult.getXingpans().split("\\|");
                for (int j = 0; j < vv.length; j++) {
                    String[] vvv= vv[j].split("_");
                    String[] vvvv = vvv[1].split("=");
                    for (int u = 0; u < vvvv.length; u++) {
                        if(Integer.valueOf(vvvv[u])-1==num){
                            b=false;
                        }
                    }
                }
            }
            return b;
        }

        @Override
        public void mouseExited(MouseEvent e) {
            FormsManagement.HideForm(46);
        }
    }

    public String[] getNames() {
        return names;
    }

    public void setNames(String[] names) {
        this.names = names;
    }
}
