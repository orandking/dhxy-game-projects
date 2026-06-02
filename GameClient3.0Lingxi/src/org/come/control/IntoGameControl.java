package org.come.control;

import org.come.Frame.TestsmallmapJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.ZhuJpanel;
import org.come.action.FromServerAction;
import org.come.bean.GetClientUserMesageBean;
import org.come.bean.LoginResult;
import org.come.bean.RoleShow;
import org.come.feixingqi.Feixing;
import org.come.feixingqi.FeixingJPanel;
import org.come.feixingqi.FeixingJframe;
import org.come.model.Gamemap;
import org.come.npc.TP;
import org.come.socket.Agreement;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;
import org.come.thread.LoadYeguaiRunnable;
import org.come.until.*;

import com.tool.image.ImageMixDeal;
import com.tool.image.ManimgAttribute;
import com.tool.role.RoleData;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * 
 * @author 黄建彬 返回进入游戏 inogam处理方法
 * 
 */
public class IntoGameControl implements FromServerAction {
	public static int rondamNum=0;
	@Override
	public void controlMessFromServer(String mes, String type) {
		GetClientUserMesageBean list2 = GsonUtil.getGsonUtil().getgson().fromJson(mes, GetClientUserMesageBean.class);
		if (list2.getIsmap() == 1) {
			try {
				//切换背景图  //场景切换特效
				Robot robot = new Robot();
				ImageMixDeal.screenshot=robot.createScreenCapture(new Rectangle((int)ZhuFrame.getZhuJpanel().getLocationOnScreen().getX(), (int)ZhuFrame.getZhuJpanel().getLocationOnScreen().getY(),
						ZhuFrame.getZhuJpanel().getWidth(), ZhuFrame.getZhuJpanel().getHeight()));
				ImageMixDeal.bjt=new ImageIcon(ImageMixDeal.screenshot.getScaledInstance(ImageMixDeal.screenshot.getWidth() ,
						ImageMixDeal.screenshot.getHeight() , BufferedImage.SCALE_DEFAULT)).getImage();
				ImageMixDeal.bjtimeFlag=0;
				ImageMixDeal.i1=1;
				ImageMixDeal.i2=1;
				ImageMixDeal.alpha=1.0f;
				ImageMixDeal.istypeNum= Util.random.nextInt(2);
				rondamNum = Util.random.nextInt(4) + 1;;
				//切换背景图  //场景切换特效
				ImageMixDeal.Playerimgmap.clear();
				ImageMixDeal.mapMonsterlist.clear();
				ImageMixDeal.stalls.clear();
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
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
				} else {
					attribute.setRoleShow(roleShow);
					attribute.changeskin(null);
					attribute.CZmove();
					if (attribute.getLeixing() == 0) {
						LoginResult loginResult=RoleData.getRoleData().getLoginResult();
						loginResult.setX((long)roleShow.getX());
						loginResult.setY((long)roleShow.getY());
						loginResult.setMapid(roleShow.getMapid());
						Util.dogame(loginResult);
					}
					//飞行器进不了屋子
					TP.jinFei(roleShow.getMapid()+"");
				}
			}
		}
		// 接收野怪集合
		if (list2.getMonster() != null) {
			LoadYeguaiRunnable loadYeguaiRunnable = new LoadYeguaiRunnable(list2.getMonster());
			Thread t = new Thread(loadYeguaiRunnable);
			t.start();
		}
		if (list2.getStallBeans() != null) {
			for (int i = list2.getStallBeans().size() - 1; i >= 0; i--) {
				ImageMixDeal.stall(list2.getStallBeans().get(i));
			}
		}
		ImageMixDeal.upScene(list2.getSceneMsg());
	}
}
