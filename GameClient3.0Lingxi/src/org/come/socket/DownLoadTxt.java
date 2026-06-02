package org.come.socket;

import java.io.*;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

import com.tool.ModerateTask.TaskGuide;
import org.come.bean.AllACard;
import org.come.bean.AllAchieve;
import org.come.bean.AllActive;
import org.come.bean.AllBabyResult;
import org.come.bean.AllBbuy;
import org.come.bean.AllColorScheme;
import org.come.bean.AllDoorBean;
import org.come.bean.AllEventModelBean;
import org.come.bean.AllGuide;
import org.come.bean.AllMapBean;
import org.come.bean.AllNpcBean;
import org.come.bean.AllPal;
import org.come.bean.AllSuit;
import org.come.bean.AllTalent;
import org.come.bean.AllTitleBean;
import org.come.bean.AllTx;
import org.come.bean.EshopBean;
import org.come.bean.GoodsBean;
import org.come.bean.NpcShopBean;
import org.come.bean.RobotsBean;
import org.come.bean.RoleExpBean;
import org.come.bean.SkillBean;
import org.come.model.Achieve;
import org.come.model.Title;
import org.come.model.allItemExchange;
import org.come.model.allPetExchange;
import org.come.until.GsonUtil;
import org.come.until.NewAESUtil;
import org.come.until.UserMessUntil;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.tool.ModerateTask.AllTask;
import org.dh.allGoodsExchange;

public class DownLoadTxt {
	private static DownLoadTxt downLoadTxt;
	private String PATH;
	public static String  ip;
	public static String port;

	public static DownLoadTxt getDownLoadTxt() {
		if (downLoadTxt == null) {
			downLoadTxt = new DownLoadTxt();
		}
		return downLoadTxt;
	}
	public DownLoadTxt() {
//		String ip = "119.188.245.125";//物理机
//		ip = "150.158.154.52";//云机
//		ip = "127.0.0.1";
//		ip = "42.193.179.189";
//		port = "8083";

//		if (Xy2Util.getConfigure().size() > 0) {
//			ip = Xy2Util.getConfigure().get(Xy2Util.DOWNLOAD).getAddress();
//			port = Xy2Util.getConfigure().get(Xy2Util.DOWNLOAD).getPort() + "";
//		}

		String web = "GameServer";

		StringBuffer buffer = new StringBuffer();
		buffer.append("http://");
		// ip
		buffer.append(ip);
		buffer.append(":");
		// tomcat端口
		buffer.append(port);
		buffer.append("/");
		// 项目名
		buffer.append(web);
		// 文件夹
		buffer.append("/GetTXT/");
		PATH = buffer.toString();
	}

	public void initMes(String filename) {
		// long x=System.currentTimeMillis();
		deviceClassForMes(filename.split("\\.")[0], GetTxt(filename));
		// long y=System.currentTimeMillis();
		// System.out.println(filename+":"+(y-x));
	}

