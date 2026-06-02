package org.come.control;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

import com.tool.time.TimerUtil;
import org.come.Frame.BoothBoxJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.GameJpanel;
import org.come.Jpanel.ZhuJpanel;
import org.come.action.FromServerAction;
import org.come.action.MapAction;
import org.come.bean.LoginResult;
import org.come.bean.RoleShow;
import org.come.bean.enterGameBean;
import org.come.entity.Goodstable;
import org.come.entity.RoleSummoning;
import org.come.feixingqi.Feixing;
import org.come.feixingqi.FeixingJframe;
import org.come.npc.TP;
import org.come.socket.Agreement;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;
import org.come.thread.LoadYeguaiRunnable;
import org.come.feixingqi.RanLingRunnable;
import org.come.thread.TimeControlRunnable;
import org.come.until.*;

import com.main.Main;
import com.tool.ModerateTask.Hero;
import com.tool.image.ImageMixDeal;
import com.tool.image.ManimgAttribute;
import com.tool.pet.PetProperty;
import com.tool.role.RoleData;
import com.tool.role.RoleLingFa;
import com.tool.role.RoleProperty;
import com.tool.role.RoleTX;
import com.tool.time.TimeLimit;

public class EnterGameControl implements FromServerAction {
	private TimeControlRunnable controlRunnable;
	public static RanLingRunnable ranLingRunnable;

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		enterGameBean list2 = GsonUtil.getGsonUtil().getgson().fromJson(mes, enterGameBean.class);
		LoginResult role = list2.getLoginResult();
		RoleData.getRoleData().setLoginResult(role);
		//飞行器提前设置值
		if (list2.getFeixings() != null && list2.getFeixings().size() != 0) {
			for (int i = 0; i < list2.getFeixings().size(); i++) {
				Feixing feixing = list2.getFeixings().get(i);
				ZhuJpanel.getListFeixing().add(i, feixing);
				if(role.getFeixing_id()!=0&&feixing.getFeixingid().compareTo(role.getFeixing_id())==0){
					FeixingJframe.getFeixingjframe().getFeixingJPanel().feixingNO = i;
					FeixingJframe.getFeixingjframe().getFeixingJPanel().xuanzhong = i;
					role.setFeixinglorder(feixing.getFeixinglorder());
					break;
				}
			}
		}
		try {
			if (GameClient.DXCL == null) {
				ImageMixDeal.userimg = new ManimgAttribute(new RoleShow(role), 0);
				Util.loadMap(role.getMapid().intValue(), role.getX().intValue(), role.getY().intValue());
                GameClient.DXCL = role.getRole_id().toString() + "|" + role.getUserName() + "|" + GameClient.userpasw;
//                GameClient.DXCL = role.getRole_id().toString() + "|" + GameClient.username + "|" + GameClient.userpasw;
				RoleTX.getRoleTX().initRole(role.getSpecies_id());
				ControlNpcXmlUntil.GetXmlPath("npcMenu.xml");
				new TestMain();
				// 将创建角色窗体关闭
				Main.frame.dispose();
				Main.frame = null;
			}
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		GameJpanel.isAlpha = false;
		Util.uptime(role.getUptime());
		if (role != null) {
			if (ImageMixDeal.userimg == null) {
				ImageMixDeal.userimg = new ManimgAttribute(new RoleShow(role), 0);
				ImageMixDeal.username = role.getRolename();
			} else {
				ImageMixDeal.userimg.getRoleShow().init(role);
				ImageMixDeal.username = role.getRolename();
				ImageMixDeal.userimg.changeskin(null);
				ImageMixDeal.userimg.setAppellation(role.getTitle());
				ImageMixDeal.userimg.initTeam();
			}
			Util.dogame(role);
			if (controlRunnable == null) {
				controlRunnable = new TimeControlRunnable();
				Thread t2 = new Thread(controlRunnable);
				t2.start();
			}
		}
		boolean is=false;
		// 物品初始化
		if (list2.getList() != null) {
			GoodsListFromServerUntil.Classification(list2.getList(), list2.getPackRecord().getRecord());
			is=true;
		}
		// 玩家数据初始化
		RoleData roleData = RoleData.getRoleData();
		roleData.init(list2.getPackRecord(), list2.getRoleSystem(), list2.getPrivateData(),role);
		Hero.getHero();
		//未领取任务指引
		TimerUtil timerUtil = new TimerUtil();
		Thread t0 = new Thread(timerUtil);
		t0.start();
		// 玩家灵宝初始化
		if (list2.getLingbaos() != null) {
			RoleLingFa.getRoleLingFa().lingChange(list2.getLingbaos());
			//刷新灵宝抗性，同装备属性
	        RoleProperty.getRoleProperty().equipWearOff();
		}
		if (is) {
			TimeLimit.getLimits();
			RoleProperty.getRoleProperty();
		}
		if (ImageMixDeal.userimg == null) {
			return;
		}
		role = roleData.getLoginResult();
		if (list2.getStall() != null) {
			BoothBoxJframe.getBoothboxjframe().getBoothboxjpanel().init(list2.getStall());
		}
		if (list2.getStallBeans() != null) {
			for (int i = list2.getStallBeans().size() - 1; i >= 0; i--) {
				ImageMixDeal.stall(list2.getStallBeans().get(i));
			}
		}
		// 进行收到的消息处理
		if (list2.getRoleShows().size() != 0) {
			for (int i = list2.getRoleShows().size() - 1; i >= 0; i--) {
				RoleShow roleShow = list2.getRoleShows().get(i);
				if (roleShow == null) {
					continue;
				}
				ManimgAttribute attribute = ImageMixDeal.huoquLogin(roleShow.getRolename());
				if (attribute == null) {
					ImageMixDeal.Playerimgmap.put(roleShow.getRolename(), new ManimgAttribute(roleShow, 1));
				}else{
					attribute.setRoleShow(roleShow);
					attribute.changeskin(null);
					attribute.CZmove();
				}
			}
		}
		// 接收野怪集合
		if (list2.getMonster() != null) {
			LoadYeguaiRunnable intogame_yeguaiRunnable = new LoadYeguaiRunnable(list2.getMonster());
			Thread t = new Thread(intogame_yeguaiRunnable);
			t.start();
		}
		// 判断宠物列表里面的信息是否为空，有的画则放入到静态中备用
		if (list2.getRoleSummonings() != null) {
			UserMessUntil.setPetListTable(PetControl.qc(list2.getRoleSummonings()));
			UserMessUntil.setChosePetMes(null);
			BigDecimal id = role.getSummoning_id();
			// 有携带，那么将该宠物信息保存到已经选中的类中
			for (int i = 0; i < UserMessUntil.getPetListTable().size(); i++) {
				RoleSummoning pet = UserMessUntil.getPetListTable().get(i);
				if (pet.getBasishp() == 0) {
					int[] petvalue = PetProperty.getPetHMASp(pet);
					pet.setBasishp(petvalue[0]);
					pet.setBasismp(petvalue[1]);
				}
				if (id != null && pet.getSid().compareTo(id) == 0) { // 设置保存
					RoleSummoning petE = UserMessUntil.getPetListTable().get(i);
					UserMessUntil.setChosePetMes(petE);
					Article.souxie(petE);// 初始化角色携带的召唤兽信息
					String path = "img/head/p" + petE.getSummoningskin() + ".png";
					ZhuJpanel.setLabpetimg(path);
				}
			}

		}
		//召唤兽寄存
		if (list2.getRoleDepositSummonings() != null) {
			UserMessUntil.setDepositPetListTable(list2.getRoleDepositSummonings());
		}
		// 玩家坐骑初始化
		if (list2.getMounts() != null) {
			if (list2.getMounts().size() != 0) {
				for (int i = 0; i < list2.getMounts().size(); i++) {
					ZhuJpanel.getListMount().add(i, list2.getMounts().get(i));
				}
			}
		}
		//飞行器
        if (list2.getFeixings() != null && list2.getFeixings().size() != 0) {
            for (int i = 0; i < list2.getFeixings().size(); i++) {
				Feixing feixing = list2.getFeixings().get(i);
//				ZhuJpanel.getListFeixing().add(i, feixing);
				if(ImageMixDeal.userimg.getRoleShow().getFeixing_id()!=0&&feixing.getFeixingid().compareTo(ImageMixDeal.userimg.getRoleShow().getFeixing_id())==0){
					if(feixing.getFeixingtili()<=feixing.getFeixinglorder()*3){
						ZhuFrame.getZhuJpanel().addPrompt2("燃灵值不足,无法继续飞行!");
						ImageMixDeal.userimg.getRoleShow().setFeixing_id(0);
						ImageMixDeal.userimg.getRoleShow().setFeixinglorder(0);
						ImageMixDeal.userimg.changeskin(null);
						SendMessageUntil.toServer(Agreement.getAgreement().rolechangeAgreement("F"));
						ManimgAttribute.fxbj=false;
						FeixingJframe.getFeixingjframe().getFeixingJPanel().getBtnRiding().setText("起飞");
					}else {
						ManimgAttribute.fxbj=true;
						FeixingJframe.getFeixingjframe().getFeixingJPanel().feixingNO = i;
						FeixingJframe.getFeixingjframe().getFeixingJPanel().xuanzhong = i;
						if (ranLingRunnable == null) {
							ranLingRunnable = new RanLingRunnable();
							Thread thread = new Thread(ranLingRunnable);
							GameClient.ff=true;
							thread.start();
						} else {
							GameClient.ff=true;
						}
					}
				}
            }
        }
		// 玩家宝宝初始化
		BabyControl.babyinit(list2.getBabys());
		// 玩家伙伴初始化
		roleData.setPals(list2.getPals());

        ImageMixDeal.upScene(list2.getSceneMsg());
        MapAction.flagAction.put(SendMessageUntil.gameServerKey, true);
        /*****/
		guantwu();//设置光武
		TimeLimit.getLimits().changeSkin();
		//飞行器进不了屋子
		TP.jinFei(role.getMapid()+"");


		//初次进游戏加载时间线程
		Timer timer = new Timer();
		long date = 0;
		timer.scheduleAtFixedRate(new TimerTask() {
			public void run() { //从这里开始，
				Date date = new Date();
				Calendar cal = Calendar.getInstance();
				String format = ZhuJpanel.getHour(date.getHours());
				format = format.replace("", " ").trim();
				ZhuJpanel.getTimemiao().setText(format);
			}
		}, date, 2000);


	}

