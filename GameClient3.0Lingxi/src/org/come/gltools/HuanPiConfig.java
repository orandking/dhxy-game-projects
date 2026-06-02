package org.come.gltools;

import com.tool.PanelDisplay.PetPanelShow;
import com.tool.btn.*;
import com.tool.role.RoleData;
import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.RichLabel;
import com.tool.tcpimg.UIUtils;
import org.cbg.until.TraslationDemoScrollBarUI;
import org.come.Frame.*;
import org.come.Jpanel.*;
import org.come.bean.PathPoint;
import org.come.mouslisten.*;
import org.come.starcard.BtnStarCard;
import org.come.starcard.JframeStarCardMain;
import org.come.starcard.JpanelStarCardMain;
import org.come.summonequip.JframeCashRewardsMain;
import org.come.summonequip.JpanelCashRewardsMain;
import org.come.until.*;
import org.soaring.btn.CharacterBtn;
import org.wing.mouseListener.ChooseRefiningCheckboxMouseListener;
import org.wing.mouseListener.UpgradeGoodsMouseListener;
import org.wing.mouseListener.WingGoodsListMouseLitener;
import org.wing.mouseListener.WingUpStarMouseListener;
import org.wing.panel.WingMainFrame;
import org.wing.panel.WingMainPanel;

import javax.swing.*;
import java.awt.*;

import static org.come.until.Util.ditubianma;

/**
 * 换皮处理
 */
