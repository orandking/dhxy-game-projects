package com.tool.btn;

import java.awt.Color;
import java.awt.Desktop;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.imageio.ImageIO;

import com.tool.image.ManimgAttribute;
import org.cbg.bean.SearchGoodsBean;
import org.cbg.frame.TrslationMainJframe;
import org.come.Frame.*;
import org.come.Jpanel.*;
import org.come.action.MapAction;
import org.come.bean.AllNpcBean;
import org.come.bean.ApplyQianDao;
import org.come.bean.NpcInfoBean;
import org.come.daily.JframeDailyMain;
import org.come.entity.Baby;
import org.come.kuaijiejian.HotKeyMouseListen;
import org.come.model.Shop;
import org.come.npc.NpcShop;
import org.come.qiandao.QianDaoJframe;
import org.come.socket.Agreement;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;
import org.come.until.*;

import com.tool.PanelDisplay.RolePanelShow;
import com.tool.image.ImageMixDeal;
import com.tool.imagemonitor.NpcMonitor;
import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;

import come.tool.JDialog.TiShiUtil;

public class FormsOnOffBtn extends MoBanBtn {

	private static final long serialVersionUID = 7822149256715030997L;

	private int formsid;

    private int x;
    private int y;
    private String text;
    
    public FormsOnOffBtn(String iconpath, int type, int id) {
        super(iconpath, type);
        // TODO Auto-generated constructor stub
        this.formsid = id;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (text != null) {
        	g.setFont(UIUtils.TEXT_FONT);
        	g.setColor(this.colors[type]);
        	if (this.type == 2) {
        		g.drawString(text, x , y );
        	} else {
        		g.drawString(text, x, y);
        	}
        }
    }

