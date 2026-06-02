package org.come.Jpanel;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.tool.Document.RichDocument;
import com.tool.PanelDisplay.PetPanelShow;
import com.tool.PanelDisplay.RolePanelShow;
import com.tool.btn.*;
import com.tool.image.ImageMixDeal;
import com.tool.imagemonitor.FightingMonitor;
import com.tool.role.RoleData;
import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.UIUtils;
import come.tool.Fighting.FightingMixDeal;
import come.tool.handle.HandleState;
import org.cbg.frame.TrslationMainJframe;
import org.come.Frame.*;
import org.come.bean.*;
import org.come.consume.ConsumeTipJframe;
import org.come.control.ActiveTimeControl;
import org.come.control.TestMain;
import org.come.entity.Goodstable;
import org.come.entity.Mount;
import org.come.entity.RoleSummoning;
import org.come.entity.TeamRole;
import org.come.feixingqi.Feixing;
import org.come.gltools.HuanPiConfig;
import org.come.kuaijiejian.HotKeyMouseListen;
import org.come.model.Eshop;
import org.come.model.Lingbao;
import org.come.model.Shop;
import org.come.mouslisten.*;
import org.come.until.*;
import org.come.view.TaskGuideView;
import org.lottery.frame.LotteryMainFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.math.BigDecimal;
import java.net.URI;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;

public  class ZhuJpanel extends JPanel {
    public JLabel rolehp, rolemp, roleexe, bbhp, bbmp, bbexe;
    public static JLabel MapName, xAndY;// 存放地图名称
    public static JLabel Timemiao;//时间显示实例
    public JLabel dangqian, labnow, labgroups, labbangs, labworld, labnotice;// 输入消息提示文字
    /** 右下角边框 */
    public JLabel lowerRightImgBack;
    /** HGC-2019-12-04 end */
    public JTextField SendMes;// 输出文字
    public JLabel jLabelLeftMes, jLabelSendMes;// 放置文本输入框的图片
    public static SmallIconBtn lableft,// 向左图标
            labbottom,// 向下图标
            labtop,// 向上图标
            labstar,// 星星图标
            labadd,// 加号图标
            labminus;// 减号图标
    public static JLabel labbackground,// 左上角边框背景
            labsounds, labsounds2, labsounds3, labsounds4,// 从左向右的四个小图标
    // labpethead,// 宠物头像框
    labrolehead,petlehead,// 人物头像框
            labpetimg,// 放置宠物头像
            labroleimg,// 放置人物头像
            jiaqun;
    public static FormsOnOffBtn knapsackBtn,// 背包图标
            childBtn,// 小孩图标
            petBtn,// 宠物图标
            zuoqiBtn,// 坐骑
            feixingBtn,
            taskBtn,// 任务图标
            friendsBtn,// 好友列表图标
            gangBtn,// 帮派图标
            systemBtn,// 系统图标
            mapiconBtn,// 地图
            mapiconBtn1,// 地图
            CBGBtn,// 藏宝阁
            RanklistBtn,// 排行榜
            GuideBtn,// 引导
            TJBtn,// 推荐活动
            huo,// 推荐活动
            Dangpu,// 当铺
            Heixin,// 黑心商人
            Zahuo,// 杂货店
            Dangqu,// 当铺取
            Shuang,//双
            yao,//药
            jineng,//技
            Zhiliao,
            liao,//表情
            gui,//钟馗小鬼任务
            xin,//新手任务
            dui,//兑换
            qun,//qun
            complainBtn,// 问题反馈按钮
            protectBtn,// 手机密保按钮
            palBtn, // 伙伴按钮
            findBtn,// 查询掉落
            arenaBtn, // 竞技按钮
            systemBtn1,//系统设置
            outgame,//退出游戏
            onlineServer,//在线客服
            qiandao,//签到
            ladderPanelBtn,//天梯
            zdlh,//自动炼化
            consume// 记录战斗消耗
     ;
    //战斗中禁止按钮
    public static JLabel meng;
    public static JLabel meng1;
    public static JLabel meng2;
    public static JLabel meng3;
    public static JLabel meng4;
    public static MouseStyleBtn groupBtn,// 组队图标
            pkBtn,// 挑战图标
            getBtn,// 给予图标
            transactionBtn;// 交易图标
    public static List<Mount> listMount = new ArrayList<>(); // 用来存放自己的坐骑集合
    private  static  List<Feixing> ListFeixing=new ArrayList<>();// 用来存放自己的飞行器集合
    public static Goodstable goodstableAl;// 用来存放放到炼妖表格的物品信息
    public static int UseGoodsType; // 用来判断是 0: 直接打开物品栏 1: 召唤兽物品栏 2: 坐骑物品栏 3.飞行器物品
    public static Goodstable Nedangoods; // 用来储存当前选中的内丹物品
    public RolePanelShow choseRoleStateMouslisten; // 人物状态监听
    public PetPanelShow chosePetMouslisten; // 召唤状态监听
    // 消息发送范围监听
    public ChoseDangQianMounslisten choseDangQianMounslisten;
    public ChoseNowMouslisten choseNowMouslisten; // 当前
    public ChoseGroupsMouslisten choseGroupsMouslisten; // 队伍
    public ChoseBangsMouslisten choseBangsMouslisten; // 帮派
    public ChoseWorldMouslisten choseWorldMouslisten; // 世界
    public ChoseNoticeMouslisten choseNoticeMouslisten; // 傳音
    public JLabel ShopingMenu,// 商城按钮
            DrawMenu; // 抽奖
    public int TeamState = 0;// 用于判断出现的是队伍信息窗口（0）还是组队申请窗口（1）
    // 战斗按钮
    public FightingBtn zidong;// 自动按钮
    public FightingBtn fashu;// 法术
    public FightingBtn daoju;// 道具按钮
    public FightingBtn fangyu;// 防御按钮
    public FightingBtn baohu;// 保护按钮
    public FightingBtn zhaohuan;// 召唤按钮
    public FightingBtn zhaohui;// 召回按钮
    public FightingBtn buzhua;// 捕抓按钮
    public FightingBtn taopao;// 逃跑按钮
    //战斗认输
    public FightingBtn renshu;// 认输按钮