public  class HuanPiConfig {
    public static int pifuType=1;
    private static ZhuJpanel zhuJpanel;
    private static FrameMessageChangeJpanel changeJpanel;//右侧聊天窗口
    private static TestChildJpanel testChildJpanel;//小孩
    private static FormsOnOffBtn offBtn=null;
    private static BabyBtn labAttr, labTalent;
    private static JLabel labchildhat, labchildclothes, labchildarms, labchildshoes;// 放置小孩鞋子
    public static JLabel dangqian, labnow, labgroups, labbangs, labworld, labnotice;// 输入消息提示文字
    public static JTextField SendMes;// 输出文字
    public static JLabel jLabelLeftMes, jLabelSendMes;// 放置文本输入框的图片
    public static SmallIconBtn lableft,labbottom,labtop,labstar, labadd, labminus;
    public static JLabel labbackground, labsounds,  labrolehead, labpetimg, labroleimg, jiaqun,petlehead;
    public static FormsOnOffBtn knapsackBtn,childBtn,petBtn,taskBtn,friendsBtn,gangBtn,systemBtn,mapiconBtn,CBGBtn,RanklistBtn,GuideBtn,TJBtn,// 推荐活动
            huo,Dangpu,Heixin,Zahuo,Dangqu,Shuang,yao,jineng,Zhiliao,liao,gui,xin,qun,complainBtn,protectBtn,palBtn,findBtn,arenaBtn,dui; // 竞技按钮
    public static MouseStyleBtn groupBtn,pkBtn,getBtn,transactionBtn;// 交易图标
    public static JLabel ShopingMenu, DrawMenu; // 抽奖
    public static FightingBtn zidong;// 自动按钮
    public static FightingBtn fashu;// 法术
    public static FightingBtn daoju;// 道具按钮
    public static FightingBtn fangyu;// 防御按钮
    public static FightingBtn baohu;// 保护按钮
    public static FightingBtn zhaohuan;// 召唤按钮
    public static FightingBtn zhaohui;// 召回按钮
    public static FightingBtn buzhua;// 捕抓按钮
    public static FightingBtn taopao;// 逃跑按钮
    public static VipShopBtn rechargeBtn, oddsBtn, showVipBtn,chongjiBtn, continuousBtn;
    public static JLabel lowerRightImgBack;
    private static TeamPanelBtn btnOperation, btnPlatform;
    private static JLabel[] teamHeads;// 组队头像
    private static TeamPanelBtn[] teamOperations;// 组队操作
    public static Sprite Mall;
    public static Sprite Draw;
    private static SmallIconBtn msglableft, msglabbottom, msglabtop,clear;
    private static SmallIconBtn msglableft2, msglabbottom2, msglabtop2,clear2;
    public static TeststateJpanel teststateJpanel;//人物状态窗口
    public static SpecificBtn btnXxzb;//形象装扮按钮
    public static CharacterBtn[] dians;
    public static JpanelOnJalbelBtn btnmount, wingBtn, btnsure, btnroleresistance , btndskills , btnstall , btnset  , btnSevenTwo;// 七十二变
    private static CharacterBtn nameBtn  , idBtn  , labappellationBtn   , attributeBtn  , transformationBtn;// 转换
    public static TestpackJapnel testpackJapnel;//背包.
    private static JLabel[] choseGoodsJLabel ;
    private static JLabel[] GoodsListLabel ;// 用来存放24个物品表格
    private static GoodPanelBtn btnchangepwd, btnunlock, btnlock,shou,xingpan;// 加锁按钮
    private static GoodAndPetLockBtn btngoodlock, btngoodunlock;// 单个物品解锁
    private static FormsOnOffBtn clearAll, orderflag;
    private static goodbtn[] btnrights;
    private static JLabel labGemIntensify;// 宝石强化
    private static SetPasswordJpanel setPasswordJpanel;//设置密码
    private static ChangePasswordJpanel changePasswordJpanel;//修改密码
    private static UnLockJpanel unLockJpanel;//解锁
    private static JpanelStarCardMain jpanelStarCardMain;//星录
    private static JLabel cardBackImg, cardImg, starCardImg, materialsImgs, radioOneImg, radioTwoImg, consumeOneLab,
            consumeTwoLab, starArrayBackImg, starArryImg;
    private static BtnStarCard lockBtn, unlockBtn, attributeMenuBtn, recastMenuBtn, cultivateBtn, lianStarBtn, upgradeBtn,
            redoBtn, caozuoBtn, joinBtn, fetchBtn, soulBackBtn, exchangeBtn, supplementBtn, deleteBtn, transferBtn;
    private static JLabel[] materialsLab, starCardLab;
    private static RichLabel nameLvlLab, powerLab, fiveElementsLab, StarArrayLab;
    private static JpanelCashRewardsMain jpanelCashRewardsMain;//星录兑换面板
    private static JLabel[] goodsLabs, consumptionGoodsLabs;
    private static FactionMainJpanel factionMainJpanel;//帮派
    private static FactionBtn btnMenuPandect, btnMenuMember, btnMenuWar;
    private static FactionCardJpanel factionCardJpanel;
    private static FactionPandectJpanel factionPandectJpanel;
    private static FactionMemberJpanel factionMemberJpanel;
    private static FactionWarJpanel factionWarJpanel;//帮派战报
    private static TestfriendlistJapnel testfriendlistJapnel;//好友面板
    private static TesttaskJapnel testtaskJapnel;//任务窗口
    private static mountJPanel mountJPanel;//坐骑窗口
    private static RankingListJpanel rankingListJpanel;//排行榜
    private static Change_titleJpanel change_titleJpanel;//称谓面板
    private static ImageDressJpanel imageDressJpanel;//形象装扮面板
    private static RaceChangeMainJpanel raceChangeMainJpanel;//种族转换界面
    private static WingMainPanel wingMainPanel;//翅膀面板
    private static RoleResistanceJpanel roleResistanceJpanel;//角色抗性面板
    private static TestPetJpanel testPetJpanel;//召唤兽面板
    private static LingbaoJpanel lingbaoJpanel;//灵宝面板


//    static {
//        long l = System.currentTimeMillis();
//        System.out.println(l);
//        zhuJpanel = ZhuFrame.getZhuJpanel();
//        changeJpanel=ZhuFrame.getChangeJpanel();
//        testChildJpanel= TestChildJframe.getTestChildJframe().getTestChildJpanel();
//        teststateJpanel= Teststatejframe.getTeststatejframe().getTeststateJpanel();
//        testpackJapnel= TestpackJframe.getTestpackJframe().getJpac();
//        setPasswordJpanel=SetPassJfram.getSetPassJframe().getSetPasswordJpanel();
//        changePasswordJpanel=ChangePasswordJframe.getChangePasswordJframe().getChangePasswordJpanel();
//        unLockJpanel=UnLockJframe.getUnLockJframe().getUnLockJpanel();
//        jpanelStarCardMain= JframeStarCardMain.getJframeSummonEquipMain().getJpanelStarCardMain();
//        jpanelCashRewardsMain= JframeCashRewardsMain.getJframeCashRewardsMain().getJpanelCashRewardsMain();
//        factionMainJpanel=FactionMainJframe.getFactionMainJframe().getFactionMainJpanel();
//        testfriendlistJapnel=TestfriendlistJframe.getTestfriendlistJframe().getJflist();
//        testtaskJapnel=TesttaskJframe.getTesttaskJframe().getJtask();
//        mountJPanel= MountJframe.getMountjframe().getMountjpanel();
//        rankingListJpanel=RankingListJframe.getRankingListJframe().getRankingListJpanel();
//        wingMainPanel= WingMainFrame.getWingMainFrame().getWingMainPanel();
//        roleResistanceJpanel=RoleResistanceJframe.getResistancejframe().getResistancejpanel();
//        testPetJpanel=TestPetJframe.getTestPetJframe().getTestPetJpanel();
//        lingbaoJpanel=LingbaoJframe.getLingbaoJframe().getLingbaoJpanel();
//        //种族转换界面
//        raceChangeMainJpanel=RaceChangeMainJframe.getRaceChangeMainJframe().getRaceChangeMainJpanel();
//        //形象装扮面板
//        imageDressJpanel=ImageDressJframe.getImageDressJframe().getDressJpanel();
//        //称谓面板
//        change_titleJpanel=Change_titleJframe.getChange_titlejframe().getChange_titlejpanel();
//        //帮派
//        btnMenuPandect=factionMainJpanel.getBtnMenuPandect();
//        btnMenuMember=factionMainJpanel.getBtnMenuMember();
//        btnMenuWar=factionMainJpanel.getBtnMenuWar();
//        factionCardJpanel=factionMainJpanel.getFactionCardJpanel();
//        factionPandectJpanel=factionCardJpanel.getFactionPandectJpanel();
//        factionMemberJpanel=factionCardJpanel.getFactionMemberJpanel();
//        factionWarJpanel=factionCardJpanel.getFactionWarJpanel();
//        //星录兑换
//        goodsLabs=jpanelCashRewardsMain.getGoodsLabs();
//        //星录
//        cardBackImg=jpanelStarCardMain.getCardBackImg();
//        deleteBtn=jpanelStarCardMain.getDeleteBtn();
//        StarArrayLab=jpanelStarCardMain.getStarArrayLab();
//        nameLvlLab=jpanelStarCardMain.getNameLvlLab();
//        fiveElementsLab=jpanelStarCardMain.getFiveElementsLab();
//        powerLab=jpanelStarCardMain.getPowerLab();
//        transferBtn=jpanelStarCardMain.getTransferBtn();
//        starCardLab=jpanelStarCardMain.getStarCardLab();
//        materialsLab=jpanelStarCardMain.getMaterialsLab();
//        supplementBtn=jpanelStarCardMain.getSupplementBtn();
//        fetchBtn=jpanelStarCardMain.getFetchBtn();
//        exchangeBtn=jpanelStarCardMain.getExchangeBtn();
//        soulBackBtn=jpanelStarCardMain.getSoulBackBtn();
//        joinBtn=jpanelStarCardMain.getJoinBtn();
//        caozuoBtn=jpanelStarCardMain.getCaozuoBtn();
//        redoBtn=jpanelStarCardMain.getRedoBtn();
//        upgradeBtn=jpanelStarCardMain.getUpgradeBtn();
//        lianStarBtn=jpanelStarCardMain.getLianStarBtn();
//        cultivateBtn=jpanelStarCardMain.getCultivateBtn();
//        recastMenuBtn=jpanelStarCardMain.getRecastMenuBtn();
//        attributeMenuBtn=jpanelStarCardMain.getAttributeMenuBtn();
//        starArrayBackImg=jpanelStarCardMain.getStarArrayBackImg();
//        starArryImg=jpanelStarCardMain.getStarArryImg();
//        lockBtn=jpanelStarCardMain.getLockBtn();
//        unlockBtn=jpanelStarCardMain.getUnlockBtn();
//        cardImg=jpanelStarCardMain.getCardImg();
//        starCardImg=jpanelStarCardMain.getStarCardImg();
//        materialsImgs=jpanelStarCardMain.getMaterialsImgs();
//        radioOneImg=jpanelStarCardMain.getRadioOneImg();
//        radioTwoImg=jpanelStarCardMain.getRadioTwoImg();
//        consumeOneLab=jpanelStarCardMain.getConsumeOneLab();
//        consumeTwoLab=jpanelStarCardMain.getConsumeTwoLab();
//        //背包面板
//        choseGoodsJLabel=testpackJapnel.getChoseGoodsJLabel();
//        GoodsListLabel=testpackJapnel.getGoodsListLabel();
//        btnchangepwd=testpackJapnel.getBtnchangepwd();
//        btnunlock=testpackJapnel.getBtnunlock();
//        btnlock=testpackJapnel.getBtnlock();
//        btngoodlock=testpackJapnel.getBtngoodlock();
//        btngoodunlock=testpackJapnel.getBtngoodunlock();
//        clearAll=testpackJapnel.getClearAll();
//        orderflag=testpackJapnel.getOrderflag();
//        shou=testpackJapnel.getShou();
//        xingpan=testpackJapnel.getXingpan();
//        btnrights=testpackJapnel.getBtnrights();
//        labGemIntensify=testpackJapnel.getLabGemIntensify();
//
//        //人物属性面板
//        nameBtn=teststateJpanel.getNameBtn();
//        transformationBtn=teststateJpanel.getTransformationBtn();
//        attributeBtn=teststateJpanel.getAttributeBtn();
//        labappellationBtn=teststateJpanel.getLabappellationBtn();
//        idBtn=teststateJpanel.getIdBtn();
//        btnXxzb=teststateJpanel.getBtnXxzb();
//        btnmount=teststateJpanel.getBtnmount();
//        wingBtn=teststateJpanel.getWingBtn();
//        btnsure=teststateJpanel.getBtnsure();
//        btnroleresistance=teststateJpanel.getBtnroleresistance();
//        btndskills=teststateJpanel.getBtndskills();
//        btnstall=teststateJpanel.getBtnstall();
//        btnset=teststateJpanel.getBtnset();
//        btnSevenTwo=teststateJpanel.getBtnSevenTwo();
//        dians=teststateJpanel.getDians();
//        //小孩
//        offBtn=testChildJpanel.getOffBtn();
//        labAttr=testChildJpanel.getLabAttr();
//        labTalent=testChildJpanel.getLabTalent();
//        labchildhat=testChildJpanel.getLabchildhat();
//        labchildclothes=testChildJpanel.getLabchildclothes();
//        labchildarms=testChildJpanel.getLabchildarms();
//        labchildshoes=testChildJpanel.getLabchildshoes();
//        //右侧聊天面板
//        msglableft = changeJpanel.getLableft();
//        msglabbottom = changeJpanel.getLabbottom();
//        msglabtop = changeJpanel.getLabtop();
//        msglableft2 = changeJpanel.getLableft2();
//        msglabbottom2 = changeJpanel.getLabbottom2();
//        msglabtop2 = changeJpanel.getLabtop2();
//        clear = changeJpanel.getClear();
//        clear2 = changeJpanel.getClear2();
//        msglabtop2 = changeJpanel.getLabtop2();
//
//        //主面板
//        groupBtn = zhuJpanel.getGroupBtn();
//        SendMes = zhuJpanel.getSendMes();
//        petlehead = zhuJpanel.getPetlehead();
//        teamHeads = zhuJpanel.getTeamHeads();
//        teamOperations = zhuJpanel.getTeamOperations();
//        btnOperation = zhuJpanel.getBtnOperation();
//        btnPlatform = zhuJpanel.getBtnPlatform();
//        fashu = zhuJpanel.getFashu();
//        zhaohui = zhuJpanel.getZhaohui();
//        rechargeBtn = zhuJpanel.getRechargeBtn();
//        showVipBtn = zhuJpanel.getShowVipBtn();
//        chongjiBtn = zhuJpanel.getChongjiBtn();
//        continuousBtn = zhuJpanel.getContinuousBtn();
//        oddsBtn = zhuJpanel.getOddsBtn();
//        buzhua = zhuJpanel.getBuzhua();
//        taopao = zhuJpanel.getTaopao();
//        baohu = zhuJpanel.getBaohu();
//        zhaohuan = zhuJpanel.getZhaohuan();
//        fangyu = zhuJpanel.getFangyu();
//        daoju = zhuJpanel.getDaoju();
//        ShopingMenu = zhuJpanel.getShopingMenu();
//        zidong = zhuJpanel.getZidong();
//        DrawMenu = zhuJpanel.getDrawMenu();
//        pkBtn = zhuJpanel.getPkBtn();
//        getBtn = zhuJpanel.getGetBtn();
//        transactionBtn = zhuJpanel.getTransactionBtn();
//        labnotice=zhuJpanel.getLabnotice();
//        labworld=zhuJpanel.getLabworld();
//        labbangs=zhuJpanel.getLabbangs();
//        labgroups=zhuJpanel.getLabgroups();
//        labnow=zhuJpanel.getLabnow();
//        dangqian=zhuJpanel.getDangqian();
//        jLabelLeftMes=zhuJpanel.getjLabelLeftMes();
//        jLabelSendMes=zhuJpanel.getjLabelSendMes();
//        lableft=zhuJpanel.getLableft();
//        labbottom=zhuJpanel.getLabbottom();
//        labtop=zhuJpanel.getLabtop();
//        labstar=zhuJpanel.getLabstar();
//        labadd=zhuJpanel.getLabadd();
//        labminus=zhuJpanel.getLabminus();
//        labbackground=zhuJpanel.getLabbackground();
//        labsounds=zhuJpanel.getLabsounds();
//        labrolehead=zhuJpanel.getLabrolehead();
//        labpetimg=zhuJpanel.getLabpetimg();
//        labroleimg=zhuJpanel.getLabroleimg();
//        jiaqun=zhuJpanel.getJiaqun();
//        knapsackBtn=zhuJpanel.getKnapsackBtn();
//        childBtn=zhuJpanel.getChildBtn();
//        petBtn=zhuJpanel.getPetBtn();
//        taskBtn=zhuJpanel.getTaskBtn();
//        friendsBtn=zhuJpanel.getFriendsBtn();
//        gangBtn=zhuJpanel.getGangBtn();
//        systemBtn=zhuJpanel.getSystemBtn();
//        mapiconBtn=zhuJpanel.getMapiconBtn();
//        CBGBtn=zhuJpanel.getCBGBtn();
//        RanklistBtn=zhuJpanel.getRanklistBtn();
//        GuideBtn=zhuJpanel.getGuideBtn();
//        TJBtn=zhuJpanel.getTJBtn();
//        huo=zhuJpanel.getHuo();
//        Dangpu=zhuJpanel.getDangpu();
//        Heixin=zhuJpanel.getHeixin();
//        Zahuo=zhuJpanel.getZahuo();
//        Dangqu=zhuJpanel.getDangqu();
//        Shuang=zhuJpanel.getShuang();
//        yao=zhuJpanel.getYao();
//        jineng=zhuJpanel.getJineng();
//        Zhiliao=zhuJpanel.getZhiliao();
//        liao=zhuJpanel.getLiao();
//        gui=zhuJpanel.getGui();
//        xin=zhuJpanel.getXin();
//        qun=zhuJpanel.getQun();
//        complainBtn=zhuJpanel.getComplainBtn();
//        protectBtn=zhuJpanel.getProtectBtn();
//        palBtn=zhuJpanel.getPalBtn();
//        findBtn=zhuJpanel.getFindBtn();
//        arenaBtn=zhuJpanel.getArenaBtn();
//        dui=zhuJpanel.getDui();
//        lowerRightImgBack=zhuJpanel.getLowerRightImgBack();
//        System.out.println(System.currentTimeMillis()-l);
//    }
    /**
     *
     * @param type 1:水墨,2.红木
     */
    public  void huanpi(int type) throws Exception{
        this.pifuType=type;
        int sd= ChoseChildTypeMouslisten.type1;
        int lvltrue= AnalysisString.lvltrue(RoleData.getRoleData().getLoginResult().getGrade());//是否飞升
        if(type==1){
            /**
             * 主界面**********************************************************************
             */
            //主界面 聊天框选项 世界,传音
            ImageIcon tips = new ImageIcon("inkImg/background/S33.png");
            if(zhuJpanel!=null){
                labnotice.setIcon(tips);
                labnotice.setBounds(7, ScrenceUntil.Screen_y - 161, 51, 25);
                labworld.setIcon(tips);
                labworld.setBounds(7, ScrenceUntil.Screen_y - 134, 51, 25);
                labbangs.setIcon(tips);
                labbangs.setBounds(7, ScrenceUntil.Screen_y - 107, 51, 25);
                labgroups.setIcon(tips);
                labgroups.setBounds(7, ScrenceUntil.Screen_y - 80, 51, 25);
                labnow.setIcon(tips);
                labnow.setBounds(7, ScrenceUntil.Screen_y - 53, 51, 25);
                dangqian.setBounds(10, ScrenceUntil.Screen_y - 26, 51, 25);
                SendMes.setBounds(75, ScrenceUntil.Screen_y - 26, ScrenceUntil.SendMsg_x, 25);
                //聊天长框
                jLabelLeftMes.setIcon(new ImageIcon("inkImg/background/S32.png"));
                jLabelLeftMes.setBounds(0, ScrenceUntil.Screen_y - 42, 160, 42);
                liao.setBounds(ScrenceUntil.Screen_x-355, ScrenceUntil.Screen_y-30, 25, 25);
                jLabelSendMes.setIcon(CutButtonImage.getImage("inkImg/background/S31.png", ScrenceUntil.SendMsg_x, 42));
                jLabelSendMes.setBounds(160, ScrenceUntil.Screen_y - 42, ScrenceUntil.SendMsg_x + 10, 42);
                //向左
                lableft.setIcons(CutButtonImage.cuts("inkImg/button/B44.png"));
                lableft.setBounds(9, ScrenceUntil.Screen_y - 47, 17, 17);
                labbottom.setIcons(CutButtonImage.cuts("inkImg/button/B43.png"));
                labbottom.setBounds(31, ScrenceUntil.Screen_y - 47, 17, 17);
                labtop.setIcons(CutButtonImage.cuts("inkImg/button/B42.png"));
                labtop.setBounds(53, ScrenceUntil.Screen_y - 47, 17, 17);
                //星星
                labstar.setIcons(CutButtonImage.cuts("inkImg/button/B41.png"));
                labstar.setBounds(75, ScrenceUntil.Screen_y - 47, 18, 18);
                //加按钮
                labadd.setIcons(CutButtonImage.cuts("inkImg/button/B35.png"));
                labadd.setBounds(97, ScrenceUntil.Screen_y - 47, 17, 17);
                //减按钮
                labminus.setIcons(CutButtonImage.cuts("inkImg/button/B36.png"));
                labminus.setBounds(119, ScrenceUntil.Screen_y - 47, 17, 17);
                //小孩
                childBtn.setIcons(CutButtonImage.cuts("inkImg/button/B46.png"));
                childBtn.setBounds(ScrenceUntil.Screen_x - 328, ScrenceUntil.Screen_y - 28, 25, 25);
                //背包
                knapsackBtn.setIcons(CutButtonImage.cuts("inkImg/button/B54.png"));
                knapsackBtn.setBounds(ScrenceUntil.Screen_x - 298, ScrenceUntil.Screen_y - 28, 25, 25);
                // 组队
                groupBtn.setIcons(CutButtonImage.cuts("inkImg/button/B56.png"));
                groupBtn.setBounds(ScrenceUntil.Screen_x - 268, ScrenceUntil.Screen_y - 28, 25, 25);
                // 组队操作按钮
                btnOperation.setIcons(CutButtonImage.cuts("inkImg/button/47.png"));
                btnPlatform.setIcons(CutButtonImage.cuts("inkImg/button/47.png"));
                btnOperation.setBounds(ScrenceUntil.Screen_x - 302, ScrenceUntil.Screen_y - 67, 102, 17);
                btnPlatform.setBounds(ScrenceUntil.Screen_x - 302, ScrenceUntil.Screen_y - 50, 102, 17);
                // 切磋
                pkBtn.setIcons(CutButtonImage.cuts("inkImg/button/B48.png"));
                pkBtn.setBounds(ScrenceUntil.Screen_x - 238, ScrenceUntil.Screen_y - 28, 25, 25);
                // 给予
                getBtn.setIcons(CutButtonImage.cuts("inkImg/button/B47.png"));
                getBtn.setBounds(ScrenceUntil.Screen_x - 208, ScrenceUntil.Screen_y - 28, 25, 25);
                // 交易
                transactionBtn.setIcons(CutButtonImage.cuts("inkImg/button/B52.png"));
                transactionBtn.setBounds(ScrenceUntil.Screen_x - 178, ScrenceUntil.Screen_y - 28, 25, 25);
                // 坐骑
                petBtn.setIcons(CutButtonImage.cuts("inkImg/button/B58.png"));
                petBtn.setBounds(ScrenceUntil.Screen_x - 148, ScrenceUntil.Screen_y - 28, 25, 25);
                // 任务
                taskBtn.setIcons(CutButtonImage.cuts("inkImg/button/B53.png"));
                taskBtn.setBounds(ScrenceUntil.Screen_x - 118, ScrenceUntil.Screen_y - 28, 25, 25);
                // 好友列表
                friendsBtn.setIcons(CutButtonImage.cuts("inkImg/button/B49.png"));
                friendsBtn.setBounds(ScrenceUntil.Screen_x - 88, ScrenceUntil.Screen_y - 28, 25, 25);
                // 帮派
                gangBtn.setIcons(CutButtonImage.cuts("inkImg/button/B45.png"));
                gangBtn.setBounds(ScrenceUntil.Screen_x - 58, ScrenceUntil.Screen_y - 28, 25, 25);
                // 系统设置
                systemBtn.setIcons(CutButtonImage.cuts("inkImg/button/B55.png"));
                systemBtn.setBounds(ScrenceUntil.Screen_x - 28, ScrenceUntil.Screen_y - 28, 25, 25);
                //左下角一排的底图
                lowerRightImgBack.setIcon(new ImageIcon("inkImg/background/S25.png"));
                lowerRightImgBack.setBounds(ScrenceUntil.Screen_x - 338, ScrenceUntil.Screen_y - 38, 338, 38);
                //宠物头像坐标
                labpetimg.setBounds(ScrenceUntil.Screen_x - 239, 1, 38, 38);
                //角色图像坐标
                labroleimg.setBounds(ScrenceUntil.Screen_x - 127, 6, 40, 40);
                //人物头像框(二合一)
                labrolehead.setIcon(new ImageIcon("inkImg/background/S26.png"));
                labrolehead.setBounds(ScrenceUntil.Screen_x - 242, 0, 242, 52);
                //召唤兽图像框
                ZhuFrame.getZhuJpanel().remove(petlehead);
                //左上角边框背景
                labbackground.setIcon(new ImageIcon("inkImg/background/S30.png"));
                labbackground.setBounds(0, 0, 185, 54);
                // 左上角小地图边框
                mapiconBtn.setIcons(CutButtonImage.cuts("inkImg/button/B61.png"));
                //小地图
                Util.mapmodel.setZoom(CutButtonImage.cuts("inkImg/background/49.png", 25, 25, false));
                TestsmallmapJframe.getTestsmallmapJframe().getTestsmallmapJpanel().getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/22.png"));
                Util.mapmodel.MiniMap(new ImageIcon("resource/smap/s" + ditubianma + ".png").getImage());
                //左上角小图标
                String ic="inkImg/button/19.png";
                // 排行榜
                RanklistBtn.setIcons(CutButtonImage.cuts(ic));
                RanklistBtn.setBounds(3, 34, 18, 18);
                // 伙伴按钮
                palBtn.setIcons(CutButtonImage.cuts(ic));
                palBtn.setBounds(23, 34, 18, 18);
                // 新手引导
                GuideBtn.setIcons(CutButtonImage.cuts(ic));
                GuideBtn.setBounds(43, 34, 18, 18);
                // 查询
                findBtn.setIcons(CutButtonImage.cuts(ic));
                findBtn.setBounds(63, 34, 18, 18);
                // 竞技按钮
                arenaBtn.setIcons(CutButtonImage.cuts(ic));
                arenaBtn.setBounds(83, 34, 18, 18);
                // 藏宝阁
                CBGBtn.setIcons(CutButtonImage.cuts(ic));
                CBGBtn.setBounds(103, 34, 18, 18);
                // 试按钮
                protectBtn.setIcons(CutButtonImage.cuts(ic));
                protectBtn.setBounds(123, 34, 18, 18);
                // 活动
                TJBtn.setIcons(CutButtonImage.cuts(ic));
                TJBtn.setBounds(143, 34, 18, 18);
                // 当铺
                Dangpu.setIcons(CutButtonImage.cuts(ic));
                Dangpu.setBounds(3, 54, 18, 18);
                // 当铺取
                Dangqu.setIcons(CutButtonImage.cuts(ic));
                Dangqu.setBounds(23, 54, 18, 18);
                // 杂货商
                Zahuo.setIcons(CutButtonImage.cuts(ic));
                Zahuo.setBounds(43, 54, 18, 18);
                //医
                Zhiliao.setIcons(CutButtonImage.cuts(ic));
                Zhiliao.setBounds(63, 54, 18, 18);
                // 双倍
                Shuang.setIcons(CutButtonImage.cuts(ic));
                Shuang.setBounds(83, 54, 18, 18);
                //药
                yao.setIcons(CutButtonImage.cuts(ic));
                yao.setBounds(103, 54, 18, 18);
                //鬼任务
                gui.setIcons(CutButtonImage.cuts(ic));
                gui.setBounds(123, 54, 18, 18);
                //新手任务
                xin.setIcons(CutButtonImage.cuts(ic));
                xin.setBounds(143, 54, 18, 18);
                //技
                jineng.setIcons(CutButtonImage.cuts(ic));
                jineng.setBounds(123, 54, 18, 18);
                //兑换
                dui.setIcons(CutButtonImage.cuts(ic));
                dui.setBounds(123, 54, 18, 18);
                //小地图背景框
                labbackground.setIcon(new ImageIcon("inkImg/background/S30.png"));
                labbackground.setBounds(0, 0, 185, 54);
                //商城按钮
                ShopingMenu.setIcon(null);
                ShopingMenu.setBounds(185, 5, 35, 35);
                //抽奖按钮
                DrawMenu.setIcon(null);
                DrawMenu.setBounds(185 + 40, 5, 35, 35);
                Mall = SpriteFactory.VloadSprite("resource/mouse/商城.tcp", null);
                Draw = SpriteFactory.VloadSprite("resource/mouse/奖.tcp", null);
                if (Draw == null) {
                    Draw = Mall;
                }
                //加群
                jiaqun.setIcon(new ImageIcon("inkImg/button/group.png"));
                jiaqun.setBounds(185, 34, 100, 35);
            }
            /**
             * 右侧聊天面板**********************************************************************
             */
            if(changeJpanel!=null){
                changeJpanel.setIcon(new ImageIcon("img/chat/11D068FD.png"));
                msglableft.setIcons(CutButtonImage.cuts("inkImg/button/57.png"));
                msglableft.setBounds(2, ScrenceUntil.ChatFram_y/10*5-19, 20, 20);
                msglabbottom.setIcons(CutButtonImage.cuts("inkImg/button/B43.png"));
                msglabbottom.setBounds(21, ScrenceUntil.ChatFram_y/10*5-20, 20, 20);
                msglabtop.setIcons(CutButtonImage.cuts("inkImg/button/B42.png"));
                msglabtop.setBounds(40, ScrenceUntil.ChatFram_y/10*5-20, 20, 20);
                msglableft2.setIcons(CutButtonImage.cuts("inkImg/button/57.png"));
                msglableft2.setBounds(2, ScrenceUntil.ChatFram_y-20, 20, 20);
                msglabbottom2.setIcons(CutButtonImage.cuts("inkImg/button/B43.png"));
                msglabbottom2.setBounds(21, ScrenceUntil.ChatFram_y-21, 20, 20);
                msglabtop2.setIcons(CutButtonImage.cuts("inkImg/button/B42.png"));
                msglabtop2.setBounds(40, ScrenceUntil.ChatFram_y-21, 20, 20);
                clear.setIcons(CutButtonImage.cuts("inkImg/button/B39.png"));
                clear.setBounds(59, ScrenceUntil.ChatFram_y/10*5-20, 20, 20);
                clear2.setIcons(CutButtonImage.cuts("inkImg/button/B39.png"));
                clear2.setBounds(59, ScrenceUntil.ChatFram_y-21, 20, 20);
            }
            /**
             * 小孩面板
             */
            if(testChildJpanel!=null){
                testChildJpanel.remove(offBtn);
                offBtn=new FormsOnOffBtn("inkImg/button/1.png", 1, 1);
                offBtn.setBounds(582 - 37, 10, 25, 25);
                testChildJpanel.add(offBtn);
                //属性按钮 ,天资按钮
                if(sd==1){
                    testChildJpanel.getTestChildCardJpanel().getCar().show(testChildJpanel.getTestChildCardJpanel(), "l1");
                    labAttr.setIcons(CutButtonImage.cuts("inkImg/button/B180.png"));
                    labTalent.setIcons(CutButtonImage.cuts("inkImg/button/B181.png"));
                }else{
                    testChildJpanel.getTestChildCardJpanel().getCar().show(testChildJpanel.getTestChildCardJpanel(), "l2");
                    labAttr.setIcons(CutButtonImage.cuts("inkImg/button/B179.png"));
                    labTalent.setIcons(CutButtonImage.cuts("inkImg/button/B182.png"));
                }
                labAttr.setBounds(333, 48 - 17, 63, 26);
                labTalent.setBounds(333 + 65, 48 - 17, 63, 26);
                testChildJpanel.getTestChildCardJpanel().getChildTalentJpanel().setIcon(new ImageIcon("inkImg/background/128.png"));
                testChildJpanel.setIcon(new ImageIcon("inkImg/background/129.png"));
                testChildJpanel.getTestChildCardJpanel().getChildAttributeJpanel().setIcon(new ImageIcon("inkImg/background/130.png"));
                testChildJpanel.getTestChildCardJpanel().getChildAttributeJpanel().getBtnfollow().setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                testChildJpanel.getTestChildCardJpanel().getChildAttributeJpanel().getBtnfollow().setBounds(53, 181, 60, 26);
                testChildJpanel.getTestChildCardJpanel().getChildAttributeJpanel().getBtnfollow().setColors(UIUtils.COLOR_BTNPUTONG);
                testChildJpanel.getTestChildCardJpanel().getChildAttributeJpanel().getBtnStandby().setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                testChildJpanel.getTestChildCardJpanel().getChildAttributeJpanel().getBtnStandby().setBounds(130, 181, 60, 26);
                testChildJpanel.getTestChildCardJpanel().getChildAttributeJpanel().getBtnStandby().setColors(UIUtils.COLOR_BTNPUTONG);
                labchildclothes.setBounds(357 + 26, 295 - 13, 52, 50);
                labchildhat.setBounds(297 + 26, 295 - 12, 52, 50);
                labchildshoes.setBounds(477 + 26, 295 - 12, 52, 50);
                labchildarms.setBounds(417 + 26, 295 - 13, 52, 50);
                testChildJpanel.getTestChildCardJpanel().setBounds(293 + 26, 69 - 12, 240, 215);
                JLabel[] list= testChildJpanel.getLabListChild();
                for (int i = 0; i < list.length; i++) {
                    list[i].setText(null);
                    list[i].setBounds(57, 37 + i * 51, 39, 39);
                }
            }
            /**
             * 人物状态面板
             */
            if(teststateJpanel!=null){
                teststateJpanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
                teststateJpanel.getOffBtn().setBounds(362 - 37, 10, 25, 25);
                btnXxzb.setIcons(CutButtonImage.cuts("inkImg/button/49.png"));
                btnXxzb.setBounds(70, 164, 68, 17);
                btnXxzb.setText("形象装扮");
                for (int i = 0; i < dians.length; i++) {
                    if (i % 2 == 0) {
                        dians[i].setIcons(CutButtonImage.cuts("inkImg/button/12.png"));
                    } else {
                        dians[i].setIcons(CutButtonImage.cuts("inkImg/button/11.png"));
                    }
                    dians[i].setBounds(312 + i % 2 * 13, 213 + i / 2 * 24, 11, 16);
                }
                btnmount.setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));
                btnmount.setBounds(35, 372, 68, 26);
                btnmount.setColors(UIUtils.COLOR_BTNPUTONG);
                btnsure.setIcons(CutButtonImage.cuts("inkImg/button/49.png"));
                btnsure.setText("确认加点");
                wingBtn.setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));
                wingBtn.setBounds(113, 372, 68, 26);
                wingBtn.setColors(UIUtils.COLOR_BTNPUTONG);
                btnroleresistance.setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));
                btnroleresistance.setBounds(191, 372, 92, 26);
                btnroleresistance.setColors(UIUtils.COLOR_BTNPUTONG);
                btnset.setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));
                btnset.setBounds(269, 372, 92, 26);
                btnset.setColors(UIUtils.COLOR_BTNPUTONG);
                btndskills.setIcons(CutButtonImage.cuts("inkImg/button/18.png"));
                btndskills.setBounds(35, 405, 100, 26);
                btndskills.setColors(UIUtils.COLOR_BTNPUTONG);
                btnSevenTwo.setIcons(CutButtonImage.cuts("inkImg/button/18.png"));
                btnSevenTwo.setBounds(137, 405, 100, 26);
                btnSevenTwo.setColors(UIUtils.COLOR_BTNPUTONG);
                btnstall.setIcons(CutButtonImage.cuts("inkImg/button/18.png"));
                btnstall.setBounds(239, 405, 100, 26);
                btnstall.setColors(UIUtils.COLOR_BTNPUTONG);

                nameBtn.setIcons(CutButtonImage.cuts("inkImg/button/2.png"));
                nameBtn.setBounds(173, 32, 34, 17);
                nameBtn.setText("名字");
                idBtn.setIcons(CutButtonImage.cuts("inkImg/button/2.png"));
                idBtn.setBounds(173, 57, 34, 17);
                idBtn.setText("ID");
                labappellationBtn.setIcons(CutButtonImage.cuts("inkImg/button/2.png"));
                labappellationBtn.setBounds(173, 151, 34, 17);
                labappellationBtn.setText("称谓");

                attributeBtn = new CharacterBtn("inkImg/button/34.png", 1, UIUtils.COLOR_BTNTEXT, "切属性", 4);
                attributeBtn.setBounds(165, 188, 51, 17);
                teststateJpanel.add(attributeBtn);

                transformationBtn.setIcons(CutButtonImage.cuts("inkImg/button/2.png"));
                transformationBtn.setBounds(196, 332, 34, 17);
                transformationBtn.setText("转换");
                teststateJpanel.getLabrolename().setBounds(215, 33, 120, 15);
                teststateJpanel.getLabappeleid().setBounds(215, 59, 120, 15);
                teststateJpanel.getLabgangs().setBounds(215, 81, 120, 15);
                teststateJpanel.getLabprestige().setBounds(215, 106, 120, 15);
                teststateJpanel.getLabrecord().setBounds(215, 129, 120, 15);
                teststateJpanel.getLabappellation().setBounds(215, 150, 120, 18);
                teststateJpanel.getLabrace().setBounds(53, 148, 100, 15);
                teststateJpanel.getLabrace().setForeground(new Color(0, 0, 0));
                teststateJpanel.getLabrisegrade().setBounds(91, 156, 55, 15);
                teststateJpanel.getLabrolelevel().setBounds(80, 189, 80, 15);
                teststateJpanel.getLabHP().setBounds(80, 213, 150, 15);
                teststateJpanel.getLabMP().setBounds(80, 237, 150, 15);
                teststateJpanel.getLabAP().setBounds(80, 261, 125, 15);
                teststateJpanel.getLabSP().setBounds(80, 285, 125, 15);
                teststateJpanel.getLabCP().setBounds(80, 309, 125, 15);
                teststateJpanel.getLabEXP().setBounds(91, 309, 185, 15);
                teststateJpanel.getLabrootbone().setBounds(275, 213, 61, 15);
                teststateJpanel.getLabintelligence().setBounds(275, 237, 61, 15);
                teststateJpanel.getLabpower().setBounds(275, 261, 61, 15);
                teststateJpanel.getLabspeed().setBounds(275, 285, 61, 15);
                teststateJpanel.getLabability().setBounds(275, 310, 61, 15);
                teststateJpanel.getLabpointnumber().setBounds(292, 188, 41, 15);
                teststateJpanel.getLabrolehead().setBounds(67, 41, 75, 100);
                teststateJpanel.remove(teststateJpanel.getLabroleheadFrame());
                if(lvltrue<=3){
                    teststateJpanel.setIcon(new ImageIcon("inkImg/background/S34.png"));
                    btnsure.setBounds(265, 309, 68, 17);
                    teststateJpanel.getLabEXP().setBounds(80, 309, 150, 15);
                }else{
                    teststateJpanel.setIcon(new ImageIcon("inkImg/background/S35.png"));
                    btnsure.setBounds(265, 333, 68, 17);
                    teststateJpanel.getLabEXP().setBounds(80, 333, 150, 15);
                }
            }
            /**
             * 背包面板
             */
            if(testpackJapnel!=null){
                testpackJapnel.setIcon(new ImageIcon("inkImg/background/S69.png"));//背景图
                testpackJapnel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
                testpackJapnel.getOffBtn().setBounds(412 - 25, 0, 25, 25);
                for (int i = 0; i < choseGoodsJLabel.length; i++) {
                    PathPoint pathPoint = testpackJapnel.path(i);
                    choseGoodsJLabel[i].setBounds(pathPoint.getX(), pathPoint.getY(), 50, 50);
                }
                int Flag = 0, count = 1;// 用来标记行和列
                // 存放物品的表格1~24
                for (int i = 0; i < 24; i++) {
                    if ((Flag < 6) && (count == 1)) {
                        GoodsListLabel[i].setBounds(47 + Flag * 51, 262, 49, 49);
                        Flag++;// 用来标记行
                    }
                    if ((Flag < 6) && (count == 2)) {
                        GoodsListLabel[i].setBounds(47 + Flag * 51, 313, 49, 49);
                        Flag++;// 用来标记行
                    }
                    if ((Flag < 6) && (count == 3)) {
                        GoodsListLabel[i].setBounds(47 + Flag * 51, 364, 49, 49);
                        Flag++;// 用来标记行
                    }
                    if ((Flag < 6) && (count == 4)) {
                        GoodsListLabel[i].setBounds(47 + Flag * 51, 415, 49, 49);
                        Flag++;// 用来标记行
                    } else if (Flag == 6) {
                        Flag = 0;
                        count++;
                    }
                }
                btnchangepwd.setIcons(CutButtonImage.cuts("inkImg/button/B60.png"));
                btnchangepwd.setBounds(170, 180, 92, 26);
                btnchangepwd.setColors(UIUtils.COLOR_BTNPUTONG);
                btnlock.setIcons(CutButtonImage.cuts("inkImg/button/2.png"));
                btnlock.setBounds(343, 210, 36, 18);
                btnlock.setColors(UIUtils.COLOR_YELLOW);
                btnunlock.setIcons(CutButtonImage.cuts("inkImg/button/2.png"));
                btnunlock.setBounds(343, 233, 36, 18);
                btnunlock.setColors(UIUtils.COLOR_YELLOW);
                btngoodlock.setIcons(CutButtonImage.cuts("inkImg/button/56.png"));
                btngoodlock.setBounds(202, 233, 18, 18);
                btngoodunlock.setIcons(CutButtonImage.cuts("inkImg/button/57.png"));
                btngoodunlock.setBounds(222, 233, 18, 18);
                clearAll.setIcons(CutButtonImage.cuts("inkImg/button/g2.png"));
                clearAll.setBounds(242, 233, 18, 18);
                clearAll.setColors(UIUtils.COLOR_YELLOW);
                orderflag.setIcons(CutButtonImage.cuts("inkImg/button/g2.png"));
                orderflag.setBounds(262, 233, 18, 18);
                orderflag.setColors(UIUtils.COLOR_YELLOW);
                shou.setIcons(CutButtonImage.cuts("inkImg/button/2.png"));
                shou.setBounds(307, 233, 36, 18);
                shou.setColors(UIUtils.COLOR_YELLOW);
                xingpan.setIcons(CutButtonImage.cuts("inkImg/button/2.png"));
                xingpan.setBounds(307, 210, 36, 18);
                xingpan.setColors(UIUtils.COLOR_YELLOW);
                //四个按钮
                for (int i = 0; i < btnrights.length; i++) {
                    btnrights[i] .setIcons(CutButtonImage.cuts("inkImg/button/40-" + (i+1) + ".png"));
                    btnrights[i].setBounds(353, 263 + i * 35, 39, 31);
                }
                //宝石强化
                labGemIntensify.setBounds(165, 34, 32, 29);
            }
            /**
             * 设置密码面板
             */
            if(setPasswordJpanel!=null){
                setPasswordJpanel.setPreferredSize(new Dimension(362, 316));
                setPasswordJpanel.setIcon(new ImageIcon("inkImg/background/S91.png"));
                setPasswordJpanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
                setPasswordJpanel.getOffBtn().setBounds(362 - 37, 10, 25, 25);
                setPasswordJpanel.getBtnSetPassword().setIcons(CutButtonImage.cuts("inkImg/button/18.png"));
                setPasswordJpanel.getBtnSetPassword().setBounds(143, 246, 100, 26);
                setPasswordJpanel.getBtnSetPassword().setColors(UIUtils.COLOR_BTNPUTONG);
                setPasswordJpanel.getPassAreaText().setBounds(129, 64, 194, 16);
            }
            /**
             * 修改密码面板
             */
            if(changePasswordJpanel!=null){
                changePasswordJpanel.setPreferredSize(new Dimension(362, 335));
                changePasswordJpanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
                changePasswordJpanel.getOffBtn().setBounds(362 - 37, 10, 25, 25);
                changePasswordJpanel.getBtnChangepwd().setIcons(CutButtonImage.cuts("inkImg/button/18.png"));
                changePasswordJpanel.getBtnChangepwd().setBounds(135, 268, 100, 26);
                changePasswordJpanel.getBtnChangepwd().setColors(UIUtils.COLOR_BTNPUTONG);
                changePasswordJpanel.setIcon(new ImageIcon("inkImg/background/S80.png"));
                changePasswordJpanel.getOldpassword().setBounds(129, 64, 194, 16);
                changePasswordJpanel.getNewpassword().setBounds(129, 92, 194, 16);
            }
            /**
             * 解锁面板
             */
            if(unLockJpanel!=null){
                unLockJpanel.setPreferredSize(new Dimension(362, 316));
                unLockJpanel.setIcon(new ImageIcon("inkImg/background/S92.png"));
                unLockJpanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
                unLockJpanel.getOffBtn().setBounds(362 - 37, 10, 25, 25);
                unLockJpanel.getTextUnlockpwd().setBounds(129, 64, 194, 16);
                unLockJpanel.getBtnSureunlock().setIcons(CutButtonImage.cuts("inkImg/button/18.png"));
                unLockJpanel.getBtnSureunlock().setBounds(143, 246, 100, 26);
                unLockJpanel.getBtnSureunlock().setColors(UIUtils.COLOR_BTNPUTONG);

            }
            /**
             * 星录面板
             */
            if(jpanelStarCardMain!=null){
               int bigType= jpanelStarCardMain.getBigType();
                jpanelStarCardMain.setPreferredSize(new Dimension(637, 425));
                jpanelStarCardMain.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
                jpanelStarCardMain.getOffBtn().setBounds(637 - 37, 10, 25, 25);
                if (bigType == 1) {
                    jpanelStarCardMain.setIconLeft(new ImageIcon("inkImg/background/S105.png"));
                } else if (bigType == 2) {
                    jpanelStarCardMain.setIconLeft(new ImageIcon("inkImg/background/S106.png"));
                }
                jpanelStarCardMain.setIconBack(new ImageIcon("inkImg/background/S104.png"));

                cardBackImg.setBounds(28 + 24, 65 - 14, 160, 221);
                cardBackImg.setIcon(new ImageIcon("inkImg/background/S107.png"));
                lockBtn.setIcons(CutButtonImage.cuts("inkImg/button/56.png"));
                lockBtn.setBounds(38 + 47 + 25, 68 + 217 - 15 + 7, 18, 18);
                unlockBtn.setIcons(CutButtonImage.cuts("inkImg/button/57.png"));
                unlockBtn.setBounds(38 + 47 + 25 + 25, 68 + 217 - 15 + 7, 18, 18);
                attributeMenuBtn.setIcons(CutButtonImage.cuts("inkImg/button/B198.png"));
                attributeMenuBtn.setBounds(57, 18, 63, 26);
                recastMenuBtn.setIcons(CutButtonImage.cuts("inkImg/button/B199.png"));
                recastMenuBtn.setBounds(57 + 65, 18, 63, 26);
                cultivateBtn.setIcons(CutButtonImage.cuts("inkImg/button/B204.png"));
                cultivateBtn.setBounds(34 + 25, 72 - 15, 30, 48);
                lianStarBtn.setIcons(CutButtonImage.cuts("inkImg/button/B201.png"));
                lianStarBtn.setBounds(34 + 25, 72 - 15 + 50 * 3, 30, 48);
                upgradeBtn.setIcons(CutButtonImage.cuts("inkImg/button/B205.png"));
                upgradeBtn.setBounds(34 + 25, 72 - 15 + 50 * 1, 30, 48);
                redoBtn.setIcons(CutButtonImage.cuts("inkImg/button/B207.png"));
                redoBtn.setBounds(34 + 25, 72 - 15 + 50 * 2, 30, 48);
                cardImg.setBounds(28 + 25, 65 - 15, 160, 220);
                starCardImg.setBounds(137 + 25, 98 - 15, 55, 53);
                materialsImgs.setBounds(224 + 25, 98 - 15, 55, 53);
                radioOneImg.setIcon(new ImageIcon("inkImg/button/B118.png"));
                radioOneImg.setBounds(107 + 25 + 1, 78 - 15 + 1, 19, 19);
                radioTwoImg.setBounds(215 + 25 + 6, 78 - 15 + 1, 19, 19);
                for (int i = 0; i < materialsLab.length; i++) {
                    materialsLab[i].setBounds(42 + 25 + i % 6 * 51, 297 - 15 + i / 6 * 51, 50, 50);
                }
                for (int i = 0; i < starCardLab.length; i++) {
                    starCardLab[i].setBounds(379 + 25 - 2 + i % 4 * 51, 60 - 15 + 3 + i / 4 * 51, 50, 50);
                }
                caozuoBtn.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                caozuoBtn.setBounds(180 + 25, 240 - 15, 60, 26);
                caozuoBtn.setColors(UIUtils.COLOR_BTNPUTONG);
                joinBtn.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                joinBtn.setBounds(82 + 25, 370 - 15, 60, 26);
                joinBtn.setColors(UIUtils.COLOR_BTNPUTONG);
                fetchBtn.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                fetchBtn.setBounds(395 + 25, 372 - 15 + 3, 60, 26);
                fetchBtn.setColors(UIUtils.COLOR_BTNPUTONG);
                soulBackBtn.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                soulBackBtn.setBounds(495 + 25, 372 - 15 + 3, 60, 26);
                soulBackBtn.setColors(UIUtils.COLOR_BTNPUTONG);
                exchangeBtn.setIcons(CutButtonImage.cuts("inkImg/button/2.png"));
                exchangeBtn.setBounds(340 + 25 - 2, 40 - 15 + 1, 34, 17);
                exchangeBtn.setColors(UIUtils.COLOR_BTNTEXT);
                supplementBtn.setIcons(CutButtonImage.cuts("inkImg/button/2.png"));
                supplementBtn.setBounds(143 + 25 + 1, 345 - 15 + 1, 34, 17);
                supplementBtn.setColors(UIUtils.COLOR_BTNTEXT);
                nameLvlLab.setBounds(188 + 25, 64 - 15, 180, 66);
                powerLab.setBounds(190 + 25, 142 - 15, 180, 80);
                fiveElementsLab.setBounds(190 + 25, 193 - 15, 180, 116);
                StarArrayLab.setBounds(190 + 25, 320 - 15, 180, 20);
                starArrayBackImg.setIcon(new ImageIcon("inkImg/background/S116.png"));
                starArrayBackImg.setBounds(225 + 25, 343 - 15, 51, 51);
                starArryImg.setBounds(227 + 25, 345 - 15, 47, 47);
                deleteBtn.setIcons(CutButtonImage.cuts("inkImg/button/2.png"));
                deleteBtn.setBounds(280 + 25, 345 - 15, 34, 17);
                deleteBtn.setColors(UIUtils.COLOR_BTNTEXT);
                transferBtn .setIcons(CutButtonImage.cuts("inkImg/button/2.png"));
                transferBtn.setBounds(280 + 25, 365 - 15, 34, 17);
                transferBtn.setColors(UIUtils.COLOR_BTNTEXT);
            }
            /**
             * 星录兑换面板
             */
            if(jpanelCashRewardsMain!=null){
                jpanelCashRewardsMain.setPreferredSize(new Dimension(378, 332));
                jpanelCashRewardsMain.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
                jpanelCashRewardsMain.getOffBtn().setBounds(378 - 37, 10, 25, 25);
                jpanelCashRewardsMain.setIconBack(new ImageIcon("inkImg/background/S115.png"));
                for (int i = 0; i < goodsLabs.length; i++) {
                    goodsLabs[i].setBounds(49 + i % 6 * 51, 56 + i / 6 * 51, 50, 50);
                }
                jpanelCashRewardsMain.getChooseGoods().setBounds(103, 189, 55, 53);
                jpanelCashRewardsMain.getTextNum().setBounds(224, 192, 48, 16);
                jpanelCashRewardsMain.getExchangeBtn().setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                jpanelCashRewardsMain.getExchangeBtn().setBounds(164, 255, 60, 26);
                jpanelCashRewardsMain.getExchangeBtn().setColors(UIUtils.COLOR_BTNPUTONG);
            }
            /**
             * 确定提示框
             */
            OptionsJframe.getOptionsJframe().getOptionsJpanel().setIcon(new ImageIcon("inkImg/background/S62.png"));
            OptionsJframe.getOptionsJframe().getOptionsJpanel().getBtn1().setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));
            OptionsJframe.getOptionsJframe().getOptionsJpanel().getBtn1().setBounds(119, 105, 68, 26);
            OptionsJframe.getOptionsJframe().getOptionsJpanel().getBtn1().setColors(UIUtils.COLOR_BTNPUTONG);
            OptionsJframe.getOptionsJframe().getOptionsJpanel().getBtn2().setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));
            OptionsJframe.getOptionsJframe().getOptionsJpanel().getBtn2().setBounds(347, 105, 68, 26);
            OptionsJframe.getOptionsJframe().getOptionsJpanel().getBtn2().setColors(UIUtils.COLOR_BTNPUTONG);
            /**
             * 帮派
             */
            if(factionMainJpanel!=null){
                factionMainJpanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
                factionMainJpanel.getOffBtn().setBounds(662 - 37, 10, 25, 25);
                int menuType = factionMemberJpanel.getMenuType();
                factionMainJpanel.getBtnMenuPandect().setIcons(CutButtonImage.cuts("inkImg/button/B271.png"));
                factionMainJpanel.getBtnMenuMember().setIcons(CutButtonImage.cuts("inkImg/button/B266.png"));
                factionMainJpanel.getBtnMenuWar().setIcons(CutButtonImage.cuts("inkImg/button/B269.png"));
//                    btnMenuPandect.setIcons(CutButtonImage.cuts("inkImg/button/B270.png"));
                    btnMenuPandect.setBounds(56, 15, 100, 35);
//                    btnMenuMember.setIcons(CutButtonImage.cuts("inkImg/button/B267.png"));
                    btnMenuMember.setBounds(158, 15, 100, 35);
//                    btnMenuWar.setIcons(CutButtonImage.cuts("inkImg/button/B269.png"));
                    btnMenuWar.setBounds(260, 15, 100, 35);
//                }else if (caozuo == 2) {

                    if (menuType == 5) {
                        factionMemberJpanel.getBtnMenuAll().setIcons(CutButtonImage.cuts("inkImg/button/B273.png"));//全体开
                        factionMemberJpanel.getBtnMenuCore().setIcons(CutButtonImage.cuts("inkImg/button/B274.png"));//核心关
                        factionMemberJpanel.getBtnMenuApply().setIcons(CutButtonImage.cuts("inkImg/button/B278.png"));//申请关
                    } else if (menuType == 6) {
                        factionMemberJpanel.getBtnMenuAll().setIcons(CutButtonImage.cuts("inkImg/button/B272.png")); //全体关
                        factionMemberJpanel.getBtnMenuCore().setIcons(CutButtonImage.cuts("inkImg/button/B275.png"));//核心开
                        factionMemberJpanel.getBtnMenuApply().setIcons(CutButtonImage.cuts("inkImg/button/B278.png"));//申请关
                    } else if (menuType == 7) {
                        factionMemberJpanel.getBtnMenuAll().setIcons(CutButtonImage.cuts("inkImg/button/B272.png")); //全体关
                        factionMemberJpanel.getBtnMenuCore().setIcons(CutButtonImage.cuts("inkImg/button/B274.png"));//核心关
                        factionMemberJpanel.getBtnMenuApply().setIcons(CutButtonImage.cuts("inkImg/button/B279.png"));//申请开
                        factionMemberJpanel.setIconCoumn(CutButtonImage.getImage("inkImg/background/S170.png", -1, -1));
                    }
                    factionMemberJpanel.getBtnMenuAll().setBounds(56, 63, 96, 26);
                    factionMemberJpanel.getBtnMenuCore().setBounds(154, 63, 96, 26);
                    factionMemberJpanel.getBtnMenuApply().setBounds(252, 63, 96, 26);
                factionPandectJpanel.setIcon(new ImageIcon("inkImg/background/S166.png"));
                factionPandectJpanel.getLabFactionName().setBounds(541, 87, 101, 16);
                factionPandectJpanel.getLabFactionLvl().setBounds(541, 129, 101, 16);
                factionPandectJpanel.getLabFactionMoney().setBounds(541, 171, 101, 16);
                factionPandectJpanel.getLabFactionNum().setBounds(541, 213, 101, 16);
                factionPandectJpanel.getLabFactionWang().setBounds(541, 255, 101, 16);
                factionPandectJpanel.getScrollPane().setBounds(50, 345, 490, 88);
                factionPandectJpanel.getScrollPane().getVerticalScrollBar().setUI(new SrcollPanelUI());
                factionPandectJpanel.getBtnReward().setIcons(CutButtonImage.cuts("inkImg/button/18.png"));
                factionPandectJpanel.getBtnReward().setBounds(541, 343, 100, 26);
                factionPandectJpanel.getBtnReward().setColors(UIUtils.COLOR_BTNPUTONG);
                factionPandectJpanel.getBtnWarehouse().setIcons(CutButtonImage.cuts("inkImg/button/18.png"));
                factionPandectJpanel.getBtnWarehouse().setBounds(541, 373, 100, 26);
                factionPandectJpanel.getBtnWarehouse().setColors(UIUtils.COLOR_BTNPUTONG);
                for (int i = 0; i < factionPandectJpanel.getBtnArrTower().length; i++) {// 24,42
                    factionPandectJpanel.getBtnArrTower()[i].setIcons(CutButtonImage.cuts("inkImg/button/B303.png"));
                }
                factionPandectJpanel.getBtnTechfun().setIcons(CutButtonImage.cuts("inkImg/button/B299.png"));
                factionPandectJpanel.getBtnTechfun().setBounds(385, 200, 108, 85);
                factionPandectJpanel.getBtnTwoDragon().setIcons(CutButtonImage.cuts("inkImg/button/B291.png"));
                factionPandectJpanel.getBtnTwoDragon().setBounds(370, 160, 21, 27);
                factionPandectJpanel.getBtnTwoTiger().setIcons(CutButtonImage.cuts("inkImg/button/B290.png"));
                factionPandectJpanel.getBtnTwoTiger().setBounds(326, 134, 21, 32);
                factionPandectJpanel.getBtnBase().setIcons(CutButtonImage.cuts("inkImg/button/B305.png"));
                factionPandectJpanel.getBtnBase().setBounds(330, 93, 130, 88);
                factionPandectJpanel.getBtnDoor().setIcons(CutButtonImage.cuts("inkImg/button/B300.png"));
                factionPandectJpanel.getBtnDoor().setBounds(93, 231, 78, 59);
                factionPandectJpanel.getBtnDye().setIcons(CutButtonImage.cuts("inkImg/button/B301.png"));
                factionPandectJpanel.getBtnDye().setBounds(427, 160, 102, 70);
                factionPandectJpanel.getBtnForge().setIcons(CutButtonImage.cuts("inkImg/button/B298.png"));
                factionPandectJpanel.getBtnForge().setBounds(305, 256, 86, 52);
                factionPandectJpanel.getBtnKylin().setIcons(CutButtonImage.cuts("inkImg/button/B296.png"));
                factionPandectJpanel.getBtnKylin().setBounds(241, 179, 38, 47);
                factionPandectJpanel.getBtnFourDragon().setIcons(CutButtonImage.cuts("inkImg/button/B294.png"));
                factionPandectJpanel.getBtnFourDragon().setBounds(203, 202, 22, 19);
                factionPandectJpanel.getBtnFourRosefinch().setIcons(CutButtonImage.cuts("inkImg/button/B293.png"));
                factionPandectJpanel.getBtnFourRosefinch().setBounds(293, 204, 20, 22);
                factionPandectJpanel.getBtnFourTiger().setIcons(CutButtonImage.cuts("inkImg/button/B292.png"));
                factionPandectJpanel.getBtnFourTiger().setBounds(250, 180, 19, 18);
                factionPandectJpanel.getBtnFourTortoise().setIcons(CutButtonImage.cuts("inkImg/button/B295.png"));
                factionPandectJpanel.getBtnFourTortoise().setBounds(244, 224, 16, 22);
                factionPandectJpanel.getBtnShop().setIcons(CutButtonImage.cuts("inkImg/button/B302.png"));
                factionPandectJpanel.getBtnShop().setBounds(50, 175, 57, 61);
                factionPandectJpanel.getBtnTownHall().setIcons(CutButtonImage.cuts("inkImg/button/B304.png"));
                factionPandectJpanel.getBtnTownHall().setBounds(438, 62, 87, 71);
                factionPandectJpanel.getBtnWare().setIcons(CutButtonImage.cuts("inkImg/button/B297.png"));
                factionPandectJpanel.getBtnWare().setBounds(279, 75, 99, 67);



                factionMemberJpanel.getTextField().setBounds(540, 69, 94, 16);
                factionMemberJpanel.getScrollPane().setBounds(51, 109, 590, 314);
                factionMemberJpanel.getScrollPane().getVerticalScrollBar().setUI(new SrcollPanelUI());
                factionMemberJpanel.getBtnOffice().setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                factionMemberJpanel.getBtnOffice().setBounds(204, 429, 60, 26);
                factionMemberJpanel.getBtnOffice().setColors(UIUtils.COLOR_BTNPUTONG);
                factionMemberJpanel.getBtnOutgoing().setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                factionMemberJpanel.getBtnOutgoing().setBounds(267, 429, 60, 26);
                factionMemberJpanel.getBtnOutgoing().setColors(UIUtils.COLOR_BTNPUTONG);
                factionMemberJpanel.getBtnKick().setIcons(CutButtonImage.cuts("inkImg/button/18.png"));
                factionMemberJpanel.getBtnKick().setBounds(330, 429, 100, 26);
                factionMemberJpanel.getBtnKick().setColors(UIUtils.COLOR_BTNPUTONG);
                factionMemberJpanel.getBtnBreak().setIcons(CutButtonImage.cuts("inkImg/button/18.png"));
                factionMemberJpanel.getBtnBreak().setBounds(433, 429, 100, 26);
                factionMemberJpanel.getBtnBreak().setColors(UIUtils.COLOR_BTNPUTONG);
                factionMemberJpanel.getBtnAddFriend().setIcons(CutButtonImage.cuts("inkImg/button/18.png"));
                factionMemberJpanel.getBtnAddFriend().setBounds(536, 429, 100, 26);
                factionMemberJpanel.getBtnAddFriend().setColors(UIUtils.COLOR_BTNPUTONG);
                if(factionMemberJpanel.getLabCheck().getIcon()!=null){
                    factionMemberJpanel.getLabCheck().setIcon(null);
                }else{
                    factionMemberJpanel.getLabCheck().setIcon(new ImageIcon("inkImg/button/B88.png"));
                }
                factionMemberJpanel.getLabCheck().setBounds(50, 437, 17, 16);
                factionMemberJpanel.setIcon(new ImageIcon("inkImg/background/S167.png"));
                if(factionMemberJpanel.getMenuType()<7){
                    factionMemberJpanel.getTableModel().setColumnCount(7);
                    factionMemberJpanel.getTable().getColumnModel().getColumn(0).setPreferredWidth(100);
                    factionMemberJpanel.getTable().getColumnModel().getColumn(1).setPreferredWidth(65);
                    factionMemberJpanel.getTable().getColumnModel().getColumn(2).setPreferredWidth(65);
                    factionMemberJpanel.getTable().getColumnModel().getColumn(3).setPreferredWidth(65);
                    factionMemberJpanel.getTable().getColumnModel().getColumn(4).setPreferredWidth(105);
                    factionMemberJpanel.getTable().getColumnModel().getColumn(5).setPreferredWidth(110);
                    factionMemberJpanel.getTable().getColumnModel().getColumn(6).setPreferredWidth(63);
                }
                factionMemberJpanel.showMenuMessage(FactionMainJframe.getFactionMainJframe().getFactionMainJpanel().getFactionCardJpanel().getGangResultBean());
                factionMemberJpanel.changeTable();
            }

            /**
             * 大话精灵好友列表
             */
            if(testfriendlistJapnel!=null){
                testfriendlistJapnel.setIcon(new ImageIcon("inkImg/background/S50.png"));
                testfriendlistJapnel.getjScrollPane().getVerticalScrollBar().setUI(new SrcollPanelUI());
                testfriendlistJapnel.getBtnAdd().setIcons(CutButtonImage.cuts("inkImg/button/B35.png"));
                testfriendlistJapnel.getBtnCha().setIcons(CutButtonImage.cuts("inkImg/button/B40.png"));
            }

            /**
             * 任务窗口
             */
            if(testtaskJapnel!=null){
                testtaskJapnel.setPreferredSize(new Dimension(582, 415));
                testtaskJapnel.setIcon(new ImageIcon("inkImg/background/S37.png"));
                testtaskJapnel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
                testtaskJapnel.getOffBtn().setBounds(559, 0, 25, 25);
                testtaskJapnel.getjScrollPane().getVerticalScrollBar().setUI(new SrcollPanelUI());
                testtaskJapnel.getjScrollPane().setBounds(50, 79, 217, 307);
                testtaskJapnel.getjScrollPane2().getVerticalScrollBar().setUI(new SrcollPanelUI());
                testtaskJapnel.getjScrollPane2().setBounds(275, 79, 287, 307);
                testtaskJapnel.getBtnQX().setIcons(CutButtonImage.cuts("inkImg/button/49.png"));
                testtaskJapnel.getBtnQX().setBounds(490, 38, 68, 17);
                testtaskJapnel.getBtnQX().setColors(UIUtils.COLOR_BTNTEXT);
            }
            /**
             * 坐骑面板
             */
            if(mountJPanel!=null){
                mountJPanel.setPreferredSize(new Dimension(415, 475));
                mountJPanel.setIcon(new ImageIcon("inkImg/background/S72.png"));
                mountJPanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
                mountJPanel.getOffBtn().setBounds(415 - 25, 0, 25, 25);
                mountJPanel.getLabmountlevel().setBounds(247, 29, 99, 17);//坐骑等级
                mountJPanel.getLabmounttili().setBounds(247, 63, 99, 17);//坐骑体力
                mountJPanel.getLabmountintelligence().setBounds(247, 99, 99, 17);//灵性
                mountJPanel.getLabmountpower().setBounds(247, 134, 99, 17);//力量
                mountJPanel.getLabmountRootbone().setBounds(247, 169, 99, 17);//根骨
                mountJPanel.getLabmountexp().setBounds(247, 203, 99, 17);//经验
                mountJPanel.getjScrollPane1().getVerticalScrollBar().setUI(new SrcollPanelUI());
                mountJPanel.getjScrollPane1().setBounds(47, 266, 146, 159);
                mountJPanel.getjScrollPane2().getVerticalScrollBar().setUI(new SrcollPanelUI());
                mountJPanel.getjScrollPane2().setBounds(193, 266, 208, 159);
                mountJPanel.getBtnRiding().setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));//骑乘
                mountJPanel.getBtnRiding().setBounds(45, 432, 68, 26);
                mountJPanel.getBtnRiding().setColors(UIUtils.COLOR_BTNPUTONG);
                mountJPanel.getBtnControl().setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));//管制
                mountJPanel.getBtnControl().setBounds(114, 432, 68, 26);
                mountJPanel.getBtnControl().setColors(UIUtils.COLOR_BTNPUTONG);
                mountJPanel.getBtnFeeding().setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));//喂养
                mountJPanel.getBtnFeeding().setBounds(183, 432, 68, 26);
                mountJPanel.getBtnFeeding().setColors(UIUtils.COLOR_BTNPUTONG);
                mountJPanel.getBtnKills().setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));//技能
                mountJPanel.getBtnKills().setBounds(252, 432, 68, 26);
                mountJPanel.getBtnKills().setColors(UIUtils.COLOR_BTNPUTONG);
                mountJPanel.getBtnRelease().setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));//放生
                mountJPanel.getBtnRelease().setBounds(321, 432, 68, 26);
                mountJPanel.getBtnRelease().setColors(UIUtils.COLOR_BTNPUTONG);
            }
            /**
             * 排行榜面板
             */
            if(rankingListJpanel!=null){
                rankingListJpanel.getLabgundong().setIcon(new ImageIcon("inkImg/button/23.png.png"));
                rankingListJpanel.setIcon(new ImageIcon("inkImg/background/59.png"));
                rankingListJpanel.setIcon1(new ImageIcon("inkImg/background/69.png"));
                rankingListJpanel.getLabgundong().setBounds(220, 45, 17, 336);
                rankingListJpanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
                rankingListJpanel.getOffBtn().setBounds(642 - 37, 10, 25, 25);
                rankingListJpanel.getLabtext1().setBounds(255, 33, 85, 20);
                rankingListJpanel.getLabtext2().setBounds(340, 33, 100, 20);
                rankingListJpanel.getLabtext3().setBounds(255, 53, 100, 20);
                rankingListJpanel.getLabtext4().setBounds(360, 53, 200, 20);
                rankingListJpanel.getjScrollPane1().getVerticalScrollBar().setUI(new SrcollPanelUI());
                rankingListJpanel.getjScrollPane1().setBounds(48, 28, 190, 373);
                rankingListJpanel.getjScrollPane2().getVerticalScrollBar().setUI(new SrcollPanelUI());
                rankingListJpanel.getjScrollPane2().setBounds(239, 98, 383, 301);
            }
            /**
             * 称谓面板
             */
            if(change_titleJpanel!=null){
                change_titleJpanel.setPreferredSize(new Dimension(292, 395));
                change_titleJpanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
                change_titleJpanel.getOffBtn().setBounds(292 - 28, 0, 25, 25);
                change_titleJpanel.getjScrollPane().getVerticalScrollBar().setUI(new SrcollPanelUI());
                change_titleJpanel.getjScrollPane().setBounds(60, 75, 208 - 4, 132);
                change_titleJpanel.getLabnamech().setBounds(130, 46-13, 111 + 17, 16);
                change_titleJpanel.getBtnsure().setIcons(CutButtonImage.cuts("inkImg/button/B60.png"));
                change_titleJpanel.getBtnsure().setBounds(52, 248 + 86 + 12,92, 26);
                change_titleJpanel.getBtnsure().setColors(UIUtils.COLOR_BTNPUTONG);
                change_titleJpanel.getBtnhide().setIcons(CutButtonImage.cuts("inkImg/button/B60.png"));
                change_titleJpanel.getBtnhide().setBounds(164, 248 + 86 + 12,92, 26);
                change_titleJpanel.getBtnhide().setColors(UIUtils.COLOR_BTNPUTONG);
                change_titleJpanel.getTextArea().setBounds(56, 215, 204, 107);
                change_titleJpanel.setIcon(new ImageIcon("inkImg/background/S48.png"));
            }

            /**
             * 种族转换界面
             */
            if(raceChangeMainJpanel!=null){
                raceChangeMainJpanel.getOnOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
                raceChangeMainJpanel.getOnOffBtn().setBounds(500 - 37, 10, 25, 25);
                raceChangeMainJpanel.getMenuBtnHuman().setIcons(CutButtonImage.cuts("inkImg/button/B194.png"));
                raceChangeMainJpanel.getMenuBtnHuman().setBounds(41 + 0 * 84, 23, 82, 35);
                raceChangeMainJpanel.getMenuBtnInferno().setIcons(CutButtonImage.cuts("inkImg/button/B191.png"));
                raceChangeMainJpanel.getMenuBtnInferno().setBounds(41 + 1 * 84, 23, 82, 35);
                raceChangeMainJpanel.getMenuBtnImmortal().setIcons(CutButtonImage.cuts("inkImg/button/B195.png"));
                raceChangeMainJpanel.getMenuBtnImmortal().setBounds(41 + 2 * 84, 23, 82, 35);
                raceChangeMainJpanel.getMenuBtnGhost().setIcons(CutButtonImage.cuts("inkImg/button/B187.png"));
                raceChangeMainJpanel.getMenuBtnGhost().setBounds(41 + 3 * 84, 23, 82, 35);
                raceChangeMainJpanel.getMenuBtnNagas().setIcons(CutButtonImage.cuts("inkImg/button/B189.png"));
                raceChangeMainJpanel.getMenuBtnNagas().setBounds(41 + 4 * 84, 23, 82, 35);
                for (int i = 0; i < raceChangeMainJpanel.getChangeLabel().length; i++) {
                    raceChangeMainJpanel.getChangeLabelKuang()[i].setIcon(CutButtonImage.getImage("inkImg/background/S103.png", 70, 90));
                    raceChangeMainJpanel.getChangeLabelBack()[i].setIcon(CutButtonImage.getImage("inkImg/background/S102.png", 70, 90));
                }
                for (int i = 0; i < raceChangeMainJpanel.getSexBtn().length; i++) {
                    raceChangeMainJpanel.getSexBtn()[i].setIcon(i == 0 ? CutButtonImage.getImage("inkImg/button/B118.png", 7, 7) : null);
                }
                raceChangeMainJpanel.getBtnSure().setIcons(CutButtonImage.cuts("inkImg/button/50.png"));
                raceChangeMainJpanel.getBtnSure().setText("转种族");
                raceChangeMainJpanel.getBtnSure().setFont(UIUtils.TEXT_HY16);
                raceChangeMainJpanel.setIcon(new ImageIcon("inkImg/background/S101.png"));
            }

            /**
             * 翅膀面板
             */
            if(wingMainPanel!=null){
                WingMainFrame.getWingMainFrame().setBounds(200, 60, 695, 598);
                wingMainPanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
                wingMainPanel.getOffBtn().setBounds(695-25, 0, 25, 25);
                wingMainPanel.setIconBack(new ImageIcon("inkImg/background/S75.png"));
                wingMainPanel.setIconBackLeft(new ImageIcon("inkImg/background/S76.png"));
                wingMainPanel.getWingMenuBtn().setIcons(CutButtonImage.cuts("inkImg/button/B163.png"));
                wingMainPanel.getWingMenuBtn().setBounds(58, 30, 100, 35);
                wingMainPanel.getUpgradeBtn().setIcons(CutButtonImage.cuts("inkImg/button/B170.png"));
                wingMainPanel.getUpgradeBtn().setBounds(158 , 30, 100, 35);
                wingMainPanel.getAmtyuranusBtn().setIcons(CutButtonImage.cuts("inkImg/button/B171.png"));
                wingMainPanel.getAmtyuranusBtn().setBounds(258, 30, 100, 35);
                wingMainPanel.getQualityBtn().setIcons(CutButtonImage.cuts("inkImg/button/B172.png"));
                wingMainPanel.getQualityBtn().setBounds(358, 30, 100, 35);
                wingMainPanel.getRecastMenuBtn().setIcons(CutButtonImage.cuts("inkImg/button/B173.png"));
                wingMainPanel.getRecastMenuBtn().setBounds(458, 30, 100, 35);
                wingMainPanel.getRefineryMenuBtn().setIcons(CutButtonImage.cuts("inkImg/button/B174.png"));
                wingMainPanel.getRefineryMenuBtn().setBounds(558, 30, 100, 35);
                wingMainPanel.getWingMinImg().setBounds(109, 140, 60, 60);
                wingMainPanel.getLeftBtn().setIcons(CutButtonImage.cuts("inkImg/button/B175.png"));
                wingMainPanel.getLeftBtn().setBounds(71, 130, 16, 82);
                wingMainPanel.getRightBtn().setIcons(CutButtonImage.cuts("inkImg/button/B176.png"));
                wingMainPanel.getRightBtn().setBounds(298, 130, 16, 82);

                for (int i = 0; i < wingMainPanel.getStarLab().length; i++) {
                    wingMainPanel.getStarLab()[i].setBounds(130 + i % 5 * 25, 460 + i / 5 * 25, 20, 20);
                    wingMainPanel.getStarLab()[i].setIcon(CutButtonImage.getImage("img/xy2uiimg/收藏(未)w28px,h28px.png", 20, 20));
                }
                for (int i = 0; i < wingMainPanel.getNowAttributeLab().length; i++) {
                    wingMainPanel.getNowAttributeLab()[i].setBounds(366 + i % 2 * 131, 114+i/2*22,  i % 2 ==0?127:65, 20);
                    wingMainPanel.getNowAttributeLab()[i].setForeground(Color.white);
                    wingMainPanel.getNowAttributeLab()[i].setFont(UIUtils.TEXT_FONT1);
                }
                wingMainPanel.getRuleWingScrollPane().getVerticalScrollBar().setUI(new SrcollPanelUI());
                wingMainPanel.getRuleWingScrollPane().setBounds(232 + 21, 290 + 70, 274, 153);
                wingMainPanel.getChooseGoodsImg().setBounds(253, 205 + 70, 58, 56);
                wingMainPanel.getCultivateBtn().setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));
                wingMainPanel.getCultivateBtn().setBounds(580, 345, 68, 26);
                for (int i = 0; i < wingMainPanel.getGoodsLab().length; i++) {
                    wingMainPanel.getGoodsLab()[i].setBounds(350 + i % 5 * 52, 396 + i / 5 * 52, 52, 52);
                }
                wingMainPanel.getWingNextPageBtn().setIcons(CutButtonImage.cuts("inkImg/button/8.png"));
                wingMainPanel.getWingNextPageBtn().setBounds(520, 283 + 25, 18, 18);
                wingMainPanel.getWingLastPageBtn().setIcons(CutButtonImage.cuts("inkImg/button/7.png"));
                wingMainPanel.getWingLastPageBtn().setBounds(520, 283, 18, 18);
                for (int i = 0; i < wingMainPanel.getQualityNowLab().length; i++) {
                    wingMainPanel.getQualityNowLab()[i].setBounds(432 + i * 159, 119, 46, 18);
                }
                for (int i = 0; i < wingMainPanel.getWingRefining().length; i++) {
                    wingMainPanel.getWingRefining()[i].setBounds(474, 115 + i * 22, 15, 15);
                }
                wingMainPanel.getRefiningTitle().setBounds(351, 210, 278, 20);



                switch (wingMainPanel.getRightType()) {
                    case 2:
                        wingMainPanel.setIconBackRight(new ImageIcon("inkImg/background/S85.png"));
                        wingMainPanel.upSatrView(false);
                        wingMainPanel.qualityViewControl(false);
                        wingMainPanel.wingViewControl(false);
                        wingMainPanel.recastViewControl(false);
                        wingMainPanel.refineryViewControl(false);
                        wingMainPanel.goodsCultivateView(true);
                        break;
                    case 3:
                        wingMainPanel.setIconBackRight(new ImageIcon("inkImg/background/S86.png"));
                        wingMainPanel.goodsCultivateView(false);
                        wingMainPanel.wingViewControl(false);
                        wingMainPanel.qualityViewControl(false);
                        wingMainPanel.recastViewControl(false);
                        wingMainPanel.refineryViewControl(false);
                        wingMainPanel.upSatrView(true);
                        break;
                    case 4:
                        wingMainPanel.setIconBackRight(new ImageIcon("inkImg/background/S87.png"));
                        wingMainPanel.goodsCultivateView(false);
                        wingMainPanel.upSatrView(false);
                        wingMainPanel.wingViewControl(false);
                        wingMainPanel.recastViewControl(false);
                        wingMainPanel.refineryViewControl(false);
                        wingMainPanel.qualityViewControl(true);
                        break;
                    case 5:
                        wingMainPanel.setIconBackRight(new ImageIcon("inkImg/background/S84.png"));
                        wingMainPanel.goodsCultivateView(false);
                        wingMainPanel.upSatrView(false);
                        wingMainPanel.qualityViewControl(false);
                        wingMainPanel.recastViewControl(false);
                        wingMainPanel.refineryViewControl(false);
                        wingMainPanel.wingViewControl(true);
                        break;
                    case 6:
                        wingMainPanel.setIconBackRight(new ImageIcon("inkImg/background/S89.png"));
                        wingMainPanel.goodsCultivateView(false);
                        wingMainPanel.upSatrView(false);
                        wingMainPanel.qualityViewControl(false);
                        wingMainPanel.wingViewControl(false);
                        wingMainPanel.refineryViewControl(false);
                        wingMainPanel.recastViewControl(true);
                        break;
                    case 7:
                        wingMainPanel.setIconBackRight(new ImageIcon("inkImg/background/S88.png"));
                        wingMainPanel.goodsCultivateView(false);
                        wingMainPanel.upSatrView(false);
                        wingMainPanel.qualityViewControl(false);
                        wingMainPanel.wingViewControl(false);
                        wingMainPanel.recastViewControl(false);
                        wingMainPanel.refineryViewControl(true);
                    default:
                        break;
                }

                wingMainPanel.getWingLevel().setBounds(180, 140, 80, 20);
                wingMainPanel.getWingQuality().setBounds(180, 162, 80, 20);
                wingMainPanel.getWingStarLevel().setBounds(180, 184, 80, 20);
                wingMainPanel.getChooseWingLab().setText("");
                for (int i = 0; i < wingMainPanel.getWingLab().length; i++) {
                    wingMainPanel.getWingLab()[i].setBounds(360 + i % 5 * 51, 92 + i / 5 * 51, 50, 50);
                }
                wingMainPanel.getExperience().setBounds(168, 216, 98, 14);
            }
            /**
             * 形象装扮面板
             */
            if(imageDressJpanel!=null){
                ImageDressJframe.getImageDressJframe().setBounds(100, 50, 622, 409);
                imageDressJpanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
                imageDressJpanel.getOffBtn().setBounds(622-25, 0, 25, 25);
                for (int i = 0; i < imageDressJpanel.getLabYcd().length; i++) {
                    imageDressJpanel.getLabYcd()[i].setBounds(59, 108 + i * 45, 39, 39);
                }
                for (int i = 0; i < 25; i++) {
                    int row = i % 5;
                    int col = i / 5;
                    imageDressJpanel.getLabImages()[i].setBounds(330 + row * 51, 97 + col * 51, 49, 49);
                }
                //一键卸除
                imageDressJpanel.getBtnYjxc().setIcons(CutButtonImage.cuts("inkImg/button/49.png"));
                imageDressJpanel.getBtnYjxc().setBounds(108, 355, 68, 17);
                imageDressJpanel.getBtnYjxc().setColors(UIUtils.COLOR_BTNTEXT);

                //保存形象
                imageDressJpanel.getBtnBcxx().setIcons(CutButtonImage.cuts("inkImg/button/49.png"));
                imageDressJpanel.getBtnBcxx().setBounds(239, 355, 68, 17);
                imageDressJpanel.getBtnBcxx().setColors(UIUtils.COLOR_BTNTEXT);
                imageDressJpanel.getBtnLeft().setIcons(CutButtonImage.cuts("inkImg/button/12.png"));
                imageDressJpanel.getBtnLeft().setBounds(165+18, 356, 11, 15);
                imageDressJpanel.getBtnRight().setIcons(CutButtonImage.cuts("inkImg/button/11.png"));
                imageDressJpanel.getBtnRight().setBounds(194+30, 356, 11, 15);
                imageDressJpanel.getBtnTop().setIcons(CutButtonImage.cuts("inkImg/button/B42.png"));
                imageDressJpanel.getBtnTop().setBounds(580, 300, 19, 20);
                imageDressJpanel.getBtnBottom().setIcons(CutButtonImage.cuts("inkImg/button/B43.png"));
                imageDressJpanel.getBtnBottom().setBounds(580, 320, 19, 20);
                imageDressJpanel.getBtnTx().setIcons(CutButtonImage.cuts("inkImg/button/B120.png"));
                imageDressJpanel.getBtnTx().setBounds(325, 85-26, 63, 26);
                imageDressJpanel.getBtnZsp().setIcons(CutButtonImage.cuts("inkImg/button/B121.png"));
                imageDressJpanel.getBtnZsp().setBounds(325 + 65 * 1, 85-26, 63, 26);
                imageDressJpanel.getBtnZj().setIcons(CutButtonImage.cuts("inkImg/button/B123.png"));
                imageDressJpanel.getBtnZj().setBounds(325 + 65 * 2, 85-26, 63, 26);
                imageDressJpanel.getBtnWing().setIcons(CutButtonImage.cuts("inkImg/button/B125.png"));
                imageDressJpanel.getBtnWing().setBounds(325 + 65 * 3, 85-26, 63, 26);
                imageDressJpanel.setIcon(new ImageIcon("inkImg/background/S58.png"));
            }
            /**
             * 角色抗性
             */
            if(roleResistanceJpanel!=null){
                roleResistanceJpanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/22.png"));
                roleResistanceJpanel.getOffBtn().setBounds(272, 0, 18, 18);
                FaShuKangXingJpanel[] shuXingJpanel = roleResistanceJpanel.getShuXingJpanel();
                for (int i = 0; i < shuXingJpanel.length; i++) {
                    shuXingJpanel[i].setIconBack(new ImageIcon("inkImg/background/93.png"));
                    shuXingJpanel[i].setIconBottom(new ImageIcon("inkImg/background/94.png"));
                    switch (shuXingJpanel[i].getType()) {
                        case 1:
                            shuXingJpanel[i].setIcon(new ImageIcon("inkImg/background/91.png"));
                            break;
                        case 2:
                            shuXingJpanel[i].setIcon(new ImageIcon("inkImg/background/92.png"));
                            break;
                        case 3:
                            shuXingJpanel[i].setIcon(new ImageIcon("inkImg/background/97.png"));
                            break;
                        case 4:
                            shuXingJpanel[i].setIcon(new ImageIcon("inkImg/background/96.png"));
                            break;
                        case 5:
                            shuXingJpanel[i].setIcon(new ImageIcon("inkImg/background/95.png"));
                            break;
                        default:
                            break;
                    }
                }
            }

            /**
             * 召唤兽面板
             */
            if(testPetJpanel!=null){
                TestPetJframe.getTestPetJframe().setBounds(120, 100, 382, 495);
                testPetJpanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
                testPetJpanel.getOffBtn().setBounds(382 - 25, 2, 25, 25);
                testPetJpanel.getjScrollPane().setBounds(48, 41, 154, 140);
                testPetJpanel.getjScrollPane().getVerticalScrollBar().setUI(new SrcollPanelUI());
                for (int i = 0; i < 3; i++) {
                    testPetJpanel.getLabNedan()[i].setIcons(CutButtonImage.cuts("inkImg/button/B161.png"));
                    testPetJpanel.getLabNedan()[i].setBounds(202, 40 + i * 18, 18, 18);
                }
                for (int i = 0; i < testPetJpanel.getDians().length; i++) {
                    if (i % 2 == 0) {
                        testPetJpanel.getDians()[i].setIcons(CutButtonImage.cuts("inkImg/button/12.png"));
                    } else {
                        testPetJpanel.getDians()[i].setIcons(CutButtonImage.cuts("inkImg/button/11.png"));
                    }
                    testPetJpanel.getDians()[i].setBounds(331 + i % 2 * 14, 300 + i / 2 * 25, 11, 16);
                }
                testPetJpanel.getLabname().setBounds(81, 196, 99, 18);
                testPetJpanel.getLablevel().setBounds(81, 223, 99, 15);
                testPetJpanel.getLabloyalty().setBounds(81, 248, 99, 15);
                testPetJpanel.getLabclose().setBounds(81, 273, 99, 15);
                testPetJpanel.getLabHP().setBounds(81, 299, 170, 15);
                testPetJpanel.getLabMP().setBounds(81, 324, 170, 15);
                testPetJpanel.getLabAP().setBounds(81, 348, 135, 15);
                testPetJpanel.getLabSP().setBounds(81, 376, 135, 15);
                testPetJpanel.getLabCP().setBounds(81, 399, 135, 15);
                testPetJpanel.getLabEXP().setBounds(81, 423, 135, 15);
                testPetJpanel.getLabrootbone().setBounds(291, 300, 60, 15);
                testPetJpanel.getLabintelligence().setBounds(291, 325, 60, 15);
                testPetJpanel.getLabpower().setBounds(291, 350, 60, 15);
                testPetJpanel.getLabspeed().setBounds(291, 375, 60, 15);
                testPetJpanel.getLabconcentrate().setBounds(291, 400, 60, 15);
                testPetJpanel.getLabpointnumber().setBounds(310, 273, 40, 15);
                testPetJpanel.getBtnpetnamech().setIcons(CutButtonImage.cuts("inkImg/button/19.png"));
                testPetJpanel.getBtnpetnamech().setBounds(183, 196, 19, 19);
                testPetJpanel.getBtndomesticated().setIcons(CutButtonImage.cuts("inkImg/button/2.png"));
                testPetJpanel.getBtndomesticated().setBounds(170, 247, 34, 17);
                testPetJpanel.getBtnrelease().setIcons(CutButtonImage.cuts("inkImg/button/2.png"));
                testPetJpanel.getBtnrelease().setBounds(170, 221, 34, 17);
                testPetJpanel.getLingxi().setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));
                testPetJpanel.getLingxi().setBounds(220, 241, 68, 26);
                testPetJpanel.getLingxi().setColors(UIUtils.COLOR_BTNPUTONG);
                testPetJpanel.getBtnwar().setColors(UIUtils.COLOR_BTNPUTONG);
                testPetJpanel.getBtnwar().setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));
                testPetJpanel.getBtnwar().setBounds(290, 241, 68, 26);
                testPetJpanel.getBtnaddlittle().setIcons(CutButtonImage.cuts("inkImg/button/49.png"));
                testPetJpanel.getBtnaddlittle().setBounds(255, 398, 68, 17);
                testPetJpanel.getBtnaddlittle().setText("确认加点");
                testPetJpanel.getBtnpetarticles().setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));
                testPetJpanel.getBtnpetarticles().setBounds(18 + 9, 460 - 8, 68, 26);
                testPetJpanel.getBtnsmeltmonster().setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));
                testPetJpanel.getBtnsmeltmonster().setBounds(82 + 13, 460 - 8, 68, 26);
                testPetJpanel.getBtnsummon().setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));
                testPetJpanel.getBtnsummon().setBounds(146 + 17, 460 - 8, 68, 26);
                testPetJpanel.getBtnRolequality().setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));
                testPetJpanel.getBtnRolequality().setBounds(210 + 21, 460 - 8, 68, 26);
                testPetJpanel.getBtnpetkills().setIcons(CutButtonImage.cuts("inkImg/button/B59.png"));
                testPetJpanel.getBtnpetkills().setBounds(274 + 25, 460 - 8, 68, 26);
                testPetJpanel.getBtnlock().setIcons(CutButtonImage.cuts("inkImg/button/56.png"));
                testPetJpanel.getBtnlock().setBounds(275 + 45, 20, 19, 20);
                testPetJpanel.getBtnunlock().setIcons(CutButtonImage.cuts("inkImg/button/57.png"));
                testPetJpanel.getBtnunlock().setBounds(297 + 45, 20, 19, 20);
                testPetJpanel.setIcon(new ImageIcon("inkImg/background/S63.png"));
                testPetJpanel.getBtnpetarticles().setColors(UIUtils.COLOR_BTNPUTONG);
                testPetJpanel.getBtnsmeltmonster().setColors(UIUtils.COLOR_BTNPUTONG);
                testPetJpanel.getBtnsummon().setColors(UIUtils.COLOR_BTNPUTONG);
                testPetJpanel.getBtnRolequality().setColors(UIUtils.COLOR_BTNPUTONG);
                testPetJpanel.getBtnpetkills().setColors(UIUtils.COLOR_BTNPUTONG);
                if(testPetJpanel.getListpet().getSelectedIndex()!=-1)
                    PetPanelShow.changeGrade(UserMessUntil.getPetListTable().get(testPetJpanel.getListpet().getSelectedIndex()).getGrade(),UserMessUntil.getPetListTable().get(testPetJpanel.getListpet().getSelectedIndex()).getSummoningname());
            }

            /**
             * 灵宝面板
             */
            if(lingbaoJpanel!=null){
                LingbaoJframe.getLingbaoJframe().setBounds(100, 35, 542, 475);
                lingbaoJpanel.getLingbaoCardJpanel().setBounds(71, 35, 440, 295);
                lingbaoJpanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
                lingbaoJpanel.getOffBtn().setBounds(542 - 37, 10, 25, 25);
                lingbaoJpanel.getBtnEquipment().setIcons(CutButtonImage.cuts("inkImg/button/B82.png"));
                lingbaoJpanel.getBtnEquipment().setBounds(41, 39, 30, 80);
                lingbaoJpanel.getBtnAttribute().setIcons(CutButtonImage.cuts("inkImg/button/B81.png"));
                lingbaoJpanel.getBtnAttribute().setBounds(41, 39 + 82, 30, 80);
                for (int i = 0; i < 8; i++) {
                    lingbaoJpanel.getLingbaoListLabel()[i].setBounds(73 + i % 4 * 51, 332 + i / 4 * 50, 50, 49);
                    lingbaoJpanel.getMagicListLabel()[i].setBounds(307 + i % 4 * 51, 332 + i / 4 * 50, 50, 49);
                }
                lingbaoJpanel.getBtnLast1().setIcons(CutButtonImage.cuts("inkImg/button/10.png"));
                lingbaoJpanel.getBtnLast1().setBounds(241, 434, 18, 18);
                lingbaoJpanel.getBtnNext1().setIcons(CutButtonImage.cuts("inkImg/button/9.png"));
                lingbaoJpanel.getBtnNext1().setBounds(261, 434, 18, 18);
                lingbaoJpanel.getBtnLast2().setIcons(CutButtonImage.cuts("inkImg/button/10.png"));
                lingbaoJpanel.getBtnLast2().setBounds(473, 434, 18, 18);
                lingbaoJpanel.getBtnNext2().setIcons(CutButtonImage.cuts("inkImg/button/9.png"));
                lingbaoJpanel.getBtnNext2().setBounds(493, 434, 18, 18);
                lingbaoJpanel.setIconBack(new ImageIcon("inkImg/background/77.png"));
                lingbaoJpanel.getLingbaoCardJpanel().getEquipmentJpanel().setIcon(new ImageIcon("inkImg/background/79.png"));
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().setIcon(new ImageIcon("inkImg/background/78.png"));
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getLabQuality().setBounds(102, 186, 64, 17);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getLabCurrentlel().setBounds(113, 217, 71, 16);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getLabLingbao().setBounds(90, 97, 134, 154);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnLock().setIcons(CutButtonImage.cuts("inkImg/button/57.png"));
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnLock().setBounds(74, 164, 18, 18);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnUnlock().setIcons(CutButtonImage.cuts("inkImg/button/56.png"));
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnUnlock().setBounds(94, 164, 18, 18);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnDelete().setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnDelete().setBounds(45, 261, 60, 26);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnDelete().setColors(UIUtils.COLOR_BTNPUTONG);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnBreak().setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnBreak().setBounds(110, 261, 60, 26);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnBreak().setColors(UIUtils.COLOR_BTNPUTONG);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnTransformation().setIcons(CutButtonImage.cuts("inkImg/button/2.png"));
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnTransformation().setBounds(393, 129, 34, 17);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnTransformation().setColors(UIUtils.COLOR_BTNTEXT);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getLabAttribute().setBounds(229, 44, 197, 77);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getLabResistance().setBounds(275, 129, 116, 16);
                int flag = lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getFlag();
                for (int i = 0; i < 5; i++) {
                    if ((flag < 5) && (lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getCount() == 1)) {
                        if (i == 4) {
                            lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getRuneListLabel()[i].setBounds(242 + flag * 37, 180, 30, 30);
                        } else {
                            lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getRuneListLabel()[i].setBounds(241 + flag * 37, 180, 30, 30);
                        }
                        lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getSkillsListLabel()[i].setBounds(238 + flag * 39, 251, 28, 28);
                        flag++;// 用来标记行
                    }
                }

            }
        }else if(type==2){
            /**
             * 灵宝面板
             */
            if(lingbaoJpanel!=null){
                LingbaoJframe.getLingbaoJframe().setBounds(100, 35, 512, 496);
                lingbaoJpanel.getLingbaoCardJpanel().setBounds(46, 47, 440, 295);
                lingbaoJpanel.setPreferredSize(new Dimension(512, 496));
                lingbaoJpanel.getOffBtn().setIcons(CutButtonImage.cuts("img/xy2uiimg/8_jpg.button.btn_close.jpg"));
                lingbaoJpanel.getOffBtn().setBounds(492, 0, 23, 23);
                lingbaoJpanel.getBtnEquipment().setIcons(CutButtonImage.cuts("img/xy2uiimg/灵宝装备大大.png"));
                lingbaoJpanel.getBtnEquipment().setBounds(17, 50, 30, 80);
                lingbaoJpanel.getBtnAttribute().setIcons(CutButtonImage.cuts("img/xy2uiimg/灵宝属性小小.png"));
                lingbaoJpanel.getBtnAttribute().setBounds(17, 50 + 82, 30, 80);
                for (int i = 0; i < 8; i++) {
                    lingbaoJpanel.getLingbaoListLabel()[i].setBounds(46 + i % 4 * 51, 345 + i / 4 * 50, 50, 49);
                    lingbaoJpanel.getMagicListLabel()[i].setBounds(280 + i % 4 * 51, 345 + i / 4 * 50, 50, 49);
                }
                lingbaoJpanel.getBtnLast1().setIcons(CutButtonImage.cuts("img/xy2uiimg/29_png.button.btn_8.png"));
                lingbaoJpanel.getBtnLast1().setBounds(215, 450, 19, 20);
                lingbaoJpanel.getBtnNext1().setIcons(CutButtonImage.cuts("img/xy2uiimg/36_png.button.btn_7.png"));
                lingbaoJpanel.getBtnNext1().setBounds(235, 450, 19, 20);
                lingbaoJpanel.getBtnLast2().setIcons(CutButtonImage.cuts("img/xy2uiimg/29_png.button.btn_8.png"));
                lingbaoJpanel.getBtnLast2().setBounds(447, 450, 19, 20);
                lingbaoJpanel.getBtnNext2().setIcons(CutButtonImage.cuts("img/xy2uiimg/36_png.button.btn_7.png"));
                lingbaoJpanel.getBtnNext2().setBounds(467, 450, 19, 20);

                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getLabQuality().setBounds(110, 183, 64, 17);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getLabCurrentlel().setBounds(115, 218, 68, 16);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getLabLingbao().setBounds(90, 97, 134, 154);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnLock().setIcons(CutButtonImage.cuts("img/xy2uiimg/27_png.button.btn_unlock.png"));
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnLock().setBounds(70, 162, 17, 18);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnUnlock().setIcons(CutButtonImage.cuts("img/xy2uiimg/25_png.button.btn_lock.png"));
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnUnlock().setBounds(94, 162, 17, 18);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnDelete().setIcons(CutButtonImage.cuts("inkImg/hongmu/6026.png"));
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnDelete().setBounds(45, 255, 60, 26);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnDelete().setColors(UIUtils.COLOR_BTNPUTONG1);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnBreak().setIcons(CutButtonImage.cuts("inkImg/hongmu/6026.png"));
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnBreak().setBounds(128, 255, 60, 26);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnBreak().setColors(UIUtils.COLOR_BTNPUTONG1);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnTransformation().setIcons(CutButtonImage.cuts("inkImg/hongmu/21_png.button.tab_nex.png"));
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnTransformation().setBounds(393, 129, 34, 17);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getBtnTransformation().setColors(UIUtils.COLOR_YELLOW);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getLabAttribute().setBounds(240, 44, 194, 74);
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getLabResistance().setBounds(280, 129, 116, 16);
                int flag = lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getFlag();
                for (int i = 0; i < 5; i++) {
                    if ((flag < 5) && (lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getCount() == 1)) {
                        if (i == 4) {
                            lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getRuneListLabel()[i].setBounds(288 + flag * 37, 230, 26, 26);
                        } else {
                            lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getRuneListLabel()[i].setBounds(287 + flag * 37, 230, 26, 26);
                        }
                        lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().getSkillsListLabel()[i].setBounds(284 + flag * 39, 299, 28, 28);
                        flag++;// 用来标记行
                    }
                }
                lingbaoJpanel.setIconBack(new ImageIcon("inkImg/background/77-1.png"));
                lingbaoJpanel.getLingbaoCardJpanel().getEquipmentJpanel().setIcon(new ImageIcon("inkImg/background/79-1.png"));
                lingbaoJpanel.getLingbaoCardJpanel().getAttributeJpanel().setIcon(new ImageIcon("inkImg/background/78-1.png"));
            }


            /**
             * 召唤兽面板
             */
            if(testPetJpanel!=null){
                TestPetJframe.getTestPetJframe().setBounds(120, 100, 382, 495);
                testPetJpanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/hongmu/s74.png"));
                testPetJpanel.getOffBtn().setBounds(333, 2, 23, 23);
                testPetJpanel.getjScrollPane().setBounds(31, 55, 140, 135);
                testPetJpanel.getjScrollPane().getVerticalScrollBar().setUI(new ScrollUI());
                for (int i = 0; i < 3; i++) {
                    testPetJpanel.getLabNedan()[i].setIcons(CutButtonImage.cuts("img/xy2uiimg/4_png.button.btn_pet_bar.png"));
                    testPetJpanel.getLabNedan()[i].setBounds(180, 35 + i * 18, 15, 15);
                }
                for (int i = 0; i < testPetJpanel.getDians().length; i++) {
                    if (i % 2 == 0) {
                        testPetJpanel.getDians()[i].setIcons(CutButtonImage.cuts("img/xy2uiimg/26_png.button.btn_left.png"));
                    } else {
                        testPetJpanel.getDians()[i].setIcons(CutButtonImage.cuts("img/xy2uiimg/54_png.button.btn_right.png"));
                    }
                    testPetJpanel.getDians()[i].setBounds(305 + i % 2 * 13, 313 + i / 2 * 25, 13, 13);
                }
                testPetJpanel.getLabname().setBounds(59, 208, 99, 18);
                testPetJpanel.getLablevel().setBounds(59, 234, 99, 15);
                testPetJpanel.getLabloyalty().setBounds(59, 260, 99, 15);
                testPetJpanel.getLabclose().setBounds(59, 286, 99, 15);
                testPetJpanel.getLabHP().setBounds(59, 312, 170, 15);
                testPetJpanel.getLabMP().setBounds(59, 337, 170, 15);
                testPetJpanel.getLabAP().setBounds(59, 362, 135, 15);
                testPetJpanel.getLabSP().setBounds(59, 387, 135, 15);
                testPetJpanel.getLabCP().setBounds(59, 412, 135, 15);
                testPetJpanel.getLabEXP().setBounds(59, 437, 135, 15);
                testPetJpanel.getLabrootbone().setBounds(238, 312, 60, 15);
                testPetJpanel.getLabintelligence().setBounds(238, 337, 60, 15);
                testPetJpanel.getLabpower().setBounds(238, 362, 60, 15);
                testPetJpanel.getLabspeed().setBounds(238, 387, 60, 15);
                testPetJpanel.getLabconcentrate().setBounds(238, 412, 60, 15);
                testPetJpanel.getLabpointnumber().setBounds(290, 286, 40, 15);
                testPetJpanel.getBtnpetnamech().setIcons(CutButtonImage.cuts("img/soaring/改w17,h51px.png"));
                testPetJpanel.getBtnpetnamech().setBounds(158, 209, 17, 17);
                testPetJpanel.getBtndomesticated().setIcons(CutButtonImage.cuts("img/soaring/驯养w34,h51px.png"));
                testPetJpanel.getBtndomesticated().setBounds(144, 260, 34, 17);
                testPetJpanel.getBtnrelease().setIcons(CutButtonImage.cuts("img/soaring/放生w34,h51px.png"));
                testPetJpanel.getBtnrelease().setBounds(1144, 234, 34, 17);
                testPetJpanel.getLingxi().setIcons(CutButtonImage.cuts("inkImg/hongmu/50x50.png"));
                testPetJpanel.getLingxi().setBounds(220, 251, 50, 30);
                testPetJpanel.getLingxi().setColors(UIUtils.COLOR_BTNPUTONG1);
                testPetJpanel.getBtnwar().setColors(UIUtils.COLOR_BTNPUTONG1);
                testPetJpanel.getBtnwar().setIcons(CutButtonImage.cuts("inkImg/hongmu/50x50.png"));
                testPetJpanel.getBtnwar().setBounds(280, 251, 50, 30);
                testPetJpanel.getBtnaddlittle().setIcons(CutButtonImage.cuts("img/soaring/确认加点w68,h51px.png"));
                testPetJpanel.getBtnaddlittle().setBounds(250, 437, 68, 17);
                testPetJpanel.getBtnaddlittle().setText("");
                testPetJpanel.getBtnpetarticles().setIcons(CutButtonImage.cuts("inkImg/hongmu/50x50.png"));
                testPetJpanel.getBtnpetarticles().setBounds(9 + 9, 470 - 8, 50, 30);
                testPetJpanel.getBtnpetarticles().setColors(UIUtils.COLOR_BTNPUTONG1);
                testPetJpanel.getBtnsmeltmonster().setColors(UIUtils.COLOR_BTNPUTONG1);
                testPetJpanel.getBtnsummon().setColors(UIUtils.COLOR_BTNPUTONG1);
                testPetJpanel.getBtnRolequality().setColors(UIUtils.COLOR_BTNPUTONG1);
                testPetJpanel.getBtnpetkills().setColors(UIUtils.COLOR_BTNPUTONG1);
                testPetJpanel.getBtnsmeltmonster().setIcons(CutButtonImage.cuts("inkImg/hongmu/50x50.png"));
                testPetJpanel.getBtnsmeltmonster().setBounds(73 + 13, 470 - 8, 50, 30);
                testPetJpanel.getBtnsummon().setIcons(CutButtonImage.cuts("inkImg/hongmu/50x50.png"));
                testPetJpanel.getBtnsummon().setBounds(137 + 17, 470 - 8, 50, 30);
                testPetJpanel.getBtnRolequality().setIcons(CutButtonImage.cuts("inkImg/hongmu/50x50.png"));
                testPetJpanel.getBtnRolequality().setBounds(201 + 21, 470 - 8, 50, 30);
                testPetJpanel.getBtnpetkills().setIcons(CutButtonImage.cuts("inkImg/hongmu/50x50.png"));
                testPetJpanel.getBtnpetkills().setBounds(256 + 25, 470 - 8, 50, 30);
                testPetJpanel.getBtnlock().setIcons(CutButtonImage.cuts("img/xy2uiimg/24_png.button.btn_lock.png"));
                testPetJpanel.getBtnlock().setBounds(275, 31, 19, 20);
                testPetJpanel.getBtnunlock().setIcons(CutButtonImage.cuts("img/xy2uiimg/27_png.button.btn_unlock.png"));
                testPetJpanel.getBtnunlock().setBounds(297, 31, 19, 20);
                testPetJpanel.setIcon(new ImageIcon("img/soaring/召唤兽w356,h517px.png"));
                if(testPetJpanel.getListpet().getSelectedIndex()!=-1)
                    PetPanelShow.changeGrade(UserMessUntil.getPetListTable().get(testPetJpanel.getListpet().getSelectedIndex()).getGrade(),UserMessUntil.getPetListTable().get(testPetJpanel.getListpet().getSelectedIndex()).getSummoningname());
            }

            /**
             * 角色抗性
             */
            if(roleResistanceJpanel!=null){
                roleResistanceJpanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/hongmu/s74.png"));
                roleResistanceJpanel.getOffBtn().setBounds(272, 0, 18, 18);
                FaShuKangXingJpanel[] shuXingJpanel = roleResistanceJpanel.getShuXingJpanel();
                for (int i = 0; i < shuXingJpanel.length; i++) {
                    shuXingJpanel[i].setIconBack(new ImageIcon("img/xy2uiimg/kx_zj.png"));
                    shuXingJpanel[i].setIconBottom(new ImageIcon("img/xy2uiimg/personalLast.png"));
                    switch (shuXingJpanel[i].getType()) {
                        case 1:
                            shuXingJpanel[i].setIcon(new ImageIcon("img/xy2uiimg/kx_kx.png"));
                            break;
                        case 2:
                            shuXingJpanel[i].setIcon(new ImageIcon("img/xy2uiimg/kx_zq.png"));
                            break;
                        case 3:
                            shuXingJpanel[i].setIcon(new ImageIcon("img/xy2uiimg/kx_wl.png"));
                            break;
                        case 4:
                            shuXingJpanel[i].setIcon(new ImageIcon("img/xy2uiimg/kx_wx.png"));
                            break;
                        case 5:
                            shuXingJpanel[i].setIcon(new ImageIcon("img/xy2uiimg/kx_qt.png"));
                            break;
                        default:
                            break;
                    }
                }
            }
            /**
             * 形象装扮面板
             */
            if(imageDressJpanel!=null){
                ImageDressJframe.getImageDressJframe().setBounds(100, 50, 596, 457);
                imageDressJpanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/hongmu/s74.png"));
                imageDressJpanel.getOffBtn().setBounds(570, 0, 25, 25);
                for (int i = 0; i < imageDressJpanel.getLabYcd().length; i++) {
                    imageDressJpanel.getLabYcd()[i].setBounds(35, 119 + i * 45, 39, 39);
                }
                for (int i = 0; i < 25; i++) {
                    int row = i % 5;
                    int col = i / 5;
                    imageDressJpanel.getLabImages()[i].setBounds(304 + row * 51, 135 + col * 51, 49, 49);
                }
                //一键卸除
                imageDressJpanel.getBtnYjxc().setIcons(CutButtonImage.cuts("inkImg/hongmu/a7.png"));
                imageDressJpanel.getBtnYjxc().setBounds(211, 400, 68, 26);
                imageDressJpanel.getBtnYjxc().setColors(UIUtils.COLOR_BTNPUTONG1);
                //保存形象
                imageDressJpanel.getBtnBcxx().setIcons(CutButtonImage.cuts("inkImg/hongmu/a7.png"));
                imageDressJpanel.getBtnBcxx().setBounds(112, 400, 68, 26);
                imageDressJpanel.getBtnBcxx().setColors(UIUtils.COLOR_BTNPUTONG1);
                imageDressJpanel.getBtnLeft().setIcons(CutButtonImage.cuts("img/xy2uiimg/26_png.button.btn_left.png"));
                imageDressJpanel.getBtnLeft().setBounds(165, 356, 11, 15);
                imageDressJpanel.getBtnRight().setIcons(CutButtonImage.cuts("img/xy2uiimg/54_png.button.btn_right.png"));
                imageDressJpanel.getBtnRight().setBounds(194, 356, 11, 15);
                imageDressJpanel.getBtnTop().setIcons(CutButtonImage.cuts("img/xy2uiimg/42_png.button.btn_1.png"));
                imageDressJpanel.getBtnTop().setBounds(560, 344, 19, 20);
                imageDressJpanel.getBtnBottom().setIcons(CutButtonImage.cuts("img/xy2uiimg/34_png.button.xy_vscroll$down.png"));
                imageDressJpanel.getBtnBottom().setBounds(560, 368, 19, 20);
                imageDressJpanel.getBtnTx().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_1.png"));
                imageDressJpanel.getBtnTx().setBounds(301, 72, 63, 26);
                imageDressJpanel.getBtnZsp().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_3.png"));
                imageDressJpanel.getBtnZsp().setBounds(366, 72, 63, 26);
                imageDressJpanel.getBtnZj().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_5.png"));
                imageDressJpanel.getBtnZj().setBounds(431, 72, 63, 26);
                imageDressJpanel.getBtnWing().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_7.png"));
                imageDressJpanel.getBtnWing().setBounds(496, 72, 63, 26);
                imageDressJpanel.setIcon(new ImageIcon("img/xy2uiimg/imagedressjpanel.png"));
            }
            /**
             * 翅膀面板
             */
            if(wingMainPanel!=null){
                WingMainFrame.getWingMainFrame().setBounds(200, 60, 561, 537);
                wingMainPanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/hongmu/s74.png"));
                wingMainPanel.getOffBtn().setBounds(538, 0, 23, 23);
                wingMainPanel.setIconBack(new ImageIcon("img/wing/翅膀底板_w561,h537.png"));
                wingMainPanel.setIconBackLeft(new ImageIcon("img/wing/翅膀_品质&升星_展示框w218,h429.png"));
                wingMainPanel.getWingMenuBtn().setIcons(CutButtonImage.cuts("img/wing/一级选项卡_翅膀_选中_w80,h120.png"));
                wingMainPanel.getWingMenuBtn().setBounds(27, 30, 80, 40);
                wingMainPanel.getUpgradeBtn().setIcons(CutButtonImage.cuts("img/wing/一级选项卡_升级_未选中_w80,h120.png"));
                wingMainPanel.getUpgradeBtn().setBounds(109, 30, 80, 40);
                wingMainPanel.getAmtyuranusBtn().setIcons(CutButtonImage.cuts("img/wing/一级选项卡_升星_未选中_w80,h120.png"));
                wingMainPanel.getAmtyuranusBtn().setBounds(191, 30, 80, 40);
                wingMainPanel.getQualityBtn().setIcons(CutButtonImage.cuts("img/wing/一级选项卡_品质_未选中_w80,h120.png"));
                wingMainPanel.getQualityBtn().setBounds(273, 30, 80, 40);
                wingMainPanel.getRecastMenuBtn().setIcons(CutButtonImage.cuts("img/wing/一级选项卡_重铸_未选中_w80,h120.png"));
                wingMainPanel.getRecastMenuBtn().setBounds(355, 30, 80, 40);
                wingMainPanel.getRefineryMenuBtn().setIcons(CutButtonImage.cuts("img/wing/一级选项卡_炼化_未选中_w80,h120.png"));
                wingMainPanel.getRefineryMenuBtn().setBounds(437, 30, 80, 40);
                wingMainPanel.getWingMinImg().setBounds(61, 142, 60, 60);
                wingMainPanel.getLeftBtn().setIcons(CutButtonImage.cuts("img/wing/向左切换_w16,h246.png"));
                wingMainPanel.getLeftBtn().setBounds(37, 130, 16, 82);
                wingMainPanel.getRightBtn().setIcons(CutButtonImage.cuts("img/wing/向右切换_w16,h246.png"));
                wingMainPanel.getRightBtn().setBounds(211, 130, 16, 82);
                for (int i = 0; i < wingMainPanel.getStarLab().length; i++) {
                    wingMainPanel.getStarLab()[i].setBounds(72 + i % 5 * 25, 423 + i / 5 * 25, 20, 20);
                    wingMainPanel.getStarLab()[i].setIcon(CutButtonImage.getImage("img/xy2uiimg/收藏(未)w28px,h28px.png", 20, 20));
                }
                for (int i = 0; i < wingMainPanel.getNowAttributeLab().length; i++) {
                    wingMainPanel.getNowAttributeLab()[i].setBounds(269 + i % 2 * 135, 117 + i / 2 * 27, 129 - i % 2 * 66, 21);
                }
                wingMainPanel.getRuleWingScrollPane().getVerticalScrollBar().setUI(new ScrollUI());
                wingMainPanel.getRuleWingScrollPane().setBounds(253, 360, 274, 153);
                wingMainPanel.getChooseGoodsImg().setBounds(253, 205 + 70, 58, 56);
                wingMainPanel.getCultivateBtn().setIcons(CutButtonImage.cuts("img/wing/按钮_培养_w71,h72.png"));
                wingMainPanel.getCultivateBtn().setBounds(458, 315, 71, 24);
                for (int i = 0; i < wingMainPanel.getGoodsLab().length; i++) {
                    wingMainPanel.getGoodsLab()[i].setBounds(253 + i % 5 * 51, 360 + i / 5 * 51, 50, 50);
                }
                wingMainPanel.getWingNextPageBtn().setIcons(CutButtonImage.cuts("img/xy2uiimg/34_png.button.xy_vscroll$down.png"));
                wingMainPanel.getWingNextPageBtn().setBounds(520, 283 + 25, 19, 20);
                wingMainPanel.getWingLastPageBtn().setIcons(CutButtonImage.cuts("img/xy2uiimg/42_png.button.btn_1.png"));
                wingMainPanel.getWingLastPageBtn().setBounds(520, 283, 19, 19);
                for (int i = 0; i < wingMainPanel.getQualityNowLab().length; i++) {
                    wingMainPanel.getQualityNowLab()[i].setBounds(320 + i * 156, 119, 46, 18);
                }
                for (int i = 0; i < wingMainPanel.getWingRefining().length; i++) {
                    wingMainPanel.getWingRefining()[i].setBounds(382, 120 + i * 27, 15, 15);
                }
                wingMainPanel.getRefiningTitle().setBounds(251, 235, 278, 20);

                switch (wingMainPanel.getRightType()) {
                    case 2:
                        wingMainPanel.setIconBackRight(new ImageIcon("img/wing/翅膀_升级_物品培养_w278,h431.png"));
                        wingMainPanel.upSatrView(false);
                        wingMainPanel.qualityViewControl(false);
                        wingMainPanel.wingViewControl(false);
                        wingMainPanel.recastViewControl(false);
                        wingMainPanel.refineryViewControl(false);
                        wingMainPanel.goodsCultivateView(true);
                        break;
                    case 3:
                        wingMainPanel.setIconBackRight(new ImageIcon("img/wing/翅膀_升级_属性_w278,h431.png"));
                        wingMainPanel.goodsCultivateView(false);
                        wingMainPanel.wingViewControl(false);
                        wingMainPanel.qualityViewControl(false);
                        wingMainPanel.recastViewControl(false);
                        wingMainPanel.refineryViewControl(false);
                        wingMainPanel.upSatrView(true);
                        break;
                    case 4:
                        wingMainPanel.setIconBackRight(new ImageIcon("img/wing/翅膀_品质_属性_w278,h431.png"));
                        wingMainPanel.goodsCultivateView(false);
                        wingMainPanel.upSatrView(false);
                        wingMainPanel.wingViewControl(false);
                        wingMainPanel.recastViewControl(false);
                        wingMainPanel.refineryViewControl(false);
                        wingMainPanel.qualityViewControl(true);
                        break;
                    case 5:
                        wingMainPanel.setIconBackRight(new ImageIcon("img/wing/翅膀_翅膀_w278,h431.png"));
                        wingMainPanel.goodsCultivateView(false);
                        wingMainPanel.upSatrView(false);
                        wingMainPanel.qualityViewControl(false);
                        wingMainPanel.recastViewControl(false);
                        wingMainPanel.refineryViewControl(false);
                        wingMainPanel.wingViewControl(true);
                        break;
                    case 6:
                        wingMainPanel.setIconBackRight(new ImageIcon("img/wing/翅膀_重铸_w278,h431.png"));
                        wingMainPanel.goodsCultivateView(false);
                        wingMainPanel.upSatrView(false);
                        wingMainPanel.qualityViewControl(false);
                        wingMainPanel.wingViewControl(false);
                        wingMainPanel.refineryViewControl(false);
                        wingMainPanel.recastViewControl(true);
                        break;
                    case 7:
                        wingMainPanel.setIconBackRight(new ImageIcon("img/wing/翅膀_炼化_w278,h431.png"));
                        wingMainPanel.goodsCultivateView(false);
                        wingMainPanel.upSatrView(false);
                        wingMainPanel.qualityViewControl(false);
                        wingMainPanel.wingViewControl(false);
                        wingMainPanel.recastViewControl(false);
                        wingMainPanel.refineryViewControl(true);
                    default:
                        break;
                }
                wingMainPanel.getWingLevel().setBounds(126, 142, 80, 20);
                wingMainPanel.getWingQuality().setBounds(126, 164, 80, 20);
                wingMainPanel.getWingStarLevel().setBounds(126, 186, 80, 20);
                wingMainPanel.getChooseWingLab().setBounds(86, 107, 100, 18);
                wingMainPanel.getChooseWingLab().setText("选择翅膀");
                for (int i = 0; i < wingMainPanel.getWingLab().length; i++) {
                    wingMainPanel.getWingLab()[i].setBounds(263 + i % 5 * 51, 97 + i / 5 * 51, 50, 50);
                }
                wingMainPanel.getExperience().setBounds(98, 215, 110, 14);
            }


            /**
             * 种族转换界面
             */
            if(raceChangeMainJpanel!=null){
                raceChangeMainJpanel.getOnOffBtn().setIcons(CutButtonImage.cuts("img/xy2uiimg/8_jpg.button.btn_close.jpg"));
                raceChangeMainJpanel.getOnOffBtn().setBounds(466, 9, 23, 23);
                //人族选中
                raceChangeMainJpanel.getMenuBtnHuman().setIcons(CutButtonImage.cuts("img/xy2uiimg/一级选项卡_人族_选中_w84,h120.png"));
                raceChangeMainJpanel.getMenuBtnHuman().setBounds(41 + 0 * 86, 17, 84, 40);
                //魔族未选中
                raceChangeMainJpanel.getMenuBtnInferno().setIcons(CutButtonImage.cuts("img/xy2uiimg/一级选项卡_魔族_未选中_w84,h120.png"));
                raceChangeMainJpanel.getMenuBtnInferno().setBounds(41 + 1 * 86, 17, 84, 40);
                //仙族未选中
                raceChangeMainJpanel.getMenuBtnImmortal().setIcons(CutButtonImage.cuts("img/xy2uiimg/一级选项卡_仙族_未选中_w84,h120.png"));
                raceChangeMainJpanel.getMenuBtnImmortal().setBounds(41 + 2 * 86, 17, 84, 40);
                //鬼族未选中
                raceChangeMainJpanel.getMenuBtnGhost().setIcons(CutButtonImage.cuts("img/xy2uiimg/一级选项卡_鬼族_未选中_w84,h120.png"));
                raceChangeMainJpanel.getMenuBtnGhost().setBounds(41 + 3 * 86, 17, 84, 40);
                //龙族未选中
                raceChangeMainJpanel.getMenuBtnNagas().setIcons(CutButtonImage.cuts("img/xy2uiimg/一级选项卡_龙族_未选中_w84,h120.png"));
                raceChangeMainJpanel.getMenuBtnNagas().setBounds(41 + 4 * 86, 17, 84, 40);
                for (int i = 0; i < raceChangeMainJpanel.getChangeLabel().length; i++) {
                    raceChangeMainJpanel.getChangeLabelKuang()[i].setIcon(CutButtonImage.getImage("img/xy2uiimg/头像_框_w70,h90.png", 70, 90));
                    raceChangeMainJpanel.getChangeLabelBack()[i].setIcon(CutButtonImage.getImage("img/xy2uiimg/头像_框（底图）_w70,h90.png", 70, 90));
                }
                for (int i = 0; i < raceChangeMainJpanel.getSexBtn().length; i++) {
                    raceChangeMainJpanel.getSexBtn()[i].setIcon(i == 0 ? CutButtonImage.getImage("img/xy2uiimg/选中w7,h7px.png", 7, 7) : null);
                }
                raceChangeMainJpanel.getBtnSure().setIcons(CutButtonImage.cuts("img/xy2uiimg/按钮_转种族_w80,h78.png"));
                raceChangeMainJpanel.getBtnSure().setFont(UIUtils.TEXT_FONT1);
                raceChangeMainJpanel.getBtnSure().setText("");
                raceChangeMainJpanel.setIcon(new ImageIcon("img/xy2uiimg/底板_w500,h420.png"));
            }

            /**
             * 称谓面板
             */
            if(change_titleJpanel!=null){
                change_titleJpanel.setPreferredSize(new Dimension(266, 417));
                change_titleJpanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/hongmu/S74.png"));
                change_titleJpanel.getOffBtn().setBounds(241, 0, 25, 25);
                change_titleJpanel.getjScrollPane().getVerticalScrollBar().setUI(new TraslationDemoScrollBarUI(change_titleJpanel.getjScrollPane()));
                change_titleJpanel.getjScrollPane().setBounds(29, 87, 204, 129);
                change_titleJpanel.getLabnamech().setBounds(102, 47, 128, 16);
                change_titleJpanel.getBtnsure().setIcons(CutButtonImage.cuts("inkImg/hongmu/1_png.button.btn_xy.png"));
                change_titleJpanel.getBtnsure().setBounds(38, 346,80, 26);
                change_titleJpanel.getBtnsure().setColors(UIUtils.COLOR_BTNPUTONG1);
                change_titleJpanel.getBtnhide().setIcons(CutButtonImage.cuts("inkImg/hongmu/1_png.button.btn_xy.png"));
                change_titleJpanel.getBtnhide().setBounds(138, 346,80, 26);
                change_titleJpanel.getBtnhide().setColors(UIUtils.COLOR_BTNPUTONG1);
                change_titleJpanel.getTextArea().setBounds(29, 219, 204, 107);
                change_titleJpanel.setIcon(new ImageIcon("img/xy2uiimg/更改称谓_w266,h417.png"));
            }
            /**
             * 排行榜面板
             */
            if(rankingListJpanel!=null){
                rankingListJpanel.getLabgundong().setIcon(new ImageIcon("img/xy2uiimg/gundongtiao_副本.png"));
                rankingListJpanel.setIcon(new ImageIcon("img/xy2uiimg/pankinglist.png"));
                rankingListJpanel.setIcon1(new ImageIcon("img/xy2uiimg/SuperRichList.png"));
                rankingListJpanel.getLabgundong().setBounds(191, 58, 17, 336);
                rankingListJpanel.getOffBtn().setIcons(CutButtonImage.cuts("img/xy2uiimg/8_jpg.button.btn_close.jpg"));
                rankingListJpanel.getOffBtn().setBounds(590, 0, 23, 23);
                rankingListJpanel.getLabtext1().setBounds(230, 45, 85, 20);
                rankingListJpanel.getLabtext2().setBounds(315, 45, 100, 20);
                rankingListJpanel.getLabtext3().setBounds(230, 65, 100, 20);
                rankingListJpanel.getLabtext4().setBounds(335, 65, 200, 20);
                rankingListJpanel.getjScrollPane1().getVerticalScrollBar().setUI(new ScrollUI());
                rankingListJpanel.getjScrollPane1().setBounds(24, 41, 183, 369);
                rankingListJpanel.getjScrollPane2().getVerticalScrollBar().setUI(new ScrollUI());
                rankingListJpanel.getjScrollPane2().setBounds(218, 110, 374, 299);
            }
            /**
             * 坐骑面板
             */
            if(mountJPanel!=null){
                mountJPanel.setPreferredSize(new Dimension(337, 450));
                mountJPanel.setIcon(new ImageIcon("img/xy2uiimg/50_png.xy2uiimg.mount_bg.png"));
                mountJPanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/hongmu/s74.png"));
                mountJPanel.getOffBtn().setBounds(313, 0, 25, 25);
                mountJPanel.getLabmountlevel().setBounds(220, 36, 99, 17);//坐骑等级
                mountJPanel.getLabmounttili().setBounds(220, 74, 99, 17);//坐骑体力
                mountJPanel.getLabmountintelligence().setBounds(220, 109, 99, 17);//灵性
                mountJPanel.getLabmountpower().setBounds(220, 144, 99, 17);//力量
                mountJPanel.getLabmountRootbone().setBounds(220, 179, 99, 17);//根骨
                mountJPanel.getLabmountexp().setBounds(220, 213, 99, 17);//经验
                mountJPanel.getjScrollPane1().getVerticalScrollBar().setUI(new ScrollUI());
                mountJPanel.getjScrollPane1().setBounds(20, 263, 136, 130);
                mountJPanel.getjScrollPane2().getVerticalScrollBar().setUI(new ScrollUI());
                mountJPanel.getjScrollPane2().setBounds(175, 263, 142, 130);
                mountJPanel.getBtnRiding().setIcons(CutButtonImage.cuts("img/xy2uiimg/1_png.button.btn_xy.png"));//骑乘
                mountJPanel.getBtnRiding().setBounds(32, 402, 45, 24);
                mountJPanel.getBtnRiding().setColors(UIUtils.COLOR_BTNPUTONG1);
                mountJPanel.getBtnControl().setIcons(CutButtonImage.cuts("img/xy2uiimg/1_png.button.btn_xy.png"));//管制
                mountJPanel.getBtnControl().setBounds(89, 402, 45, 24);
                mountJPanel.getBtnControl().setColors(UIUtils.COLOR_BTNPUTONG1);
                mountJPanel.getBtnFeeding().setIcons(CutButtonImage.cuts("img/xy2uiimg/1_png.button.btn_xy.png"));//喂养
                mountJPanel.getBtnFeeding().setBounds(146, 402, 45, 24);
                mountJPanel.getBtnFeeding().setColors(UIUtils.COLOR_BTNPUTONG1);
                mountJPanel.getBtnKills().setIcons(CutButtonImage.cuts("img/xy2uiimg/1_png.button.btn_xy.png"));//技能
                mountJPanel.getBtnKills().setBounds(203, 402, 45, 24);
                mountJPanel.getBtnKills().setColors(UIUtils.COLOR_BTNPUTONG1);
                mountJPanel.getBtnRelease().setIcons(CutButtonImage.cuts("img/xy2uiimg/1_png.button.btn_xy.png"));//放生
                mountJPanel.getBtnRelease().setBounds(260, 402, 45, 24);
                mountJPanel.getBtnRelease().setColors(UIUtils.COLOR_BTNPUTONG1);

            }
            /**
             * 任务窗口
             */
            if(testtaskJapnel!=null){
                testtaskJapnel.setPreferredSize(new Dimension(552, 415));
                testtaskJapnel.setIcon(new ImageIcon("inkImg/hongmu/rw.png"));
                testtaskJapnel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/hongmu/s74.png"));
                testtaskJapnel.getOffBtn().setBounds(559, 0, 25, 25);
                testtaskJapnel.getjScrollPane().getVerticalScrollBar().setUI(new ScrollUI());
                testtaskJapnel.getjScrollPane().setBounds(32, 62, 212, 290);
                testtaskJapnel.getjScrollPane2().getVerticalScrollBar().setUI(new ScrollUI());
                testtaskJapnel.getjScrollPane2().setBounds(275, 62, 280, 290);
                testtaskJapnel.getBtnQX().setIcons(CutButtonImage.cuts("inkImg/hongmu/1_png.button.btn_xy.png"));
                testtaskJapnel.getBtnQX().setBounds(440, 365, 80, 30);
                testtaskJapnel.getBtnQX().setColors(UIUtils.COLOR_BTNPUTONG1);
            }
            /**
             * 大话精灵好友列表
             */
            if(testfriendlistJapnel!=null){
                testfriendlistJapnel.setIcon(new ImageIcon("img/xy2uiimg/83_png.xy2uiimg.friendp.png"));
                testfriendlistJapnel.getjScrollPane().getVerticalScrollBar().setUI(new ScrollUI());
                testfriendlistJapnel.getBtnAdd().setIcons(CutButtonImage.cuts("img/xy2uiimg/55_png.button.btn_12.png"));
                testfriendlistJapnel.getBtnCha().setIcons(CutButtonImage.cuts("img/xy2uiimg/icon_search.png"));
            }
            /**
             * 帮派
             */
            if(factionMainJpanel!=null){
                factionMainJpanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/hongmu/s74.png"));
                factionMainJpanel.getOffBtn().setBounds(637, 1, 25, 25);

                int menuType = factionMemberJpanel.getMenuType();
                factionMainJpanel.getBtnMenuPandect().setIcons(CutButtonImage.cuts("img/xy2uiimg/B271.png"));
                factionMainJpanel.getBtnMenuMember().setIcons(CutButtonImage.cuts("img/xy2uiimg/B266.png"));
                factionMainJpanel.getBtnMenuWar().setIcons(CutButtonImage.cuts("img/xy2uiimg/B269.png"));
//                btnMenuPandect.setIcons(CutButtonImage.cuts("img/xy2uiimg/B270.png"));
//                btnMenuMember.setIcons(CutButtonImage.cuts("img/xy2uiimg/B267.png"));
//                btnMenuWar.setIcons(CutButtonImage.cuts("img/xy2uiimg/B269.png"));
                btnMenuPandect.setBounds(56, 28, 80, 30);
                btnMenuMember.setBounds(136, 28, 80, 30);
                btnMenuWar.setBounds(216, 28, 80, 30);
                if (menuType == 5) {
                    factionMemberJpanel.getBtnMenuAll().setIcons(CutButtonImage.cuts("img/xy2uiimg/B273.png")); //全部成员 开
                    factionMemberJpanel.getBtnMenuCore().setIcons(CutButtonImage.cuts("img/xy2uiimg/B274.png"));//核心关
                    factionMemberJpanel.getBtnMenuApply().setIcons(CutButtonImage.cuts("img/xy2uiimg/V291.png"));//申请人 关
                } else if (menuType == 6) {
                    factionMemberJpanel.getBtnMenuCore().setIcons(CutButtonImage.cuts("img/xy2uiimg/B275.png"));//核心开
                    factionMemberJpanel.getBtnMenuAll().setIcons(CutButtonImage.cuts("img/xy2uiimg/B272.png"));//全部成员 关
                    factionMemberJpanel.getBtnMenuApply().setIcons(CutButtonImage.cuts("img/xy2uiimg/V291.png"));//申请人 关
                } else if (menuType == 7) {
                    factionMemberJpanel.getBtnMenuApply().setIcons(CutButtonImage.cuts("img/xy2uiimg/V290.png")); //申请人 开
                    factionMemberJpanel.getBtnMenuCore().setIcons(CutButtonImage.cuts("img/xy2uiimg/B274.png"));//核心关
                    factionMemberJpanel.getBtnMenuAll().setIcons(CutButtonImage.cuts("img/xy2uiimg/B272.png"));//全部成员 关
                    factionMemberJpanel.setIconCoumn(CutButtonImage.getImage("img/xy2uiimg/S170.png", -1, -1));
                }
                factionMemberJpanel.getBtnMenuAll().setBounds(56, 63, 75, 26);
                factionMemberJpanel.getBtnMenuCore().setBounds(154, 63, 75, 26);
                factionMemberJpanel.getBtnMenuApply().setBounds(252, 63, 75, 26);
                factionPandectJpanel.setIcon(new ImageIcon("img/xy2uiimg/S166.png"));
                factionPandectJpanel.getLabFactionName().setBounds(550, 104, 101, 16);
                factionPandectJpanel.getLabFactionLvl().setBounds(550, 145, 101, 16);
                factionPandectJpanel.getLabFactionMoney().setBounds(550, 187, 101, 16);
                factionPandectJpanel.getLabFactionNum().setBounds(550, 229, 101, 16);
                factionPandectJpanel.getLabFactionWang().setBounds(550, 271, 101, 16);
                factionPandectJpanel.getScrollPane().setBounds(56, 362, 490, 88);
                factionPandectJpanel.getScrollPane().getVerticalScrollBar().setUI(new ScrollUI());
                factionPandectJpanel.getBtnReward().setIcons(CutButtonImage.cuts("inkImg/hongmu/1_png.button.btn_xy.png"));
                factionPandectJpanel.getBtnReward().setBounds(550, 303, 80, 26);
                factionPandectJpanel.getBtnReward().setColors(UIUtils.COLOR_BTNPUTONG1);
                factionPandectJpanel.getBtnWarehouse().setIcons(CutButtonImage.cuts("inkImg/hongmu/1_png.button.btn_xy.png"));
                factionPandectJpanel.getBtnWarehouse().setBounds(550, 333, 80, 26);
                factionPandectJpanel.getBtnWarehouse().setColors(UIUtils.COLOR_BTNPUTONG1);
                for (int i = 0; i < factionPandectJpanel.getBtnArrTower().length; i++) {// 24,42
                    factionPandectJpanel.getBtnArrTower()[i].setIcons(CutButtonImage.cuts("inkImg/button/B303.png"));
                }
                factionPandectJpanel.getBtnTechfun().setIcons(CutButtonImage.cuts("inkImg/button/B299.png"));
                factionPandectJpanel.getBtnTechfun().setBounds(385, 200, 108, 85);
                factionPandectJpanel.getBtnTwoDragon().setIcons(CutButtonImage.cuts("inkImg/button/B291.png"));
                factionPandectJpanel.getBtnTwoDragon().setBounds(370, 160, 21, 27);
                factionPandectJpanel.getBtnTwoTiger().setIcons(CutButtonImage.cuts("inkImg/button/B290.png"));
                factionPandectJpanel.getBtnTwoTiger().setBounds(326, 134, 21, 32);
                factionPandectJpanel.getBtnBase().setIcons(CutButtonImage.cuts("inkImg/button/B305.png"));
                factionPandectJpanel.getBtnBase().setBounds(330, 93, 130, 88);
                factionPandectJpanel.getBtnDoor().setIcons(CutButtonImage.cuts("inkImg/button/B300.png"));
                factionPandectJpanel.getBtnDoor().setBounds(93, 231, 78, 59);
                factionPandectJpanel.getBtnDye().setIcons(CutButtonImage.cuts("inkImg/button/B301.png"));
                factionPandectJpanel.getBtnDye().setBounds(427, 160, 102, 70);
                factionPandectJpanel.getBtnForge().setIcons(CutButtonImage.cuts("inkImg/button/B298.png"));
                factionPandectJpanel.getBtnForge().setBounds(305, 256, 86, 52);
                factionPandectJpanel.getBtnKylin().setIcons(CutButtonImage.cuts("inkImg/button/B296.png"));
                factionPandectJpanel.getBtnKylin().setBounds(241, 179, 38, 47);
                factionPandectJpanel.getBtnFourDragon().setIcons(CutButtonImage.cuts("inkImg/button/B294.png"));
                factionPandectJpanel.getBtnFourDragon().setBounds(203, 202, 22, 19);
                factionPandectJpanel.getBtnFourRosefinch().setIcons(CutButtonImage.cuts("inkImg/button/B293.png"));
                factionPandectJpanel.getBtnFourRosefinch().setBounds(293, 204, 20, 22);
                factionPandectJpanel.getBtnFourTiger().setIcons(CutButtonImage.cuts("inkImg/button/B292.png"));
                factionPandectJpanel.getBtnFourTiger().setBounds(250, 180, 19, 18);
                factionPandectJpanel.getBtnFourTortoise().setIcons(CutButtonImage.cuts("inkImg/button/B295.png"));
                factionPandectJpanel.getBtnFourTortoise().setBounds(244, 224, 16, 22);
                factionPandectJpanel.getBtnShop().setIcons(CutButtonImage.cuts("inkImg/button/B302.png"));
                factionPandectJpanel.getBtnShop().setBounds(50, 175, 57, 61);
                factionPandectJpanel.getBtnTownHall().setIcons(CutButtonImage.cuts("inkImg/button/B304.png"));
                factionPandectJpanel.getBtnTownHall().setBounds(438, 62, 87, 71);
                factionPandectJpanel.getBtnWare().setIcons(CutButtonImage.cuts("inkImg/button/B297.png"));
                factionPandectJpanel.getBtnWare().setBounds(279, 75, 99, 67);


                factionMemberJpanel.getTextField().setBounds(540, 69, 94, 16);
                factionMemberJpanel.getScrollPane().setBounds(30, 109, 610, 314);
                factionMemberJpanel.getScrollPane().getVerticalScrollBar().setUI(new ScrollUI());
                factionMemberJpanel.getBtnOffice().setIcons(CutButtonImage.cuts("inkImg/hongmu/6026.png"));
                factionMemberJpanel.getBtnOffice().setBounds(204, 429, 60, 26);
                factionMemberJpanel.getBtnOffice().setColors(UIUtils.COLOR_BTNPUTONG1);
                factionMemberJpanel.getBtnOutgoing().setIcons(CutButtonImage.cuts("inkImg/hongmu/6026.png"));
                factionMemberJpanel.getBtnOutgoing().setBounds(267, 429, 60, 26);
                factionMemberJpanel.getBtnOutgoing().setColors(UIUtils.COLOR_BTNPUTONG1);
                factionMemberJpanel.getBtnKick().setIcons(CutButtonImage.cuts("inkImg/hongmu/1_png.button.btn_xy.png"));
                factionMemberJpanel.getBtnKick().setBounds(330, 429, 80, 26);
                factionMemberJpanel.getBtnKick().setColors(UIUtils.COLOR_BTNPUTONG1);
                factionMemberJpanel.getBtnBreak().setIcons(CutButtonImage.cuts("inkImg/hongmu/1_png.button.btn_xy.png"));
                factionMemberJpanel.getBtnBreak().setBounds(433, 429, 80, 26);
                factionMemberJpanel.getBtnBreak().setColors(UIUtils.COLOR_BTNPUTONG1);
                factionMemberJpanel.getBtnAddFriend().setIcons(CutButtonImage.cuts("inkImg/hongmu/1_png.button.btn_xy.png"));
                factionMemberJpanel.getBtnAddFriend().setBounds(536, 429, 80, 26);
                factionMemberJpanel.getBtnAddFriend().setColors(UIUtils.COLOR_BTNPUTONG1);
                if(factionMemberJpanel.getLabCheck().getIcon()!=null){
                    factionMemberJpanel.getLabCheck().setIcon(null);
                }else{
                    factionMemberJpanel.getLabCheck().setIcon(new ImageIcon("inkImg/button/B88.png"));
                }
                factionMemberJpanel.getLabCheck().setBounds(50, 437, 17, 16);
                factionMemberJpanel.setIcon(new ImageIcon("img/xy2uiimg/S167.png"));
                if(factionMemberJpanel.getMenuType()<7){
                    factionMemberJpanel.getTableModel().setColumnCount(6);
                    factionMemberJpanel.getTable().getColumnModel().getColumn(0).setPreferredWidth(110);
                    factionMemberJpanel.getTable().getColumnModel().getColumn(1).setPreferredWidth(90);
                    factionMemberJpanel.getTable().getColumnModel().getColumn(2).setPreferredWidth(105);
                    factionMemberJpanel.getTable().getColumnModel().getColumn(3).setPreferredWidth(80);
                    factionMemberJpanel.getTable().getColumnModel().getColumn(4).setPreferredWidth(120);
                    factionMemberJpanel.getTable().getColumnModel().getColumn(5).setPreferredWidth(65);
                }
                factionMemberJpanel.showMenuMessage(FactionMainJframe.getFactionMainJframe().getFactionMainJpanel().getFactionCardJpanel().getGangResultBean());
                factionMemberJpanel.changeTable();
            }
            /**
             * 确定提示框
             */
            OptionsJframe.getOptionsJframe().getOptionsJpanel().setIcon(new ImageIcon("inkImg/hongmu/95_png.xy2uiimg.npctalk.png"));
            OptionsJframe.getOptionsJframe().getOptionsJpanel().getBtn1().setIcons(CutButtonImage.cuts("inkImg/hongmu/a1.png"));
            OptionsJframe.getOptionsJframe().getOptionsJpanel().getBtn1().setBounds(119, 105, 60, 30);
            OptionsJframe.getOptionsJframe().getOptionsJpanel().getBtn1().setColors(UIUtils.COLOR_BTNPUTONG1);
            OptionsJframe.getOptionsJframe().getOptionsJpanel().getBtn2().setIcons(CutButtonImage.cuts("inkImg/hongmu/a1.png"));
            OptionsJframe.getOptionsJframe().getOptionsJpanel().getBtn2().setBounds(347, 105, 60, 30);
            OptionsJframe.getOptionsJframe().getOptionsJpanel().getBtn2().setColors(UIUtils.COLOR_BTNPUTONG1);
            /**
             * 星录兑换面板
             */
            if(jpanelCashRewardsMain!=null){
                jpanelCashRewardsMain.setPreferredSize(new Dimension(356, 362));
                jpanelCashRewardsMain.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/hongmu/s74.png"));
                jpanelCashRewardsMain.getOffBtn().setBounds(331, 0, 23, 23);
                jpanelCashRewardsMain.setIconBack(new ImageIcon("img/xy2uiimg/兑换奖励_底板_w356,h362.png"));
                for (int i = 0; i < goodsLabs.length; i++) {
                    goodsLabs[i].setBounds(22 + i % 6 * 51, 57 + i / 6 * 51, 50, 50);
                }
                jpanelCashRewardsMain.getChooseGoods().setBounds(55, 192, 55, 53);
                jpanelCashRewardsMain.getTextNum().setBounds(185, 201, 48, 16);
                jpanelCashRewardsMain.getExchangeBtn().setIcons(CutButtonImage.cuts("inkImg/hongmu/6026.png"));
                jpanelCashRewardsMain.getExchangeBtn().setBounds(134, 271, 60, 26);
                jpanelCashRewardsMain.getExchangeBtn().setColors(UIUtils.COLOR_BTNPUTONG1);
            }
            /**
             * 星录面板
             */
            if(jpanelStarCardMain!=null){
                int bigType= jpanelStarCardMain.getBigType();
                jpanelStarCardMain.setPreferredSize(new Dimension(611, 447));
                jpanelStarCardMain.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/hongmu/s74.png"));
                jpanelStarCardMain.getOffBtn().setBounds(586, 0, 25, 25);
                if (bigType == 1) {
                    jpanelStarCardMain.setIconLeft(new ImageIcon("img/xy2uiimg/战力显示框-W：162-H：115.png"));
                } else if (bigType == 2) {
                    jpanelStarCardMain.setIconLeft(new ImageIcon("img/xy2uiimg/下面面板框-W：309-H：105.png"));
                }
                jpanelStarCardMain.setIconBack( new ImageIcon("img/xy2uiimg/地煞星总界面-W：611-H：447.png"));

                cardBackImg.setBounds(28, 65, 160, 221);
                cardBackImg.setIcon(new ImageIcon("img/xy2uiimg/地煞星显示框-W：160-H：221.png"));
                lockBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/25_png.button.btn_lock.png"));
                lockBtn.setBounds(85, 292, 19, 20);
                unlockBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/27_png.button.btn_unlock.png"));
                unlockBtn.setBounds(110, 292, 19, 20);
                attributeMenuBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/属性按钮w63,h78.png"));
                attributeMenuBtn.setBounds(30, 32, 63, 26);
                recastMenuBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/重铸未w63,h78px.png"));
                recastMenuBtn.setBounds(95, 32, 63, 26);
                cultivateBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/培养按钮2-W：30-H：138.png"));
                cultivateBtn.setBounds(34, 72, 30, 46);
                lianStarBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/练星按钮-W：30-H：138.png"));
                lianStarBtn.setBounds(34, 216, 30, 46);
                upgradeBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/升级按钮-W：30-H：138.png"));
                upgradeBtn.setBounds(34, 120, 30, 46);
                redoBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/重洗按钮-W：30-H：138.png"));
                redoBtn.setBounds(34, 168, 30, 46);
                cardImg.setBounds(28, 65, 160, 220);
                starCardImg.setBounds(137, 98, 55, 53);
                materialsImgs.setBounds(224, 98, 55, 53);
                radioOneImg.setIcon(new ImageIcon("img/xy2uiimg/单选按钮_选中_w19,h19.png"));
                radioOneImg.setBounds(107, 78, 19, 19);
                radioTwoImg.setIcon(new ImageIcon("img/xy2uiimg/单选按钮_未选中_w19,h19.png"));
                radioTwoImg.setBounds(215, 78, 19, 19);
                for (int i = 0; i < materialsLab.length; i++) {
                    materialsLab[i].setBounds(42 + i % 6 * 51, 297 + i / 6 * 51, 50, 50);
                }
                for (int i = 0; i < starCardLab.length; i++) {
                    starCardLab[i].setBounds(379 + i % 4 * 51, 60 + i / 4 * 51, 50, 50);
                }
                caozuoBtn.setIcons(CutButtonImage.cuts("inkImg/hongmu/6026.png"));
                caozuoBtn.setBounds(180, 240, 60, 26);
                caozuoBtn.setColors(UIUtils.COLOR_BTNPUTONG1);
                joinBtn.setIcons(CutButtonImage.cuts("inkImg/hongmu/6026.png"));
                joinBtn.setBounds(82, 370, 60, 26);
                joinBtn.setColors(UIUtils.COLOR_BTNPUTONG1);
                fetchBtn.setIcons(CutButtonImage.cuts("inkImg/hongmu/6026.png"));
                fetchBtn.setColors(UIUtils.COLOR_BTNPUTONG1);
                fetchBtn.setBounds(395, 372,60, 26);
                soulBackBtn.setIcons(CutButtonImage.cuts("inkImg/hongmu/6026.png"));
                soulBackBtn.setBounds(495, 372,  60, 26);
                soulBackBtn.setColors(UIUtils.COLOR_BTNPUTONG1);
                exchangeBtn.setIcons(CutButtonImage.cuts("inkImg/hongmu/21_png.button.tab_nex.png"));
                exchangeBtn.setBounds(340, 40, 34, 17);
                exchangeBtn.setColors(UIUtils.COLOR_BTNPUTONG1);
                supplementBtn.setIcons(CutButtonImage.cuts("inkImg/hongmu/21_png.button.tab_nex.png"));
                supplementBtn.setBounds(143 , 345, 34, 17);
                supplementBtn.setColors(UIUtils.COLOR_BTNPUTONG1);
                nameLvlLab.setBounds(188, 64, 180, 66);
                powerLab.setBounds(190, 142, 180, 80);
                fiveElementsLab.setBounds(190, 193, 180, 116);
                StarArrayLab.setBounds(190, 320, 180, 20);
                starArrayBackImg.setIcon(new ImageIcon("img/xy2uiimg/方框w51,h51px.png"));
                starArrayBackImg.setBounds(225, 343, 51, 51);
                starArryImg.setBounds(227, 345, 47, 47);
                deleteBtn.setIcons(CutButtonImage.cuts("inkImg/hongmu/21_png.button.tab_nex.png"));
                deleteBtn.setBounds(280, 345, 34, 17);
                deleteBtn.setColors(UIUtils.COLOR_BTNPUTONG1);
                transferBtn .setIcons(CutButtonImage.cuts("inkImg/hongmu/21_png.button.tab_nex.png"));
                transferBtn.setBounds(280, 365, 34, 17);
                transferBtn.setColors(UIUtils.COLOR_BTNPUTONG1);
            }
            /**
             * 解锁面板
             */
            if(unLockJpanel!=null){
                unLockJpanel.setPreferredSize(new Dimension(300, 128));
                unLockJpanel.setIcon(new ImageIcon("img/xy2uiimg/18_png.xy2uiimg.unlogbg.png"));
                unLockJpanel.getOffBtn().setIcons(CutButtonImage.cuts("img/xy2uiimg/8_jpg.button.btn_close.jpg"));
                unLockJpanel.getOffBtn().setBounds(280, 0, 23, 23);
                unLockJpanel.getTextUnlockpwd().setBounds(103, 50, 166, 17);
                unLockJpanel.getBtnSureunlock().setIcons(CutButtonImage.cuts("inkImg/hongmu/1_png.button.btn_xy.png"));
                unLockJpanel.getBtnSureunlock().setBounds(108, 83, 85, 26);
                unLockJpanel.getBtnSureunlock().setColors(UIUtils.COLOR_BTNPUTONG1);
            }
            /**
             * 修改密码面板
             */
            if(changePasswordJpanel!=null){
                changePasswordJpanel.setPreferredSize(new Dimension(300, 171));
                changePasswordJpanel.getOffBtn().setIcons(CutButtonImage.cuts("img/xy2uiimg/8_jpg.button.btn_close.jpg"));
                changePasswordJpanel.getOffBtn().setBounds(280, 0, 23, 23);
                changePasswordJpanel.getBtnChangepwd().setIcons(CutButtonImage.cuts("inkImg/hongmu/1_png.button.btn_xy.png"));
                changePasswordJpanel.getBtnChangepwd().setBounds(123, 115, 85, 24);
                changePasswordJpanel.getBtnChangepwd().setColors(UIUtils.COLOR_BTNPUTONG1);
                changePasswordJpanel.setIcon(new ImageIcon("img/xy2uiimg/37_png.xy2uiimg.editlogbg.png"));
                changePasswordJpanel.getOldpassword().setBounds(105, 51, 160, 15);
                changePasswordJpanel.getNewpassword().setBounds(105, 86, 160, 15);
            }
            /**
             * 设置密码面板
             */
            if(setPasswordJpanel!=null){
                setPasswordJpanel.setPreferredSize(new Dimension(300, 171));
                setPasswordJpanel.setIcon(new ImageIcon("img/loginimg/设置密码.png"));
                setPasswordJpanel.getOffBtn().setIcons(CutButtonImage.cuts("img/xy2uiimg/8_jpg.button.btn_close.jpg"));
                setPasswordJpanel.getOffBtn().setBounds(280, 0, 23, 23);
                setPasswordJpanel.getBtnSetPassword().setIcons(CutButtonImage.cuts("inkImg/hongmu/1_png.button.btn_xy.png"));
                setPasswordJpanel.getBtnSetPassword().setBounds(115, 116, 85, 24);
                setPasswordJpanel.getBtnSetPassword().setColors(UIUtils.COLOR_BTNPUTONG1);
                setPasswordJpanel.getPassAreaText().setBounds(102, 81, 170, 20);
            }
            /**
             * 背包面板
             */
            if(testpackJapnel!=null){
                testpackJapnel.setIcon(new ImageIcon("inkImg/hongmu/S69.png"));//背景图
                testpackJapnel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/hongmu/s74.png"));
                testpackJapnel.getOffBtn().setBounds(338, 0, 23, 23);

                for (int i = 0; i < choseGoodsJLabel.length; i++) {
                    PathPoint pathPoint = testpackJapnel.path(i);
                    choseGoodsJLabel[i].setBounds(pathPoint.getX(), pathPoint.getY(), 50, 50);
                }
                int Flag = 0, count = 1;// 用来标记行和列
                // 存放物品的表格1~24
                for (int i = 0; i < 24; i++) {
                    if ((Flag < 6) && (count == 1)) {
                        GoodsListLabel[i].setBounds(26 + Flag * 51, 246, 49, 49);
                        Flag++;// 用来标记行
                    }
                    if ((Flag < 6) && (count == 2)) {
                        GoodsListLabel[i].setBounds(26 + Flag * 51, 297, 49, 49);
                        Flag++;// 用来标记行
                    }
                    if ((Flag < 6) && (count == 3)) {
                        GoodsListLabel[i].setBounds(26 + Flag * 51, 348, 49, 49);
                        Flag++;// 用来标记行
                    }
                    if ((Flag < 6) && (count == 4)) {
                        GoodsListLabel[i].setBounds(26 + Flag * 51, 399, 49, 49);
                        Flag++;// 用来标记行
                    } else if (Flag == 6) {
                        Flag = 0;
                        count++;
                    }
                }
                btnchangepwd.setIcons(CutButtonImage.cuts("inkImg/hongmu/a2.png"));
                btnchangepwd.setBounds(140, 175, 92, 26);
                btnchangepwd.setColors(UIUtils.COLOR_BTNPUTONG1);
                btnlock.setIcons(CutButtonImage.cuts("inkImg/hongmu/21_png.button.tab_nex.png"));
                btnlock.setBounds(315, 205, 54, 20);
                btnlock.setColors(UIUtils.COLOR_BTNPUTONG1);
                btnlock.setFont(UIUtils.TEXT_HY14);
                btnunlock.setIcons(CutButtonImage.cuts("inkImg/hongmu/21_png.button.tab_nex.png"));
                btnunlock.setBounds(315, 223, 54, 20);
                btnunlock.setColors(UIUtils.COLOR_BTNPUTONG1);
                btnunlock.setFont(UIUtils.TEXT_HY14);
                btngoodlock.setIcons(CutButtonImage.cuts("inkImg/hongmu/s75.png"));
                btngoodlock.setBounds(195, 223, 18, 18);
                btngoodunlock.setIcons(CutButtonImage.cuts("inkImg/hongmu/s76.png"));
                btngoodunlock.setBounds(215, 223, 18, 18);
                clearAll.setIcons(CutButtonImage.cuts("inkImg/hongmu/a3.png"));
                clearAll.setBounds(235, 223, 18, 18);
                clearAll.setColors(UIUtils.COLOR_BTNPUTONG1);
                orderflag.setIcons(CutButtonImage.cuts("inkImg/hongmu/a3.png"));
                orderflag.setBounds(255, 223, 18, 18);
                orderflag.setColors(UIUtils.COLOR_BTNPUTONG1);
                shou.setIcons(CutButtonImage.cuts("inkImg/hongmu/21_png.button.tab_nex.png"));
                shou.setBounds(275, 223, 54, 20);
                shou.setColors(UIUtils.COLOR_BTNPUTONG1);
                shou.setFont(UIUtils.TEXT_HY14);
                xingpan.setIcons(CutButtonImage.cuts("inkImg/hongmu/21_png.button.tab_nex.png"));
                xingpan.setBounds(275, 205, 54, 20);
                xingpan.setColors(UIUtils.COLOR_BTNPUTONG1);
                xingpan.setFont(UIUtils.TEXT_HY14);
                //四个按钮
                for (int i = 0; i < btnrights.length; i++) {
                    btnrights[i] .setIcons(CutButtonImage.cuts("inkImg/button/40-" + (i+1) + ".png"));
                    btnrights[i].setBounds(353, 263 + i * 35, 39, 31);
                }
                for (int i = 0; i < btnrights.length; i++) {
                    btnrights[i] .setIcons(CutButtonImage.cuts("inkImg/hongmu/50x51.png"));
                    if (i == 1) {
                        btnrights[i].setBounds(79, 452 , 50, 26);
                    } else if (i == 2) {
                        btnrights[i].setBounds(130,  452 , 50, 26);
                    } else if (i == 3) {
                        this.btnrights[i].setBounds(182, 452 , 50, 26);
                    }  else if (i == 4) {
                        this.btnrights[i].setBounds(183+50, 452 , 50, 26);
                    } else if (i == 5) {
                        this.btnrights[i].setBounds(234+50, 452, 50, 26);
                    }else {
                        this.btnrights[i].setBounds(27, 452, 50, 26);
                    }
                }

                //宝石强化
                labGemIntensify.setBounds(200, 5, 32, 29);
            }
            /**
             * 人物状态面板
             */
            if(teststateJpanel!=null){
                teststateJpanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/hongmu/s74.png"));
                teststateJpanel.getOffBtn().setBounds(310, 0, 23, 23);
                btnXxzb.setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress.png"));
                btnXxzb.setBounds(46, 160, 68, 17);
                btnXxzb.setText("");
                for (int i = 0; i < dians.length; i++) {
                    if (i % 2 == 0) {
                        dians[i].setIcons(CutButtonImage.cuts("img/xy2uiimg/26_png.button.btn_left.png"));
                    } else {
                        dians[i].setIcons(CutButtonImage.cuts("img/xy2uiimg/54_png.button.btn_right.png"));
                    }
                    dians[i].setBounds(283 + i % 2 * 13, 211 + i / 2 * 23, 13, 13);
                }
                btnmount.setIcons(CutButtonImage.cuts("inkImg/hongmu/1_png.button.btn_xy.png"));
                btnmount.setBounds(5, 372, 80, 30);
                btnmount.setColors(UIUtils.COLOR_BTNPUTONG1);
                btnsure.setIcons(CutButtonImage.cuts("inkImg/hongmu/a20.png"));
                btnsure.setText("");
                wingBtn.setIcons(CutButtonImage.cuts("inkImg/hongmu/1_png.button.btn_xy.png"));
                wingBtn.setBounds(86, 372, 80, 30);
                wingBtn.setColors(UIUtils.COLOR_BTNPUTONG1);
                btnroleresistance.setIcons(CutButtonImage.cuts("inkImg/hongmu/1_png.button.btn_xy.png"));
                btnroleresistance.setBounds(165, 372, 80, 30);
                btnroleresistance.setColors(UIUtils.COLOR_BTNPUTONG1);
                btnset.setIcons(CutButtonImage.cuts("inkImg/hongmu/1_png.button.btn_xy.png"));
                btnset.setBounds(246, 372, 80, 30);
                btnset.setColors(UIUtils.COLOR_BTNPUTONG1);
                btndskills.setIcons(CutButtonImage.cuts("inkImg/hongmu/1_png.button.btn_xy.png"));
                btndskills.setBounds(30, 400, 80, 30);
                btndskills.setColors(UIUtils.COLOR_BTNPUTONG1);
                btnSevenTwo.setIcons(CutButtonImage.cuts("inkImg/hongmu/1_png.button.btn_xy.png"));
                btnSevenTwo.setBounds(133, 400, 80, 30);
                btnSevenTwo.setColors(UIUtils.COLOR_BTNPUTONG1);
                btnstall.setIcons(CutButtonImage.cuts("inkImg/hongmu/1_png.button.btn_xy.png"));
                btnstall.setBounds(235, 400, 80, 30);
                btnstall.setColors(UIUtils.COLOR_BTNPUTONG1);

                nameBtn.setIcons(CutButtonImage.cuts("inkImg/hongmu/a19.png"));
                nameBtn.setBounds(148, 41, 34, 17);
                nameBtn.setText("");
                idBtn.setIcons(CutButtonImage.cuts("inkImg/hongmu/a14.png"));
                idBtn.setBounds(148, 66, 34, 17);
                idBtn.setText("");
                labappellationBtn.setIcons(CutButtonImage.cuts("inkImg/hongmu/a15.png"));
                labappellationBtn.setBounds(148, 155, 34, 17);
                labappellationBtn.setText("");
//                teststateJpanel.getAttributeBtn().remove(teststateJpanel.getAttributeBtn());
                teststateJpanel.remove(attributeBtn);
                transformationBtn.setIcons(CutButtonImage.cuts("inkImg/hongmu/a21.png"));
                transformationBtn.setBounds(189, 325, 34, 17);
                transformationBtn.setText("");
                teststateJpanel.getLabrolename().setBounds(190, 41, 120, 15);
                teststateJpanel.getLabappeleid().setBounds(190, 66, 120, 15);
                teststateJpanel.getLabgangs().setBounds(190, 89, 120, 15);
                teststateJpanel.getLabprestige().setBounds(190, 113, 120, 15);
                teststateJpanel.getLabrecord().setBounds(190, 135, 120, 15);
                teststateJpanel.getLabappellation().setBounds(190, 155, 120, 18);
                teststateJpanel.getLabrace().setBounds(30, 145, 100, 15);
                teststateJpanel.getLabrace().setForeground(new Color(187,165,75));
                teststateJpanel.getLabrisegrade().setBounds(69, 154, 55, 15);
                teststateJpanel.getLabrolelevel().setBounds(58, 190, 80, 15);
                teststateJpanel.getLabHP().setBounds(58, 212, 125, 15);
                teststateJpanel.getLabMP().setBounds(58, 235, 125, 15);
                teststateJpanel.getLabAP().setBounds(58, 258, 125, 15);
                teststateJpanel.getLabSP().setBounds(58, 281, 125, 15);
                teststateJpanel.getLabCP().setBounds(58, 304, 125, 15);
                teststateJpanel.getLabEXP().setBounds(58, 325, 125, 15);
                teststateJpanel.getLabrootbone().setBounds(243, 211, 61, 15);
                teststateJpanel.getLabintelligence().setBounds(243, 234, 61, 15);
                teststateJpanel.getLabpower().setBounds(243, 257, 61, 15);
                teststateJpanel.getLabspeed().setBounds(243, 280, 61, 15);
                teststateJpanel.getLabability().setBounds(243, 303, 61, 15);
                teststateJpanel.getLabpointnumber().setBounds(270, 190, 41, 15);

                teststateJpanel.getLabrolehead().setBounds(43, 30, 75, 112);

                JLabel labroleheadFrame =teststateJpanel.getLabroleheadFrame();
                labroleheadFrame.setBounds(36, 30, 87, 112);
                labroleheadFrame.setIcon(new ImageIcon("img/soaring/头像框w87,h122px.png"));
                teststateJpanel.add(labroleheadFrame);

                if(lvltrue<=3){
                    teststateJpanel.setIcon(new ImageIcon("img/soaring/人物属性面板新（飞升前）w335,h477px.png"));
                    btnsure.setBounds(239, 298, 68, 17);
                    teststateJpanel.getLabEXP().setBounds(58, 304, 125, 15);
                }else{
                    teststateJpanel.setIcon(new ImageIcon("img/soaring/人物属性面板新w335,h477px.png"));
                    btnsure.setBounds(239, 325, 68, 17);
                    teststateJpanel.getLabEXP().setBounds(58, 325, 125, 15);
                }
            }

            /**
             * 小孩面板
             */
            if(testChildJpanel!=null){
                testChildJpanel.remove(offBtn);
                offBtn=new FormsOnOffBtn("inkImg/hongmu/s74.png", 1, 1);
                offBtn.setBounds(532, 0, 25, 25);
                testChildJpanel.add(offBtn);
                testChildJpanel.setIcon(new ImageIcon("img/xy2uiimg/71_png.xy2uiimg.child_bg.png"));
                //属性按钮 ,天资按钮
                if(sd==1){
                    testChildJpanel.getTestChildCardJpanel().getCar().show(testChildJpanel.getTestChildCardJpanel(), "l1");
                    labAttr.setIcons(CutButtonImage.cuts("img/xy2uiimg/childattr_checked.png"));
                    labTalent.setIcons(CutButtonImage.cuts("img/xy2uiimg/childtalent_unchecked.png"));
                }else{
                    testChildJpanel.getTestChildCardJpanel().getCar().show(testChildJpanel.getTestChildCardJpanel(), "l2");
                    labAttr.setIcons(CutButtonImage.cuts("img/xy2uiimg/childattr_unchecked.png"));
                    labTalent.setIcons(CutButtonImage.cuts("img/xy2uiimg/childtalent_checked.png"));
                }
                labAttr.setBounds(303, 48, 75, 26);
                labTalent.setBounds(367, 48, 75, 26);
                testChildJpanel.getTestChildCardJpanel().getChildTalentJpanel().setIcon(new ImageIcon("img/xy2uiimg/121_png.xy2uiimg.tz_bg.png"));
                testChildJpanel.getTestChildCardJpanel().getChildAttributeJpanel().setIcon(new ImageIcon("img/xy2uiimg/99_png.xy2uiimg.png"));
                testChildJpanel.getTestChildCardJpanel().getChildAttributeJpanel().getBtnfollow().setIcons(CutButtonImage.cuts("inkImg/hongmu/6026.png"));
                testChildJpanel.getTestChildCardJpanel().getChildAttributeJpanel().getBtnfollow().setBounds(53, 181, 60, 26);
                testChildJpanel.getTestChildCardJpanel().getChildAttributeJpanel().getBtnStandby().setIcons(CutButtonImage.cuts("inkImg/hongmu/6026.png"));
                testChildJpanel.getTestChildCardJpanel().getChildAttributeJpanel().getBtnStandby().setBounds(130, 181, 60, 26);
                testChildJpanel.getTestChildCardJpanel().getChildAttributeJpanel().getBtnfollow().setColors(UIUtils.COLOR_BTNPUTONG1);
                testChildJpanel.getTestChildCardJpanel().getChildAttributeJpanel().getBtnStandby().setColors(UIUtils.COLOR_BTNPUTONG1);
                labchildclothes.setBounds(357, 295, 52, 50);
                labchildhat.setBounds(297, 295, 52, 50);
                labchildshoes.setBounds(477, 295, 52, 50);
                labchildarms.setBounds(417, 295, 52, 50);
                testChildJpanel.getTestChildCardJpanel().setBounds(293, 69, 240, 214);
                JLabel[] list= testChildJpanel.getLabListChild();
                for (int i = 0; i < list.length; i++) {
                    if(list[i].getIcon()!=null){
                        list[i].setBounds(30, 47 + i * 51, 39, 39);
                    }else{
                        list[i].setText("暂无");
                        list[i].setBounds(38, 47 + i * 51, 39, 39);
                    }
                }
            }

            ImageIcon tips = new ImageIcon("img/xy2uiimg/11_png.xy2uiimg.tips_副本.png");
            if(zhuJpanel!=null){
                labnotice.setIcon(tips);
                labnotice.setBounds(0, ScrenceUntil.Screen_y - 161, 70, 25);
                labworld.setIcon(tips);
                labworld.setBounds(0, ScrenceUntil.Screen_y - 134, 70, 25);
                labbangs.setIcon(tips);
                labbangs.setBounds(0, ScrenceUntil.Screen_y - 107, 70, 25);
                labgroups.setIcon(tips);
                labgroups.setBounds(0, ScrenceUntil.Screen_y - 80, 70, 25);
                labnow.setIcon(tips);
                labnow.setBounds(0, ScrenceUntil.Screen_y - 53, 70, 25);
                dangqian.setBounds(17, ScrenceUntil.Screen_y - 26, 51, 25);
                SendMes.setBounds(75, ScrenceUntil.Screen_y - 26, ScrenceUntil.SendMsg_x, 25);

                //聊天长框
                jLabelLeftMes.setIcon(new ImageIcon("img/xy2uiimg/聊天框0000_副本.png"));
                jLabelLeftMes.setBounds(0, ScrenceUntil.Screen_y - 27, 170, 25);
                //表情
                liao.setBounds(ScrenceUntil.Screen_x - 357, ScrenceUntil.Screen_y - 35, 22, 36);
                jLabelSendMes.setIcon(CutButtonImage.getImage("inkImg/hongmu/s258.png", ScrenceUntil.SendMsg_x, 25));
                jLabelSendMes.setBounds(170, ScrenceUntil.Screen_y - 27, ScrenceUntil.SendMsg_x + 10, 25);

                //向左
                lableft.setIcons(CutButtonImage.cuts("img/xy2uiimg/30_png.button.btn_8.png"));
                labbottom.setIcons(CutButtonImage.cuts("img/xy2uiimg/34_png.button.xy_vscroll$down.png"));
                labtop.setIcons(CutButtonImage.cuts("img/xy2uiimg/42_png.button.btn_1.png"));
                //星星
                labstar.setIcons(CutButtonImage.cuts("img/xy2uiimg/56_png.button.btn_11.png"));
                //加按钮
                labadd.setIcons(CutButtonImage.cuts("img/xy2uiimg/55_png.button.btn_12.png"));
                //减按钮
                labminus.setIcons(CutButtonImage.cuts("img/xy2uiimg/33_png.button.btn_6.png"));
                //小孩
                childBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/55_png.button.btn_15.png"));

                childBtn.setBounds(ScrenceUntil.Screen_x - 328, ScrenceUntil.Screen_y - 31, 29, 29);
                //背包
                knapsackBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/53_jpg.button.btn_pack.jpg"));
                knapsackBtn.setBounds(ScrenceUntil.Screen_x - 298, ScrenceUntil.Screen_y - 32, 29, 29);
                // 组队
                groupBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/33_jpg.button.btn_team.jpg"));
                groupBtn.setBounds(ScrenceUntil.Screen_x - 266, ScrenceUntil.Screen_y - 32, 29, 29);
                // 切磋
                pkBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/16_jpg.button.btn_attack.jpg"));
                pkBtn.setBounds(ScrenceUntil.Screen_x - 234, ScrenceUntil.Screen_y - 32, 29, 29);
                // 给予
                getBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/15_jpg.button.btn_give.jpg"));
                getBtn.setBounds(ScrenceUntil.Screen_x - 205, ScrenceUntil.Screen_y - 32, 29, 29);
                // 交易
                transactionBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/20_jpg.button.btn_business.jpg"));
                transactionBtn.setBounds(ScrenceUntil.Screen_x - 176, ScrenceUntil.Screen_y - 32, 29, 29);
                // 任务
                taskBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/7_jpg.button.btn_task.jpg"));
                taskBtn.setBounds(ScrenceUntil.Screen_x - 116, ScrenceUntil.Screen_y - 32, 29, 29);
                // 好友列表
                friendsBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/13_jpg.button.btn_friend.jpg"));
                friendsBtn.setBounds(ScrenceUntil.Screen_x - 87, ScrenceUntil.Screen_y - 32, 29, 29);
                // 帮派
                gangBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/19_jpg.button.btn_league.jpg"));
                gangBtn.setBounds(ScrenceUntil.Screen_x - 58, ScrenceUntil.Screen_y - 32, 29, 29);
                // 系统设置
                systemBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/18_jpg.button.btn_sys.jpg"));
                systemBtn.setBounds(ScrenceUntil.Screen_x - 29, ScrenceUntil.Screen_y - 32, 29, 29);
                // 宠物
                petBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/14_jpg.button.btn_pet.jpg"));
                petBtn.setBounds(ScrenceUntil.Screen_x - 147, ScrenceUntil.Screen_y - 32, 29, 29);

                //左下角一排的底图
                zhuJpanel.getLowerRightImgBack().setIcon(new ImageIcon("inkImg/hongmu/SS.png"));
                zhuJpanel.getLowerRightImgBack().setBounds(ScrenceUntil.Screen_x - 330, ScrenceUntil.Screen_y - 32, 331, 31);
                //人物头像框
                labrolehead.setIcon(new ImageIcon("inkImg/hongmu/S26.png"));
                labrolehead.setBounds(ScrenceUntil.Screen_x - 135, -1, 135, 50);
                labpetimg.setBounds(ScrenceUntil.Screen_x - 240, 1, 38, 38);
                labroleimg.setBounds(ScrenceUntil.Screen_x - 129, 5, 40, 40);
                petlehead=new JLabel();
                petlehead.setIcon(new ImageIcon("inkImg/hongmu/S30.png"));
                petlehead.setBounds(ScrenceUntil.Screen_x - 243, 0, 108, 41);
                ZhuFrame.getZhuJpanel().add(petlehead);
                //左上角边框背景
                labbackground.setIcon(new ImageIcon("inkImg/hongmu/S99.png"));
                labbackground.setBounds(0, 0, 185, 54);
                // 左上角小地图边框
                mapiconBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/查看地图.png"));
                Util.mapmodel.setZoom(CutButtonImage.cuts("img/xy2uiimg/icon_smallmap_border.png", 25, 25, false));
                TestsmallmapJframe.getTestsmallmapJframe().getTestsmallmapJpanel().getOffBtn().setIcons(CutButtonImage.cuts("inkImg/hongmu/s74.png"));
                Util.mapmodel.MiniMap(new ImageIcon("resource/smap/s" + ditubianma + ".png").getImage());
                //左上角小图标
                String ic="inkImg/hongmu/a3.png";
                // 排行榜
                RanklistBtn.setIcons(CutButtonImage.cuts(ic));
                // 伙伴按钮
                palBtn.setIcons(CutButtonImage.cuts(ic));
                // 新手引导
                GuideBtn.setIcons(CutButtonImage.cuts(ic));
                // 查询
                findBtn.setIcons(CutButtonImage.cuts(ic));
                // 竞技按钮
                arenaBtn.setIcons(CutButtonImage.cuts(ic));
                // 藏宝阁
                CBGBtn.setIcons(CutButtonImage.cuts(ic));
                // 试按钮
                protectBtn.setIcons(CutButtonImage.cuts(ic));
                // 活动
                TJBtn.setIcons(CutButtonImage.cuts(ic));
                // 当铺
                Dangpu.setIcons(CutButtonImage.cuts(ic));
                // 当铺取
                Dangqu.setIcons(CutButtonImage.cuts(ic));
                // 杂货商
                Zahuo.setIcons(CutButtonImage.cuts(ic));
                //医
                Zhiliao.setIcons(CutButtonImage.cuts(ic));
                // 双倍
                Shuang.setIcons(CutButtonImage.cuts(ic));
                //药
                yao.setIcons(CutButtonImage.cuts(ic));
                //鬼任务
                gui.setIcons(CutButtonImage.cuts(ic));
                //新手任务
                xin.setIcons(CutButtonImage.cuts(ic));
                //技
                jineng.setIcons(CutButtonImage.cuts(ic));
                //兑换
                dui.setIcons(CutButtonImage.cuts(ic));
                //小地图背景框
                labbackground.setIcon(new ImageIcon("inkImg/hongmu/S99.png"));
                labbackground.setBounds(0, 0, 185, 54);
                // 组队操作按钮
                btnOperation.setIcons(CutButtonImage.cuts("inkImg/hongmu/a7.png"));
                btnPlatform.setIcons(CutButtonImage.cuts("inkImg/hongmu/a7.png"));
                btnOperation.setBounds(ScrenceUntil.Screen_x - 290, ScrenceUntil.Screen_y - 67, 102, 17);
                btnPlatform.setBounds(ScrenceUntil.Screen_x - 290, ScrenceUntil.Screen_y - 50, 102, 17);
                //商城按钮
                ShopingMenu.setIcon(new ImageIcon("inkImg/hongmu/duobao.png"));
                ShopingMenu.setBounds(189, 0, 21, 37);
                //抽奖按钮
                DrawMenu.setIcon(new ImageIcon("inkImg/hongmu/choujiang.png"));
                DrawMenu.setBounds(211, 0, 21, 37);
//                ZhuFrame.getZhuJpanel().setMall(null);
//                ZhuFrame.getZhuJpanel().setDraw(null);
                //加群
                jiaqun.setIcon(new ImageIcon("inkImg/button/group.png"));
                jiaqun.setBounds(185, 34, 100, 35);
            }
            /**
             * 右侧聊天面板**********************************************************************
             */
            if(changeJpanel!=null){
                changeJpanel.setIcon(new ImageIcon("img/chat/12321.png"));
                msglableft.setIcons(CutButtonImage.cuts("img/xy2uiimg/30_png.button.btn_8.png"));
                msglableft.setBounds(2, ScrenceUntil.ChatFram_y/10*5-19, 20, 20);

                msglabbottom.setIcons(CutButtonImage.cuts("img/xy2uiimg/34_png.button.xy_vscroll$down.png"));
                msglabbottom.setBounds(21, ScrenceUntil.ChatFram_y/10*5-20, 20, 20);

                msglabtop.setIcons(CutButtonImage.cuts("img/xy2uiimg/42_png.button.btn_1.png"));
                msglabtop.setBounds(40, ScrenceUntil.ChatFram_y/10*5-20, 20, 20);

                msglableft2.setIcons(CutButtonImage.cuts("img/xy2uiimg/30_png.button.btn_8.png"));
                msglableft2.setBounds(2, ScrenceUntil.ChatFram_y-20, 20, 20);

                msglabbottom2.setIcons(CutButtonImage.cuts("img/xy2uiimg/34_png.button.xy_vscroll$down.png"));
                msglabbottom2.setBounds(21, ScrenceUntil.ChatFram_y-21, 20, 20);

                msglabtop2.setIcons(CutButtonImage.cuts("img/xy2uiimg/42_png.button.btn_1.png"));
                msglabtop2.setBounds(40, ScrenceUntil.ChatFram_y-21, 20, 20);

                clear.setIcons(CutButtonImage.cuts("img/xy2uiimg/39_png.button.btn_2.png"));
                clear.setBounds(59, ScrenceUntil.ChatFram_y/10*5-20, 20, 20);

                clear2.setIcons(CutButtonImage.cuts("img/xy2uiimg/39_png.button.btn_2.png"));
                clear2.setBounds(59, ScrenceUntil.ChatFram_y-21, 20, 20);
            }
        }
        ZhuFrame.getZhuJpanel().requestFocus();
    }


    public void init() {
        zhuJpanel = ZhuFrame.getZhuJpanel();
        changeJpanel=ZhuFrame.getChangeJpanel();
        testChildJpanel= TestChildJframe.getTestChildJframe().getTestChildJpanel();
        teststateJpanel= Teststatejframe.getTeststatejframe().getTeststateJpanel();
        testpackJapnel= TestpackJframe.getTestpackJframe().getJpac();
        setPasswordJpanel=SetPassJfram.getSetPassJframe().getSetPasswordJpanel();
        changePasswordJpanel=ChangePasswordJframe.getChangePasswordJframe().getChangePasswordJpanel();
        unLockJpanel=UnLockJframe.getUnLockJframe().getUnLockJpanel();
        jpanelStarCardMain= JframeStarCardMain.getJframeSummonEquipMain().getJpanelStarCardMain();
        jpanelCashRewardsMain= JframeCashRewardsMain.getJframeCashRewardsMain().getJpanelCashRewardsMain();
        factionMainJpanel=FactionMainJframe.getFactionMainJframe().getFactionMainJpanel();
        testfriendlistJapnel=TestfriendlistJframe.getTestfriendlistJframe().getJflist();
        testtaskJapnel=TesttaskJframe.getTesttaskJframe().getJtask();
        mountJPanel= MountJframe.getMountjframe().getMountjpanel();
        rankingListJpanel=RankingListJframe.getRankingListJframe().getRankingListJpanel();
        wingMainPanel= WingMainFrame.getWingMainFrame().getWingMainPanel();
        roleResistanceJpanel=RoleResistanceJframe.getResistancejframe().getResistancejpanel();
        testPetJpanel=TestPetJframe.getTestPetJframe().getTestPetJpanel();
        lingbaoJpanel=LingbaoJframe.getLingbaoJframe().getLingbaoJpanel();
        //种族转换界面
        raceChangeMainJpanel=RaceChangeMainJframe.getRaceChangeMainJframe().getRaceChangeMainJpanel();
        //形象装扮面板
        imageDressJpanel=ImageDressJframe.getImageDressJframe().getDressJpanel();
        //称谓面板
        change_titleJpanel=Change_titleJframe.getChange_titlejframe().getChange_titlejpanel();
        //帮派
        btnMenuPandect=factionMainJpanel.getBtnMenuPandect();
        btnMenuMember=factionMainJpanel.getBtnMenuMember();
        btnMenuWar=factionMainJpanel.getBtnMenuWar();
        factionCardJpanel=factionMainJpanel.getFactionCardJpanel();
        factionPandectJpanel=factionCardJpanel.getFactionPandectJpanel();
        factionMemberJpanel=factionCardJpanel.getFactionMemberJpanel();
        factionWarJpanel=factionCardJpanel.getFactionWarJpanel();
        //星录兑换
        goodsLabs=jpanelCashRewardsMain.getGoodsLabs();
        //星录
        cardBackImg=jpanelStarCardMain.getCardBackImg();
        deleteBtn=jpanelStarCardMain.getDeleteBtn();
        StarArrayLab=jpanelStarCardMain.getStarArrayLab();
        nameLvlLab=jpanelStarCardMain.getNameLvlLab();
        fiveElementsLab=jpanelStarCardMain.getFiveElementsLab();
        powerLab=jpanelStarCardMain.getPowerLab();
        transferBtn=jpanelStarCardMain.getTransferBtn();
        starCardLab=jpanelStarCardMain.getStarCardLab();
        materialsLab=jpanelStarCardMain.getMaterialsLab();
        supplementBtn=jpanelStarCardMain.getSupplementBtn();
        fetchBtn=jpanelStarCardMain.getFetchBtn();
        exchangeBtn=jpanelStarCardMain.getExchangeBtn();
        soulBackBtn=jpanelStarCardMain.getSoulBackBtn();
        joinBtn=jpanelStarCardMain.getJoinBtn();
        caozuoBtn=jpanelStarCardMain.getCaozuoBtn();
        redoBtn=jpanelStarCardMain.getRedoBtn();
        upgradeBtn=jpanelStarCardMain.getUpgradeBtn();
        lianStarBtn=jpanelStarCardMain.getLianStarBtn();
        cultivateBtn=jpanelStarCardMain.getCultivateBtn();
        recastMenuBtn=jpanelStarCardMain.getRecastMenuBtn();
        attributeMenuBtn=jpanelStarCardMain.getAttributeMenuBtn();
        starArrayBackImg=jpanelStarCardMain.getStarArrayBackImg();
        starArryImg=jpanelStarCardMain.getStarArryImg();
        lockBtn=jpanelStarCardMain.getLockBtn();
        unlockBtn=jpanelStarCardMain.getUnlockBtn();
        cardImg=jpanelStarCardMain.getCardImg();
        starCardImg=jpanelStarCardMain.getStarCardImg();
        materialsImgs=jpanelStarCardMain.getMaterialsImgs();
        radioOneImg=jpanelStarCardMain.getRadioOneImg();
        radioTwoImg=jpanelStarCardMain.getRadioTwoImg();
        consumeOneLab=jpanelStarCardMain.getConsumeOneLab();
        consumeTwoLab=jpanelStarCardMain.getConsumeTwoLab();
        //背包面板
        choseGoodsJLabel=testpackJapnel.getChoseGoodsJLabel();
        GoodsListLabel=testpackJapnel.getGoodsListLabel();
        btnchangepwd=testpackJapnel.getBtnchangepwd();
        btnunlock=testpackJapnel.getBtnunlock();
        btnlock=testpackJapnel.getBtnlock();
        btngoodlock=testpackJapnel.getBtngoodlock();
        btngoodunlock=testpackJapnel.getBtngoodunlock();
        clearAll=testpackJapnel.getClearAll();
        orderflag=testpackJapnel.getOrderflag();
        shou=testpackJapnel.getShou();
        xingpan=testpackJapnel.getXingpan();
        btnrights=testpackJapnel.getBtnrights();
        labGemIntensify=testpackJapnel.getLabGemIntensify();

        //人物属性面板
        nameBtn=teststateJpanel.getNameBtn();
        transformationBtn=teststateJpanel.getTransformationBtn();
        attributeBtn=teststateJpanel.getAttributeBtn();
        labappellationBtn=teststateJpanel.getLabappellationBtn();
        idBtn=teststateJpanel.getIdBtn();
        btnXxzb=teststateJpanel.getBtnXxzb();
        btnmount=teststateJpanel.getBtnmount();
        wingBtn=teststateJpanel.getWingBtn();
        btnsure=teststateJpanel.getBtnsure();
        btnroleresistance=teststateJpanel.getBtnroleresistance();
        btndskills=teststateJpanel.getBtndskills();
        btnstall=teststateJpanel.getBtnstall();
        btnset=teststateJpanel.getBtnset();
        btnSevenTwo=teststateJpanel.getBtnSevenTwo();
        dians=teststateJpanel.getDians();
        //小孩
        offBtn=testChildJpanel.getOffBtn();
        labAttr=testChildJpanel.getLabAttr();
        labTalent=testChildJpanel.getLabTalent();
        labchildhat=testChildJpanel.getLabchildhat();
        labchildclothes=testChildJpanel.getLabchildclothes();
        labchildarms=testChildJpanel.getLabchildarms();
        labchildshoes=testChildJpanel.getLabchildshoes();
        //右侧聊天面板
        msglableft = changeJpanel.getLableft();
        msglabbottom = changeJpanel.getLabbottom();
        msglabtop = changeJpanel.getLabtop();
        msglableft2 = changeJpanel.getLableft2();
        msglabbottom2 = changeJpanel.getLabbottom2();
        msglabtop2 = changeJpanel.getLabtop2();
        clear = changeJpanel.getClear();
        clear2 = changeJpanel.getClear2();
        msglabtop2 = changeJpanel.getLabtop2();

        //主面板
        groupBtn = zhuJpanel.getGroupBtn();
        SendMes = zhuJpanel.getSendMes();
        petlehead = zhuJpanel.getPetlehead();
        teamHeads = zhuJpanel.getTeamHeads();
        teamOperations = zhuJpanel.getTeamOperations();
        btnOperation = zhuJpanel.getBtnOperation();
        btnPlatform = zhuJpanel.getBtnPlatform();
        fashu = zhuJpanel.getFashu();
        zhaohui = zhuJpanel.getZhaohui();
        rechargeBtn = zhuJpanel.getRechargeBtn();
        showVipBtn = zhuJpanel.getShowVipBtn();
        chongjiBtn = zhuJpanel.getChongjiBtn();
        continuousBtn = zhuJpanel.getContinuousBtn();
        oddsBtn = zhuJpanel.getOddsBtn();
        buzhua = zhuJpanel.getBuzhua();
        taopao = zhuJpanel.getTaopao();
        baohu = zhuJpanel.getBaohu();
        zhaohuan = zhuJpanel.getZhaohuan();
        fangyu = zhuJpanel.getFangyu();
        daoju = zhuJpanel.getDaoju();
        ShopingMenu = zhuJpanel.getShopingMenu();
        zidong = zhuJpanel.getZidong();
        DrawMenu = zhuJpanel.getDrawMenu();
        pkBtn = zhuJpanel.getPkBtn();
        getBtn = zhuJpanel.getGetBtn();
        transactionBtn = zhuJpanel.getTransactionBtn();
        labnotice=zhuJpanel.getLabnotice();
        labworld=zhuJpanel.getLabworld();
        labbangs=zhuJpanel.getLabbangs();
        labgroups=zhuJpanel.getLabgroups();
        labnow=zhuJpanel.getLabnow();
        dangqian=zhuJpanel.getDangqian();
        jLabelLeftMes=zhuJpanel.getjLabelLeftMes();
        jLabelSendMes=zhuJpanel.getjLabelSendMes();
        lableft=zhuJpanel.getLableft();
        labbottom=zhuJpanel.getLabbottom();
        labtop=zhuJpanel.getLabtop();
        labstar=zhuJpanel.getLabstar();
        labadd=zhuJpanel.getLabadd();
        labminus=zhuJpanel.getLabminus();
        labbackground=zhuJpanel.getLabbackground();
        labsounds=zhuJpanel.getLabsounds();
        labrolehead=zhuJpanel.getLabrolehead();
        labpetimg=zhuJpanel.getLabpetimg();
        labroleimg=zhuJpanel.getLabroleimg();
        jiaqun=zhuJpanel.getJiaqun();
        knapsackBtn=zhuJpanel.getKnapsackBtn();
        childBtn=zhuJpanel.getChildBtn();
        petBtn=zhuJpanel.getPetBtn();
        taskBtn=zhuJpanel.getTaskBtn();
        friendsBtn=zhuJpanel.getFriendsBtn();
        gangBtn=zhuJpanel.getGangBtn();
        systemBtn=zhuJpanel.getSystemBtn();
        mapiconBtn=zhuJpanel.getMapiconBtn();
        CBGBtn=zhuJpanel.getCBGBtn();
        RanklistBtn=zhuJpanel.getRanklistBtn();
        GuideBtn=zhuJpanel.getGuideBtn();
        TJBtn=zhuJpanel.getTJBtn();
        huo=zhuJpanel.getHuo();
        Dangpu=zhuJpanel.getDangpu();
        Heixin=zhuJpanel.getHeixin();
        Zahuo=zhuJpanel.getZahuo();
        Dangqu=zhuJpanel.getDangqu();
        Shuang=zhuJpanel.getShuang();
        yao=zhuJpanel.getYao();
        jineng=zhuJpanel.getJineng();
        Zhiliao=zhuJpanel.getZhiliao();
        liao=zhuJpanel.getLiao();
        gui=zhuJpanel.getGui();
        xin=zhuJpanel.getXin();
        qun=zhuJpanel.getQun();
        complainBtn=zhuJpanel.getComplainBtn();
        protectBtn=zhuJpanel.getProtectBtn();
        palBtn=zhuJpanel.getPalBtn();
        findBtn=zhuJpanel.getFindBtn();
        arenaBtn=zhuJpanel.getArenaBtn();
        dui=zhuJpanel.getDui();
        lowerRightImgBack=zhuJpanel.getLowerRightImgBack();

    }
}