    public FormsOnOffBtn(String iconpath, int type, Color[] colors, String text, int id) {
        // TODO Auto-generated constructor stub
        super(iconpath, type, colors);
        this.formsid = id;
        this.text = text;
        File file = new File(iconpath);
        BufferedImage src;
        try {
            src = ImageIO.read(file);
            int destWidth = src.getWidth();
            if(id==807){
                int destHeight = src.getHeight();
                this.x = destWidth ;
                this.y = destHeight ;
            } else if(id==401||id==7){
                int destHeight = src.getHeight() / 3;
                this.x = id==7?(destWidth - 12) / 2-5:(destWidth - 12) / 2-10;
                this.y = destHeight / 2 + 3;
            }else if(id==68||id==105||id==60||id==40||id==806){//左上角双字体位置
                int destHeight = src.getHeight() / 3;
                this.x = (destWidth - 12) / 2-6;
                this.y = destHeight / 2 + 5;
            }else if(id==50||id==108||id==109||id==6||id==78||id==79||id==90||id==691){//系统设置字体位置
                int destHeight = src.getHeight() / 3;
                this.x = (destWidth - 12) / 2-14;
                this.y = destHeight / 2 + 5;
            }else if(id>=889&&id<=891){
                int destHeight = src.getHeight() / 3;
                this.x = (destWidth - 12) / 2-14;
                this.y = destHeight / 2 + 5;
            }else{
                int destHeight = src.getHeight() / 3;
                this.x = (destWidth - 12) / 2;
                this.y = destHeight / 2 + 3;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void chooseyes() {
        // TODO Auto-generated method stub

    }

    @Override
    public void chooseno() {
        // TODO Auto-generated method stub

    }

    @Override
    public void nochoose(MouseEvent e) {
        // TODO Auto-generated method stub
        if (FormsManagement.getInternalForm3(formsid) != null) {
            if (formsid == 2) {
                ZhuJpanel.setUseGoodsType(0);
                FormsManagement.HideForm(912);//批量使用物品
            }
            if (formsid == 14) {
                String send = Agreement.getAgreement().TransStateAgreement("2");
                SendMessageUntil.toServer(send);
                return;
            }
            if (formsid == 16 || formsid == 15) {
                FormsManagement.HideForm(formsid == 16 ? 15 : 16);
            } else if (formsid == 47) {
                ZhuJpanel.setNedangoods(null);// 清空选中的内丹
            }
    		
    		FormsManagement.HideForm(formsid);
            // 关闭音效
            Music.addyinxiao("关闭窗口.mp3");
            return;
        }
        //所有npc
        AllNpcBean allNpcBean = UserMessUntil.getAllNpcBean();
        Map<String, NpcInfoBean> allNpcInfo = allNpcBean.getAllNpcInfo();
        NpcInfoBean npcInfoBean=null;
        switch (formsid) {
        case 0:
            RolePanelShow.Show();//人物面板
            break;
        case 1://孩子
            Baby baby = UserMessUntil.getbaby(TestChildJframe.getTestChildJframe().getTestChildJpanel().getBabyid());
            TestChildJframe.getTestChildJframe().getTestChildJpanel().ShowBaby(baby);
            FormsManagement.showForm(1);
            break;
        case 2://打开背包
            ZhuJpanel.setUseGoodsType(0);
            FormsManagement.showForm(2);
            break;
        case 3://任务栏
            FormsManagement.showForm(3);
            TesttaskJframe.getTesttaskJframe().getJtask().showTaskMethod(true);
            break;
        case 4://大话精灵
            MessagrFlagUntil.ReceiveFriend();
            break;
        case 5://竞技
            String oneArenaSendmes = Agreement.getAgreement().oneArenaAgreement("1");
            SendMessageUntil.toServer(oneArenaSendmes);
            break;
        case 6://天梯
            FormsManagement.showForm(605);
            //查询天梯排名
            SendMessageUntil.toServer(Agreement.getAgreement().pankinglistAgreement("8-1"));
            break;
        case 48://帮派
            Show();
            break;
        case 7:
            FormsManagement.showForm(7);
            // 向服务器发送消息请求坐骑列表
            String sendmes = Agreement.getAgreement().MountAgreement();
            SendMessageUntil.toServer(sendmes);
            break;
        case 22: //打开小地图
            TestsmallmapJframe.getTestsmallmapJframe().setLocation(70, 80);
            FormsManagement.showForm(formsid);
            TestsmallmapJframe.getTestsmallmapJframe().getTestsmallmapJpanel().extracted(TestsmallmapJframe.getTestsmallmapJframe().getChuansongNum());//小地图
            break;
        case 23:
            String npctype3 = "14";
            List<Shop> npcshop3 = UserMessUntil.getNpcshop().getNpcShopMap().get(npctype3);
            ShoppingBuyJframe.getShoppingBuyJframe().getShoppingBuyJpanel().showshop(npcshop3, npctype3, null);
            FormsManagement.showForm(23);
            break;
        case 24:
            String npctype1 = "9";
			List<Shop> npcshop1 = UserMessUntil.getNpcshop().getNpcShopMap().get(npctype1);
			ShoppingBuyJframe.getShoppingBuyJframe().getShoppingBuyJpanel().showshop(npcshop1, npctype1, null);
			FormsManagement.showForm(23);
            break;
        case 60:
            // // 展示超级富豪榜
            // 向服务器发送请求排行榜数据
            String mes = Agreement.getAgreement().pankinglistAgreement("1");
            SendMessageUntil.toServer(mes);
            break;
        case 39://治疗宝宝
            MapAction.npcmenuAction.get(NpcMenuUntil.getCurerolesumming()).menuControl("治疗");
            break;
        case 40://每日活动面板
            if (FormsManagement.getInternalForm2(40) != null) {
                ActivityJframe.getActivityJframe().getActivityJpanel().refreshView();
            }
            FormsManagement.showForm(formsid);
            break;
        case 78:
            /** 展示藏宝阁窗口 */
                FormsManagement.showForm(78);
            /**
             * 向服务器获取最新上架的物品信息 1、初始化协议 2、修改搜索类型(0、首页最新上架页面 1、首页 2、大话币 3、道具 4、召唤兽
             * 5、装备 6、灵宝 7、公示期 8、收藏 9、我要卖之已寄售品) 3、当前页码(默认为1) 4、转换为json字符串
             * 5、上传给服务器
             */
            SearchGoodsBean searchGoodsBean = new SearchGoodsBean();
            searchGoodsBean.setSaletype(1);
            searchGoodsBean.setPageNum(1);
            String msg = Agreement.getAgreement().searchGoodsAgreement(
                    GsonUtil.getGsonUtil().getgson().toJson(searchGoodsBean));
            SendMessageUntil.toServer(msg);
            TrslationMainJframe.getTrslationMainJframe().setPanelOpen(0);
            break;
        case 79:
            if(!QianDaoJframe.qianDaoJframeJframe().isVisible()){
                FormsManagement.showForm(125);//签到
                ApplyQianDao applyQianDao=new ApplyQianDao();
                applyQianDao.setType(1);
                String sendmes2 = Agreement.getAgreement().APPQIANDAOAgreement(GsonUtil.getGsonUtil().getgson().toJson(applyQianDao));
                SendMessageUntil.toServer(sendmes2);
            }else{
                FormsManagement.HideForm(125);
                Music.addyinxiao("关闭窗口.mp3");
            }
            break;
        case 90://活动列表:暂无数据需修复
//            JframeDailyMain.getJframeDailyMain().getJpanelDailyMain().getEventMap(-1);
            FormsManagement.showForm(90);//新物品兑换
            break;
        case 91://投诉
            complainOpenWeb();
            break;
        case 99://绑定手机
            FormsManagement.showForm(99);
            IphoneVerifyFrame.getIphoneVerifyFrame().getIphoneVerifyPanel().changeMenu(-1);
            break;
        case 100://记录战斗消耗
            FormsManagement.showForm(128);
            break;
        case 105://伙伴系统
            PartnerJframe.getPartnerJframe().getPartnerMainJpanel().addPartnerUnit();
            break;
        case 106://坐骑按钮
            ZhuFrame.getZhuJpanel().showIsFeiBtn(0);
            break;
        case 107://系统按钮 //系统设置模块========
            ZhuFrame.getZhuJpanel().showIsFeiBtn(1);
            break;
        case 108://退出游戏
            System.exit(0);
            break;
        case 109://在线客服
            String url1 = "tencent://Message/?Uin=717329786&websiteName=www.oicqzone.com&Menu=yes";
            try {
                Desktop.getDesktop().browse(new URI(url1));
            } catch (Exception exception) {
            }
            break;
        case 111: //试炼幻境
        	DreamlandTrialMainJframe.getDreamlandTrialMainJframe().getDreamlandTrialMainJpanel().showLvlTier(1);
        	FormsManagement.showForm(111);
        	return;
        case 401: //飞行器
            FormsManagement.showForm(401);
            SendMessageUntil.toServer(Agreement.getAgreement().FlyAgreement());
            break;
        case 801: //杂货商
        	String npctype = "5";
			List<Shop> npcshop = UserMessUntil.getNpcshop().getNpcShopMap().get(npctype);
			ShoppingBuyJframe.getShoppingBuyJframe().getShoppingBuyJpanel().showshop(npcshop, npctype, null);
			FormsManagement.showForm(23);
            break;
        case 802: //黑心商人
        	GiveJpanel giveJpanel = GiveJframe.getGivejframe().getGivejpanel();
     		if (FormsManagement.getframe(12).isVisible()) {
     			ZhuFrame.getZhuJpanel().addPrompt("您当前状态不可操作,请稍后再试！");
     			return;
     		}
            npcInfoBean = allNpcInfo.get("400256");
        	giveJpanel.giveShow(new ManimgAttribute(npcInfoBean));
        	break;
        case 803://一键清包
			OptionsJframe.getOptionsJframe().getOptionsJpanel().
			showBox(TiShiUtil.ClearAllGood, null,"#W此功能为#R一键清包#W，会将#Y当前打开的物品栏#W中的非加锁物品全部丢弃，你确定要这么操作吗? #R（注意，物品丢弃后无法找回！）");
			break;
        case 804:  // 整理背包（除了第一页背包全部整理	,排序规则按照物品类型
    	    GoodsListFromServerUntil.zhengli();
            break;
        case 805:  // 整理背包（除了第一页背包全部整理	,排序规则按照物品类型
    	    DDGoodUntil.zhengli();
            break;
        case 806:  // 双倍领取
            NpcMonitor.npc(allNpcInfo.get("300014"));
//            NpcMonitor.npc(ImageMixDeal.getNpc("300014"));
            break;
        case 809:  // 小鬼任务
            NpcMonitor.npc(allNpcInfo.get("400259"));
            break;
        case 808:  // 新手任务
            NpcMonitor.npc(allNpcInfo.get("400258"));
            break;
        case 810://一件回收绑玉
            OptionsJframe.getOptionsJframe().getOptionsJpanel().
            showBox(TiShiUtil.HuiShouAllGood, null,"#W此功能为#R一键回收#W，会将#Y背包#W中的非加锁且可回收的物品全部回收成绑玉，你确定要这么操作吗? #R（注意，物品回收后无法找回！）");
            break;
        case 811:  //
//            if (FormsManagement.getInternalForm2(811) != null) {
//                ActivityJframe.getActivityJframe().getActivityJpanel().refreshView();
//            }
//            FormsManagement.showForm(formsid);
//            String url1 = "https://qm.qq.com/cgi-bin/qm/qr?k=eqpwS2CObyWwjWvXrNWHiGAT3ktxLVM9";
//            try {
//                Desktop.getDesktop().browse(new URI(url1));
//            } catch (Exception exception) {
//            }
            break;
        case 52://聊表情包
            FormsManagement.showForm(52);
            return;
        case 888://快捷键
            ZhuFrame.getZhuJpanel().showOrHideHotKey(HotKeyMouseListen.isHide);
            return;
        case 889://累计充值
            QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getVipShopJpanel().setVisible(true);
            QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getVipShopJpanel().getShop();
            if(QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getContinuousRechargeJpanel()!=null)
                QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getContinuousRechargeJpanel().setVisible(false);
            if(QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getEverydayRechargeJpanel()!=null)
                QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getEverydayRechargeJpanel().setVisible(false);
            QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getLianxu().setVisible(false);
            QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getDayChongzhi().setVisible(false);
            return;
        case 890://连续充值
            if(QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getContinuousRechargeJpanel()==null){
                ContinuousRechargeJpanel continuousRechargeJpanel = new ContinuousRechargeJpanel();
                continuousRechargeJpanel.setBounds(0,0,550,290);
                QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().setContinuousRechargeJpanel(continuousRechargeJpanel);
                QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().add(continuousRechargeJpanel);
            }else{
                QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getContinuousRechargeJpanel().setVisible(true);
                QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getContinuousRechargeJpanel().getGoods();
            }
            if(QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getVipShopJpanel()!=null)
                QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getVipShopJpanel().setVisible(false);
            if(QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getEverydayRechargeJpanel()!=null)
                QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getEverydayRechargeJpanel().setVisible(false);
            QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getLianxu().setVisible(true);
            QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getDayChongzhi().setVisible(false);
            return;
        case 891://每日礼包
            if(QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getVipShopJpanel()!=null)
                QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getVipShopJpanel().setVisible(false);
            if(QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getContinuousRechargeJpanel()!=null)
                QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getContinuousRechargeJpanel().setVisible(false);
            if(QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getEverydayRechargeJpanel()==null){
                EverydayRechargeJpanel everydayRechargeJpanel=new EverydayRechargeJpanel();
                everydayRechargeJpanel.setBounds(0,0,550,290);
                QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().setEverydayRechargeJpanel(everydayRechargeJpanel);
                QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().add(everydayRechargeJpanel);
            }else{
                QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getEverydayRechargeJpanel().setVisible(true);
                QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getEverydayRechargeJpanel().getGoods();
            }
            QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getLianxu().setVisible(false);
            QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getDayChongzhi().setVisible(true);
            return;
        default:
            FormsManagement.showForm(formsid);//默认召唤兽面板
            break;
        }
        // 打开面板
        Music.addyinxiao("开关窗口.mp3");
    }

    /** 传递参数发送给问题反馈页面 */
    public void complainOpenWeb() {
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("roleName", ImageMixDeal.userimg.getRoleShow().getRolename());
        params.put("roleAccount", RoleData.getRoleData().getLoginResult().getUserName());
        /** zrikka 2020 0414 **/
//        params.put("roleQuid", GameClient.potAndIpStrings[5]);
//        params.put("roleQuid", GameClient.potAndIpStrings[5]);
        /***/
        String url = "http://www.dongmengzhongchou.com:8080/question";
        StringBuffer sb = new StringBuffer();
        sb.append(url);
        sb.append("?");
        if (params != null) {
            // 将哈希表参数转化为字符串
            for (Entry<String, Object> e : params.entrySet()) {
                sb.append(e.getKey());
                sb.append("=");
                sb.append(e.getValue());
                sb.append("&");
            }
            sb = sb.deleteCharAt(sb.length() - 1);
        }
        String stringParams = sb.toString();
        Desktop desktop = Desktop.getDesktop();
        try {
            desktop.browse(new URI(stringParams));
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (URISyntaxException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public static void Show() {
        // TODO Auto-generated method stub
        if (ImageMixDeal.userimg.getRoleShow().getGang_id() == null
                || ImageMixDeal.userimg.getRoleShow().getGang_id().intValue() == 0) {
            ZhuFrame.getZhuJpanel().addPrompt2("你没有帮派!");
            return;
        }
        if (FormsManagement.getframe(48).isVisible()) {
            FormsManagement.HideForm(48);
            return;
        }
        String senmes = Agreement.getAgreement().IntogangAgreement(
                ImageMixDeal.userimg.getRoleShow().getGang_id().toString());
        // 向服务器发送信息
        SendMessageUntil.toServer(senmes);
    }
}