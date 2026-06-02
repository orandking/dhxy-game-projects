package org.come.npc;

import com.tool.image.ManimgAttribute;
import com.tool.role.RoleData;
import come.tool.Fighting.FightingMove2;
import org.come.Frame.NPCJfram;
import org.come.Frame.TaobaoCourtMainJframe;
import org.come.Frame.VIPShopJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.NPCJpanel;
import org.come.Jpanel.ZhuJpanel;
import org.come.bean.ChangeMapBean;
import org.come.control.EnterGameControl;
import org.come.entity.Goodstable;
import org.come.feixingqi.Feixing;
import org.come.feixingqi.FeixingJPanel;
import org.come.feixingqi.FeixingJframe;
import org.come.feixingqi.RanLingRunnable;
import org.come.model.Door;
import org.come.model.Gamemap;
import org.come.socket.Agreement;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;
import org.come.thread.TimeControlRunnable;
import org.come.until.*;

import com.tool.ModerateTask.TaskMixDeal;
import com.tool.image.ImageMixDeal;
import come.tool.Fighting.FightingMixDeal;
import come.tool.handle.HandleState;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * 传送
 * @author Administrator
 *
 */
public class TP{
	/**
	 * 判断点击是否为tp
	 * 设置vip等级地图 313611232
	 */
	public static boolean isTP(String msg){
		NPCJpanel npcjpanel = NPCJfram.getNpcJfram().getNpcjpanel();
		if (npcjpanel.getNpcInfoBean()==null)return false;
		if (npcjpanel.getNpcInfoBean().getDoors()==null)return false;
		 for (int i = 0; i < npcjpanel.getNpcInfoBean().getDoors().size(); i++) {
				if ( npcjpanel.getNpcInfoBean().getDoors().get(i)!=null && npcjpanel.getNpcInfoBean().getDoors().get(i).getDoorkey().equals(msg)) {
					BigDecimal viplevel= getVipLevel(RoleData.getRoleData().getLoginResult().getPaysum());
					if(npcjpanel.getNpcInfoBean().getDoors().get(i).getDoortext()!=null && npcjpanel.getNpcInfoBean().getDoors().get(i).getDoortext()!=""){
						String[] text = npcjpanel.getNpcInfoBean().getDoors().get(i).getDoortext().split("=");
						if(text.length>1 && text[0].equals("vip")){
							if(Integer.valueOf(text[1]) <= viplevel.intValue()){
								tp(npcjpanel.getNpcInfoBean().getDoors().get(i),2);
								return true;
							}else{
								ZhuFrame.getZhuJpanel().addPrompt2("你的vip等级这么拉跨,还想进去打宝?");
								return false;
							}
						}
					}
					tp(npcjpanel.getNpcInfoBean().getDoors().get(i),2);
					return true;
				}
			}  
		return false;
	}
	/**
	 * door生成
	 */
	 public static Door scdoor(String mapid,int x,int y){
		 Door door=new Door();
		 door.setDoormap(mapid);
		 door.setDoorpoint(x+"|"+y);
		return door;
	 }
	/**
	 * 给传送旗做路标
	  * 0是旧旗子 其他数是新旗子的使用次数
	  */
	 public static void FlightRedraw(Goodstable good,int leixing){
		  if (!TaskMixDeal.istp()) {
			  ZhuFrame.getZhuJpanel().addPrompt2("传送限制");
			  return;
		 }
		 String flag=Util.mapmodel.getGamemap().getMapflag();
		 if (flag == null||!flag.equals("1")||ImageMixDeal.userimg.getTeams()==null) {
				ZhuFrame.getZhuJpanel().addPrompt2("飞行棋使用限制");
				return;
		 }
		//获取当前的位置信息
		 String path=ImageMixDeal.userimg.getRoleShow().getMapid()+","+Util.mapmodel.getGamemap().getMapname()+","+ImageMixDeal.userimg.getRoleShow().getX()+","+ImageMixDeal.userimg.getRoleShow().getY();    
		 if (leixing==0) {
			 String[] vs=good.getValue().split("\\|");
			 good.setValue("传送="+path+"|"+vs[1]);
		 }else {
			 good.setValue("传送="+path+"|可用次数="+leixing);
		 }
		 ZhuFrame.getZhuJpanel().addPrompt2("已经重新做好路标");
	 }

	static Map<BigDecimal,Feixing> tempFeixing=new HashMap<>();
	/**
	 *  0是传送门传送
	 *  1是传送器传送
	 *  2是NPC传送
	 *  3是脚本传送
	 *  4是进入帮派
	 * @param door
	 */
	public static void tp(Door door,int type){
		//飞行器进不了屋子
		jinFei(door.getDoormap());
		if(checkSpeed())return;
		if (door==null) return;
		if (type!=3&&type!=0) {
			TimeControlRunnable.removeScript();
		}
		if (FightingMixDeal.State!=HandleState.USUAL) {
			ZhuFrame.getZhuJpanel().addPrompt2("你在战斗中");
			 return ;
		}
		//复制写给客户端的流	
		ChangeMapBean changeMapBean=new ChangeMapBean();
		changeMapBean.setMapid(door.getDoormap());
		String dxy=door.getDoorpoint();
		String a[] = dxy.split("\\|");
		int dx=Integer.parseInt(a[0]);
		int dy=Integer.parseInt(a[1]);
		changeMapBean.setMapx(dx);
		changeMapBean.setMapy(dy);	
		changeMapBean.setType(type);
		String sendMes = Agreement.getAgreement().ChangemapAgreement(GsonUtil.getGsonUtil().getgson().toJson(changeMapBean));
		//向服务器发送信息
		SendMessageUntil.toServer(sendMes);
	}