	public void guantwu(){
		int s = 0;
		for (Goodstable goodstable : GoodsListFromServerUntil.getChoseGoodsList()) {
			if (goodstable == null) {
				continue;
			}
			// 身上装备是神兵
			if (Goodtype.GodEquipment_God(goodstable.getType())) {
				String value = goodstable.getValue();
				if (value != null && value != "") {
					String[] vs = value.split("\\|");
					for (String v : vs) {
						String[] kv = v.split("=");
						if (kv.length == 2 && kv[0].equals("等级") && kv[1].equals("6")) {
							s++;
							break;
						}
					}
				}
			} else if (Goodtype.GodEquipment_xian(goodstable.getType())) {
				String value = goodstable.getValue();
				if (value != null && value != "") {
					String[] vs = value.split("\\|");
					for (String v : vs) {
						String[] kv = v.split("=");
						if (kv.length == 2 && kv[0].equals("阶数") && (kv[1].equals("6")||kv[1].equals("7")||kv[1].equals("8"))) {//78阶光武 313611232 TODO 后期要修改成同阶数生效
							s++;
							break;
						}
					}
				}
			}else if (Goodtype.GodEquipment_zidingyi(goodstable.getType())) { //判断是否是新增的装备313611232
				String value = goodstable.getValue();
				if (value != null && value != "") {
					String[] vs = value.split("\\|");
					for (String v : vs) {
						String[] kv = v.split("=");
						if (kv.length == 2 && kv[0].equals("等级") && Integer.valueOf(kv[1]) >= 17) {
							s++;
							break;
						}
					}
				}
			}
		}
		GoodsListFromServerUntil.NB = s;
	}
}