    public VipShopBtn rechargeBtn, oddsBtn, showVipBtn,chongjiBtn, continuousBtn,vipShopBtn,qiehuan,shixiaoBtn;
    public VipShopBtn caidan;//快捷键
    public List<VipShopBtn> btnListVicon;//活动按钮
    public TaskGuideView taskGuideView;
    /**
     * 字段名:btnOperation 组队操作<br>
     * 字段名:btnPlatform 组队平台<br>
     *
     */
    private TeamPanelBtn btnOperation, btnPlatform;
    private JLabel[] teamHeads;// 组队头像
    private TeamPanelBtn[] teamOperations;// 组队操作
//    private AircraftBtn btnzuoqi;
//    private AircraftBtn btnfeixingqi;
    public ZhuJpanel() {

        fightingbtn();
        // 实例化
        // TODO Auto-generated constructor stub
        this.setPreferredSize(new Dimension(ScrenceUntil.Screen_x, ScrenceUntil.Screen_y));
        this.setLayout(null);
        ImageIcon tips = new ImageIcon("inkImg/background/S33.png");
        labnotice = new JLabel();// 传音（公告）
        labnotice.setIcon(tips);
        labnotice.setBounds(10, ScrenceUntil.Screen_y - 161, 51, 25);
        labnotice.setForeground(Color.WHITE);
        labnotice.setText("传音");
        labnotice.setHorizontalTextPosition(SwingConstants.CENTER);
        labnotice.setFont(UIUtils.TEXT_FONT);
        choseNoticeMouslisten = new ChoseNoticeMouslisten(this);
        labnotice.addMouseListener(choseNoticeMouslisten);
        labnotice.setVisible(false);
        labworld = new JLabel();// 世界
        labworld.setIcon(tips);
        labworld.setBounds(10, ScrenceUntil.Screen_y - 134, 51, 25);
        labworld.setForeground(Color.WHITE);
        labworld.setText("世界");
        labworld.setHorizontalTextPosition(SwingConstants.CENTER);
        labworld.setFont(UIUtils.TEXT_FONT);
        choseWorldMouslisten = new ChoseWorldMouslisten(this);
        labworld.addMouseListener(choseWorldMouslisten);
        labworld.setVisible(false);

        labbangs = new JLabel();// 帮派
        labbangs.setIcon(tips);
        labbangs.setBounds(10, ScrenceUntil.Screen_y - 107, 51, 25);
        labbangs.setForeground(Color.WHITE);
        labbangs.setText("帮派");
        labbangs.setHorizontalTextPosition(SwingConstants.CENTER);
        labbangs.setFont(UIUtils.TEXT_FONT);
        choseBangsMouslisten = new ChoseBangsMouslisten(this);
        labbangs.addMouseListener(choseBangsMouslisten);
        labbangs.setVisible(false);

        labgroups = new JLabel();// 队伍
        labgroups.setIcon(tips);
        labgroups.setBounds(10, ScrenceUntil.Screen_y - 80, 51, 25);
        labgroups.setForeground(Color.WHITE);
        labgroups.setText("队伍");
        labgroups.setHorizontalTextPosition(SwingConstants.CENTER);
        labgroups.setFont(UIUtils.TEXT_FONT);
        choseGroupsMouslisten = new ChoseGroupsMouslisten(this);
        labgroups.addMouseListener(choseGroupsMouslisten);
        labgroups.setVisible(false);
        labnow = new JLabel();// 当前
        labnow.setIcon(tips);
        labnow.setBounds(10, ScrenceUntil.Screen_y - 53, 51, 25);
        labnow.setForeground(Color.WHITE);
        labnow.setText("当前");
        labnow.setHorizontalTextPosition(SwingConstants.CENTER);
        labnow.setFont(UIUtils.TEXT_FONT);
        choseNowMouslisten = new ChoseNowMouslisten(this);
        labnow.addMouseListener(choseNowMouslisten);
        labnow.setVisible(false);
        dangqian = new JLabel();// 当前
        // dangqian.setIcon(tips);
        dangqian.setBounds(10, ScrenceUntil.Screen_y - 26, 51, 25);
        dangqian.setForeground(Color.WHITE);
        dangqian.setText("当前");
        dangqian.setVerticalTextPosition(SwingConstants.CENTER);
        dangqian.setHorizontalTextPosition(SwingConstants.CENTER);
        dangqian.setFont(UIUtils.TEXT_HYK16);
        choseDangQianMounslisten = new ChoseDangQianMounslisten(this);
        dangqian.addMouseListener(choseDangQianMounslisten);
        SendMes = new JTextField(40);// 输入框
        SendMes.setBounds(75, ScrenceUntil.Screen_y - 26, ScrenceUntil.SendMsg_x, 25);
        SendMes.setForeground(Color.white);
        SendMes.setBackground(UIUtils.Color_BACK);
        SendMes.setBorder(BorderFactory.createEmptyBorder());
        SendMes.setCaretColor(Color.WHITE);
        SendMes.setFont(UIUtils.TEXT_MSG);
        SendMes.setDocument(new RichDocument());
        // SendMes.setDocument(new NumberDocument(SendMes));

        // SendMes.requestFocus();
        SendMes.setFocusable(true);
        this.add(SendMes);
        // 为面板添加键盘监听
        this.setVisible(true);
        this.setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        jLabelLeftMes = new JLabel();
        jLabelLeftMes.setIcon(new ImageIcon("inkImg/background/S32.png"));
        jLabelLeftMes.setBounds(0, ScrenceUntil.Screen_y - 42, 160, 42);

        this.add(dangqian);
        this.add(labnow);
        this.add(labgroups);
        this.add(labbangs);
        this.add(labworld);
        this.add(labnotice);
        this.add(jLabelLeftMes);
        //表情 313611232
        liao = new FormsOnOffBtn("inkImg/hongmu/biaoqing.png", 1,  52);
        this.add(liao);
        //向左313611232
        lableft = new SmallIconBtn("inkImg/button/B44.png", 1, 4, "向左", null);
        this.add(lableft);
        labbottom = new SmallIconBtn("inkImg/button/B43.png", 1, 1, "向下11", null);
        this.add(labbottom);
        labtop = new SmallIconBtn("inkImg/button/B42.png", 1, 0, "向上11", null);
        this.add(labtop);
        // 星星
        labstar = new SmallIconBtn("inkImg/button/B41.png", 1, 7, "星星", this);
        this.add(labstar);
        // 加按钮
        labadd = new SmallIconBtn("inkImg/button/B35.png", 1, 5, "加号", this);
        this.add(labadd);
        // 减按钮
        labminus = new SmallIconBtn("inkImg/button/B36.png", 1, 6, "减号", this);
        this.add(labminus);

        jLabelSendMes = new JLabel();
        jLabelSendMes.setIcon(CutButtonImage.getImage("inkImg/background/S31.png", ScrenceUntil.SendMsg_x + 10, -1));
        jLabelSendMes.setBounds(70, ScrenceUntil.Screen_y - 42, ScrenceUntil.SendMsg_x + 10, 42);
        this.add(jLabelSendMes);

        // 小孩
        childBtn = new FormsOnOffBtn("inkImg/button/B46.png", 1, 1);
        childBtn.setBounds(ScrenceUntil.Screen_x - 319, ScrenceUntil.Screen_y - 30, 25, 25);
        childBtn.addMouseListener(new ZDCYMouslisten(10));
        this.add(childBtn);
//战斗中禁止按钮
        meng=new JLabel();
        this.add(meng);
        meng1=new JLabel();
        this.add(meng1);
        meng2=new JLabel();
        this.add(meng2);
        meng3=new JLabel();
        this.add(meng3);
        meng4=new JLabel();
        this.add(meng4);
        // 背包
        knapsackBtn = new FormsOnOffBtn("inkImg/button/B54.png", 1, 2);
        knapsackBtn.setBounds(ScrenceUntil.Screen_x - 290, ScrenceUntil.Screen_y - 30, 25, 25);
        knapsackBtn.addMouseListener(new ZDCYMouslisten(11));
        this.add(knapsackBtn);
        // 组队
        groupBtn = new MouseStyleBtn("inkImg/button/B56.png", 1, "组队");
        groupBtn.setBounds(ScrenceUntil.Screen_x - 261, ScrenceUntil.Screen_y - 30, 25, 25);
        groupBtn.addMouseListener(new ZDCYMouslisten(12));
        this.add(groupBtn);
        // pk
        pkBtn = new MouseStyleBtn("inkImg/button/B48.png", 1, "切磋");
        pkBtn.setBounds(ScrenceUntil.Screen_x - 232, ScrenceUntil.Screen_y - 30, 25, 25);
        pkBtn.addMouseListener(new ZDCYMouslisten(13));
        this.add(pkBtn);
        // 给予
        getBtn = new MouseStyleBtn("inkImg/button/B47.png", 1, "给予");
        getBtn.setBounds(ScrenceUntil.Screen_x - 203, ScrenceUntil.Screen_y - 30, 25, 25);
        getBtn.addMouseListener(new ZDCYMouslisten(14));
        this.add(getBtn);
        // 交易
        transactionBtn = new MouseStyleBtn("inkImg/button/B52.png", 1, "交易");
        transactionBtn.setBounds(ScrenceUntil.Screen_x - 174, ScrenceUntil.Screen_y - 30, 25, 25);
        transactionBtn.addMouseListener(new ZDCYMouslisten(15));
        this.add(transactionBtn);
        // 任务
        taskBtn = new FormsOnOffBtn("inkImg/button/B53.png", 1, 3);
        taskBtn.setBounds(ScrenceUntil.Screen_x - 116, ScrenceUntil.Screen_y - 30, 25, 25);
        taskBtn.addMouseListener(new ZDCYMouslisten(17));
        this.add(taskBtn);
        // 好友列表
        friendsBtn = new FormsOnOffBtn("inkImg/button/B49.png", 1, 4);
        friendsBtn.setBounds(ScrenceUntil.Screen_x - 87, ScrenceUntil.Screen_y - 30, 25, 25);
        friendsBtn.addMouseListener(new ZDCYMouslisten(18));
        this.add(friendsBtn);
        // 帮派
        gangBtn = new FormsOnOffBtn("inkImg/button/B45.png", 1, 48);
        gangBtn.setBounds(ScrenceUntil.Screen_x - 58, ScrenceUntil.Screen_y - 30, 25, 25);
        gangBtn.addMouseListener(new ZDCYMouslisten(19));
        this.add(gangBtn);
        //系统设置模块========
        // 系统设置
        systemBtn = new FormsOnOffBtn("inkImg/button/B55.png", 1, 107);
        systemBtn.setBounds(ScrenceUntil.Screen_x - 26, ScrenceUntil.Screen_y - 26, 25, 25);
        systemBtn.addMouseListener(new ZDCYMouslisten(20));
        this.add(systemBtn);
        //退出游戏
        outgame=new FormsOnOffBtn("inkImg/button/ss505.png", 1,UIUtils.COLOR_BTNTEXT, "退出游戏",108);
        outgame.setBounds(ScrenceUntil.Screen_x+32, ScrenceUntil.Screen_y-51 , 117, 24);
        outgame.setVisible(false);
        this.add(outgame);
        //展开的系统设置
        systemBtn1=new FormsOnOffBtn("inkImg/button/ss505.png", 1,UIUtils.COLOR_BTNTEXT, "系统设置",50);
        systemBtn1.setBounds(ScrenceUntil.Screen_x+32, ScrenceUntil.Screen_y-75 , 117, 24);
        systemBtn1.setVisible(false);
        this.add(systemBtn1);
        //在线客服
        onlineServer=new FormsOnOffBtn("inkImg/button/ss505.png", 1,UIUtils.COLOR_BTNTEXT, "在线客服",109);
        onlineServer.setBounds(ScrenceUntil.Screen_x+32, ScrenceUntil.Screen_y-99 , 117, 24);
        onlineServer.setVisible(false);
        this.add(onlineServer);
        // 藏宝阁
        CBGBtn = new FormsOnOffBtn("inkImg/button/ss505.png", 1, UIUtils.COLOR_BTNTEXT, " 藏宝阁 ", 78);
        CBGBtn.setBounds(103, 34, 117, 24);
        CBGBtn.setVisible(false);
        this.add(CBGBtn);
        //新物品兑换
        dui = new FormsOnOffBtn("inkImg/button/ss505.png", 1, UIUtils.COLOR_BTNTEXT, "兑换物品", 90);
        dui.setBounds(5, 56, 117, 24);
        dui.setVisible(false);
        this.add(dui);
        //在线签到
        qiandao = new FormsOnOffBtn("inkImg/button/ss505.png", 1, UIUtils.COLOR_BTNTEXT, "在线签到", 79);
        qiandao.setBounds(5, 56, 117, 24);
        qiandao.setVisible(false);
        this.add(qiandao);
        //天梯
        ladderPanelBtn = new FormsOnOffBtn("inkImg/button/ss505.png", 1, UIUtils.COLOR_BTNTEXT, " 天梯赛 ", 6);
        ladderPanelBtn.setBounds(5, 34, 117, 24);
        ladderPanelBtn.setVisible(false);
        this.add(ladderPanelBtn);
        zdlh = new FormsOnOffBtn("inkImg/button/ss505.png", 1, UIUtils.COLOR_BTNTEXT, "自动炼化", 691);
        zdlh.setBounds(5, 56, 117, 24);
        zdlh.setVisible(false);
        this.add(zdlh);
        // 宠物
        petBtn = new FormsOnOffBtn("inkImg/button/B58.png", 1, 106);
        petBtn.setBounds(ScrenceUntil.Screen_x - 145, ScrenceUntil.Screen_y - 30, 25, 25);
        petBtn.addMouseListener(new ZDCYMouslisten(16));
        this.add(petBtn);

        lowerRightImgBack = new JLabel();
        lowerRightImgBack.setIcon(new ImageIcon("inkImg/background/S25.png"));
        lowerRightImgBack.setBounds(ScrenceUntil.Screen_x - 338, ScrenceUntil.Screen_y - 38, 338, 38);
        this.add(lowerRightImgBack);
        // 放置宠物头像
        labpetimg = new JLabel();
        labpetimg.setBounds(ScrenceUntil.Screen_x - 302, 2, 38, 38);
        chosePetMouslisten = new PetPanelShow();
        labpetimg.addMouseListener(chosePetMouslisten);
        this.add(labpetimg);
        // // 宠物头像框
        // labpethead = new JLabel();
        // labpethead.setIcon(new
        // ImageIcon("img/xy2uiimg/26_png.xy2uiimg.shead.png"));
        // labpethead.setBounds(ScrenceUntil.Screen_x - 304, 0, 40, 40);
        // chosePetMouslisten = new PetPanelShow();
        // labpethead.addMouseListener(chosePetMouslisten);
        // this.add(labpethead);
        // 放置人物头像
        labroleimg = new JLabel();
        labroleimg.setBounds(ScrenceUntil.Screen_x - 162, 2, 40, 40);
        choseRoleStateMouslisten = new RolePanelShow();
        labroleimg.addMouseListener(choseRoleStateMouslisten);
        // 设置游戏面板人物头像
        labroleimg.setIcon(CutButtonImage.getImage("img/head/s" + ImageMixDeal.userimg.getRoleShow().getSpecies_id()
                + ".png", 40, 40));
        this.add(labroleimg);


        // Image img = new
        // ImageIcon("img/xy2uiimg/27_png.xy2uiimg.empty.png").getImage();
        // Image bbima = img.getScaledInstance(62, 15, Image.SCALE_DEFAULT);
        // ImageIcon bbIcon = new ImageIcon(bbima);
        bbexe = new JLabel();
        // bbexe.setIcon(bbIcon);
        bbexe.addMouseListener(new ZDCYMouslisten(4));
        this.add(bbexe);
        bbhp = new JLabel();
        // bbhp.setIcon(bbIcon);
        bbhp.addMouseListener(new ZDCYMouslisten(2));
        this.add(bbhp);
        bbmp = new JLabel();
        // bbmp.setIcon(bbIcon);
        bbmp.addMouseListener(new ZDCYMouslisten(3));
        this.add(bbmp);
        // ImageIcon icon2 = new
        // ImageIcon("img/xy2uiimg/7_png.xy2uiimg.headbg.png");
        // Image bbimg = icon2.getImage().getScaledInstance(70, 40,
        // Image.SCALE_DEFAULT);
        // bbframe = new JLabel();
        // bbframe.setBounds(ScrenceUntil.Screen_x - 263, 0, 70, 40);
        // bbframe.setIcon(new ImageIcon(bbimg));
        // this.add(bbframe);
        // Image roleima = img.getScaledInstance(120, 15, Image.SCALE_DEFAULT);
        // ImageIcon roleIcon = new ImageIcon(roleima);
        roleexe = new JLabel();
        // roleexe.setIcon(roleIcon);
        roleexe.setBounds(ScrenceUntil.Screen_x - 116, 2, 78, 10);
        roleexe.addMouseListener(new ZDCYMouslisten(5));
        this.add(roleexe);
        rolehp = new JLabel();
        rolehp.addMouseListener(new ZDCYMouslisten(0));
        // rolehp.setIcon(roleIcon);
        rolehp.setBounds(ScrenceUntil.Screen_x - 116, 16, 78, 10);
        this.add(rolehp);
        rolemp = new JLabel();
        rolemp.addMouseListener(new ZDCYMouslisten(1));
        // rolemp.setIcon(roleIcon);
        rolemp.setBounds(ScrenceUntil.Screen_x - 116, 30, 78, 10);
        this.add(rolemp);
        // Image roleimg = icon2.getImage().getScaledInstance(80, 44,
        // Image.SCALE_DEFAULT);
        // roleframe = new JLabel();
        // roleframe.setBounds(ScrenceUntil.Screen_x - 120, 0, 80, 44);
        // roleframe.setIcon(new ImageIcon(roleimg));
        // this.add(roleframe);
        //宠物头像框
        petlehead = new JLabel();
        petlehead.setIcon(new ImageIcon(new ImageIcon("inkImg/background/S26-1.png").getImage().getScaledInstance(110, 42, 1)));
        petlehead.setBounds(ScrenceUntil.Screen_x - 100, 0, 108, 41);
        this.add(petlehead);
        // 人物头像框
        labrolehead = new JLabel();
        labrolehead.setIcon(new ImageIcon("inkImg/background/S26-1.png"));
        labrolehead.setBounds(ScrenceUntil.Screen_x - 242, 0, 242, 52);
        this.add(labrolehead);
        // 实例化地图名称和坐标
        MapName = new JLabel();
        MapName.setBounds(15, 5, 80, 20);
        MapName.setForeground(Color.yellow);
        this.add(MapName);
        xAndY = new JLabel();
        xAndY.setBounds(100, 5, 80, 20);
        xAndY.setForeground(Color.yellow);
        this.add(xAndY);

        Color backgroundColor = new Color(0, 0, 0);
        setBackground(backgroundColor);
        // 设置商城按钮
        ShopingMenu = new JLabel();
        ShopingMenu.setBounds(185, 5, 35, 35);
        // 打开商城
        ShopingMenu.addMouseListener(new OnlineShopingOpenShopMouslisten());
        this.add(ShopingMenu);
        // 设置抽奖按钮
        DrawMenu = new JLabel();
        DrawMenu.setBounds(185 + 40, 5, 35, 35);
        // 打开商城
        DrawMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                // TODO Auto-generated method stub
                LotteryMainFrame.getLotteryMainFrame().getLotteryMainPanel().getlotteryTypeGoods(1);
                FormsManagement.showForm(87);
            }
        });
//        this.add(DrawMenu);
        //加群
        jiaqun = new JLabel();
        jiaqun.setIcon(new ImageIcon("inkImg/button/group.png"));
        jiaqun.setBounds(185, 34, 100, 35);
        jiaqun.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                String url1 = "https://qm.qq.com/cgi-bin/qm/qr?k=eqpwS2CObyWwjWvXrNWHiGAT3ktxLVM9";
                try {
                    Desktop.getDesktop().browse(new URI(url1));
                } catch (Exception exception) {
                    System.out.println(e);
                }
            }
        });