	/**
	 * 依据不同名字进行分类
	 */
	public void deviceClassForMes(String fileName, String MesStr) {
		switch (fileName) {
		case "map":// 地图信息
			AllMapBean allmap = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, AllMapBean.class);
			UserMessUntil.setAllmapbean(allmap);
			break;
		case "npcshop":// npc商店信息
			NpcShopBean npcshop = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, NpcShopBean.class);
			UserMessUntil.setNpcshop(npcshop);
			break;
		case "exp":// 召唤兽和人物升级经验信息
			RoleExpBean petAndPlayerExp = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, RoleExpBean.class);
			UserMessUntil.setPetAndPlayerExp(petAndPlayerExp);
			break;
		case "lx":// 心猿
			HashMap<String, String> allLX = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, HashMap.class);
			UserMessUntil.setAllLX(allLX);
			break;
		case "eshop":// 商城信息
			EshopBean eshopItem = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, EshopBean.class);
			UserMessUntil.setEshops(eshopItem.getEshops());
			break;
		case "skill":// 技能表
			SkillBean skillBean = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, SkillBean.class);
			UserMessUntil.setSkillBean(skillBean);
			break;
		case "babyresult":// 孩子结局
			AllBabyResult allBabyResult = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, AllBabyResult.class);
			UserMessUntil.setAllBabyResult(allBabyResult);
			break;
		case "goods":// 物品表
			GoodsBean goodsBean = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, GoodsBean.class);
			UserMessUntil.setGoodsBean(goodsBean);
			break;
		case "robots"://
			RobotsBean robotsBean = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, RobotsBean.class);
			UserMessUntil.setRobotBean(robotsBean);
			break;
		case "npc":
			AllNpcBean allNpcBean = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, AllNpcBean.class);
			UserMessUntil.setAllNpcBean(allNpcBean);
			break;
		case "door":// 传送
			AllDoorBean allDoorBean = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, AllDoorBean.class);
			UserMessUntil.setAllDoorBean(allDoorBean);
			break;
		case "task":// 任务
			AllTask allTask = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, AllTask.class);
			UserMessUntil.setAllTask(allTask);
			break;
		case "bbuy":// 回收表
			AllBbuy allBbuy = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, AllBbuy.class);
			UserMessUntil.setAllBbuy(allBbuy);
			break;
		case "talent":// 天资
			AllTalent allTalent = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, AllTalent.class);
			UserMessUntil.setAllTalent(allTalent);
			break;
		case "color":// 颜色方案
			AllColorScheme allColorScheme = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, AllColorScheme.class);
			UserMessUntil.setAllColorScheme(allColorScheme);
			break;
		case "tx":// 特效配置
			AllTx allTx = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, AllTx.class);
			UserMessUntil.setAllTx(allTx);
			break;
		case "suit":// 套装表
			AllSuit allSuit = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, AllSuit.class);
			UserMessUntil.setAllSuit(allSuit);
			break;
		case "guide":// 引导
			AllGuide allGuide = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, AllGuide.class);
			UserMessUntil.setAllGuide(allGuide);
			break;
		case "tyc":// 天演策表
			HashMap<String, String> allTYC = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, HashMap.class);
			UserMessUntil.setAllTYC(allTYC);
			break;
		case "acard":// 七十二变表
			AllACard allACard = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, AllACard.class);
			UserMessUntil.setAllACard(allACard);
			break;
		case "title":// 称谓
			if (MesStr != null) {
				AllTitleBean allTitleBean = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, AllTitleBean.class);
				UserMessUntil.setAllTitle(allTitleBean);
			} else {
				AllTitleBean allTitleBean = new AllTitleBean();
				HashMap<String, Title> hashMap = new HashMap<>();
				allTitleBean.setTitleMap(hashMap);
				UserMessUntil.setAllTitle(allTitleBean);
			}
			break;
		case "event":// 活动表
			AllEventModelBean allEvent = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, AllEventModelBean.class);
			UserMessUntil.setAllEvent(allEvent);
			break;
		case "pal":// 伙伴表
			AllPal allPal = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, AllPal.class);
			UserMessUntil.setAllPal(allPal);
			break;
		case "petExchange":// 召唤兽合成表
			allPetExchange allPetExchange = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, allPetExchange.class);
			UserMessUntil.setAllPetExchange(allPetExchange);
			break;
		case "active":
			AllActive allActive = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, AllActive.class);
			UserMessUntil.setAllActive(allActive);
			break;
		case "achieve":// 竞技称号表
			AllAchieve allAchieve = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, AllAchieve.class);
			UserMessUntil.setAllAchieve(allAchieve);
			break;
		case "itemExchange":// 物品兑换表
			allItemExchange allItemExchange = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, allItemExchange.class);
			UserMessUntil.setAllItemExchange(allItemExchange);
			break;
		case "goodsExchange"://新物品兑换
			allGoodsExchange all2 = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, allGoodsExchange.class);
			UserMessUntil.setAllGoodsExchange(all2);
			break;
		case "taskGuide"://任务指引
			ConcurrentHashMap<String,  List<TaskGuide>> allTaskGuide = GsonUtil.getGsonUtil().getgson().fromJson(MesStr, ConcurrentHashMap.class);
			UserMessUntil.setAllTaskGuide(allTaskGuide);
			break;
		}
	}

