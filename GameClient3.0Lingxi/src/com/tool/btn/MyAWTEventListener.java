package com.tool.btn;

import java.awt.AWTEvent;
import java.awt.event.AWTEventListener;
import java.awt.event.KeyEvent;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.swing.*;

import com.gl.util.Xy2Util;
import com.tool.imagemonitor.ScriptTask;
import com.tool.role.RoleProperty;
import org.come.Frame.*;
import org.come.Jpanel.ZhuJpanel;
import org.come.Jpanel.mountJPanel;
import org.come.action.MapAction;
import org.come.bean.*;
import org.come.entity.Baby;
import org.come.entity.Goodstable;
import org.come.entity.Mount;
import org.come.entity.RoleTableList;
import org.come.feixingqi.FeixingJframe;
import org.come.gltools.HuanPiConfig;
import org.come.kuaijiejian.HotKeyMouseListen;
import org.come.model.Gamemap;
import org.come.model.petExchange;
import org.come.mouslisten.ChangeMouseSymbolMouslisten;
import org.come.mouslisten.GoodsMouslisten;
import org.come.mouslisten.PetAddPointMouslisten;
import org.come.npc.Creeps;
import org.come.socket.Agreement;
import org.come.socket.AgreementUtil;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;
import org.come.thread.LoadYeguaiRunnable;
import org.come.thread.TimeControlRunnable;
import org.come.until.*;

import com.tool.Document.RichDocument;
import com.tool.PanelDisplay.PetPanelShow;
import com.tool.image.ImageMixDeal;
import com.tool.image.ManimgAttribute;
import com.tool.imagemonitor.FightingMonitor;
import com.tool.role.RoleData;

import come.tool.Fighting.FightingMixDeal;
import come.tool.handle.HandleState;
import org.come.worldmap.TestWorldMapJframe;
import org.soaring.btn.SoaringBtn;

import static org.come.until.Util.ditubianma;

public class MyAWTEventListener implements AWTEventListener {

	private static String mesageType = "当前";// 消息类型
	
	public static boolean isCtrl = false;

	@Override
	public void eventDispatched(AWTEvent event) {
		if (event.getClass() == KeyEvent.class) {
			// 被处理的事件是键盘事件.
			KeyEvent keyEvent = (KeyEvent) event;
			if (keyEvent.getID() == KeyEvent.KEY_PRESSED) {
				keyReleased(keyEvent);
			} else if (keyEvent.getID() == KeyEvent.KEY_RELEASED){
				FormsManagement.HideForm(46);
			}
		}else{
			System.out.println("不知道什么事件!!!");
		}
	}
	
