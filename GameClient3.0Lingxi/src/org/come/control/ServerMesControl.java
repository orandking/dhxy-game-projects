package org.come.control;

import java.io.IOException;
import java.io.UnsupportedEncodingException;

import com.gl.util.Hahahaha;
import org.come.Frame.ExitGameTipJframe;
import org.come.Frame.OptionsJframe;
import org.come.action.FromServerAction;
import org.come.action.MapAction;
import org.come.bean.ConfirmBean;
import org.come.socket.Agreement;
import org.come.socket.AgreementUtil;
import org.come.socket.SendMessageUntil;
import org.come.until.*;

import come.tool.JDialog.TiShiUtil;

/**
 * 黄建彬 处理服务器返回的信息
 */
public class ServerMesControl implements FromServerAction {
	//TODO 向服务端发送消息
    @Override
    public void controlMessFromServer(String mes, String type) {
        String ab = mes.substring(0, 4);
        String ReceiveMes = null;
        FromServerAction action = MapAction.serverAction.get(ab);
        if (action != null) {
            if (ab.equals(AgreementUtil.move) || ab.equals(AgreementUtil.fightround)
                    || ab.equals(AgreementUtil.fightingroundend) || ab.equals(AgreementUtil.battlestate)) {
                ReceiveMes = mes.substring(6);
                action.controlMessFromServer(ReceiveMes, ab);
                System.out.println("接收后解密的四大数据:"+mes);
                System.out.println("action:" + MapAction.serverAction.get(ab).getClass());
                // 向服务器发送信息
//                mes = Agreement.getAgreement().MonitorAgreement(3, mes);
//                SendMessageUntil.toServer(mes);

            } else {
                // 向服务器发送信息
                mes = Agreement.getAgreement().MonitorAgreement(0, mes);
                SendMessageUntil.toServer(mes);
                JmSum.xiugaiqi();
            }
            return;
        }
//        System.out.println("接收的数据:"+mes);
        mes = NewAESUtil.AESJDKDncode(mes);
        
        System.out.println("接收后解密的数据:"+mes);
        if (mes == null) {
            System.out.println("空数据");
            return;
        }
        int wz = mes.indexOf("//");
        if (wz == -1) {
            return;
        }
        ReceiveMes = mes.substring(wz + 2);
        ab = mes.substring(0, wz);
        if(MapAction.serverAction.get(ab)!=null) {
            System.out.println("action:" + MapAction.serverAction.get(ab).getClass());
        }
        switch (ab) {
        case "richm":// 展示点击
            // 中量级数据广播
            MapAction.serverAction.get(AgreementUtil.richM).controlMessFromServer(ReceiveMes, ab);
            break;
        case "middle":// 中量级数据广播
            MapAction.serverAction.get(AgreementUtil.middle).controlMessFromServer(ReceiveMes, ab);
            break;
        case "rolelevelup":// 升级处理
            MapAction.serverAction.get(AgreementUtil.rolelevelup).controlMessFromServer(ReceiveMes, ab);
            break;
        case "babycustoday":// 确定孩子抚养权
            MapAction.serverAction.get(AgreementUtil.babycustoday).controlMessFromServer(ReceiveMes, ab);
            break;
//        case "version":// 确定版本号
//            MapAction.serverAction.get(AgreementUtil.version).controlMessFromServer(ReceiveMes, ab);
//            break;
        case "intogame":// 进入游戏
            MapAction.serverAction.get(AgreementUtil.intogame).controlMessFromServer(ReceiveMes, ab);
            break;
        case "userretreat":// 玩家退出
            MapAction.serverAction.get(AgreementUtil.userretreat).controlMessFromServer(ReceiveMes, ab);
            break;
        case "move":// 移动
            MapAction.serverAction.get(AgreementUtil.move).controlMessFromServer(ReceiveMes, ab);
            break;
        case "npc":// npc报文
            MapAction.serverAction.get(AgreementUtil.npc).controlMessFromServer(ReceiveMes, ab);
            break;
        case "addgood":// 添加物品
            MapAction.serverAction.get(AgreementUtil.addgood).controlMessFromServer(ReceiveMes, ab);
            break;
        case "pet":// 召唤兽
            MapAction.serverAction.get(AgreementUtil.pet).controlMessFromServer(ReceiveMes, ab);
            break;
        case "friend":// 好友列表
            MapAction.serverAction.get(AgreementUtil.friend).controlMessFromServer(ReceiveMes, ab);
            break;
        case "friendchat":
            // 好友聊天
            Music.addyinxiao("好友信件提示音.mp3");
            MapAction.serverAction.get(AgreementUtil.friendchat).controlMessFromServer(ReceiveMes, ab);
            break;
        case "creepsfight":// 野怪集合
            MapAction.serverAction.get(AgreementUtil.creepsfight).controlMessFromServer(ReceiveMes, ab);
            break;
        case "stall":// 摊位详细信息
            MapAction.serverAction.get(AgreementUtil.stall).controlMessFromServer(ReceiveMes, ab);
            break;
        case "stallstate":// 摆摊状态更改
            MapAction.serverAction.get(AgreementUtil.stallstate).controlMessFromServer(ReceiveMes, ab);
            break;
        case "asset":// 资源获取
            MapAction.serverAction.get(AgreementUtil.asset).controlMessFromServer(ReceiveMes, ab);
            break;
        case "applypay":// 充值仙玉
            MapAction.serverAction.get(AgreementUtil.applypay).controlMessFromServer(ReceiveMes, ab);
            break;
        case "racialtransformation":// 种族转换
            MapAction.serverAction.get(AgreementUtil.racialtransformation).controlMessFromServer(ReceiveMes, ab);
            break;
        case "baby":// 获取宝宝信息
            MapAction.serverAction.get(AgreementUtil.baby).controlMessFromServer(ReceiveMes, ab);
            break;
        case "changerolename":// 修改名称
            MapAction.serverAction.get(AgreementUtil.changerolename).controlMessFromServer(ReceiveMes, ab);
            break;
        case "pawn":// 典当
            MapAction.serverAction.get(AgreementUtil.pawn).controlMessFromServer(ReceiveMes, ab);
            break;
        case "taskN":// 广播任务
            MapAction.serverAction.get(AgreementUtil.TASKN).controlMessFromServer(ReceiveMes, ab);
            break;
        case "fig4":
            // 战斗回合结束
            MapAction.serverAction.get(AgreementUtil.fightingroundend).controlMessFromServer(ReceiveMes, ab);
            break;
        case "fig7":
            // 战斗状态
            MapAction.serverAction.get(AgreementUtil.battlestate).controlMessFromServer(ReceiveMes, ab);
            break;
        case "fig5":
            // 接收战斗回合处理结果
            MapAction.serverAction.get(AgreementUtil.fightingrounddeal).controlMessFromServer(ReceiveMes, ab);
            break;
        case "fig6":
            // 战斗结束
            MapAction.serverAction.get(AgreementUtil.fightingend).controlMessFromServer(ReceiveMes, ab);
            break;
        case "fig8":
            // 获取战斗抗性
            MapAction.serverAction.get(AgreementUtil.fightQl).controlMessFromServer(ReceiveMes, ab);
            break;
        case "battleconnection":
            // 战斗重连
            MapAction.serverAction.get(AgreementUtil.battleconnection).controlMessFromServer(ReceiveMes, ab);
            break;
        case "prompt":
            // 前段提示
            MapAction.serverAction.get(AgreementUtil.prompt).controlMessFromServer(ReceiveMes, ab);
            break;
        case "npcdialog":
            // 前段提示
            MapAction.serverAction.get(AgreementUtil.npcdialog).controlMessFromServer(ReceiveMes, ab);
            break;
        case "obtainarticle":
            // 获取赏功堂物品信息
            MapAction.serverAction.get(AgreementUtil.obtainarticle).controlMessFromServer(ReceiveMes, ab);
            break;
        case "drawnitems":
            // 抽奖
            MapAction.serverAction.get(AgreementUtil.drawnitems).controlMessFromServer(ReceiveMes, ab);
            break;
        case "drawnitemsfail":
            // 抽奖失败
            MapAction.serverAction.get(AgreementUtil.drawnitemsfail).controlMessFromServer(ReceiveMes, ab);
            break;
        case "pankinglist":
            // 排行榜
            MapAction.serverAction.get(AgreementUtil.pankinglist).controlMessFromServer(ReceiveMes, ab);
            break;
        case "enterGame":// 进入游戏 改
            MapAction.serverAction.get(AgreementUtil.enterGame).controlMessFromServer(ReceiveMes, ab);
            break;
        case "tip":// 提示
            MapAction.serverAction.get(AgreementUtil.tip).controlMessFromServer(ReceiveMes, ab);
            break;
        case "bookofchalg":// 下挑战书
            MapAction.serverAction.get(AgreementUtil.bookofchalg).controlMessFromServer(ReceiveMes, ab);
            break;
        case "chat":// 聊天
            MapAction.serverAction.get(AgreementUtil.chat).controlMessFromServer(ReceiveMes, ab);
            break;
        case "monsterrefresh":// 刷新怪物
            MapAction.serverAction.get(MessageProcessUntil.monster).controlMessFromServer(ReceiveMes, ab);
            break;
        case "getfivemsg":// 获取通灵宝券信息
            MapAction.serverAction.get(AgreementUtil.getfivemsg).controlMessFromServer(ReceiveMes, ab);
            break;
        case "extrattroper":// 额外属性操作
            MapAction.serverAction.get(AgreementUtil.extrattroper).controlMessFromServer(ReceiveMes, ab);
            break;
        case "1":// 修改收录
            MapAction.serverAction.get(AgreementUtil.packRecord).controlMessFromServer(ReceiveMes, ab);
            break;
        case "hatchvalue":// 获取孵化进度
            MapAction.serverAction.get(AgreementUtil.hatchvalue).controlMessFromServer(ReceiveMes, ab);
            break;
        case "givegoods":// 进度满时发送物品
            MapAction.serverAction.get(AgreementUtil.givegoods).controlMessFromServer(ReceiveMes, ab);
            break;
        case "bindingMobile":// 绑定安全码
            MapAction.serverAction.get(AgreementUtil.bindingMobile).controlMessFromServer(ReceiveMes, ab);
            break;
        case "ganglist":// 我要加入帮派
            MapAction.serverAction.get(AgreementUtil.ganglist).controlMessFromServer(ReceiveMes, ab);
            break;
        case "intogang":// 进入帮派
            MapAction.serverAction.get(AgreementUtil.intogang).controlMessFromServer(ReceiveMes, ab);
            break;
        case "gangstate":// 帮派状态
            MapAction.serverAction.get(AgreementUtil.gangstate).controlMessFromServer(ReceiveMes, ab);
            break;
        case "gangchange":// 信息更改
            MapAction.serverAction.get(AgreementUtil.gangchange).controlMessFromServer(ReceiveMes, ab);
            break;
        case "givemoney":// 捐钱
        	 MapAction.serverAction.get(AgreementUtil.givemoney).controlMessFromServer(ReceiveMes, ab);
             break;
        case "bangtz":// 排行榜
            MapAction.serverAction.get(AgreementUtil.bangtz).controlMessFromServer(ReceiveMes, ab);
            break;
        case "team1":// 组队相关
        case "team2":
        case "team3":
        case "team4":
        case "team6":
        case "enlist":
            MapAction.serverAction.get(AgreementUtil.team1).controlMessFromServer(ReceiveMes, ab);
            break;
        case "loginsuccess":// 登陆成功
        case "loginerror":
        case "rigistersuccess":
        case "deleteRole"://删除角色 313611232
        case "rigistererror":
        case "createsuccess":// 创建角色成功
        case "createerror":// 创建角色失败
        case "gaimi":// 改密
            MapAction.serverAction.get(ab).controlMessFromServer(ReceiveMes, ab);
            break;
        case "mount":// 坐骑
            MapAction.serverAction.get(AgreementUtil.mount).controlMessFromServer(ReceiveMes, ab);
            break;
        case "feixing":// 飞行器
            MapAction.serverAction.get(AgreementUtil.feixing).controlMessFromServer(ReceiveMes, ab);
            break;
        case "fly"://飞行器
            MapAction.serverAction.get("fly").controlMessFromServer(ReceiveMes,ab);
            break;
        case "upRoleShow":
            MapAction.serverAction.get(AgreementUtil.upRoleShow).controlMessFromServer(ReceiveMes, ab);
            break;
        case "titlelist":
        case "titlechange":
            // 显示角色称谓列表
            MapAction.serverAction.get(MessageProcessUntil.titlelist).controlMessFromServer(ReceiveMes, ab);
            break;
        case "marry":// 结婚
        case "unmarry":// 离婚
        case "makelove":// 洞房
            MapAction.serverAction.get(MessageProcessUntil.marry).controlMessFromServer(ReceiveMes, ab);
            break;
        case "searcahChatRoleId":// 好友角色ID搜索
        case "searcahChatRoleName":// 好友角色名称搜索
        case "searchChatRecorde":// 好友聊天记录
            MapAction.serverAction.get(AgreementUtil.searcahChatRoleId).controlMessFromServer(ReceiveMes, ab);
            break;
        case "shop":// npc商店
            MapAction.serverAction.get(AgreementUtil.shop).controlMessFromServer(ReceiveMes, ab);
            break;
        case "shopGood":// npc商店
            MapAction.serverAction.get(AgreementUtil.shopGood).controlMessFromServer(ReceiveMes, ab);
            break;
        case "shopPrice":// npc商店
            MapAction.serverAction.get(AgreementUtil.shopPrice).controlMessFromServer(ReceiveMes, ab);
            break;
        case "CBGSearch1":// 藏宝阁商品搜索
            MapAction.serverAction.get(AgreementUtil.CBGSearch1).controlMessFromServer(ReceiveMes, ab);
            break;
        case "CBGSearch2":// 藏宝阁我的商品搜索
            MapAction.serverAction.get(AgreementUtil.CBGSearch2).controlMessFromServer(ReceiveMes, ab);
            break;
        case "CBGSearch3":// 藏宝阁我的订单搜索
            MapAction.serverAction.get(AgreementUtil.CBGSearch3).controlMessFromServer(ReceiveMes, ab);
            break;
        case "CBGSearch4":// 藏宝阁指定购买搜索
            MapAction.serverAction.get(AgreementUtil.CBGSearch4).controlMessFromServer(ReceiveMes, ab);
            break;
        case "CBGSearch5":// 藏宝阁我的货物搜索
            MapAction.serverAction.get(AgreementUtil.CBGSearch5).controlMessFromServer(ReceiveMes, ab);
            break;
        case "CBGSearch6":// 藏宝阁消息搜索
            MapAction.serverAction.get(AgreementUtil.CBGSearch6).controlMessFromServer(ReceiveMes, ab);
            break;
        case "CBGSearch7":// 藏宝阁收藏查询搜索
            MapAction.serverAction.get(AgreementUtil.CBGSearch7).controlMessFromServer(ReceiveMes, ab);
            break;
        case "CBGCollect":// 藏宝阁收藏-取消
            MapAction.serverAction.get(AgreementUtil.CBGCollect).controlMessFromServer(ReceiveMes, ab);
            break;
        case "CBGMes":// 藏宝阁删除消息
            MapAction.serverAction.get(AgreementUtil.CBGMes).controlMessFromServer(ReceiveMes, ab);
            // 藏宝阁购买按钮
        case "CBGBuy":
            MapAction.serverAction.get(AgreementUtil.CBGBuy).controlMessFromServer(ReceiveMes, ab);
            break;
        case AgreementUtil.DUELBOARD: // 实时决斗排行榜
            MapAction.serverAction.get(AgreementUtil.DUELBOARD).controlMessFromServer(ReceiveMes, ab);
            break;
        case "TransState":// 交易状态
            MapAction.serverAction.get(AgreementUtil.TransState).controlMessFromServer(ReceiveMes, ab);
            break;
        case "TransGood":// 交易物品
            MapAction.serverAction.get(AgreementUtil.TransGood).controlMessFromServer(ReceiveMes, ab);
            break;
        case "serverstop":// 停止游戏
            /** zrikka 2020 0414 */
//            MapAction.flagAction.put(SendMessageUntil.gameServerKey, false);
//            MapAction.nettyAction.get(SendMessageUntil.gameServerKey).channel().close();
//            MapAction.nettyAction.put(SendMessageUntil.gameServerKey, null);
//            ExitGameTipJframe exitGameTipJframe1 = new ExitGameTipJframe();
//            /*****/
//            // 设置面板弹出的文字
//            exitGameTipJframe1.getExitGameTipJpanel().getLabtip().setText("服务器重新启动，您已经掉线!!!!");
//            exitGameTipJframe1.setLocation(400, 300);
            break;
        case "inlinelogin":
            // 关闭所有面板
            /** zrikka 2020 0414 */
            MapAction.flagAction.put(SendMessageUntil.gameServerKey, false);
            MapAction.nettyAction.get(SendMessageUntil.gameServerKey).channel().close();
            MapAction.nettyAction.put(SendMessageUntil.gameServerKey, null);
            /*****/
            // 被踢掉（两个玩家登陆的时候会将第一个玩家踢掉）
            ExitGameTipJframe exitGameTipJframe = new ExitGameTipJframe();
            exitGameTipJframe.setLocation(400, 300);
            break;
        case "PhoneNumberIsNoGet":
            MapAction.serverAction.get(AgreementUtil.PhoneNumberIsNoGet).controlMessFromServer(ReceiveMes, ab);
            break;
        case "PhoneBang":
            MapAction.serverAction.get(AgreementUtil.PhoneBang).controlMessFromServer(ReceiveMes, ab);
            break;
        case "UnPhoneBang":
            MapAction.serverAction.get(AgreementUtil.UnPhoneBang).controlMessFromServer(ReceiveMes, ab);
            break;
        case "scene":
            MapAction.serverAction.get(AgreementUtil.Scene).controlMessFromServer(ReceiveMes, ab);
            break;
        case "Getvipgradepack":// VIP面板
            MapAction.serverAction.get(AgreementUtil.Getvipgradepack).controlMessFromServer(ReceiveMes, ab);
            break;
        case "Paydaygradepay":// 每日充值
            MapAction.serverAction.get(AgreementUtil.Paydaygradepay).controlMessFromServer(ReceiveMes, ab);
            break;
        case "Dayforweekgradeget":// 连续充值
            MapAction.serverAction.get(AgreementUtil.Dayforweekgradeget).controlMessFromServer(ReceiveMes, ab);
            break;
        case "Dayforoneget":// 每日特惠
            MapAction.serverAction.get(AgreementUtil.Dayforoneget).controlMessFromServer(ReceiveMes, ab);
            break;
        case "chongjipackget":// 冲级礼包
            MapAction.serverAction.get(AgreementUtil.chongjipackget).controlMessFromServer(ReceiveMes, ab);
            break;
        // /** HGC-2019-12-04 */
        case "RETAREA":
			MapAction.serverAction.get(AgreementUtil.REAREA).controlMessFromServer(ReceiveMes, ab);
			break;
		case "UidAndQidForRole":
			MapAction.serverAction.get(AgreementUtil.UidAndQidForRole).controlMessFromServer(ReceiveMes, ab);
			break;
		case "PhoneNumberReturn":
			MapAction.serverAction.get(AgreementUtil.PhoneNumber).controlMessFromServer(ReceiveMes, ab);
			break;
        case "confirm":
            ConfirmBean confirmBean = GsonUtil.getGsonUtil().getgson().fromJson(ReceiveMes, ConfirmBean.class);
            OptionsJframe.getOptionsJframe().getOptionsJpanel()
                    .showBox(TiShiUtil.confirm, confirmBean, confirmBean.getMSG());
            confirmBean.setMSG(null);
            break;
        case "oneArena":
            MapAction.serverAction.get(AgreementUtil.oneArena).controlMessFromServer(ReceiveMes, ab);
            break;
        case "teamArena":
            MapAction.serverAction.get(AgreementUtil.teamArena).controlMessFromServer(ReceiveMes, ab);
            break;
            /** 账号服务器新增接口 zrikka 2020 0414 */
        case "LOGINVERSION":// 确定版本号
            MapAction.serverAction.get(AgreementUtil.LOGINVERSION).controlMessFromServer(ReceiveMes, ab);
            break;
        case "ACCOUNT_LOGIN":// 登录结果
            MapAction.serverAction.get(AgreementUtil.ACCOUNT_LOGIN).controlMessFromServer(ReceiveMes, ab);
            break;
        case "AREASTATUES":// 获取所选区状态
            MapAction.serverAction.get(AgreementUtil.AREASTATUES).controlMessFromServer(ReceiveMes, ab);
            break;
        case "ACCOUNT_BINDING":// 绑定信息返回
            MapAction.serverAction.get(AgreementUtil.ACCOUNT_BINDING).controlMessFromServer(ReceiveMes, ab);
            break;
          case "version":// 表示与服务器连接成功
             MapAction.serverAction.get(AgreementUtil.version).controlMessFromServer(ReceiveMes,
             ab);
             break;
        case "vicon":
            MapAction.serverAction.get(AgreementUtil.vicon).controlMessFromServer(ReceiveMes, ab);
            break;
        case "labor":
            MapAction.serverAction.get(AgreementUtil.labor).controlMessFromServer(ReceiveMes, ab);
            break;
        case "hjsl":
            MapAction.serverAction.get(AgreementUtil.hjsl).controlMessFromServer(ReceiveMes, ab);
            break;
        case "rolechange":
            MapAction.serverAction.get(AgreementUtil.rolechange).controlMessFromServer(ReceiveMes, ab);
            break;
        case AgreementUtil.LINGXI:
            MapAction.serverAction.get(AgreementUtil.LINGXI).controlMessFromServer(ReceiveMes, ab);
            break;
            //属性转移 313611232
        case "zhuanyi":
            MapAction.serverAction.get(AgreementUtil.zhuanyi).controlMessFromServer(ReceiveMes, ab);
            break;
            //星盘 313611232
        case "rolechange1":
            MapAction.serverAction.get(AgreementUtil.rolechange1).controlMessFromServer(ReceiveMes, ab);
            break;
        case "serverstopDeleteRole":// 删除角色
            MapAction.flagAction.put(SendMessageUntil.gameServerKey, false);
            MapAction.nettyAction.get(SendMessageUntil.gameServerKey).channel().close();
            MapAction.nettyAction.put(SendMessageUntil.gameServerKey, null);
            ExitGameTipJframe exitGameTipJframe2 = new ExitGameTipJframe();
            // 设置面板弹出的文字
            exitGameTipJframe2.getExitGameTipJpanel().getLabtip().setText("角色删除成功!请重新登录!!!");
            exitGameTipJframe2.setLocation(ScrenceUntil.Screen_x/2, ScrenceUntil.Screen_y/2);
            break;
        case "ipList":// ip限制
            MapAction.flagAction.put(SendMessageUntil.gameServerKey, false);
            MapAction.nettyAction.get(SendMessageUntil.gameServerKey).channel().close();
            MapAction.nettyAction.put(SendMessageUntil.gameServerKey, null);
            ExitGameTipJframe exitGameTipJframe3 = new ExitGameTipJframe();
            exitGameTipJframe3.getExitGameTipJpanel().getLabtip().setText("登录账号超过上限!");
            exitGameTipJframe3.setLocation(ScrenceUntil.Screen_x/2, ScrenceUntil.Screen_y/2);
            break;
        case "ladderArena":
            MapAction.serverAction.get(AgreementUtil.ladderArena).controlMessFromServer(ReceiveMes, ab);
            break;
        case "lianyao"://修复召唤兽刷属性
            MapAction.serverAction.get("lianyao").controlMessFromServer(ReceiveMes, ab);
            break;
        case "xinyuan"://心猿
            MapAction.serverAction.get("xinyuan").controlMessFromServer(ReceiveMes, ab);
            break;
        case "APPQIANDAO"://每日签到
            MapAction.serverAction.get("APPQIANDAO").controlMessFromServer(ReceiveMes, ab);
            break;
        case "chongzhiPaysum"://累充金额奖励重置
            MapAction.serverAction.get("chongzhiPaysum").controlMessFromServer(ReceiveMes, ab);
            break;
        case "activetime"://活动倒计时
            MapAction.serverAction.get("activetime").controlMessFromServer(ReceiveMes, ab);
            break;
        }
    }

}