//	public static void main(String[] args) {
////    		txt("acard");
////    		txt("babyresult");
////    		txt("bbuy");
////    		txt("color");
////    		txt("door");
////    		txt("eshop");
////    		txt("event");
////    		txt("exp");
////    		txt("goods");
////    		txt("guide");
////    		txt("map");
////    		//txt("mount");
////    		//txt("mountskill");
////    		txt("npc");
////    		txt("npcshop");
////    		txt("robots");
////    		txt("skill");
////    		txt("suit");
////    		txt("talent");
////    		txt("title");
////    		txt("tx");
////    		txt("tyc");
//		byte[] v = null;
//		try {
//			v = new DownLoadTxt()
//					.downloadtxt(new URL("http://49.232.111.105:8083/GameServer/GetTXT/active.txt?1622743165330"));
//			String message = new String(v, NewAESUtil.UTF_8);
//			String aesjdkDncode_utf8 = NewAESUtil.AESJDKDncode(message);
//			System.out.println(aesjdkDncode_utf8);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//
////		System.out.println(new DownLoadTxt().GetTxt("drop.txt"));
//	}

	public static void txt(String filename) throws IOException {
		BufferedWriter out = new BufferedWriter(new FileWriter("D:/Game/txt/" + filename + ".txt"));
		String json = new DownLoadTxt().GetTxt(filename + ".txt");
		JsonParser jsonParser = new JsonParser();
		JsonObject jsonObject = jsonParser.parse(json).getAsJsonObject();
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		out.write(gson.toJson(jsonObject));
		out.close();
	}

	// 获取文本
	public String GetTxt(String path) {
		byte[] v = null;
		try {
			v = downloadtxt(new URL(PATH + path + "?" + System.currentTimeMillis()));
//            if (v.length > 10) {
//                byte a = v[v.length - 4];
//                v[v.length - 4] = v[4];
//                v[4] = a;
//            }
//            v = NewAESUtil.Dncode.doFinal(v);
//            v = YASUO.unGZip(v);
			String message = new String(v, NewAESUtil.UTF_8);
			String aesjdkDncode_utf8 = NewAESUtil.AESJDKDncode(message);
			return aesjdkDncode_utf8;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	// 获取服务端文本（未加密）
	public String GetServerTxt(String path) {
		byte[] v = null;
		try {
			v = downloadtxt(new URL(PATH + path + "?" + System.currentTimeMillis()));
			String message = new String(v, NewAESUtil.UTF_8);
			return message;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * 下载txt
	 */
	public byte[] downloadtxt(URL url) {
		try {
			long x = System.currentTimeMillis();
			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			InputStream bis=null;
			try {
				bis = url.openStream();
			}catch (Exception e){
				if(url.getFile().startsWith("/GameServer")){
					url=new URL(PATH.replace("/GameServer","") + url.getPath().substring(url.getPath().lastIndexOf("/"),url.getPath().length()) + "?"+url.getQuery());
				}
				bis = url.openStream();
			}
			byte[] buf = new byte[1024];
			int count = 0;
			while ((count = bis.read(buf)) != -1) {
				bos.write(buf, 0, count);
			}
			bos.close();
			bis.close();
			x = System.currentTimeMillis() - x;
			if (x > 1000) {
				System.err.println("资源下载完毕:耗时" + x);
			}
			return bos.toByteArray();
		} catch (IOException e) {
			System.err.println("下载资源失败 error=" + e.getMessage() + ":" + url.getPath());
			e.printStackTrace();
		}
		return null;
	}
}
