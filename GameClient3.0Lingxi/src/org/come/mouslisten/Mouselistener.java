package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;
import java.util.List;

import cn.hutool.json.JSONUtil;
import come.tool.Fighting.SkillTx;
import org.come.Frame.MsgJframe;
import org.come.Frame.OptionsJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.FrameMessageChangeJpanel;
import org.come.Jpanel.GameJpanel;
import org.come.Jpanel.ZhuJpanel;
import org.come.bean.Coordinates;
import org.come.bean.Path;
import org.come.bean.PathPoint;
import org.come.bean.RoleShow;
import org.come.entity.Goodstable;
import org.come.kuaijiejian.HotKeyMouseListen;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.thread.TimeControlRunnable;
import org.come.until.*;

import com.tool.image.ImageMixDeal;
import com.tool.image.ManimgAttribute;
import com.tool.imagemonitor.FightingMonitor;
import com.tool.imagemonitor.PlayerMonitor;
import com.tool.imagemonitor.ScriptOpen;
import com.tool.tcpimg.InputBean;
import come.tool.BangBattle.BangFight;
import come.tool.Fighting.FightingMixDeal;
import come.tool.JDialog.TiShiUtil;
import come.tool.Scene.Scene;
import come.tool.handle.HandleState;
import come.tool.map.XLPath;

import javax.swing.*;

import static come.tool.Fighting.FightingMixDeal.buffUtil;

public class Mouselistener implements MouseMotionListener,MouseListener {
	int xd = 0;
	int yd = 0;
	public static boolean yidong = false;

	private InputBean inputBean;
	
	public Mouselistener() {
		super();
	}

