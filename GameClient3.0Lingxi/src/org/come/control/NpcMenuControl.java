package org.come.control;

import com.tool.role.RoleData;
import org.come.Frame.*;
import org.come.Jpanel.NPCJpanel;
import org.come.action.MapAction;
import org.come.action.NpcMenuAction;
import org.come.bean.LoginResult;
import org.come.bean.MapMonsterBean;
import org.come.entity.Goodstable;
import org.come.entity.RoleSummoning;
import org.come.good.PetEquip;
import org.come.npc.GangCreate;
import org.come.npc.GangInformation;
import org.come.npc.NpcShop;
import org.come.npc.RoleConversion;
import org.come.npc.SkillLearnMsg;
import org.come.npc.SummonPet;
import org.come.npc.Synthesis;
import org.come.npc.TP;
import org.come.socket.Agreement;
import org.come.socket.AgreementUtil;
import org.come.socket.SendMessageUntil;
import org.come.until.*;

import com.tool.ModerateTask.TaskMixDeal;
import com.tool.image.ImageMixDeal;
import com.tool.imagemonitor.PlayerMonitor;

import come.tool.Scene.DNTGScene;
import come.tool.Scene.Scene;

import java.math.BigDecimal;

public class NpcMenuControl implements NpcMenuAction {

	@Override
	public void menuControl(String type) {

		NPCJpanel npcJpanel=NPCJfram.getNpcJfram().getNpcjpanel();
		//npc操作距离
		if(npcJpanel.getNpcInfoBean() != null){
			for (int i = 0; i < ImageMixDeal.npcimglist.size(); i++) {
				if (ImageMixDeal.npcimglist.get(i).getNpc() == npcJpanel.getNpcInfoBean()) {
					long x = ImageMixDeal.npcimglist.get(i).getX()- ImageMixDeal.userimg.getRoleShow().getX();
					long y = ImageMixDeal.npcimglist.get(i).getY()- ImageMixDeal.userimg.getRoleShow().getY();
					if (Math.abs(x) > 200 || Math.abs(y) > 200) {
						ZhuFrame.getZhuJpanel().addPrompt2("你离NPC太远了");
						return;
					}
				}
			}
		}
		if (type.equals("上一页")) {
			npcJpanel.FY(-1);
			return;
		} else if (type.equals("下一页")) {
			npcJpanel.FY(1);
			return;
		}
		// 判断点击是否为任务
		if (npcJpanel.getNpcInfoBean() != null && !"2".equals(npcJpanel.getNpctype()) && TaskMixDeal.isoption(0,type, npcJpanel.getNpcInfoBean().getNpctable().getNpcway()))
			return;
		// 判断点击的是否为传送
		if (TP.isTP(type) || npcJpanel.FlightMsgSD(type))
			return;
        if (npcJpanel.getMapMonsterBean()!=null) {
        	MapMonsterBean bean=npcJpanel.getMapMonsterBean();
        	if (bean.getRobottype()>=100&&bean.getRobottype()<=199&&bean.getRobottype()!=132) {
        		SendMessageUntil.toServer(Agreement.getAgreement().gangbattle("M"+bean.getI()+"|"+type));
				return;	
			}
		}
		switch (type) {
		case "我要领取一小时双倍时间":
		case "我要领取二小时双倍时间":
		case "我要领取四小时双倍时间":
		case "我要冻结双倍时间":
		case "我要查询剩余双倍时间":// 双倍
			MapAction.npcmenuAction.get(NpcMenuUntil.DBEXP).menuControl(type);
			break;
		case "HP":
		case "MP":
		case "AP":
		case "SP":
		case "是":
		case "否":
			MapAction.npcmenuAction.get(NpcMenuUntil.getMenu51()).menuControl(type);
			break;
		case "我要取回物品":
			FormsManagement.showForm(55);
			break;
		case "我是来自首的":
		case "我是来办理出狱手续":
		case "这是8888W,小小意识":
		case "哦?大爷是来办理出狱手续":
			MapAction.npcmenuAction.get(NpcMenuUntil.GETOUT).menuControl(type);
			break;
		case "我想买点东西":
        case "我来换点竞技物品":
			new NpcShop().menuControl(type);
			break;
		case "我什么都不做":
		case "我是来探监的":
		case "别愁,我去帮你筹点钱":
			break;
		case "学习法术":
			new SkillLearnMsg().menuControl(type);
			break;
		case "我的召唤兽的伤害，帮我治疗一下它并提高它的忠诚度吧":
			MapAction.npcmenuAction.get(NpcMenuUntil.getCurerolesumming()).menuControl("治疗");
			break;
		case "我想查看当前召唤兽的亲密度":
			MapAction.npcmenuAction.get(NpcMenuUntil.getShowrolesummingfaithful()).menuControl("查看亲密");
			break;
		case "江湖救急啊，请救救我和我的宝宝吧":
		case "我要住店(扣除2000银两)":
			MapAction.npcmenuAction.get(NpcMenuUntil.getMenu9()).menuControl(type);
			break;
		case "我要一颗情花苗":
			break;
		case "剧毒封印之书":
		case "寒冰封印之书":
		case "天雷封印之书":
		case "御剑封印之书":
		case "狂力封印之书":
		case "冥灵古卷":
		case "玲珑古卷":
		case "巨翼古卷":
		case "葫芦古卷":
		case "如意古卷":
		case "苍凛古卷":
		case "赭炎古卷":
		case "当康古卷":
		case "松鼠古卷":
		case "佳音小使古卷":
		case "我是来召唤你的":
		case "换个高级藏宝图":
		case "换个超级藏宝图":
		case "年(588碎片)":
		case "画中仙(488碎片)":
		case "白泽(468碎片)":
		case "龙马(188碎片)":
		case "画皮娘子(188碎片)":
		case "孔雀明王(188碎片)":
		case "北冥龙君(288碎片)":
		case "孟极(288碎片)":
		case "镜花水月(388碎片)":
		case "妙音栾女(388碎片)":
		case "兑换彩晶石":
		case "流光轩辕"://新增兑换npc 313611232
		case "奇异宝石":
		case "超级内丹":
			new SummonPet().menuControl(type);
			break;
		case "转生当前召唤兽":
		case "点化当前坐骑":
		case "点化当前召唤兽":
		case "飞升当前参战神兽":
		case "神兽学习技能":
			MapAction.npcmenuAction.get(NpcMenuUntil.getMenu15()).menuControl(type);
			break;
		case "全部医治和修复":
			// 一件修复所有的宝宝伤害和忠诚度 治疗所有
			MapAction.npcmenuAction.get(NpcMenuUntil.getCurerolesumming()).menuControl("治疗所有");
			break;
		case "我已做好了转生准备":
		case "我想转换种族":
		case "我已做好了飞升准备":
			new RoleConversion().menuControl(type);
			break;
		case "我要创建帮派,(需要一个召集令)":
			new GangCreate().menuControl(type);
			break;
		case "加入帮派":
			new GangInformation().menuControl(type);
			break;
		case "进入帮派":
			MapAction.npcmenuAction.get(NpcMenuUntil.getMenu39()).menuControl(type);
			break;
		case "满地宝物先抢一个在说":
		case "我是来劫道的":
		case "我是来击杀你的":
		case "我是来击杀你的(困难难度)":
		case "我是来击杀你的(卓越难度)":
		case "我是来击杀你的(地狱难度)":
		case "我是来击杀你的(天堂难度)":
			MapAction.npcmenuAction.get(NpcMenuUntil.getMenu48()).menuControl(type);
			break;
		case "快送我去":
		case "新增坐标":
		case "删除路标":
		case "重新做路标":
			MapAction.npcmenuAction.get(NpcMenuUntil.TP).menuControl(type);
			break;
		case "我要结婚":
			MapAction.npcmenuAction.get(NpcMenuUntil.getMarry()).menuControl(type);
			break;
		case "我要离婚":
			MapAction.npcmenuAction.get(NpcMenuUntil.getUnMaary()).menuControl(type);
			break;
		case "我要洞房":
			MapAction.npcmenuAction.get(NpcMenuUntil.getMakelove()).menuControl(type);
			break;
		case "我要回长安":
		case "我想去死牢探监":
		case "我想去地牢探监":
		case "我想去天牢探监":
			MapAction.npcmenuAction.get(NpcMenuUntil.GOTO).menuControl(type);
			break;
		case "符石":
		case "我要打造普通装备":
		case "我要升级神兵":
		case "我要合成炼妖石":
		case "打造11-16级装备":
		case "我要合成仙器":
		case "我要升级仙器":
		case "我要洗炼仙器":
		case "我要培养饰品":
		case "我要重铸饰品":
		case "我要上神兵石":
		case "我要培养护身符":
		case "我要重铸护身符":
		case "培养彩晶石":
		case "精炼神兵":
		case "炼化属性转移": //属性转移 313611232
		case "炼器属性转移":
			new Synthesis().menuControl(type);
			break;
		case "我要典当物品":
			FormsManagement.showForm(29);
			break;
		case "我来报名参加帮战":
		case "我要参加帮战":
		case "我要进入高手挑战赛":
		case "我要脱离帮战":
		case "我要进入战场":
		case "回到营地":
		case "我要挑战":
		case "我要取消挑战":
		case "我要应战":
		case "我要给塔充能":
		case "我要攻击塔":
		case "我要取消操作":
		case "我要掐断炮火":
		case "我要去守卫蟠桃园":
		case "我要领取守卫蟠桃园奖励":
		case "进入宝库二层":
		case "进入宝库三层":
		case "进入宝库四层":
		case "挑战一层守护者":
		case "挑战二层守护者":
		case "挑战三层守护者":
		case "挑战四层守护者":
		case "参加种族赛":
		case "一键领取种族赛奖励":
		case "种族赛匹配":
		case "取消种族赛匹配":
		case "我要接收战书":
		case "我要取消战书":
		case "我要观战":
		case "参加擂台赛":
		case "一键领取擂台赛奖励":
		case "我要进行九生九死挑战":
		case "开启桃源仙境":
		case "我要参加跨服联赛":
		case "我要回到500年前":	
		case "我来上交地煞星之魂":	
		case "我来上交上古宝箱":		
		case "我要参观上古战场的风采":		
		case "送我回后方营地":
		case "领取大闹天宫奖励":
		case "我要参加水陆大会":
		case "领取水陆大会奖励":
		case "领取经验加成":
		case "领取强法加成":
		case "领取抗性加成":
		case "驯养参战召唤兽亲密":
		case "驯养坐骑经验":
		case "驯养坐骑技能熟练度":
		case "升级帮派等级":
		case "升级科技等级":
		case "升级驯养师等级":
		case "我要前往武神山":
		case "人之烛火换我来守护":
		case "地之烛火换我来守护":
		case "天之烛火换我来守护":
		case "天帝印换我来守护":
			MapAction.npcmenuAction.get(AgreementUtil.npcdialog).menuControl(type);
			break;
		case "确定":
		case "我再考虑考虑":
			MapAction.npcmenuAction.get(NpcMenuUntil.getMenu52()).menuControl(type);
			break;
		case "我要抽奖":
			MapAction.npcmenuAction.get(NpcMenuUntil.LOTTERY).menuControl(type);
			break;
		case "没什么让我留恋了,收了我吧":
			LoginResult loginResult = RoleData.getRoleData().getLoginResult();
			MapAction.serverAction.get(NpcMenuUntil.deleteRole).controlMessFromServer(loginResult.getRole_id().toString(),NpcMenuUntil.deleteRole);
			break;
		case "我要投放功绩物品":
			MapAction.npcmenuAction.get(NpcMenuUntil.THROWIN).menuControl(type);
			break;
		case "守护小成修炼":
			FactionAngelJframe.getFactionAngelJframe().getFactionAngelJpanel().changeMenuShow(1);
			FormsManagement.showForm(54);
			break;	
		case "守护大成修炼":
			FactionAngelJframe.getFactionAngelJframe().getFactionAngelJpanel().changeMenuShow(2);		
			FormsManagement.showForm(54);
			break;	
		case "我要下挑战书":
		case "我要下战书":
			MapAction.npcmenuAction.get(NpcMenuUntil.CHALLENGE).menuControl(type);
			break;
		case "我认怂":
			try {
				String senmes = Agreement.getAgreement().refusechalgAgreement();
				SendMessageUntil.toServer(senmes);
			} catch (Exception e1) {
				e1.printStackTrace();
			}
			break;
		case "我要兑换灵修值":
		case "我要收录玉符（玉符转符录）":
		case "我要查看已有符录（符录转玉符）":
			MapAction.npcmenuAction.get(NpcMenuUntil.EXCHANGEVAL).menuControl(type);
			break;
		case "前途缈缈，我还是再准备下吧":
			MapAction.npcmenuAction.get(NpcMenuUntil.WILLENTER).menuControl(type);
			break;
		case "我要激活兑奖码": // 打开兑奖面板
			ExchangeAwardJframe.getExchangeAwardJframe().getAwardJpanel().use(2, null);
			break;
		case "我来助你一孵之力（需提交一个物品）":
		case "元旦快乐，有事先闪":
		case "直接打开":
		case "祈福（500W金币）":
			MapAction.npcmenuAction.get(NpcMenuUntil.GIVEAHAND).menuControl(type);
			break;
		case "我要打造,摘抄宝石":
			GemMakeFrame.getGemMakeFrame().getJpanel().qh(0);
			FormsManagement.showForm(84);
			break;
		case "我要合成宝石等":
			FormsManagement.showForm(85);
			break;
		case "星芒恢复(10点=100点战力)":
		case "金币恢复(100万=100点战力)":
			MapAction.npcmenuAction.get(NpcMenuUntil.STARCARDSUPPLEMENT).menuControl(type);
			break;
		case "神力加持":
			if (ImageMixDeal.scene!=null&&ImageMixDeal.scene.getSceneId()==Scene.DNTGID) {
				((DNTGScene)ImageMixDeal.scene).showSL();
			}
			break;
		case "我要合成召唤兽":	
			FormsManagement.showForm(36);
			break;
		case "我要兑换物品":
			FormsManagement.showForm(603);
			break;
		case "我想从你这换点绑玉":
			PlayerMonitor.give(ImageMixDeal.getNpc(npcJpanel.getNpcInfoBean().getNpctable().getNpcid()));
		    break;
		case "我想从你这换点金币":
			PlayerMonitor.give(ImageMixDeal.getNpc(npcJpanel.getNpcInfoBean().getNpctable().getNpcid()));
			break;
		case "我要参加组队竞技切磋":
            String sendmes = Agreement.getAgreement().teamArenaAgreement("O");
            SendMessageUntil.toServer(sendmes);
            break;
		case "我要挑战试炼幻境":
            SendMessageUntil.toServer(Agreement.getAgreement().hjslAgreement("S"));
            break;
		case "我要给帮派捐点钱":
			FormsManagement.showForm(112);
			break;	
		case "我要更换主守护":
			MapAction.npcmenuAction.get(type).menuControl(type);
			break;	
		case "我要更换副守护":
			MapAction.npcmenuAction.get(type).menuControl(type);
			break;	
		case "给我一个我来帮忙孵化":
			MapAction.npcmenuAction.get(type).menuControl(type);
			break;
		default:
			if (UserMessUntil.getskill1(type) != null) {// 技能学习
				MapAction.npcmenuAction.get(NpcMenuUntil.SKILL).menuControl(type);
			} else if (type.equals("瀚威猫将的大刀") || type.indexOf("饰品") != -1) {// 饰品转换
				PetEquip.getChangeCJS(npcJpanel.getGood(), type);
				// MapAction.npcmenuAction.get(NpcMenuUntil.CJS).menuControl(type);
			}else if(type.endsWith("化形")){//万能化形丹
				RoleSummoning pet = UserMessUntil.getChosePetMes();
				if (pet.getStye()!=null&&pet.getStye().length()>1) {
					String[] v=pet.getStye().split("\\|");
					for (int i = 1; i < v.length; i++) {
						String[] vs=v[i].split("-");
						if (vs.length>=2) {
							Goodstable good= GoodsListFromServerUntil.getRgid(new BigDecimal(vs[1]));
							if (good!=null&&good.getType()==729&&good.getGoodsname().indexOf("饰品")!=-1) {
								ZhuFrame.getZhuJpanel().addPrompt2("带有饰品的召唤兽不能化形！");
								return;
							}
						}
					}
				}
				SendMessageUntil.toServer(Agreement.getAgreement().userpetAgreement(npcJpanel.getGood().getRgid() + "|" + UserMessUntil.getChosePetMes().getSid()+"|"+type));
			}
			break;
		}
	}

}
