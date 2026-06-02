package org.come.until;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.swing.tree.DefaultMutableTreeNode;

import org.come.bean.RookieGuideBean;
import org.come.socket.DownLoadTxt;


public class RookieGuideMatterUntil {
	
	public static String[] guides = new String[]{"游戏介绍","充值比例","版本特色","功能介绍","升级攻略","装备玩法","套装系统","活动玩法","灵宝符石","子女培养"};
	
	/**
	 * 循环展示新手引导的方法
	 */
	public static void showGuideMethod(DefaultMutableTreeNode top){
		
		for (int i = 0; i < guides.length; i++) {
			//新手引导的内容展示上去
            DefaultMutableTreeNode node = new DefaultMutableTreeNode(guides[i]);
            if(returnFid(guides[i]) != null){
            	List<String> listChild = returnChild(returnFid(guides[i]));
            	if(listChild != null && listChild.size() > 0){
            		for (int j = 0; j < listChild.size(); j++) {
            			node.add(new DefaultMutableTreeNode(listChild.get(j)));
    				}
            	}
            }
            top.add(node);
		}
	}
	
	/**
	 * 根据父类id来获取子类信息
	 */
	public static List<String> returnChild(int fid){
		if(UserMessUntil.getAllGuide().getRookieguide() == null){return null;}
		List<String> listChild = new ArrayList<String>();
		Iterator<Map.Entry<Integer, RookieGuideBean>> iterator = UserMessUntil.getAllGuide().getRookieguide().entrySet().iterator();
		while(iterator.hasNext()){
			Map.Entry<Integer, RookieGuideBean> entry = iterator.next();
			if(entry.getValue().getFid() == fid){
				listChild.add(entry.getValue().getGuidename());
			}
		}
		if(fid == 5){
			List<String> listChild2 = new ArrayList<String>();
			for (int i = 0; i < listChild.size(); i++) {
				listChild2.add(listChild.get(i));
			}
			for (int i = 0; i < listChild.size(); i++) {
				if(listChild.get(i).equals("活动介绍")){
					listChild2.set(0, listChild.get(i));
				}else if(listChild.get(i).equals("地煞星分布")){
					listChild2.set(1, listChild.get(i));
				}else if(listChild.get(i).equals("进阶挑战")){
					listChild2.set(2, listChild.get(i));
				}
			}
			listChild.clear();
			listChild = listChild2;
		}
		return listChild; 
	}
	
	/**
	 * 根据小类名字获取小类简介
	 */
	public static String returnChildMsg(String name){
		String msg = "";
		Iterator<Map.Entry<Integer, RookieGuideBean>> iterator = UserMessUntil.getAllGuide().getRookieguide().entrySet().iterator();
		while(iterator.hasNext()){
			Map.Entry<Integer, RookieGuideBean> entry = iterator.next();
			if(entry.getValue().getGuidename().equals(name)){
				msg = entry.getValue().getBootcontent();
			}
		}
		return msg.equals("")?null:msg;
	}
	
	/**
	 * 根据大类名字获取大类简介
	 */
	public static String returnContent(String name){
		String content = "";
		if(name.equals("游戏介绍")){
			content = DownLoadTxt.getDownLoadTxt().GetServerTxt("gg.txt").replaceAll("\r\n", "#r").replaceAll("\r", "#r").replaceAll("#K", "#W");
		}else if(name.equals("充值比例")){
			content = "";
        }else if(name.equals("升级攻略")){
			content = "";
		}else if(name.equals("装备玩法")){
			content = "";
		}else if(name.equals("活动玩法")){
			content = "";
		}else if(name.equals("灵宝符石")){
			content = "";
		}else if(name.equals("子女培养")){
			content = "";
		}else if(name.equals("版本特色")){
			content = "";
		}else if(name.equals("功能介绍")){
			content = "";
		}else if(name.equals("套装系统")){
			content = "";
		}
		return content.equals("")?null:content;
	}
	
	/**
	 * 根据大类名字获取大类ID
	 */
	public static Integer returnFid(String name) {
		int fid = 0;
		if(name.equals("游戏介绍")){
			fid = 1;
		}else if(name.equals("充值比例")){
			fid = 2;
		}else if(name.equals("升级攻略")){
			fid = 3;
		}else if(name.equals("装备玩法")){
			fid = 4;
		}else if(name.equals("活动玩法")){
			fid = 5;
		}else if(name.equals("灵宝符石")){
			fid = 6;
		}else if(name.equals("子女培养")){
			fid = 7;
		}else if(name.equals("版本特色")){
			fid = 8;
		}else if(name.equals("功能介绍")){
			fid = 9;
		}else if(name.equals("套装系统")){
			fid = 10;
		}
		return fid==0?null:fid;
	}

}