	@Override
	public void mouseReleased(MouseEvent e) {
        if (inputBean!=null) {
        	DJInputBean(inputBean);
        	inputBean=null;
		}else if (FightingMixDeal.State == HandleState.USUAL&&e.getButton() == MouseEvent.BUTTON3||e.getButton() == MouseEvent.BUTTON1) {//左键走
			if(e.getButton() == MouseEvent.BUTTON3)//左键走
				ImageMixDeal.userimg.setZOU(false);
			else
				ImageMixDeal.userimg.setZOU(true);
			if (yidong) {
				int x = e.getX();
				int y = e.getY();
				int xdd = (Util.mapmodel.getShot_x() + x) / 20;
				int ydd = (Util.mapmodel.getShot_y() + y) / 20;
				if (xd != xdd || yd != ydd) {
					xd = xdd;
					yd = ydd;
					Pathfinding(xd, yd);
				}
			}
		}
		
	}
	@Override
	public void mousePressed(MouseEvent e) {
		if (Util.isM()) {return;}
		int x=e.getX(),y=e.getY();
		if (e.getButton() == MouseEvent.BUTTON1) {
			if (x>ScrenceUntil.Screen_x) {
				x-=ScrenceUntil.Screen_x;
				x-=3;//偏移
				if (y<=(ScrenceUntil.ChatFram_y/10*5-20)) {
					inputBean=FrameMessageChangeJpanel.chatbox1.isMonitor(x, y);
					if (inputBean!=null) {inputBean.setM(true);}	
				}else if (y>=ScrenceUntil.ChatFram_y/10*5) {
					y-=ScrenceUntil.ChatFram_y/10*5;
					inputBean=FrameMessageChangeJpanel.chatbox2.isMonitor(x, y);
					if (inputBean!=null) {inputBean.setM(true);}
				}
				return;
			}else if (FrameMessageChangeJpanel.chatbox.isDisplay()) {
				int w=FrameMessageChangeJpanel.chatbox.getW();
				int h=FrameMessageChangeJpanel.chatbox.getH();
				if (x<=w&&y>=ScrenceUntil.Screen_y-45-h&&y<ScrenceUntil.Screen_y-45) {
					inputBean=FrameMessageChangeJpanel.chatbox.isMonitor(x, y-(ScrenceUntil.Screen_y-45-h));
					if (inputBean!=null) {inputBean.setM(true);}
				}
			}
			else{
				//物品提示增加点击查看
				//  1400*880  x-190,y-170  18>y>2  , 384>x>318
				//  950*670  x-190,y-92  18>y>2  , 384>x>318
				//  800*600  x-190,y-71  18>y>2  , 384>x>318
				try {
					if(GameJpanel.getGameJpanel().getSystemPrompt1().size()>0&&GameJpanel.getGameJpanel().getSystemPrompt1().get(0).IsTime()) {
						int xp=190;
						int yp=170;
						switch (ScrenceUntil.Screen_x){
							case 950:yp=92;
								break;
							case 800:yp=71;
								break;
						}
						inputBean = GameJpanel.getGameJpanel().getSystemPrompt1().get(0).getLabel().isMonitor(x - ScrenceUntil.Screen_x / 2 + xp, y - yp);
//						System.out.println(x + ":" + y);
						if (inputBean != null) {
							inputBean.setM(true);
						}
					}
				}catch (Exception ee){
				}
			}
		}
		if (FightingMixDeal.State == HandleState.USUAL) {
			if (GoodsMouslisten.replacepath == -1) {
			    if (e.getButton() == MouseEvent.BUTTON3){// 右键点击
				   MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
				   yidong = true;
		    	}else if (e.getButton() == MouseEvent.BUTTON1) {
					if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE12) || MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE13)) {
						MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
						yidong = false;//左键走
					}else{
						yidong = true;//左键走
					}
				   ImageMixDeal.MonitorTrigger(Util.mapmodel.getShot_x()+x,Util.mapmodel.getShot_y()+y);
			    }
		    }else {
			    if (e.getButton() == MouseEvent.BUTTON3){//右键点击
				   GoodsMouslisten.goodreplace(-1, -1);
			    }else if (e.getButton() == MouseEvent.BUTTON1) {//左击
			    	OptionsJframe.getOptionsJframe().getOptionsJpanel().
					showBox(TiShiUtil.GoodDiscatd, null,"#W确定要将#G"+GoodsListFromServerUntil.Getgood(GoodsMouslisten.replacepath).getGoodsname()+"#W物品丢弃吗?");  
				}
		    }
			//快捷键
			if (HotKeyMouseListen.replacepath != -1||HotKeyMouseListen.replacepathskillId!=-1) {
				int index=-1;
				if(HotKeyMouseListen.replacepath!=-1){
					index=HotKeyMouseListen.replacepath;
				}else if (HotKeyMouseListen.replacepathskillId!=-1){
					index=HotKeyMouseListen.replacepathskillId;
				}
				 if (e.getButton() == MouseEvent.BUTTON1||e.getButton() == MouseEvent.BUTTON3) {//左击
					ZhuJpanel zhuJpanel = ZhuFrame.getZhuJpanel();
					HotKeyMouseListen.keyMap.remove(zhuJpanel.getHotKeyGoodsListLabel()[index].getName());
					HotKeyMouseListen.writeHotkey(ImageMixDeal.userimg.getRoleShow().getRole_id().toString(), JSONUtil.toJsonStr(HotKeyMouseListen.keyMap));
					zhuJpanel.hotKeyImg();
					zhuJpanel.getHotKeyGoodsListLabelNum()[index].setText("");
					zhuJpanel.getHotKeyGoodsListLabel()[index].setIcon(null);
					zhuJpanel.getHotKeyGoodsListLabelFID()[index].setIcon(null);
					HotKeyMouseListen.replacepath=-1;
					HotKeyMouseListen.replace=-1;
					HotKeyMouseListen.replacepathskillId=-1;
					HotKeyMouseListen.replacepathskill=null;
				}
			}
		}else {
			if (e.getButton() == MouseEvent.BUTTON3){// 右键点击
				if (FightingMonitor.mousestate != 0) {
					if (FightingMixDeal.State == HandleState.HANDLE_PLAYER) {
						ZhuFrame.getZhuJpanel().ShowManBtn(FightingMixDeal.isLL());
					}else if (FightingMixDeal.State == HandleState.HANDLE_PET) {
						ZhuFrame.getZhuJpanel().ShowBeastBtn();
					}
				}
				FightingMonitor.mousesname = "普通攻击";
				FightingMonitor.mousestate = 0;
				MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
			}else if (e.getButton() == MouseEvent.BUTTON1) {
				FightingMixDeal.MonitorTrigger(e.getX(), e.getY());
			}
		}
	}

	@Override
	public void mouseExited(MouseEvent e) {
		//鼠标图标
		if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE12) || MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE13)) {
			MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
		}
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		//所有界面鼠标监听 313611232
//		SkillTx stx=buffUtil.MonitorBuff(e.getX(), e.getY());
//		if(stx!=null){
//			System.out.println("不为空");
//		}else{
//			System.out.println("空");
//		}
	}

	@Override
	public void mouseClicked(MouseEvent e) {

	}
	/**寻路*/
	public static void Pathfinding(int x, int y) {
		TimeControlRunnable.removeScript();
		XL(x, y);
	}
	/**寻路*/
	public static void XL(int x, int y){
		if (!SendMessageUntil.CanDoConnectOrNo) {
			FrameMessageChangeJpanel.addtext(5, "重连中,时间若太长重上", null, null);
			return;
		}
		if (!BangFight.getBangFight().isChao()) {
			ZhuFrame.getZhuJpanel().addPrompt2("你当前状态被限制");
			return;
		}
		if (x > 2 && x < Util.mapmodel.getW() - 2 && y > 2 && y < Util.mapmodel.getH() - 2) {
			ManimgAttribute.addEffects("点击", x * 20, y * 20);
		}
		RoleShow roleShow = ImageMixDeal.userimg.getRoleShow();
		if (roleShow.getFighting() != 0) {
			return;
		}
		// 处于摆摊状态时不可以移动
		if (roleShow.getBooth_id() != null) {
			return;
		}
		if (ImageMixDeal.userimg.getTeams() == null) {
			return;
		}
		if ((roleShow.getFeixing_id()<=0 && roleShow.getMount_id() != 7 )|| Util.ditubianma == 3320 || Util.ditubianma == 1732 || Util.ditubianma == 1761 || (ImageMixDeal.scene != null && ImageMixDeal.scene.getSceneId() == Scene.DNTGID)) {
				int rx = roleShow.getX() / 20;
				int ry = roleShow.getY() / 20;
				if (rx < 0 || ry < 0
						|| rx >= Util.mapmodel.getjMap().getMaprules()[0].length
						|| ry >= Util.mapmodel.getjMap().getMaprules().length
						|| Util.mapmodel.mskpanduan(rx, ry)) {
					List<PathPoint> points = new ArrayList<>();
					points.add(new PathPoint(roleShow.getX(), roleShow.getY()));
					points.add(new PathPoint(x * 20, y * 20));
					Path.sendXandYToServer(points);
				} else {
					Path.findPath(Util.mapmodel.getNodes(), rx, ry, x, y);
				}
		} else {
			List<PathPoint> points = new ArrayList<>();
			points.add(new PathPoint(roleShow.getX(), roleShow.getY()));
			points.add(new PathPoint(x * 20, y * 20));
			Path.sendXandYToServer(points);
		}
	}
	/**点击出来*/
	public static void DJInputBean(InputBean inputBean){
		inputBean.setM(false);
		if (inputBean.getType()==2||inputBean.getType()==3||inputBean.getType()==4) {
			String sendmes = Agreement.getAgreement().richMAgreement(GsonUtil.getGsonUtil().getgson().toJson(inputBean));
	        SendMessageUntil.toServer(sendmes);
		}else if (inputBean.getType()==1) {
			String name=inputBean.getName().substring(1,inputBean.getName().length()-1);
			ZhuFrame.getZhuJpanel().creatroletext(inputBean.getId(), name);
		}else if (inputBean.getType()==11||inputBean.getType()==12) {//申请入队
			ManimgAttribute attribute=ImageMixDeal.huoquLogin(inputBean.getId());
			if (attribute!=null&&attribute.getLeixing()==0) {ZhuFrame.getZhuJpanel().addPrompt2("不能对自己进行操作");return;}
			if (inputBean.getType()==11) {//申请入队
				PlayerMonitor.teamApply(inputBean.getId());
			}else if (inputBean.getType()==12) {//拉人入队
//				RoleShow role=ImageMixDeal.userimg.getRoleShow();
//				if (role.getCaptian() ==0) {
//					ZhuFrame.getZhuJpanel().addPrompt2("你不是队长");
//					return;
//				}
//				RoleShow roleShow = attribute.getRoleShow();
//				if (roleShow.getBooth_id() != null || roleShow.getFighting() != 0) {
//					ZhuFrame.getZhuJpanel().addPrompt("申请人处于繁忙状态！！！");
//					return;
//				}
//				String[] v = role.getTeamInfo().split("\\|");
//				if (v == null || v.length >= 5) {
//					ZhuFrame.getZhuJpanel().addPrompt2("无法加人");
//					return;
//				}
//				String sendmes = Agreement.getAgreement().TeamAgreeAgreement(roleShow.getRolename());
//				SendMessageUntil.toServer(sendmes);
			}
		}else if (inputBean.getType()==10||inputBean.getType()==20||inputBean.getType()==21||
				inputBean.getType()==22||inputBean.getType()==23||inputBean.getType()==24||inputBean.getType()==25) {
			if (FightingMixDeal.State != HandleState.USUAL) {
				return;
			}
			Coordinates zb=inputBean.getZb();
			if (zb!=null) {
				RoleShow roleShow =ImageMixDeal.userimg.getRoleShow();
				List<Object> list=XLPath.ZDXL(roleShow.getX(), roleShow.getY(), roleShow.getMapid().intValue(), zb.getX(), zb.getY(), zb.getMapID());
			    if (list==null) {
			    	ZhuFrame.getZhuJpanel().addPrompt2("你所在位置无法达到目的地");
					return;
				}
//			       目的类型0系统野怪 1自定义野怪 2击杀NPC 3问候NPC 4给与物品 5护送任务
			    if (inputBean.getType()==21||inputBean.getType()==22||inputBean.getType()==23||inputBean.getType()==25) {
					int type=inputBean.getType()-20;
//					0寻路  1点击NPC 2点击系统野怪  3选择传送选项 
					ScriptOpen open=new ScriptOpen(type==1?2:1);
					open.setNpc(inputBean.getId().intValue());
					list.add(0, open);
				}
			    TimeControlRunnable.addScript(list);
			}
		}
	}

	@Override
	public void mouseDragged(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseMoved(MouseEvent e) {
		// TODO Auto-generated method stub
		int x=e.getX(),y=e.getY();
		if (x>ScrenceUntil.Screen_x) {
			x-=ScrenceUntil.Screen_x;
			x-=3;//偏移
		}
		if(ImageMixDeal.userimg.getRoleShow().getFighting() != 0) {
			FightingMixDeal.nameColor(e.getX(), e.getY());
		} else {
			ImageMixDeal.colorName(Util.mapmodel.getShot_x()+x,Util.mapmodel.getShot_y()+y);
		}
	}
}