	//飞行器进不了屋子
	public static void jinFei(String mapid) {
		Gamemap gamemap = UserMessUntil.getAllmapbean().getAllMap().get(mapid);
		FeixingJPanel feixingJPanel1 = FeixingJframe.getFeixingjframe().getFeixingJPanel();
		if(gamemap.getFlyLimitation()==1){
			if (ImageMixDeal.userimg.getRoleShow().getFeixing_id()!=0){
				Feixing feixing = ZhuJpanel.getListFeixing().get(feixingJPanel1.getFeixingNO());
				GameClient.ff=false;
				ManimgAttribute.fxbj=false;
				ImageMixDeal.userimg.getRoleShow().setFeixing_id(0);
				ImageMixDeal.userimg.getRoleShow().setFeixinglorder(0);
				ImageMixDeal.userimg.changeskin(null);
				String mes = Agreement.getAgreement().rolechangeAgreement("F");
				SendMessageUntil.toServer(mes);
				FeixingJframe.getFeixingjframe().getFeixingJPanel().getBtnRiding().setText("起飞");
				ZhuFrame.getZhuJpanel().addPrompt2("此地禁飞!");
				tempFeixing.put(ImageMixDeal.userimg.getRoleShow().getRole_id(),feixing);
			}
		}else{
			Feixing feixing = tempFeixing.get(ImageMixDeal.userimg.getRoleShow().getRole_id());
			if(feixing!=null) {
				int mountid = feixing.getFeixingid().intValue();
				ImageMixDeal.userimg.getRoleShow().setFeixing_id(mountid);
				ImageMixDeal.userimg.getRoleShow().setFeixinglorder(feixing.getFeixinglorder());
				ExpIncreaseUntil.showFeixingValue(feixing);
				ImageMixDeal.userimg.changeskin(null);
				GameClient.ff = true;
				String mes = Agreement.getAgreement().rolechangeAgreement("F" + ImageMixDeal.userimg.getRoleShow().getFeixing_id() + "=" + feixing.getMid());
				SendMessageUntil.toServer(mes);
				if (feixingJPanel1.getOpenTx().getIcon() != null) {
					ManimgAttribute.fxbj = true;
				}
				FeixingJframe.getFeixingjframe().getFeixingJPanel().getBtnRiding().setText("降落");
				tempFeixing.remove(ImageMixDeal.userimg.getRoleShow().getRole_id());
			}
		}
	}

	public static void tp(int map,int x,int y){
		if (FightingMixDeal.State!=HandleState.USUAL) {
			ZhuFrame.getZhuJpanel().addPrompt2("你在战斗中");
			return;
		}
		//复制写给客户端的流	
		ChangeMapBean changeMapBean=new ChangeMapBean();
		changeMapBean.setMapid(map+"");
		changeMapBean.setMapx(x);changeMapBean.setMapy(y);	
		changeMapBean.setType(3);
		String sendMes = Agreement.getAgreement().ChangemapAgreement(GsonUtil.getGsonUtil().getgson().toJson(changeMapBean));
		SendMessageUntil.toServer(sendMes);
	}
	public static boolean checkSpeed(){
		//最近一次移动所需的时间毫秒
		long endt = FightingMove2.endt;
		//移动的时间差
		long l = System.currentTimeMillis() - FightingMove2.startMove;
        System.out.println("最近一次移动所需的时间毫秒"+endt);
        System.out.println("移动的时间差"+l);
		//防加速
		FightingMove2.endt=0;
		FightingMove2.ff=true;
		if(l<500&&endt<800)return false;
		if(l-endt>-800){
			System.out.println("移动正常");
			return false;
		}else{
			System.out.println("移动异常");
			return true;
		}
	}

	/**
	 * 获取VIP等级
	 *
	 * @param paysum
	 * @return
	 */
	public static BigDecimal getVipLevel(BigDecimal paysum) {
		BigDecimal level = new BigDecimal(0);
		if (paysum.compareTo(new BigDecimal(100)) < 0) {
			level = new BigDecimal(0);
		} else if (paysum.compareTo(new BigDecimal(200)) < 0) {
			level = new BigDecimal(1);
		} else if (paysum.compareTo(new BigDecimal(300)) < 0) {
			level = new BigDecimal(2);
		} else if (paysum.compareTo(new BigDecimal(400)) < 0) {
			level = new BigDecimal(3);
		} else if (paysum.compareTo(new BigDecimal(500)) < 0) {
			level = new BigDecimal(4);
		} else if (paysum.compareTo(new BigDecimal(600)) < 0) {
			level = new BigDecimal(5);
		} else if (paysum.compareTo(new BigDecimal(700)) < 0) {
			level = new BigDecimal(6);
		} else if (paysum.compareTo(new BigDecimal(800)) < 0) {
			level = new BigDecimal(7);
		} else if (paysum.compareTo(new BigDecimal(10000)) < 0) {
			level = new BigDecimal(8);
		} else if (paysum.compareTo(new BigDecimal(20000)) < 0) {
			level = new BigDecimal(9);
		} else if (paysum.compareTo(new BigDecimal(30000)) < 0) {
			level = new BigDecimal(10);
		}else if (paysum.compareTo(new BigDecimal(40000)) < 0) {
			level = new BigDecimal(11);
		}else if (paysum.compareTo(new BigDecimal(50000)) < 0) {
			level = new BigDecimal(12);
		}else if (paysum.compareTo(new BigDecimal(60000)) < 0) {
			level = new BigDecimal(13);
		}else if (paysum.compareTo(new BigDecimal(70000)) < 0) {
			level = new BigDecimal(14);
		}else if (paysum.compareTo(new BigDecimal(100000)) >= 0) {
			level = new BigDecimal(15);
		}
		return level;
	}
}