//        this.add(jiaqun);
        // 左上角小地图边框
        mapiconBtn = new FormsOnOffBtn("inkImg/button/B61.png", 1, 22);
        mapiconBtn.setBounds(168, 17, 17, 17);
        this.add(mapiconBtn);
        //世界地图
        mapiconBtn1 = new FormsOnOffBtn("inkImg/button/zhu_sjdt.png", 1, 909);
        mapiconBtn1.setBounds(166, 2, 16, 16);
//        this.add(mapiconBtn1);
        // 手机绑定按钮
//        protectBtn = new FormsOnOffBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, "保", 99);
//        protectBtn.setBounds(23, 34, 18, 18);
        //this.add(protectBtn);
        // 新手引导
        GuideBtn = new FormsOnOffBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, "指引", 68);
        GuideBtn.setBounds(5, 36, 36, 18);
        this.add(GuideBtn);
        // 活动
        TJBtn = new FormsOnOffBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, "活动", 40);
        TJBtn.setBounds(42, 36, 36, 18);
        this.add(TJBtn);
        // 排行榜
        RanklistBtn = new FormsOnOffBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, "排行", 60);
        RanklistBtn.setBounds(79, 36, 36, 18);
        this.add(RanklistBtn);
        // 伙伴按钮
        palBtn = new FormsOnOffBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, "伙伴", 105);
        palBtn.setBounds(116, 36, 36, 18);
        this.add(palBtn);
        // 双倍
        Shuang = new FormsOnOffBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, "领双", 806);
        Shuang.setBounds(153, 36, 36, 18);
        Shuang.addMouseListener(new ZDCYMouslisten(21));
        this.add(Shuang);
        // 查询
        findBtn = new FormsOnOffBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, "查", 600);
        findBtn.setBounds(63, 34, 18, 18);
//        this.add(findBtn);
        // 竞技按钮
        arenaBtn = new FormsOnOffBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, "竞", 5);
        arenaBtn.setBounds(83, 34, 18, 18);
//        this.add(arenaBtn);
        // 测试按钮
        protectBtn = new FormsOnOffBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, "试", 111);
        protectBtn.setBounds(123, 34, 18, 18);
//        this.add(protectBtn);
        //所有活动
//        huo = new FormsOnOffBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, "活", 90);
//        huo.setBounds(163, 34, 18, 18);
//        this.add(huo);
//        // 当铺
        Dangpu = new FormsOnOffBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, "当", 29);
        Dangpu.setBounds(3, 54, 18, 18);
//        this.add(Dangpu);
        // 当铺取
        Dangqu = new FormsOnOffBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, "取", 55);
        Dangqu.setBounds(23, 54, 18, 18);
//        this.add(Dangqu);
        // 杂货商
        Zahuo = new FormsOnOffBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, "杂", 801);
        Zahuo.setBounds(43, 54, 18, 18);
//        this.add(Zahuo);
        Zhiliao = new FormsOnOffBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, "医", 39);
        Zhiliao.setBounds(63, 54, 18, 18);
//        this.add(Zhiliao);

        // 黑心商人
//        Heixin = new FormsOnOffBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, "收", 802);
//        Heixin.setBounds(63, 54, 18, 18);
//        this.add(Heixin);

        yao = new FormsOnOffBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, "药", 24);
        yao.setBounds(103, 54, 18, 18);
//        this.add(yao);

        gui = new FormsOnOffBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, "鬼", 809);
        gui.setBounds(123, 54, 18, 18);
//        this.add(gui);

        xin = new FormsOnOffBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, "新", 808);
        xin.setBounds(143, 54, 18, 18);
//        this.add(xin);

        jineng = new FormsOnOffBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, "技", 23);
        jineng.setBounds(163, 34, 18, 18);
//        this.add(jineng);



//        qun = new FormsOnOffBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, "歌", 811);
//        qun.setBounds(163, 54, 18, 18);
//        this.add(qun);
        //冲级礼包
        chongjiBtn = new VipShopBtn("Inkimg/button/B20.png", 1, 50);
        chongjiBtn.setBounds(19, 82, 53, 53);
        this.add(chongjiBtn);
        //连续充值
        continuousBtn = new VipShopBtn("Inkimg/button/B21.png", 1, 51);
        continuousBtn.setBounds(19 + 60, 82, 53, 53);
//         this.add(continuousBtn);
         //每日充值
        rechargeBtn = new VipShopBtn("Inkimg/button/B22.png", 1, 52);
        rechargeBtn.setBounds(19 + 60 * 2, 82, 53, 53);
//         this.add(rechargeBtn);
         //每日特惠
        oddsBtn = new VipShopBtn("Inkimg/button/B23.png", 1, 53);
        oddsBtn.setBounds(19 + 60 * 3, 82, 53, 53);
//         this.add(oddsBtn);
         //累充面板
        vipShopBtn = new VipShopBtn("Inkimg/new/gift-btn.png", 1, 49);
        vipShopBtn.setBounds(19 + 60 * 4, 82, 53, 53);
//        this.add(vipShopBtn);
        //礼包中心
        qiehuan = new VipShopBtn("Inkimg/new/gift-btn.png", 1, 48);
        qiehuan.setBounds(19, 82, 53, 53);
        this.add(qiehuan);
        showVipBtn = new VipShopBtn("Inkimg/button/B24.png", 1, 54, false);
        showVipBtn.setBounds(0, 90, 14, 38);
        this.add(showVipBtn);

        //记录战斗消耗
        consume = new FormsOnOffBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, "详", 100);
        consume.setBounds(160, 56, 36, 18);
//        this.add(consume);

        //时效图标控制
        shixiaoBtn = new VipShopBtn("Inkimg/button/B25.png", 1, 72, false);
        shixiaoBtn.setBounds(ScrenceUntil.Screen_x, 52, 14, 38);
        this.add(shixiaoBtn);

        // 小地图背景框
        labbackground = new JLabel();
        labbackground.setIcon(new ImageIcon("inkImg/background/S30.png"));
        labbackground.setBounds(0, 0, 185, 54);
        this.add(labbackground);
        this.setBackground(UIUtils.Color_BACK);
        // 组队操作按钮
        btnOperation = new TeamPanelBtn("inkImg/button/ss505.png", 1, "组队操作", UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT,
                this);
        btnOperation.setBounds(ScrenceUntil.Screen_x - 302, ScrenceUntil.Screen_y - 67, 102, 17);
        btnOperation.setVisible(false);
        this.add(btnOperation);
        // 组队操作按钮
        btnPlatform = new TeamPanelBtn("inkImg/button/ss505.png", 1, "组队平台", UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT,
                this);
        btnPlatform.setBounds(ScrenceUntil.Screen_x - 302, ScrenceUntil.Screen_y - 50, 102, 17);
        btnPlatform.setVisible(false);
        this.add(btnPlatform);

        zuoqiBtn = new FormsOnOffBtn("inkImg/button/ss505.png", 1, UIUtils.COLOR_BTNTEXT, "坐 骑", 7);
        zuoqiBtn.setBounds(ScrenceUntil.Screen_x - 173, ScrenceUntil.Screen_y -50 , 72, 17);
        zuoqiBtn.setVisible(false);
        add(zuoqiBtn);
        feixingBtn = new FormsOnOffBtn("inkImg/button/ss505.png", 1, UIUtils.COLOR_BTNTEXT, "飞行器", 401);
        feixingBtn.setBounds(ScrenceUntil.Screen_x - 173, ScrenceUntil.Screen_y - 67, 82, 17);
        feixingBtn.setVisible(false);
        add(feixingBtn);

        //快捷键
        hotKeyMethod();
        hotKeyBack = new JLabel();
        hotKeyBack.setIcon(new ImageIcon("inkImg/new/xbbkjl.png"));
        hotKeyBack.setBounds(ScrenceUntil.Screen_x - 321, ScrenceUntil.Screen_y - 81, 321, 41);
        hotKeyBack.setForeground(Color.WHITE);
        hotKeyBack.setHorizontalTextPosition(SwingConstants.CENTER);
        hotKeyBack.setFont(UIUtils.TEXT_FONT);
        hotKeyBack.setVisible(true);
        this.add(hotKeyBack);
        hotKey = new FormsOnOffBtn("inkImg/new/kjlsxaj.png", 1, 888);