	private void keyReleased(KeyEvent event) {
		switch (event.getKeyCode()) {
		case KeyEvent.VK_ENTER://回车
			Mesage();
			break;
		case KeyEvent.VK_ESCAPE://ESC
	        if (FormsManagement.getframe(50).isVisible()) {
	        	FormsManagement.HideForm(50);
	        } else {
	        	FormsManagement.showForm(50);
	        }
			break;
		case KeyEvent.VK_UP://上
			if (msgIndex > 0) {
				msgIndex --;
				ZhuFrame.getZhuJpanel().getSendMes().setText(msgList.get(msgIndex));
				
			}
			break;
		case KeyEvent.VK_DOWN://下
			if (msgIndex < msgList.size() - 1) {
				msgIndex ++;
				ZhuFrame.getZhuJpanel().getSendMes().setText(msgList.get(msgIndex));
			}
			break;
		case KeyEvent.VK_F1://快捷键
			HotKeyMouseListen.doHotKey(HotKeyMouseListen.F1);
			break;
		case KeyEvent.VK_F2:
			HotKeyMouseListen.doHotKey(HotKeyMouseListen.F2);
			break;
		case KeyEvent.VK_F3:
			HotKeyMouseListen.doHotKey(HotKeyMouseListen.F3);
			break;
		case KeyEvent.VK_F4:
			HotKeyMouseListen.doHotKey(HotKeyMouseListen.F4);
			break;
		case KeyEvent.VK_F5:
			HotKeyMouseListen.doHotKey(HotKeyMouseListen.F5);
			break;
		case KeyEvent.VK_F6:
			HotKeyMouseListen.doHotKey(HotKeyMouseListen.F6);
			break;
		case KeyEvent.VK_F7:
			HotKeyMouseListen.doHotKey(HotKeyMouseListen.F7);
			break;
		case KeyEvent.VK_F8:
			HotKeyMouseListen.doHotKey(HotKeyMouseListen.F8);
			break;
		default:
			if (event.isAltDown()) {
				try {
					if (FightingMixDeal.State != HandleState.USUAL) {
						// 普通攻击 alt+a
						if (event.getKeyCode() == KeyEvent.VK_A) {
							FightOperation operation = FightingMonitor.getOperation();
							operation.Record(-1, -1, 0, null);
							FightingMonitor.execution(operation);
						} else if (event.getKeyCode() == KeyEvent.VK_W) {// 弹出法术列表 alt+s
							if (FightingMixDeal.State == HandleState.HANDLE_PLAYER|| FightingMixDeal.State == HandleState.HANDLE_PET) {
								FightingBtn.Btnfashu();
							}
						} else if (event.getKeyCode() == KeyEvent.VK_D) {// 防御alt+d
							if (FightingMixDeal.State == HandleState.HANDLE_PLAYER|| FightingMixDeal.State == HandleState.HANDLE_PET) {
								FightingBtn.Btnfangyu();
							}
						} else if (event.getKeyCode() == KeyEvent.VK_E) {// 物品栏alt+e
							if (!FormsManagement.getframe(2).isVisible()) {
								FormsManagement.showForm(2);
							} else {
								FormsManagement.HideForm(2);
							}
						} else if (event.getKeyCode() == KeyEvent.VK_T) {// ALT+T 保护
							FightingBtn.Btnbaohu();
						} else if (event.getKeyCode() == KeyEvent.VK_B) {// ALT+B 捕捉
							FightingBtn.Btnbuzhua();
						} else if (event.getKeyCode() == KeyEvent.VK_S) {// ALT+s 自动法术
							if (FightingMixDeal.State == HandleState.HANDLE_PLAYER|| FightingMixDeal.State == HandleState.HANDLE_PET) {
								FightOperation operation = FightingMonitor.getOperation();
								if (operation.getSpell() == null) {
									ZhuFrame.getZhuJpanel().addPrompt2("没有默认的法术");
									return;
								}
								FightingMonitor.mousesname = operation.getSpell();
								FightingMonitor.mousestate = 1;
								MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE8);
								ZhuFrame.getZhuJpanel().HideBeastBtn();
							}
						}
					} else {
						// alt+1键打开小地图
						if (event.getKeyCode() == KeyEvent.VK_1) {
							if (!TestsmallmapJframe.getTestsmallmapJframe().isVisible()) {
								if (Util.mapmodel.getMin_x() > 0) {
									TestsmallmapJframe.getTestsmallmapJframe().setLocation(70, 80);
									//小地图
									TestsmallmapJframe.getTestsmallmapJframe().getTestsmallmapJpanel().extracted(TestsmallmapJframe.getTestsmallmapJframe().getChuansongNum());
									FormsManagement.showForm(22);
								}
							} else {
								FormsManagement.HideForm(22);
							}
						}else if (event.getKeyCode() == KeyEvent.VK_3) {
							//alt+3指引
							if(RookieGuideJframe.getRookieGuideJframe().isVisible()){
								FormsManagement.HideForm(68);
							}else{
								FormsManagement.showForm(68);
							}

//							if (!FeixingJframe.getFeixingjframe().isVisible()) {
//								FormsManagement.showForm(401);
//								SendMessageUntil.toServer(Agreement.getAgreement().FlyAgreement());
//							} else {
//								FormsManagement.HideForm(401);
//							}
						}else if (event.getKeyCode() == KeyEvent.VK_2) {
							//alt+2打开世界地图
							if (!TestWorldMapJframe.getTestWorldMapJframe().isVisible()) {
								FormsManagement.showForm(909);
							} else {
								FormsManagement.HideForm(909);
							}
						}  else if (event.getKeyCode() == KeyEvent.VK_Q) {// alt+q 打开或者关闭任务列表
							if (!FormsManagement.getframe(3).isVisible()) {
								FormsManagement.showForm(3);
								TesttaskJframe.getTesttaskJframe().getJtask().showTaskMethod(true);
							} else {
								FormsManagement.HideForm(3);
							}
						} else if (event.getKeyCode() == KeyEvent.VK_4) {
							//alt+4榜
							if(RankingListJframe.getRankingListJframe().isVisible()){
								FormsManagement.HideForm(60);
							}else{
								String mes = Agreement.getAgreement().pankinglistAgreement("1");
								SendMessageUntil.toServer(mes);
							}

//							if(RookieGuideJframe.getRookieGuideJframe().isVisible()){
//								FormsManagement.HideForm(68);
//							}else{
//								FormsManagement.showForm(68);
//							}
						}else if (event.getKeyCode() == KeyEvent.VK_W) {// alt+w 人物属性面板
							if (!FormsManagement.getframe(0).isVisible()) {
								FormsManagement.showForm(0);
							} else {
								FormsManagement.HideForm(0);
							}
							PetAddPointMouslisten.getplayerValue();// 设置面板里面的基本参数
						} else if (event.getKeyCode() == KeyEvent.VK_O) {// 召唤兽属性面板
	                        if (UserMessUntil.getChosePetMes() != null) {// 如果已经携带了召唤兽,那么打开面板的时候默认就打开所有的选中的信息
								PetPanelShow.ShowMesForJpanel();
							}
							if (!FormsManagement.getframe(6).isVisible()) {
								PetPanelShow.Show();
							} else {
								FormsManagement.HideForm(6);
							}
						} else if (event.getKeyCode() == KeyEvent.VK_I|| event.getKeyCode() == KeyEvent.VK_E) {// 道具栏
							if (!FormsManagement.getframe(2).isVisible()) {
								// 设置存款
								ZhuJpanel.setUseGoodsType(0);
								FormsManagement.showForm(2);
							} else {
								// 将使用物品的状态改为人物点击状态
								ZhuJpanel.setUseGoodsType(0);
								FormsManagement.HideForm(2);
							}
						} else if (event.getKeyCode() == KeyEvent.VK_A) {// 切磋alt+A
							MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE6);
						} else if (event.getKeyCode() == KeyEvent.VK_T) {// 组队alt+t
							ChangeMouseSymbolMouslisten.dianji("组队快捷键");
						} else if (event.getKeyCode() == KeyEvent.VK_G) {// 给予alt+g
							MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE3);
						} else if (event.getKeyCode() == KeyEvent.VK_X) {// 交易alt+x
							MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE5);
						} else if (event.getKeyCode() == KeyEvent.VK_R) {// 坐骑alt+r
							if (!FormsManagement.getframe(7).isVisible()) {
								// 向服务器发送消息请求坐骑列表
								FormsManagement.showForm(7);
								String sendmes = Agreement.getAgreement().MountAgreement();
								SendMessageUntil.toServer(sendmes);
							} else {
								FormsManagement.HideForm(7);
							}
						} else if (event.getKeyCode() == KeyEvent.VK_F) {// 好友ctrl+f
							MessagrFlagUntil.ReceiveFriend();
						} else if (event.getKeyCode() == KeyEvent.VK_Y) {// 宝宝alt+y
							if (!FormsManagement.getframe(1).isVisible()) {
								Baby baby = UserMessUntil.getbaby(TestChildJframe.getTestChildJframe().getTestChildJpanel().getBabyid());
								TestChildJframe.getTestChildJframe().getTestChildJpanel().ShowBaby(baby);
								FormsManagement.showForm(1);
							} else {
								FormsManagement.HideForm(1);
							}
						} else if (event.getKeyCode() == KeyEvent.VK_V) {// ALT+v// 法宝界面
							if (!FormsManagement.getframe(43).isVisible()) {
								// 设置存款
								FormsManagement.showForm(43);
							} else {
								FormsManagement.HideForm(43);
							}
						} else if (event.getKeyCode() == KeyEvent.VK_B) {// ALT+b	// 帮派界面
							if (FormsManagement.getframe(48).isVisible()) {
								FormsManagement.HideForm(48);
								return;
							}
							if (ImageMixDeal.userimg.getRoleShow().getGang_id() == null|| ImageMixDeal.userimg.getRoleShow().getGang_id().intValue() == 0) {
								ZhuFrame.getZhuJpanel().addPrompt2("你没有帮派!");
								return;
							}
							// 向服务器发送信息
							String senmes = Agreement.getAgreement().IntogangAgreement(ImageMixDeal.userimg.getRoleShow().getGang_id().toString());
							SendMessageUntil.toServer(senmes);
						} else if (event.getKeyCode() == KeyEvent.VK_S) {// ALT+s 系统设置
							ZhuFrame.getZhuJpanel().showIsFeiBtn(1);
//							if (!FormsManagement.getframe(50).isVisible()) {
//								// 设置存款
//								FormsManagement.showForm(50);
//							} else {
//								FormsManagement.HideForm(50);
//							}
						} else if (event.getKeyCode() == KeyEvent.VK_0) {// ALT+s 小表情界面
							if (!FormsManagement.getframe(52).isVisible()) {
								// 设置存款
								FormsManagement.showForm(52);
							} else {
								FormsManagement.HideForm(52);
							}
						} else if (event.getKeyCode() == KeyEvent.VK_4) {
							ManimgAttribute.ISNAME = !ManimgAttribute.ISNAME;
						} else if (event.getKeyCode() == KeyEvent.VK_5) {
							ManimgAttribute.ISTCP = !ManimgAttribute.ISTCP;
						} else if (event.getKeyCode() == KeyEvent.VK_6) {
							ImageMixDeal.ISSTALL = !ImageMixDeal.ISSTALL;
						} else if(event.getKeyCode()==KeyEvent.VK_C){//飞行器
							if( FightingMixDeal.State == 0){
								FeixingJframe.getFeixingjframe().getFeixingJPanel().getBtnRiding().rideOrReset();
							}
						}
					}
				} catch (Exception e1) {
					e1.printStackTrace();
				}
			} else if (event.isControlDown()){
				FightingMixDeal.status();
			}
			break;
		}
	}

	public static String getMesageType() {
		return mesageType;
	}

	public static void setMesageType(String mesageType) {
		MyAWTEventListener.mesageType = mesageType;
	}

	/** 聊天框处理 */
	private static long time;
	
	public static List<String> msgList;
	public static int msgIndex;
	
	static {
		msgIndex = 0;
		msgList = new ArrayList<>();
	}

	public static void Mesage() {
		// 3514
		JTextField field = ZhuFrame.getZhuJpanel().getSendMes();
		if (field.isFocusOwner()) {
			String sendmes = ((RichDocument) field.getDocument()).sendText();// 发送的消息
			if (sendmes.equals("")) {
				ZhuFrame.getZhuJpanel().addPrompt("请输入内容");
				return;
			}
			int max=RoleData.getRoleData().getLoginResult().getTurnAround()*50;
			if (max<50) {max=50;}
			if (field.getText().length() > max) {
				ZhuFrame.getZhuJpanel().addPrompt("最大字符限制"+max+"个");
				return;
			}
			if (mgc(sendmes)) {
				ZhuFrame.getZhuJpanel().addPrompt("发送内容带有敏感词");
				return;
			}
			if (!msgList.contains(sendmes)) {
				msgList.add(sendmes);
			} else {
				msgList.remove(msgList.indexOf(sendmes));
				msgList.add(sendmes);
			}
			msgIndex = msgList.size();
			if (msgList.size() > 15) {
				msgList.remove(0);
			}
			
			// 将聊天输入框的内容清空
			field.setText("");
			Mesage(sendmes, mesageType);
		} else {
			field.requestFocus();
		}
	}

	public static void Mesage(String sendmes, String type) {
		//添加垃圾召唤兽
//		SummonPetBean summonPetBean = new SummonPetBean();
//		summonPetBean.setOpertype(0);
//		summonPetBean.setPetid(new BigDecimal(sendmes));
//		String mes = Agreement.getAgreement().summonpetAgreement(GsonUtil.getGsonUtil().getgson().toJson(summonPetBean));
//		SendMessageUntil.toServer(mes);
//		String guide="5019-1350-1130-400024-100";
//		int sid=105;
//		String[] v= guide.split("-");
//		TimeControlRunnable.addTask(new ScriptTask(v, sid));
		//回合操作提示
		if(sendmes.split("@")[0].equals("提示")&&sendmes.split("@").length==2){
			if(sendmes.split("@")[1].equals("关")){
				GameClient.isTiShi=false;
			}else if(sendmes.split("@")[1].equals("开")){
				GameClient.isTiShi=true;
			}
			return;
		}
		// 0当前 1队伍 2帮派 3世界 4传音
		NChatBean bean = new NChatBean();
		bean.setMessage(sendmes);
		if (type.equals("世界")) {
			bean.setId(3);
			long time2 = System.currentTimeMillis();
			if (time2 - time < 2000) {
				ZhuFrame.getZhuJpanel().addPrompt("世界喊话间隔2秒");
				return;
			}
			time = time2;
		} else if (type.equals("当前")) {
			bean.setId(0);
			long time2 = System.currentTimeMillis();
			if (time2 - time < 2000) {
				ZhuFrame.getZhuJpanel().addPrompt("当前喊话间隔2秒");
				return;
			}
			time = time2;
		} else if (type.equals("帮派")) {
			if (ImageMixDeal.userimg.getRoleShow().getGang_id().compareTo(new BigDecimal(0)) != 1) {
				ZhuFrame.getZhuJpanel().addPrompt2("您没有帮派，无法发送帮派信息！！");
				return;
			}
			long time2 = System.currentTimeMillis();
			if (time2 - time < 2000) {
				ZhuFrame.getZhuJpanel().addPrompt("当前喊话间隔2秒");
				return;
			}
			time = time2;
			bean.setId(2);
		} else if (type.equals("队伍")) {
			if (mesageType.equals("队伍")) {
				if (ImageMixDeal.userimg.getRoleShow().getTroop_id() == null) {
					ZhuFrame.getZhuJpanel().addPrompt2("您还没有加入队伍，无法发送队伍信息！！");
					return;
				}
			}
			bean.setId(1);
		} else if (type.equals("传音")) {
			// 判断是否有小喇叭
			int a = 0;
			for (int i = 0; i < GoodsListFromServerUntil.getGoodslist().length; i++) {
				Goodstable good = GoodsListFromServerUntil.getGoodslist()[i];
				if (good == null)
					continue;
				if (good.getType() == 2324) {
					// 消耗喇叭，发送物品使用情况
					good.setUsetime(good.getUsetime() - 1);
					GoodsMouslisten.gooduse(good, 1);
					if (good.getUsetime() <= 0)
						GoodsListFromServerUntil.Deleted(i);
					a = 1;
					break;
				}
			}
			if (a == 0) {
				ZhuFrame.getZhuJpanel().addPrompt2("您没有足够小喇叭了！！！");
				return;
			}
			bean.setId(4);
		}
			String value = Agreement.getAgreement().chatAgreement(
					GsonUtil.getGsonUtil().getgson().toJson(bean));
			// 向服务器发送信息
			SendMessageUntil.toServer(value);

//		for(int i=0;i<100000;i++) {
//			String mes = "80000#材料小可爱#400609#0#0#433^3128^361#0#434^1288^603#0#435^2593^726#0#436^656^961#0#437^2237^1857#0#438^870^1853#0#439^28^1967#0#440^2030^582#0#441^2072^582#0#442^2946^1692#0#443^2906^155#0#444^2506^1777#0#445^1567^166#0#446^684^975#0#447^2934^197#0#448^1268^303#0#449^30^979#0#450^2195^1032#0#451^1518^201#0#452^2079^575#0#453^321^1640#0#454^335^1703#0#455^3182^1434#0#456^2790^752#0#457^356^1633#0#458^3158^98#0#459^2002^512#0#460^628^968#0#461^2836^784#0#462^2614^726";
//			LoadYeguaiRunnable.upMonster(mes, false);
//		}

	}

	static String[] v = { "#T", "#X", "#J", "#Q", "#D", "#P", "Q号", "q号", "QQ","qq", "Qq", "公益服", "免费送", "扣扣群" };

	// 敏感词判断
	public static boolean mgc(String text) {
		for (int i = 0; i < v.length; i++) {
			if (text.indexOf(v[i]) != -1) {
				return true;
			}
		}
		return false;
	}
}