//        hotKey.addMouseListener(new ZDCYMouslisten(26));
        hotKey.setBounds(ScrenceUntil.Screen_x - 333, ScrenceUntil.Screen_y - 79, 12, 37);
        this.add(hotKey);

        taskGuideView = new TaskGuideView();
        this.add(taskGuideView);

        Timemiao = new JLabel();
        Timemiao.addMouseListener(new ZDCYMouslisten(22));
        Timemiao.setBounds(5, 63, 50, 20);//时辰显示关闭
        Timemiao.setForeground(UIUtils.COLOR_WHITE1[0]);
        Timemiao.setFont(UIUtils.TEXT_FONTZS);
        this.add(Timemiao);
    }

    /** 物品描述显示传物品图片路径 物品名 物品描述 显示的位置 */
    public void creatgoodtext(Object object) {
        GoodsMsgJframe goodsMsgJframe = GoodsMsgJframe.getGoodsMsgJframe();
        int height = 0;
        if (object instanceof Goodstable) {
            height = goodsMsgJframe.getGoodsMsgJpanel().showGood((Goodstable) object);
        } else if (object instanceof Shop) {
            height = goodsMsgJframe.getGoodsMsgJpanel().showShop((Shop) object);
        } else if (object instanceof Eshop) {
            height = goodsMsgJframe.getGoodsMsgJpanel().showEshop((Eshop) object);
        } else if (object instanceof PayvipBean) {
            height = goodsMsgJframe.getGoodsMsgJpanel().showPayvipBean((PayvipBean) object);
        } else if (object instanceof RoleTxBean) {
            height = goodsMsgJframe.getGoodsMsgJpanel().showRoleTxBean((RoleTxBean) object);
        }
        Point goodx = framepoint(GameJpanel.getGameJpanel().getMousePosition(), goodsMsgJframe.getSize());
        goodsMsgJframe.setBounds((int) goodx.getX(), (int) goodx.getY(), 360, height);
        FormsManagement.showForm(24);
    }

    /** 灵宝描述显示 */
    public void creatlingtext(Lingbao lingbao) {
        Point goodx = framepoint(GameJpanel.getGameJpanel().getMousePosition(), LingMsgJframe.getLingMsgJpanel()
                .getSize());
        LingMsgJframe.getLingMsgJpanel().setBounds((int) goodx.getX(), (int) goodx.getY(),
                LingMsgJframe.getLingMsgJpanel().getWidth(), LingMsgJframe.getLingMsgJpanel().getHeight());
        LingMsgJframe.getLingMsgJpanel().getJpanel().lingbaoshow(lingbao);
        FormsManagement.showForm(45);
    }

    /** pet描述显示 */
    public void creatpettext(RoleSummoning roleSummoning) {
        PetsMsgJframe petsMsgJframe = PetsMsgJframe.getPetsMsgJframe();
        petsMsgJframe.setSize(400, petsMsgJframe.getPetsMsgJpanel().petMsg(roleSummoning, null));
        Point goodx = framepoint(GameJpanel.getGameJpanel().getMousePosition(), petsMsgJframe.getSize());
        petsMsgJframe.setBounds((int) goodx.getX(), (int) goodx.getY(), 400, petsMsgJframe.getPetsMsgJpanel()
                .getGheight());
        FormsManagement.showForm(42);
    }

    /** role点击显示 */
    public void creatroletext(BigDecimal id, String name) {
        Point goodx = framepoint(GameJpanel.getGameJpanel().getMousePosition(), RoleMsgJframe.getRoleMsgJframe().getSize());
        RoleMsgJframe.getRoleMsgJframe().getJpanel().show(id, name);
//        RoleMsgJframe.getRoleMsgJframe().setBounds((int) goodx.getX(), (int) goodx.getY(), 99, 147);//人物查看
//        RoleMsgJframe.getRoleMsgJframe().setBounds(0, 134, 160, 185);
        FormsManagement.showForm(77);
    }

    /** 物品描述显示传物品图片路径 物品名 物品描述 显示的位置 居中显示 */
    public void creatgoodtext2(Goodstable goodstable) {
        int height = GoodsMsgJframe.getGoodsMsgJframe().getGoodsMsgJpanel().showGood(goodstable);
        Point goodx = framepoint(null, GoodsMsgJframe.getGoodsMsgJframe().getSize());
        GoodsMsgJframe.getGoodsMsgJframe().setBounds((int) goodx.getX(), (int) goodx.getY(), 360, height);
        FormsManagement.showForm(24);
    }

    /** 灵宝描述显示 居中显示 */
    public void creatlingtext2(Lingbao lingbao) {
        Point goodx = framepoint(null, LingMsgJframe.getLingMsgJpanel().getSize());
        LingMsgJframe.getLingMsgJpanel().setBounds((int) goodx.getX(), (int) goodx.getY(),
                LingMsgJframe.getLingMsgJpanel().getWidth(), LingMsgJframe.getLingMsgJpanel().getHeight());
        LingMsgJframe.getLingMsgJpanel().getJpanel().lingbaoshow(lingbao);
        FormsManagement.showForm(45);
    }

    /** pet描述显示 居中显示 */
    public void creatpettext2(RoleSummoning roleSummoning,List<Goodstable> goods) {
        PetsMsgJframe petsMsgJframe = PetsMsgJframe.getPetsMsgJframe();
        petsMsgJframe.setSize(400, petsMsgJframe.getPetsMsgJpanel().petMsg(roleSummoning, goods));
        Point goodx = framepoint(null, petsMsgJframe.getSize());
        petsMsgJframe.setBounds((int) goodx.getX(), (int) goodx.getY(), 400, petsMsgJframe.getPetsMsgJpanel()
                .getGheight());
        FormsManagement.showForm(42);
    }

    /** 物品描述消失 */
    public void cleargoodtext() {
        FormsManagement.HideForm(24);
    }

    /** 灵宝描述消失 */
    public void clearlingtext() {
        FormsManagement.HideForm(45);
    }

    /** pet描述消失 */
    public void pettext() {
        FormsManagement.HideForm(42);
    }

    /** role点击消失 */
    public void roletext() {
        FormsManagement.HideForm(77);
    }

    /**
     * 根据鼠标的位置的窗体大小给于显示位置
     */
    public Point framepoint(Point mouse, Dimension dimension) {
        // 先获取窗体的大小
        int fw = TestMain.gameJframe.getWidth();
        int fh = TestMain.gameJframe.getHeight();
        if (mouse == null) {// 获取居中位置
            mouse = GameJpanel.getGameJpanel().getMousePosition();
            Point point = new Point((int) ((fw - dimension.getWidth()) / 2), (int) ((fh - dimension.getHeight()) / 2));
            if(mouse!=null) {
                if (point.getX() > mouse.getX() || point.getY() > mouse.getY()
                        || (point.getX() + dimension.getWidth()) < mouse.getX()
                        || (point.getY() + dimension.getHeight()) < mouse.getY()) {
                    return point;
                }
            }else {
                return point;
            }
            // return new Point((int) ((fw - dimension.getWidth()) / 2),
            // (int) ((fh - dimension.getHeight()) / 2));
        }
        // 优先显示在右下 右上 左上 左下
        if (mouse.getX() + dimension.getWidth() + 10 <= fw && mouse.getY() + dimension.getHeight() + 10 <= fh) {
            return new Point((int) mouse.getX() + 10, (int) mouse.getY() + 10);
        } else if (mouse.getX() + dimension.getWidth() + 10 <= fw && mouse.getY() - dimension.getHeight() - 10 > 0) {
            return new Point((int) mouse.getX() + 10, (int) mouse.getY() - (int) dimension.getHeight() - 10);
        } else if (mouse.getX() - dimension.getWidth() - 10 > 0 && mouse.getY() - dimension.getHeight() - 10 > 0) {
            return new Point((int) mouse.getX() - (int) dimension.getWidth() - 10, (int) mouse.getY()
                    - (int) dimension.getHeight() - 10);
        } else if (mouse.getX() - dimension.getWidth() - 10 > 0 && mouse.getY() + dimension.getHeight() + 10 <= fh) {
            return new Point((int) mouse.getX() - (int) dimension.getWidth() - 10, (int) mouse.getY() + 10);
        } else if (mouse.getX() + dimension.getWidth() + 10 <= fw) {
            return new Point((int) mouse.getX() + 10, (int) mouse.getY() - fh / 2 + 10);
        } else {
            return new Point((int) mouse.getX() - (int) dimension.getWidth() - 10, (int) mouse.getY() - fh / 2 + 10);
        }
    }

    // 商城图标
    public static Sprite Mall;
    // 抽奖图标
    public static Sprite Draw;
    // 转盘图标
    public static Sprite Box;
    static Sprite tcp1;
    static Sprite tcp;
    static {
        Mall = SpriteFactory.VloadSprite("resource/mouse/商城.tcp", null);
        Draw = SpriteFactory.VloadSprite("resource/mouse/奖.tcp", null);
        tcp1 = SpriteFactory.VloadSprite("resource/mouse/mall-border.tcp", null);//特效路径
        tcp = SpriteFactory.VloadSprite("resource/mouse/mall-border.tcp", null);//特效路径
        if (Draw == null) {
            Draw = Mall;
        }
    }

    //活动倒计时
    //数据库的时间
    static String timee="2023-12-29 00:00:00";
    boolean isTime=true;
    static SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    static Calendar calendar = Calendar.getInstance();
    static {
        if(ActiveTimeControl.activetime!="") {
            try {
                calendar.setTime(simpleDateFormat.parse(ActiveTimeControl.activetime));
                calendar.add(Calendar.DAY_OF_MONTH, 7);
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
        }
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if(HuanPiConfig.pifuType==1) { //皮肤切换 313611232
            if (ShopingMenu != null) {
                Mall.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                Mall.draw(g, FightingMixDeal.State == HandleState.USUAL?185:115, 5);
                if (tcp1 != null) {
                    tcp1.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                    tcp1.draw(g, FightingMixDeal.State == HandleState.USUAL?185:115, 5);
                }
            }

            //活动倒计时
            long chazhi = calendar.getTime().getTime() - new Date().getTime();
            long day = chazhi / (1000 * 60 * 60 * 24);
            long hour = (chazhi / (1000 * 60 * 60) - day * 24);
            long min = ((chazhi / (60 * 1000)) - day * 24 * 60 - hour * 60);
            long s = (chazhi/1000 - day*24*60*60 - hour*60*60 - min*60);
            if(day==0&&hour==0&&min==0&&s==0){
                g.drawString( "活动已结束!",185,200);
                isTime=false;
            }
            if(isTime) {
                g.setFont(new Font("隶书", Font.BOLD, 18));
                g.setColor(UIUtils.COLOR_FightingRound_Black);
                g.drawString(day + "天" + hour + "小时" + min + "分" + s + "秒", 185, 200);
            }

//            if (DrawMenu != null) {
//                Draw.updateToTime(ImageMixDeal.userimg.getTime(), 0);
//                Draw.draw(g, 225, 5);
//            }
//            if (tcp != null) {
//                tcp.updateToTime(ImageMixDeal.userimg.getTime(), 0);
//                tcp.draw(g, 225, 5);
//            }
        }
    }

    /** 添加系统提示 */
    public void addPrompt(String text) {
        GameJpanel.getGameJpanel().addPrompt("#Y" + text);
    }

    /** 添加系统提示 */
    public void addPrompt2(String text) {
        GameJpanel.getGameJpanel().addPrompt("#Y" + text);
        FrameMessageChangeJpanel.addtext(5, text, null, null);
    }
    public void addPrompt3(String text) {
        GameJpanel.getGameJpanel().addPrompt("#Y" + text);
        FrameMessageChangeJpanel.addtext(6, text, null, null);
    }

    //获取物品提示
    public void addPrompt4(String text) {
        GameJpanel.getGameJpanel().addPrompt2(text);
    }

    /** 按钮位置切换 */
    public void BtnChange() {
        zidong.setBounds(ScrenceUntil.Screen_x - 70, 160 + 26 * 10, 60, 26);
        fashu.setBounds(ScrenceUntil.Screen_x - 70, 160, 60, 26);
        daoju.setBounds(ScrenceUntil.Screen_x - 70, 160 + 26, 60, 26);
        fangyu.setBounds(ScrenceUntil.Screen_x - 70, 160 + 26 * 2, 60, 26);
        baohu.setBounds(ScrenceUntil.Screen_x - 70, 160 + 26 * 3, 60, 26);
        zhaohuan.setBounds(ScrenceUntil.Screen_x - 70, 160 + 26 * 4, 60, 26);
        zhaohui.setBounds(ScrenceUntil.Screen_x - 70, 160 + 26 * 5, 60, 26);
        buzhua.setBounds(ScrenceUntil.Screen_x - 70, 160 + 26 * 6, 60, 26);
        taopao.setBounds(ScrenceUntil.Screen_x - 70, 160 + 26 * 7, 60, 26);
        //战斗认输
        renshu.setBounds(ScrenceUntil.Screen_x - 70, 160 + 26 * 8, 60, 26);
        labnotice.setBounds(7, ScrenceUntil.Screen_y - 161, 51, 25);
        labworld.setBounds(7, ScrenceUntil.Screen_y - 134, 51, 25);
        labbangs.setBounds(7, ScrenceUntil.Screen_y - 107, 51, 25);
        labgroups.setBounds(7, ScrenceUntil.Screen_y - 80, 51, 25);
        labnow.setBounds(7, ScrenceUntil.Screen_y - 53, 51, 25);
        SendMes.setBounds(75, ScrenceUntil.Screen_y - 26, ScrenceUntil.SendMsg_x, 25);
        jLabelLeftMes.setBounds(0, ScrenceUntil.Screen_y - 42, 160, 42);
        jLabelSendMes.setBounds(160, ScrenceUntil.Screen_y - 42, ScrenceUntil.SendMsg_x + 10, 42);
        lableft.setBounds(9, ScrenceUntil.Screen_y - 47, 17, 17);
        labbottom.setBounds(31, ScrenceUntil.Screen_y - 47, 17, 17);
        labtop.setBounds(53, ScrenceUntil.Screen_y - 47, 17, 17);
        labstar.setBounds(75, ScrenceUntil.Screen_y - 47, 18, 18);
        labadd.setBounds(97, ScrenceUntil.Screen_y - 47, 17, 17);
        labminus.setBounds(119, ScrenceUntil.Screen_y - 47, 17, 17);
//        labsounds.setBounds(123, ScrenceUntil.Screen_y - 47, 17, 17);
//        labsounds2.setBounds(142, ScrenceUntil.Screen_y - 47, 17, 17);
//        labsounds3.setBounds(161, ScrenceUntil.Screen_y - 47, 17, 17);
//        labsounds4.setBounds(180, ScrenceUntil.Screen_y - 47, 17, 17);
        liao.setBounds(ScrenceUntil.Screen_x-355, ScrenceUntil.Screen_y-30, 25, 25);
        lowerRightImgBack.setBounds(ScrenceUntil.Screen_x - 338, ScrenceUntil.Screen_y - 38, 338, 38);
        childBtn.setBounds(ScrenceUntil.Screen_x - 328, ScrenceUntil.Screen_y - 28, 25, 25);
        //战斗中禁止按钮
        meng.setBounds(ScrenceUntil.Screen_x - 298, ScrenceUntil.Screen_y - 28, 25, 25);
        meng1.setBounds(ScrenceUntil.Screen_x - 268, ScrenceUntil.Screen_y - 28, 25, 25);
        meng2.setBounds(ScrenceUntil.Screen_x - 238, ScrenceUntil.Screen_y - 28, 25, 25);
        meng3.setBounds(ScrenceUntil.Screen_x - 208, ScrenceUntil.Screen_y - 28, 25, 25);
        meng4.setBounds(ScrenceUntil.Screen_x - 178, ScrenceUntil.Screen_y - 28, 25, 25);

        knapsackBtn.setBounds(ScrenceUntil.Screen_x - 298, ScrenceUntil.Screen_y - 28, 25, 25);
        groupBtn.setBounds(ScrenceUntil.Screen_x - 268, ScrenceUntil.Screen_y - 28, 25, 25);
        pkBtn.setBounds(ScrenceUntil.Screen_x - 238, ScrenceUntil.Screen_y - 28, 25, 25);
        getBtn.setBounds(ScrenceUntil.Screen_x - 208, ScrenceUntil.Screen_y - 28, 25, 25);
        transactionBtn.setBounds(ScrenceUntil.Screen_x - 178, ScrenceUntil.Screen_y - 28, 25, 25);
        taskBtn.setBounds(ScrenceUntil.Screen_x - 118, ScrenceUntil.Screen_y - 28, 25, 25);
        friendsBtn.setBounds(ScrenceUntil.Screen_x - 88, ScrenceUntil.Screen_y - 28, 25, 25);
        gangBtn.setBounds(ScrenceUntil.Screen_x - 58, ScrenceUntil.Screen_y - 28, 25, 25);
        //系统设置模块========
        systemBtn.setBounds(ScrenceUntil.Screen_x - 28, ScrenceUntil.Screen_y - 28, 25, 25);
        outgame.setBounds(ScrenceUntil.Screen_x-117, ScrenceUntil.Screen_y-56 , 117, 24);
        systemBtn1.setBounds(ScrenceUntil.Screen_x-117, ScrenceUntil.Screen_y-80 , 117, 24);
        onlineServer.setBounds(ScrenceUntil.Screen_x-117, ScrenceUntil.Screen_y-104 , 117, 24);
        CBGBtn.setBounds(ScrenceUntil.Screen_x-117, ScrenceUntil.Screen_y-128 , 117, 24);
        dui.setBounds(ScrenceUntil.Screen_x-117, ScrenceUntil.Screen_y-152 , 117, 24);
        qiandao.setBounds(ScrenceUntil.Screen_x-117, ScrenceUntil.Screen_y-176 , 117, 24);
        ladderPanelBtn.setBounds(ScrenceUntil.Screen_x-117, ScrenceUntil.Screen_y-200 , 117, 24);
        zdlh.setBounds(ScrenceUntil.Screen_x-117, ScrenceUntil.Screen_y-224 , 117, 24);
        //系统设置模块========
        //坐骑飞行器
        zuoqiBtn.setBounds(ScrenceUntil.Screen_x - 185, ScrenceUntil.Screen_y - 56, 117, 24);
        feixingBtn.setBounds(ScrenceUntil.Screen_x - 185, ScrenceUntil.Screen_y - 80, 117, 24);
        //组队平台
        btnOperation.setBounds(ScrenceUntil.Screen_x - 302, ScrenceUntil.Screen_y - 56, 117, 24);
        btnPlatform.setBounds(ScrenceUntil.Screen_x - 302, ScrenceUntil.Screen_y - 80, 117, 24);

        petBtn.setBounds(ScrenceUntil.Screen_x - 148, ScrenceUntil.Screen_y - 28, 25, 25);

        bbexe.setBounds(ScrenceUntil.Screen_x - 201, 2, 65, 10);
        bbhp.setBounds(ScrenceUntil.Screen_x - 201, 14, 65, 10);
        bbmp.setBounds(ScrenceUntil.Screen_x - 201, 26, 65, 10);
        roleexe.setBounds(ScrenceUntil.Screen_x - 81, 2, 80, 12);
        rolehp.setBounds(ScrenceUntil.Screen_x - 81, 18, 80, 12);
        rolemp.setBounds(ScrenceUntil.Screen_x - 81, 34, 80, 12);
        dangqian.setBounds(10, ScrenceUntil.Screen_y - 26, 51, 25);
        labpetimg.setBounds(ScrenceUntil.Screen_x - 239, 1, 38, 38);
        // labpethead.setBounds(ScrenceUntil.Screen_x - 234, 0, 40, 40);
        labroleimg.setBounds(ScrenceUntil.Screen_x - 127, 6, 40, 40);
//        labrolehead.setBounds(ScrenceUntil.Screen_x - 242, 0,  133, 52);
        labrolehead.setBounds(ScrenceUntil.Screen_x - 133, 0,  133, 52);
        petlehead.setBounds(ScrenceUntil.Screen_x - 244, -5,  133, 52);
        //快捷键
        hotKeyBack.setBounds(ScrenceUntil.Screen_x - 320, ScrenceUntil.Screen_y - 75, 321, 41);
        hotKey.setBounds(ScrenceUntil.Screen_x - 330, ScrenceUntil.Screen_y - 72, 12, 37);
        for (int j = 0; j < hotKeyGoodsListLabelFID.length; ++j) {
            if( hotKeyGoodsListLabel[j].getName()!=null&&HotKeyMouseListen.keyMap.get(hotKeyGoodsListLabel[j].getName())!=null&&
                    HotKeyMouseListen.keyMap.get(hotKeyGoodsListLabel[j].getName()).startsWith("s_")){
                hotKeyGoodsListLabel[j].setBounds(ScrenceUntil.Screen_x - 316 + j*40, ScrenceUntil.Screen_y - 74, 38, 38);
            }else{
                hotKeyGoodsListLabel[j].setBounds(ScrenceUntil.Screen_x - 320 + j*40, ScrenceUntil.Screen_y - 73, 38, 38);
            }
            String text = hotKeyGoodsListLabelNum[j].getText();
            int x=290;
            if(text!=null){
                 x = text.length() == 1 ? 290 : text.length() == 2 ? 295 : text.length() == 3 ? 300 : 305;
            }
            hotKeyGoodsListLabelNum[j].setBounds(ScrenceUntil.Screen_x - x + j*40, ScrenceUntil.Screen_y - 62, 38, 38);
            hotKeyGoodsListLabelFID[j].setBounds(ScrenceUntil.Screen_x - 316 + j*40, ScrenceUntil.Screen_y - 75, 41, 41);
        }

        // roleframe.setBounds(ScrenceUntil.Screen_x - 80, 0, 80, 44);
        // bbframe.setBounds(ScrenceUntil.Screen_x - 194, 0, 70, 40);

        // for (int i = 0; i < 5; i++) {
        // if (PlayersLabel[i] != null) {
        // PlayersLabel[i].setBounds((ScrenceUntil.TeamImg_x + 2) + i * 44, 2,
        // 40, 40);
        // }
        // if (TeamLabel[i] != null) {
        // TeamLabel[i].setBounds(ScrenceUntil.TeamImg_x + i * 44, 0, 44, 44);
        // }
        // }
        if (teamHeads != null) {
            for (int i = 0; i < teamHeads.length; i++) {
                if (teamHeads[i] != null) {
                    teamHeads[i].setBounds(ScrenceUntil.TeamImg_x + i * 52, 0, 52, 52);
                }
            }
        }
        if (teamOperations != null) {
            for (int i = 0; i < teamOperations.length; i++) {
                if (teamOperations[i] != null) {
                    teamOperations[i].setBounds(ScrenceUntil.TeamImg_x + i * 52, 34, 18, 18);
                }
            }
        }

        if (!(FightingMixDeal.State == HandleState.USUAL)) {
            isyincang(false);
        }
        //时效图标控制
        shixiaoBtn.setBounds(ScrenceUntil.Screen_x-13, 52, 14, 38);
    }

    private ImageIcon icon = null;
    /** 刷新队伍头像 */
    public void SXTeam(RoleShow roleShow, TeamBean teamBean) {
        if (teamBean == null) {
            if (teamHeads != null) {
                for (JLabel teamHead : teamHeads) {
                    if (teamHead != null) {
                        teamHead.setVisible(false);
                    }
                }
            }
            if (teamOperations != null) {
                for (TeamPanelBtn teamOperation : teamOperations) {
                    if (teamOperation != null) {
                        teamOperation.setVisible(false);
                    }
                }
            }
            return;
        }
        boolean isCaptian = teamBean.getTeams().get(0).getRoleId().compareTo(roleShow.getRole_id()) == 0;
        for (int i = 0, length = teamBean.getTeams().size(); i < 5; i++) {
            TeamRole teamRole = i < length ? teamBean.getTeams().get(i) : null;
            if (teamRole == null) {
                if (teamHeads != null && teamHeads[i] != null) {
                    teamHeads[i].setVisible(false);
                }
                if (teamOperations != null && i != 0 && teamOperations[i - 1] != null) {
                    teamOperations[i - 1].setVisible(false);
                }
                return;
            }
            if (teamHeads == null) {
                teamHeads = new JLabel[5];
            }
            if (teamHeads[i] == null) {
                teamHeads[i] = new JLabel() {
                    @Override
                    protected void paintComponent(Graphics g) {
                        // TODO Auto-generated method stub
                        if (icon == null) {
                            icon = CutButtonImage.getImage("inkImg/background/S155.png", -1, -1);
                        }
                        g.drawImage(icon.getImage(), 0, 0, null);
                        g.translate(6, 0);
                        super.paintComponent(g);
                        g.translate(-6, 0);
                    }
                };
                teamHeads[i].setBounds(ScrenceUntil.TeamImg_x + i * 52, 0, 52, 52);
                this.add(teamHeads[i]);
            }
            teamHeads[i].setIcon(CutButtonImage.getImage("img/head/s" + teamRole.getSpeciesId() + ".png", 40, 40));
            teamHeads[i].setVisible(true);
            if (i != 0) {
                String text = null;
                if (isCaptian && teamRole.getState() < 0) {
                    text = "召";
                } else if (teamRole.getRoleId().compareTo(roleShow.getRole_id()) == 0) {
                    text = teamRole.getState() >= 0 ? "离" : "归";
                }
                if (text != null) {
                    if (teamOperations == null) {
                        teamOperations = new TeamPanelBtn[4];
                    }
                    if (teamOperations[i - 1] == null) {
                        teamOperations[i - 1] = new TeamPanelBtn("inkImg/button/19.png", 1, i, UIUtils.COLOR_BTNTEXT,
                                UIUtils.TEXT_FONT);
                        teamOperations[i - 1].setBounds(ScrenceUntil.TeamImg_x + i * 52, 34, 18, 18);
                        this.add(teamOperations[i - 1], 0);
                    }
                    teamOperations[i - 1].setText(text);
                    teamOperations[i - 1].setVisible(true);
                } else if (teamOperations != null && teamOperations[i - 1] != null) {
                    teamOperations[i - 1].setVisible(false);
                }
            }
        }
    }

    /** 初始化战斗按钮 */
    public void fightingbtn() {
        zidong = new FightingBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "自动", 0);
        zidong.setBounds(ScrenceUntil.Screen_x - 70, 160 + 26 * 10, 60, 26);
        fashu = new FightingBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "法术", 1);
        fashu.setBounds(ScrenceUntil.Screen_x - 70, 160, 60, 26);
        daoju = new FightingBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "道具", 2);
        daoju.setBounds(ScrenceUntil.Screen_x - 70, 160 + 26, 60, 26);
        fangyu = new FightingBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "防御", 3);
        fangyu.setBounds(ScrenceUntil.Screen_x - 70, 160 + 26 * 2, 60, 26);
        baohu = new FightingBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "保护", 4);
        baohu.setBounds(ScrenceUntil.Screen_x - 70, 160 + 26 * 3, 60, 26);
        zhaohuan = new FightingBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "召唤", 5);
        zhaohuan.setBounds(ScrenceUntil.Screen_x - 70, 160 + 26 * 4, 60, 26);
        zhaohui = new FightingBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "召回", 6);
        zhaohui.setBounds(ScrenceUntil.Screen_x - 70, 160 + 26 * 5, 60, 26);
        buzhua = new FightingBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "捕捉", 7);
        buzhua.setBounds(ScrenceUntil.Screen_x - 70, 160 + 26 * 6, 60, 26);
        taopao = new FightingBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "逃跑", 8);
        taopao.setBounds(ScrenceUntil.Screen_x - 70, 160 + 26 * 7, 60, 26);
        //战斗认输
        renshu = new FightingBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "认输", 9);
        renshu.setBounds(ScrenceUntil.Screen_x - 70, 160 + 26 * 8, 60, 26);
    }

    /**展示玩家的战斗按钮*/
    public void ShowManBtn(boolean is) {
        FightingMonitor.mousestate = 0;
        //记录战斗消耗
        this.add(consume);
        this.add(fashu);
        this.add(daoju);
        this.add(fangyu);
        this.add(baohu);
        this.add(zhaohuan);
        this.add(zhaohui);
        this.add(buzhua);
        this.add(taopao);
        //战斗认输 超过3回合
        if(FightingMixDeal.CurrentRound>=10){
            this.add(renshu);
        }
        try {
            if(is){
                if(fashu.getBtn() != -1){
                    fashu.setIcon(CutButtonImage.getImage("inkImg/button/B62.png", -1, -1));
                    fashu.setBtn(-1);
                }
                if(daoju.getBtn() != -1){
                    daoju.setIcon(CutButtonImage.getImage("inkImg/button/B62.png", -1, -1));
                    daoju.setBtn(-1);
                }
                if(baohu.getBtn() != -1){
                    baohu.setIcon(CutButtonImage.getImage("inkImg/button/B62.png", -1, -1));
                    baohu.setBtn(-1);
                }
                if(zhaohui.getBtn() != -1){
                    zhaohui.setIcon(CutButtonImage.getImage("inkImg/button/B62.png", -1, -1));
                    zhaohui.setBtn(-1);
                }
                if(buzhua.getBtn() != -1){
                    buzhua.setIcon(CutButtonImage.getImage("inkImg/button/B62.png", -1, -1));
                    buzhua.setBtn(-1);
                }
            }else{
                if(fashu.getBtn()!=1){
                    fashu.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                    fashu.setBtn(1);
                }
                if(daoju.getBtn()!=1){
                    daoju.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                    daoju.setBtn(1);
                }
                if(baohu.getBtn()!=1){
                    baohu.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                    baohu.setBtn(1);
                }
                if(zhaohui.getBtn()!=1){
                    zhaohui.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                    zhaohui.setBtn(1);
                }
                if(buzhua.getBtn()!=1){
                    buzhua.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                    buzhua.setBtn(1);
                }
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    /** 隐藏战斗按钮 */
    public void HideBeastBtn() {
        this.remove(fashu);
        this.remove(daoju);
        this.remove(fangyu);
        this.remove(baohu);
        this.remove(zhaohuan);
        this.remove(zhaohui);
        this.remove(buzhua);
        this.remove(taopao);
        //战斗认输
        this.remove(renshu);
    }

    /** 展示召唤兽的战斗按钮 */
    public void ShowBeastBtn() {
        FightingMonitor.mousestate = 0;
        this.add(fashu);
        this.add(daoju);
        this.add(fangyu);
        this.add(baohu);
        try {
            if(fashu.getBtn()!=1){
                fashu.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                fashu.setBtn(1);

            }
            if(daoju.getBtn()!=1){
                daoju.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                daoju.setBtn(1);

            }
            if(baohu.getBtn()!=1){
                baohu.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
                baohu.setBtn(1);

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** 退出战斗 */
    public void outFighting() {
        FightingMonitor.mousestate = 0;
        this.remove(zidong);
        this.remove(fashu);
        this.remove(daoju);
        this.remove(fangyu);
        this.remove(baohu);
        this.remove(zhaohuan);
        this.remove(zhaohui);
        this.remove(buzhua);
        this.remove(taopao);
        //战斗认输
        this.remove(renshu);
        if (taskGuideView.isV()) {
            taskGuideView.setVisible(taskGuideView.isV());
        }
        //记录战斗消耗
        ConsumeTipJframe.getConsumeTipJframe().getConsumeTipJpanel().clearn();
        FormsManagement.HideForm(128);
        this.remove(consume);

        RoleSummoning pet = UserMessUntil.getPetRgid(RoleData.getRoleData().getLoginResult().getSummoning_id());
        if (pet != null) {
            //将宠物头像框设置为有头像
            ZhuJpanel.setLabpetimg("img/head/p"+pet.getSummoningskin()+".png");
            Article.souxie(pet);
        }
        Timemiao.setVisible(true);
    }

    /** 进入战斗 */
    public void intoFighting() {
        GameJpanel.alpha = 0.3f;
        if (taskGuideView.isV()) {
            taskGuideView.setVisible(false);
        }
        GameJpanel.alpha = 0.5f;

        Timemiao.setVisible(false);
    }
    /**
     * 展示或者隐藏组队操作按钮  左下角多项按钮互斥
     */
    public void showIsTeamBtn(boolean type, int num) {
        if (num == 0) {
            btnOperation.setVisible(type);
            btnPlatform.setVisible(type);
        } else {
            if (btnOperation.isVisible()) {
                btnOperation.setVisible(false);
                btnPlatform.setVisible(false);
            } else {
                btnOperation.setVisible(true);
                btnPlatform.setVisible(true);
                systemBtn1.setVisible(false);
                outgame.setVisible(false);
                onlineServer.setVisible(false);
                CBGBtn.setVisible(false);
                dui.setVisible(false);
                qiandao.setVisible(false);
                ladderPanelBtn.setVisible(false);
                zdlh.setVisible(false);
                zuoqiBtn.setVisible(false);
                feixingBtn.setVisible(false);
            }
        }
    }

    //左下角多选按钮互斥
    public void showIsFeiBtn(int type) {
        if(type==0){
            zuoqiBtn.setVisible(!zuoqiBtn.isVisible());
            feixingBtn.setVisible(!feixingBtn.isVisible());
            systemBtn1.setVisible(false);
            outgame.setVisible(false);
            onlineServer.setVisible(false);
            CBGBtn.setVisible(false);
            dui.setVisible(false);
            qiandao.setVisible(false);
            ladderPanelBtn.setVisible(false);
            zdlh.setVisible(false);
            btnOperation.setVisible(false);
            btnPlatform.setVisible(false);
        }else if(type==1){//系统设置模块========
            systemBtn1.setVisible(!systemBtn1.isVisible());
            outgame.setVisible(!outgame.isVisible());
            onlineServer.setVisible(!onlineServer.isVisible());
            CBGBtn.setVisible(!CBGBtn.isVisible());
            dui.setVisible(!dui.isVisible());
            qiandao.setVisible(!qiandao.isVisible());
            ladderPanelBtn.setVisible(!ladderPanelBtn.isVisible());
            zdlh.setVisible(!zdlh.isVisible());
            zuoqiBtn.setVisible(false);
            feixingBtn.setVisible(false);
            btnOperation.setVisible(false);
            btnPlatform.setVisible(false);
        }
    }
    public static JLabel getMapName() {
        return MapName;
    }

    public JLabel getDangqian() {
        return dangqian;
    }

    public JLabel getLabnow() {
        return labnow;
    }

    public JLabel getLabgroups() {
        return labgroups;
    }

    public JLabel getLabbangs() {
        return labbangs;
    }


    public JLabel getLabworld() {
        return labworld;
    }


    public JTextField getSendMes() {
        return SendMes;
    }

    public void setSendMes(JTextField sendMes) {
        SendMes = sendMes;
    }

    public static SmallIconBtn getLableft() {
        return lableft;
    }


    public static JLabel getLabsounds() {
        return labsounds;
    }




    public static JLabel getLabsounds3() {
        return labsounds3;
    }

    public static void setLabsounds3(JLabel labsounds3) {
        ZhuJpanel.labsounds3 = labsounds3;
    }

    public static JLabel getLabsounds4() {
        return labsounds4;
    }

    public static void setLabsounds4(JLabel labsounds4) {
        ZhuJpanel.labsounds4 = labsounds4;
    }

    public static JLabel getLabrolehead() {
        return labrolehead;
    }

    public static void setLabrolehead(JLabel labrolehead) {
        ZhuJpanel.labrolehead = labrolehead;
    }

    public static JLabel getLabpetimg() {
        return labpetimg;
    }

    public static void setLabpetimg(String path) {
        if (path == null) {
            ImageIcon icon1 = CutButtonImage.getImage("img/xy2uiimg/1126_png.xy2uiimg.shead.png", -1, -1);
            labpetimg.setIcon(icon1);
        } else {
            File file = new File(path);
            if (file.exists()) {
                ImageIcon icon1 = CutButtonImage.getImage(path, -1, -1);
                labpetimg.setIcon(icon1);
            } else {
                ImageIcon icon1 = CutButtonImage.getImage("img/xy2uiimg/101_png.xy2uiimg.pet_def.png", -1, -1);
                labpetimg.setIcon(icon1);
            }
        }

    }

    public static JLabel getLabroleimg() {
        return labroleimg;
    }

    public static void setLabroleimg(JLabel labroleimg) {
        ZhuJpanel.labroleimg = labroleimg;
    }

    public RolePanelShow getChoseRoleStateMouslisten() {
        return choseRoleStateMouslisten;
    }

    public void setChoseRoleStateMouslisten(RolePanelShow choseRoleStateMouslisten) {
        this.choseRoleStateMouslisten = choseRoleStateMouslisten;
    }

    public PetPanelShow getChosePetMouslisten() {
        return chosePetMouslisten;
    }

    public void setChosePetMouslisten(PetPanelShow chosePetMouslisten) {
        this.chosePetMouslisten = chosePetMouslisten;
    }

    public ChoseDangQianMounslisten getChoseDangQianMounslisten() {
        return choseDangQianMounslisten;
    }

    public void setChoseDangQianMounslisten(ChoseDangQianMounslisten choseDangQianMounslisten) {
        this.choseDangQianMounslisten = choseDangQianMounslisten;
    }

    public ChoseNowMouslisten getChoseNowMouslisten() {
        return choseNowMouslisten;
    }

    public void setChoseNowMouslisten(ChoseNowMouslisten choseNowMouslisten) {
        this.choseNowMouslisten = choseNowMouslisten;
    }

    public ChoseGroupsMouslisten getChoseGroupsMouslisten() {
        return choseGroupsMouslisten;
    }

    public void setChoseGroupsMouslisten(ChoseGroupsMouslisten choseGroupsMouslisten) {
        this.choseGroupsMouslisten = choseGroupsMouslisten;
    }

    public ChoseBangsMouslisten getChoseBangsMouslisten() {
        return choseBangsMouslisten;
    }

    public void setChoseBangsMouslisten(ChoseBangsMouslisten choseBangsMouslisten) {
        this.choseBangsMouslisten = choseBangsMouslisten;
    }

    public ChoseWorldMouslisten getChoseWorldMouslisten() {
        return choseWorldMouslisten;
    }

    public void setChoseWorldMouslisten(ChoseWorldMouslisten choseWorldMouslisten) {
        this.choseWorldMouslisten = choseWorldMouslisten;
    }

    public int getTeamState() {
        return TeamState;
    }

    public void setTeamState(int teamState) {
        TeamState = teamState;
    }

    public FightingBtn getZidong() {
        return zidong;
    }

    public void setZidong(FightingBtn zidong) {
        this.zidong = zidong;
    }

    public static List<Mount> getListMount() {
        return listMount;
    }

    public static void setListMount(List<Mount> listMount) {
        ZhuJpanel.listMount = listMount;
    }

    /** 获取管制召唤兽的坐骑 */
    public static Mount getPetMount(BigDecimal petId) {
        if (listMount != null) {
            for (Mount mount : listMount) {
                if (mount.getSid() != null && mount.getSid().compareTo(petId) == 0) {
                    return mount;
                } else if (mount.getOthrersid() != null && mount.getOthrersid().compareTo(petId) == 0) {
                    return mount;
                } else if (mount.getSid3() != null && mount.getSid3().compareTo(petId) == 0) {
                    return mount;
                } else if (mount.getSid4() != null && mount.getSid4().compareTo(petId) == 0) {//坐骑管制 313611232
                    return mount;
                } else if (mount.getSid5() != null && mount.getSid5().compareTo(petId) == 0) {
                    return mount;
                } else if (mount.getSid6() != null && mount.getSid6().compareTo(petId) == 0) {
                    return mount;
                } else if (mount.getSid7() != null && mount.getSid7().compareTo(petId) == 0) {
                    return mount;
                } else if (mount.getSid8() != null && mount.getSid8().compareTo(petId) == 0) {
                    return mount;
                } else if (mount.getSid9() != null && mount.getSid9().compareTo(petId) == 0) {
                    return mount;
                } else if (mount.getSid10() != null && mount.getSid10().compareTo(petId) == 0) {
                    return mount;
                } else if (mount.getSid11() != null && mount.getSid11().compareTo(petId) == 0) {
                    return mount;
                } else if (mount.getSid12() != null && mount.getSid12().compareTo(petId) == 0) {
                    return mount;
                } else if (mount.getSid13() != null && mount.getSid13().compareTo(petId) == 0) {
                    return mount;
                } else if (mount.getSid14() != null && mount.getSid14().compareTo(petId) == 0) {
                    return mount;
                } else if (mount.getSid15() != null && mount.getSid15().compareTo(petId) == 0) {
                    return mount;
                }
            }
        }
        return null;
    }


    //ture 非战斗
    public void isyincang(boolean iszhandou){
        RanklistBtn.setVisible(iszhandou);
        palBtn.setVisible(iszhandou);
        Shuang.setVisible(iszhandou);
        TJBtn.setVisible(iszhandou);
        GuideBtn.setVisible(iszhandou);
        mapiconBtn.setVisible(iszhandou);
        mapiconBtn1.setVisible(iszhandou);
        labbackground.setVisible(iszhandou);
        MapName.setVisible(iszhandou);
        xAndY.setVisible(iszhandou);
        Timemiao.setVisible(iszhandou);
        if(!iszhandou) {
            if (teamHeads != null) {
                for (JLabel teamHead : teamHeads) {
                    if (teamHead != null) {
                        teamHead.setVisible(iszhandou);
                    }
                }
            }
            if (teamOperations != null) {
                for (TeamPanelBtn tt : teamOperations) {
                    if (tt != null) {
                        tt.setVisible(iszhandou);
                    }
                }
            }
        }
        if(iszhandou){
            meng.setIcon(null);
            meng1.setIcon(null);
            meng2.setIcon(null);
            meng3.setIcon(null);
            meng4.setIcon(null);
            getBtn.setBtn(1);
            knapsackBtn.setBtn(1);
            groupBtn.setBtn(1);
            pkBtn.setBtn(1);
            transactionBtn.setBtn(1);

            petlehead.setBounds(ScrenceUntil.Screen_x - 244, -5,  133, 52);
            bbexe.setBounds(ScrenceUntil.Screen_x - 201, 2, 65, 10);
            bbhp.setBounds(ScrenceUntil.Screen_x - 201, 14, 65, 10);
            bbmp.setBounds(ScrenceUntil.Screen_x - 201, 26, 65, 10);
            labpetimg.setBounds(ScrenceUntil.Screen_x - 239, 1, 38, 38);
            petBtn.setBounds(ScrenceUntil.Screen_x - 148, ScrenceUntil.Screen_y - 28, 25, 25);
        }else{
            meng.setIcon(CutButtonImage.getImage("inkImg/button/蒙版.png", 25, 25));
            meng1.setIcon(CutButtonImage.getImage("inkImg/button/蒙版.png", 25, 25));
            meng2.setIcon(CutButtonImage.getImage("inkImg/button/蒙版.png", 25, 25));
            meng3.setIcon(CutButtonImage.getImage("inkImg/button/蒙版.png", 25, 25));
            meng4.setIcon(CutButtonImage.getImage("inkImg/button/蒙版.png", 25, 25));
            getBtn.setBtn(-1);
            knapsackBtn.setBtn(-1);
            groupBtn.setBtn(-1);
            pkBtn.setBtn(-1);
            transactionBtn.setBtn(-1);

            labpetimg.setBounds(4, 1, 38, 38);
            petlehead.setBounds(0, -5,  133, 52);
            bbexe.setBounds(43, 2, 65, 10);
            bbhp.setBounds(43, 14, 65, 10);
            bbmp.setBounds(43, 26, 65, 10);
        }
    }


    public static String getHour(int hour) {
        String SC = "";
        if (hour == 23 || hour == 0) {
            SC = "子时";
        }
        if (hour == 1 || hour == 2) {
            SC = "丑时";
        }
        if (hour == 3 || hour == 4) {
            SC = "寅时";
        }
        if (hour == 5 || hour == 6) {
            SC = "卯辰";
        }
        if (hour == 7 || hour == 8) {
            SC = "辰时";
        }
        if (hour == 9 || hour == 10) {
            SC = "巳时";
        }
        if (hour == 11 || hour == 12) {
            SC = "午时";
        }
        if (hour == 13 || hour == 14) {
            SC = "未时";
        }
        if (hour == 15 || hour == 16) {
            SC = "申时";
        }
        if (hour == 17 || hour == 18) {
            SC = "酉时";
        }
        if (hour == 19 || hour == 20) {
            SC = "戌时";
        }
        if (hour == 21 || hour == 22) {
            SC = "亥时";
        }
        return SC;
    }


    //快捷键
    JLabel[] hotKeyGoodsListLabel = new JLabel[8];//物品图片
    JLabel[] hotKeyGoodsListLabelNum = new JLabel[8];//物品图片
    JLabel[] hotKeyGoodsListLabelFID = new JLabel[8];// 增加高亮F1-F8的显示
    private JLabel hotKeyBack;//快捷键物品栏
    FormsOnOffBtn hotKey;//缩放按钮
    public void hotKeyMethod() {
        for (int j = 0; j < hotKeyGoodsListLabelFID.length; ++j) {
            hotKeyGoodsListLabelFID[j] = new JLabel();
            this.add(hotKeyGoodsListLabelFID[j]);
            hotKeyGoodsListLabelNum[j] = new JLabel();
            hotKeyGoodsListLabelNum[j].setFont(new Font("宋体", Font.BOLD, 10));
            hotKeyGoodsListLabelNum[j].setForeground(Color.WHITE);
            this.add(hotKeyGoodsListLabelNum[j]);
            hotKeyGoodsListLabel[j] = new JLabel();
            hotKeyGoodsListLabel[j].setName("hot_" + j);
            hotKeyGoodsListLabel[j].addMouseListener(new HotKeyMouseListen(j, this));
            this.add(hotKeyGoodsListLabel[j]);


        }
    }

    //快捷键
    public void hotKeyImg() {
        String hotkeys = HotKeyMouseListen.readHotkey(ImageMixDeal.userimg.getRoleShow().getRole_id().toString());
        if(hotkeys!=null){
            for (int j = 0; j < hotKeyGoodsListLabelFID.length; ++j) {
                Map<String, String> hashMap = JSONObject.parseObject(hotkeys, Map.class);
                HotKeyMouseListen.keyMap=hashMap;
                String name = "hot_" + j;
                String value = hashMap.get(name);
                if (StrUtil.isNotBlank(value)) {
                    if (NumberUtil.isNumber(value)) {
                        int chaxuns = GoodsListFromServerUntil.chaxuns(Integer.parseInt(value));
                        if (chaxuns != -1) {
                            Goodstable goodstable = GoodsListFromServerUntil.Getgood(chaxuns);
                            if (goodstable != null) {
                                this.hotKeyGoodsListLabel[j].setIcon(CutButtonImage.getImage("img/item/" + goodstable.getSkin() + ".png", 40, 40));
                                HotKeyMouseListen mouseListener = (HotKeyMouseListen) hotKeyGoodsListLabel[j].getMouseListeners()[0];
                                mouseListener.setGoodstable(goodstable);
                                this.hotKeyGoodsListLabelFID[j].setIcon(new ImageIcon("inkImg/new/F" + j + ".png"));
                                hotKeyGoodsListLabelNum[j].setText(goodstable.getUsetime()+"");
                                String text = hotKeyGoodsListLabelNum[j].getText();
                                int x=290;
                                if(text!=null){
                                    x = text.length() == 1 ? 290 : text.length() == 2 ? 295 : text.length() == 3 ? 300 : 305;
                                }
                                hotKeyGoodsListLabelNum[j].setBounds(ScrenceUntil.Screen_x - x + j*40, ScrenceUntil.Screen_y - 62, 38, 38);
                            }
                        }
                    } else {
                        String s = value.split("_")[1];
                        Skill skill = UserMessUntil.getSkillId(s);
                        if (skill != null) {
                            this.hotKeyGoodsListLabel[j].setIcon(CutButtonImage.getImage("img/skill/wxs_" + skill.getSkillid() + ".png",33,33));
                            this.hotKeyGoodsListLabelFID[j].setIcon(new ImageIcon("inkImg/new/F" + j + ".png"));
                        }
                    }
                }
            }
        }
    }
    //快捷键 缩放
    public void showOrHideHotKey(boolean isHide) {
        try{
            hotKey.setIcons(CutButtonImage.cuts(isHide?"inkImg/new/kjlsxaj.png":"inkImg/new/kjlkzaj.png"));
            hotKey.setBounds(ScrenceUntil.Screen_x-(isHide?330:12), ScrenceUntil.Screen_y - 72, 12, 37);
            HotKeyMouseListen.isHide=!isHide;
            hotKeyBack.setVisible(isHide);
            for (int j = 0; j < hotKeyGoodsListLabelFID.length; ++j) {
                this.hotKeyGoodsListLabelFID[j].setVisible(isHide);
                this.hotKeyGoodsListLabel[j].setVisible(isHide);
                this.hotKeyGoodsListLabelNum[j].setVisible(isHide);
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public static FormsOnOffBtn getZuoqiBtn() {
        return zuoqiBtn;
    }

    public static void setZuoqiBtn(FormsOnOffBtn zuoqiBtn) {
        ZhuJpanel.zuoqiBtn = zuoqiBtn;
    }

    public static FormsOnOffBtn getFeixingBtn() {
        return feixingBtn;
    }

    public static void setFeixingBtn(FormsOnOffBtn feixingBtn) {
        ZhuJpanel.feixingBtn = feixingBtn;
    }

    public static FormsOnOffBtn getMapiconBtn1() {
        return mapiconBtn1;
    }

    public static void setMapiconBtn1(FormsOnOffBtn mapiconBtn1) {
        ZhuJpanel.mapiconBtn1 = mapiconBtn1;
    }

    public static FormsOnOffBtn getSystemBtn1() {
        return systemBtn1;
    }

    public static void setSystemBtn1(FormsOnOffBtn systemBtn1) {
        ZhuJpanel.systemBtn1 = systemBtn1;
    }

    public static FormsOnOffBtn getOutgame() {
        return outgame;
    }

    public static void setOutgame(FormsOnOffBtn outgame) {
        ZhuJpanel.outgame = outgame;
    }

    public static FormsOnOffBtn getOnlineServer() {
        return onlineServer;
    }

    public static void setOnlineServer(FormsOnOffBtn onlineServer) {
        ZhuJpanel.onlineServer = onlineServer;
    }

    public static FormsOnOffBtn getQiandao() {
        return qiandao;
    }

    public static void setQiandao(FormsOnOffBtn qiandao) {
        ZhuJpanel.qiandao = qiandao;
    }

    public static JLabel getMeng() {
        return meng;
    }

    public static void setMeng(JLabel meng) {
        ZhuJpanel.meng = meng;
    }

    public static JLabel getMeng1() {
        return meng1;
    }

    public static void setMeng1(JLabel meng1) {
        ZhuJpanel.meng1 = meng1;
    }

    public static JLabel getMeng2() {
        return meng2;
    }

    public static void setMeng2(JLabel meng2) {
        ZhuJpanel.meng2 = meng2;
    }

    public static JLabel getMeng3() {
        return meng3;
    }

    public static void setMeng3(JLabel meng3) {
        ZhuJpanel.meng3 = meng3;
    }

    public static JLabel getMeng4() {
        return meng4;
    }

    public static void setMeng4(JLabel meng4) {
        ZhuJpanel.meng4 = meng4;
    }

    public VipShopBtn getCaidan() {
        return caidan;
    }

    public void setCaidan(VipShopBtn caidan) {
        this.caidan = caidan;
    }


    public JLabel[] getHotKeyGoodsListLabel() {
        return hotKeyGoodsListLabel;
    }

    public void setHotKeyGoodsListLabel(JLabel[] hotKeyGoodsListLabel) {
        this.hotKeyGoodsListLabel = hotKeyGoodsListLabel;
    }

    public JLabel[] getHotKeyGoodsListLabelFID() {
        return hotKeyGoodsListLabelFID;
    }

    public void setHotKeyGoodsListLabelFID(JLabel[] hotKeyGoodsListLabelFID) {
        this.hotKeyGoodsListLabelFID = hotKeyGoodsListLabelFID;
    }


    public JLabel getHotKeyBack() {
        return hotKeyBack;
    }

    public void setHotKeyBack(JLabel hotKeyBack) {
        this.hotKeyBack = hotKeyBack;
    }

    public FormsOnOffBtn getHotKey() {
        return hotKey;
    }

    public void setHotKey(FormsOnOffBtn hotKey) {
        this.hotKey = hotKey;
    }

    public JLabel[] getHotKeyGoodsListLabelNum() {
        return hotKeyGoodsListLabelNum;
    }

    public void setHotKeyGoodsListLabelNum(JLabel[] hotKeyGoodsListLabelNum) {
        this.hotKeyGoodsListLabelNum = hotKeyGoodsListLabelNum;
    }

    public static Goodstable getGoodstableAl() {
        return goodstableAl;
    }

    public static void setGoodstableAl(Goodstable goodstableAl) {
        ZhuJpanel.goodstableAl = goodstableAl;
    }

    public JLabel getRolehp() {
        return rolehp;
    }

    public void setRolehp(JLabel rolehp) {
        this.rolehp = rolehp;
    }

    public JLabel getRolemp() {
        return rolemp;
    }

    public void setRolemp(JLabel rolemp) {
        this.rolemp = rolemp;
    }

    public JLabel getRoleexe() {
        return roleexe;
    }

    public void setRoleexe(JLabel roleexe) {
        this.roleexe = roleexe;
    }

    public JLabel getBbhp() {
        return bbhp;
    }

    public void setBbhp(JLabel bbhp) {
        this.bbhp = bbhp;
    }

    public JLabel getBbmp() {
        return bbmp;
    }

    public void setBbmp(JLabel bbmp) {
        this.bbmp = bbmp;
    }

    public JLabel getBbexe() {
        return bbexe;
    }

    public void setBbexe(JLabel bbexe) {
        this.bbexe = bbexe;
    }

    public static int getUseGoodsType() {
        return UseGoodsType;
    }

    public static void setUseGoodsType(int useGoodsType) {
        UseGoodsType = useGoodsType;
    }

    public static Goodstable getNedangoods() {
        return Nedangoods;
    }

    public static void setNedangoods(Goodstable nedangoods) {
        Nedangoods = nedangoods;
    }

    public JLabel getjLabelSendMes() {
        return jLabelSendMes;
    }

    public void setjLabelSendMes(JLabel jLabelSendMes) {
        this.jLabelSendMes = jLabelSendMes;
    }

    public static FormsOnOffBtn getKnapsackBtn() {
        return knapsackBtn;
    }

    public static void setKnapsackBtn(FormsOnOffBtn knapsackBtn) {
        ZhuJpanel.knapsackBtn = knapsackBtn;
    }

    public static MouseStyleBtn getGroupBtn() {
        return groupBtn;
    }

    public static void setGroupBtn(MouseStyleBtn groupBtn) {
        ZhuJpanel.groupBtn = groupBtn;
    }

    public static MouseStyleBtn getGetBtn() {
        return getBtn;
    }

    public static void setGetBtn(MouseStyleBtn getBtn) {
        ZhuJpanel.getBtn = getBtn;
    }

    public static FormsOnOffBtn getFriendsBtn() {
        return friendsBtn;
    }

    public static void setFriendsBtn(FormsOnOffBtn friendsBtn) {
        ZhuJpanel.friendsBtn = friendsBtn;
    }

    public static FormsOnOffBtn getGangBtn() {
        return gangBtn;
    }

    public static void setGangBtn(FormsOnOffBtn gangBtn) {
        ZhuJpanel.gangBtn = gangBtn;
    }

    public static SmallIconBtn getLabbottom() {
        return labbottom;
    }

    public static void setLabbottom(SmallIconBtn labbottom) {
        ZhuJpanel.labbottom = labbottom;
    }

    public static SmallIconBtn getLabtop() {
        return labtop;
    }

    public static void setLabtop(SmallIconBtn labtop) {
        ZhuJpanel.labtop = labtop;
    }

    public static SmallIconBtn getLabstar() {
        return labstar;
    }

    public static void setLabstar(SmallIconBtn labstar) {
        ZhuJpanel.labstar = labstar;
    }

    public static SmallIconBtn getLabadd() {
        return labadd;
    }

    public static void setLabadd(SmallIconBtn labadd) {
        ZhuJpanel.labadd = labadd;
    }

    public static SmallIconBtn getLabminus() {
        return labminus;
    }

    public static void setLabminus(SmallIconBtn labminus) {
        ZhuJpanel.labminus = labminus;
    }

    public static JLabel getxAndY() {
        return xAndY;
    }

    public static void setxAndY(JLabel xAndY) {
        ZhuJpanel.xAndY = xAndY;
    }

    public JLabel getLabnotice() {
        return labnotice;
    }

    public void setLabnotice(JLabel labnotice) {
        this.labnotice = labnotice;
    }

    public VipShopBtn getRechargeBtn() {
        return rechargeBtn;
    }

    public void setRechargeBtn(VipShopBtn rechargeBtn) {
        this.rechargeBtn = rechargeBtn;
    }

    public VipShopBtn getVipShopBtn() {
        return vipShopBtn;
    }

    public void setVipShopBtn(VipShopBtn vipShopBtn) {
        this.vipShopBtn = vipShopBtn;
    }

    public VipShopBtn getOddsBtn() {
        return oddsBtn;
    }

    public void setOddsBtn(VipShopBtn oddsBtn) {
        this.oddsBtn = oddsBtn;
    }

    public VipShopBtn getShowVipBtn() {
        return showVipBtn;
    }

    public void setShowVipBtn(VipShopBtn showVipBtn) {
        this.showVipBtn = showVipBtn;
    }

    public TaskGuideView getTaskGuideView() {
        return taskGuideView;
    }

    public TeamPanelBtn getBtnOperation() {
        return btnOperation;
    }

    public void setBtnOperation(TeamPanelBtn btnOperation) {
        this.btnOperation = btnOperation;
    }

    public TeamPanelBtn getBtnPlatform() {
        return btnPlatform;
    }

    public void setBtnPlatform(TeamPanelBtn btnPlatform) {
        this.btnPlatform = btnPlatform;
    }

    public List<VipShopBtn> getBtnListVicon() {
        return btnListVicon;
    }

    public void setBtnListVicon(List<VipShopBtn> btnListVicon) {
        this.btnListVicon = btnListVicon;
    }

    public VipShopBtn getchongjiBtn() {
        return chongjiBtn;
    }

    public void setchongjiBtn(VipShopBtn chongjiBtn) {
        this.chongjiBtn = chongjiBtn;
    }

    public VipShopBtn getcontinuousBtn() {
        return continuousBtn;
    }

    public void setcontinuousBtn(VipShopBtn continuousBtn) {
        this.continuousBtn = continuousBtn;
    }

    public JLabel getShopingMenu() {
        return ShopingMenu;
    }


    public JLabel getDrawMenu() {
        return DrawMenu;
    }

    public void setDrawMenu(JLabel drawMenu) {
        DrawMenu = drawMenu;
    }

    public static JLabel getTimemiao() {
        return Timemiao;
    }

    public static void setTimemiao(JLabel timemiao) {
        Timemiao = timemiao;
    }

    public JLabel getLowerRightImgBack() {
        return lowerRightImgBack;
    }

    public void setLowerRightImgBack(JLabel lowerRightImgBack) {
        this.lowerRightImgBack = lowerRightImgBack;
    }

    public JLabel getjLabelLeftMes() {
        return jLabelLeftMes;
    }

    public void setjLabelLeftMes(JLabel jLabelLeftMes) {
        this.jLabelLeftMes = jLabelLeftMes;
    }

    public static JLabel getLabbackground() {
        return labbackground;
    }

    public static void setLabbackground(JLabel labbackground) {
        ZhuJpanel.labbackground = labbackground;
    }


    public static JLabel getJiaqun() {
        return jiaqun;
    }

    public static void setJiaqun(JLabel jiaqun) {
        ZhuJpanel.jiaqun = jiaqun;
    }

    public static FormsOnOffBtn getChildBtn() {
        return childBtn;
    }

    public static void setChildBtn(FormsOnOffBtn childBtn) {
        ZhuJpanel.childBtn = childBtn;
    }

    public static FormsOnOffBtn getPetBtn() {
        return petBtn;
    }

    public static void setPetBtn(FormsOnOffBtn petBtn) {
        ZhuJpanel.petBtn = petBtn;
    }

    public static FormsOnOffBtn getTaskBtn() {
        return taskBtn;
    }

    public static void setTaskBtn(FormsOnOffBtn taskBtn) {
        ZhuJpanel.taskBtn = taskBtn;
    }

    public static FormsOnOffBtn getSystemBtn() {
        return systemBtn;
    }

    public static void setSystemBtn(FormsOnOffBtn systemBtn) {
        ZhuJpanel.systemBtn = systemBtn;
    }

    public static FormsOnOffBtn getMapiconBtn() {
        return mapiconBtn;
    }

    public static void setMapiconBtn(FormsOnOffBtn mapiconBtn) {
        ZhuJpanel.mapiconBtn = mapiconBtn;
    }

    public static FormsOnOffBtn getCBGBtn() {
        return CBGBtn;
    }

    public static void setCBGBtn(FormsOnOffBtn CBGBtn) {
        ZhuJpanel.CBGBtn = CBGBtn;
    }

    public static FormsOnOffBtn getRanklistBtn() {
        return RanklistBtn;
    }

    public static void setRanklistBtn(FormsOnOffBtn ranklistBtn) {
        RanklistBtn = ranklistBtn;
    }

    public static FormsOnOffBtn getGuideBtn() {
        return GuideBtn;
    }

    public static void setGuideBtn(FormsOnOffBtn guideBtn) {
        GuideBtn = guideBtn;
    }

    public static FormsOnOffBtn getTJBtn() {
        return TJBtn;
    }

    public static void setTJBtn(FormsOnOffBtn TJBtn) {
        ZhuJpanel.TJBtn = TJBtn;
    }

    public static FormsOnOffBtn getHuo() {
        return huo;
    }

    public static void setHuo(FormsOnOffBtn huo) {
        ZhuJpanel.huo = huo;
    }

    public static FormsOnOffBtn getDangpu() {
        return Dangpu;
    }

    public static void setDangpu(FormsOnOffBtn dangpu) {
        Dangpu = dangpu;
    }

    public static FormsOnOffBtn getHeixin() {
        return Heixin;
    }

    public static void setHeixin(FormsOnOffBtn heixin) {
        Heixin = heixin;
    }

    public static FormsOnOffBtn getZahuo() {
        return Zahuo;
    }

    public static void setZahuo(FormsOnOffBtn zahuo) {
        Zahuo = zahuo;
    }

    public static FormsOnOffBtn getDangqu() {
        return Dangqu;
    }

    public static void setDangqu(FormsOnOffBtn dangqu) {
        Dangqu = dangqu;
    }

    public static FormsOnOffBtn getShuang() {
        return Shuang;
    }

    public static void setShuang(FormsOnOffBtn shuang) {
        Shuang = shuang;
    }

    public static FormsOnOffBtn getYao() {
        return yao;
    }

    public static void setYao(FormsOnOffBtn yao) {
        ZhuJpanel.yao = yao;
    }

    public static FormsOnOffBtn getJineng() {
        return jineng;
    }

    public static void setJineng(FormsOnOffBtn jineng) {
        ZhuJpanel.jineng = jineng;
    }

    public static JLabel getPetlehead() {
        return petlehead;
    }

    public static void setPetlehead(JLabel petlehead) {
        ZhuJpanel.petlehead = petlehead;
    }

    public static FormsOnOffBtn getZhiliao() {
        return Zhiliao;
    }

    public static void setZhiliao(FormsOnOffBtn zhiliao) {
        Zhiliao = zhiliao;
    }

    public static FormsOnOffBtn getLiao() {
        return liao;
    }

    public static void setLiao(FormsOnOffBtn liao) {
        ZhuJpanel.liao = liao;
    }

    public static FormsOnOffBtn getGui() {
        return gui;
    }

    public static void setGui(FormsOnOffBtn gui) {
        ZhuJpanel.gui = gui;
    }

    public static FormsOnOffBtn getXin() {
        return xin;
    }

    public static void setXin(FormsOnOffBtn xin) {
        ZhuJpanel.xin = xin;
    }

    public static FormsOnOffBtn getQun() {
        return qun;
    }

    public static void setQun(FormsOnOffBtn qun) {
        ZhuJpanel.qun = qun;
    }

    public static FormsOnOffBtn getComplainBtn() {
        return complainBtn;
    }

    public static void setComplainBtn(FormsOnOffBtn complainBtn) {
        ZhuJpanel.complainBtn = complainBtn;
    }

    public static FormsOnOffBtn getProtectBtn() {
        return protectBtn;
    }

    public static void setProtectBtn(FormsOnOffBtn protectBtn) {
        ZhuJpanel.protectBtn = protectBtn;
    }

    public static FormsOnOffBtn getPalBtn() {
        return palBtn;
    }

    public static void setPalBtn(FormsOnOffBtn palBtn) {
        ZhuJpanel.palBtn = palBtn;
    }

    public static FormsOnOffBtn getFindBtn() {
        return findBtn;
    }

    public static void setFindBtn(FormsOnOffBtn findBtn) {
        ZhuJpanel.findBtn = findBtn;
    }

    public static FormsOnOffBtn getArenaBtn() {
        return arenaBtn;
    }

    public static void setArenaBtn(FormsOnOffBtn arenaBtn) {
        ZhuJpanel.arenaBtn = arenaBtn;
    }

    public static MouseStyleBtn getPkBtn() {
        return pkBtn;
    }

    public static void setPkBtn(MouseStyleBtn pkBtn) {
        ZhuJpanel.pkBtn = pkBtn;
    }

    public static MouseStyleBtn getTransactionBtn() {
        return transactionBtn;
    }

    public static void setTransactionBtn(MouseStyleBtn transactionBtn) {
        ZhuJpanel.transactionBtn = transactionBtn;
    }

    public ChoseNoticeMouslisten getChoseNoticeMouslisten() {
        return choseNoticeMouslisten;
    }

    public void setChoseNoticeMouslisten(ChoseNoticeMouslisten choseNoticeMouslisten) {
        this.choseNoticeMouslisten = choseNoticeMouslisten;
    }

    public FightingBtn getFashu() {
        return fashu;
    }

    public void setFashu(FightingBtn fashu) {
        this.fashu = fashu;
    }

    public FightingBtn getDaoju() {
        return daoju;
    }

    public void setDaoju(FightingBtn daoju) {
        this.daoju = daoju;
    }

    public FightingBtn getFangyu() {
        return fangyu;
    }

    public void setFangyu(FightingBtn fangyu) {
        this.fangyu = fangyu;
    }

    public FightingBtn getBaohu() {
        return baohu;
    }

    public void setBaohu(FightingBtn baohu) {
        this.baohu = baohu;
    }

    public FightingBtn getZhaohuan() {
        return zhaohuan;
    }

    public void setZhaohuan(FightingBtn zhaohuan) {
        this.zhaohuan = zhaohuan;
    }

    public FightingBtn getZhaohui() {
        return zhaohui;
    }

    public void setZhaohui(FightingBtn zhaohui) {
        this.zhaohui = zhaohui;
    }

    public FightingBtn getBuzhua() {
        return buzhua;
    }

    public void setBuzhua(FightingBtn buzhua) {
        this.buzhua = buzhua;
    }

    public FightingBtn getTaopao() {
        return taopao;
    }

    public void setTaopao(FightingBtn taopao) {
        this.taopao = taopao;
    }

    public FightingBtn getRenshu() {
        return renshu;
    }

    public void setRenshu(FightingBtn renshu) {
        this.renshu = renshu;
    }

    public VipShopBtn getChongjiBtn() {
        return chongjiBtn;
    }

    public void setChongjiBtn(VipShopBtn chongjiBtn) {
        this.chongjiBtn = chongjiBtn;
    }

    public VipShopBtn getContinuousBtn() {
        return continuousBtn;
    }

    public void setContinuousBtn(VipShopBtn continuousBtn) {
        this.continuousBtn = continuousBtn;
    }

    public void setTaskGuideView(TaskGuideView taskGuideView) {
        this.taskGuideView = taskGuideView;
    }

    public JLabel[] getTeamHeads() {
        return teamHeads;
    }

    public void setTeamHeads(JLabel[] teamHeads) {
        this.teamHeads = teamHeads;
    }

    public TeamPanelBtn[] getTeamOperations() {
        return teamOperations;
    }

    public void setTeamOperations(TeamPanelBtn[] teamOperations) {
        this.teamOperations = teamOperations;
    }

    public static Sprite getMall() {
        return Mall;
    }

    public static void setMall(Sprite mall) {
        Mall = mall;
    }

    public static Sprite getDraw() {
        return Draw;
    }

    public static void setDraw(Sprite draw) {
        Draw = draw;
    }

    public static Sprite getBox() {
        return Box;
    }

    public static void setBox(Sprite box) {
        Box = box;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public static FormsOnOffBtn getDui() {
        return dui;
    }

    public static void setDui(FormsOnOffBtn dui) {
        ZhuJpanel.dui = dui;
    }


    public static List<Feixing> getListFeixing() {
        return ListFeixing;
    }

    public static void setListFeixing(List<Feixing> listFeixing) {
        ListFeixing = listFeixing;
    }

    public VipShopBtn getQiehuan() {
        return qiehuan;
    }

    public void setQiehuan(VipShopBtn qiehuan) {
        this.qiehuan = qiehuan;
    }

    public static FormsOnOffBtn getLadderPanelBtn() {
        return ladderPanelBtn;
    }

    public static void setLadderPanelBtn(FormsOnOffBtn ladderPanelBtn) {
        ZhuJpanel.ladderPanelBtn = ladderPanelBtn;
    }

    public VipShopBtn getShixiaoBtn() {
        return shixiaoBtn;
    }

    public void setShixiaoBtn(VipShopBtn shixiaoBtn) {
        this.shixiaoBtn = shixiaoBtn;
    }
}
