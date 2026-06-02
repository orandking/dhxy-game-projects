package com.tool.image;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.math.BigDecimal;
import java.util.*;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

import com.gl.util.Xy2Util;
import com.tool.tcp.NewPart;
import com.tool.tcp.PartOne;
import com.tool.tcp.PartTwo;
import com.tool.tcp.SpriteFactory;
import come.tool.Fighting.FightingMixDeal;
import come.tool.Fighting.Fightingimage;
import io.netty.util.internal.SystemPropertyUtil;
import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang.StringUtils;
import org.come.Frame.BoothBoxJframe;
import org.come.Frame.StallBuyJframe;
import org.come.Jpanel.ZhuJpanel;
import org.come.bean.NpcInfoBean;
import org.come.bean.RoleShow;
import org.come.control.BattleConnectionControl;
import org.come.control.IntoGameControl;
import org.come.model.Door;
import org.come.mouslisten.Mouselistener;
import org.come.socket.Agreement;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;
import org.come.until.*;

import com.tool.ModerateTask.TaskProgress;
import com.tool.Stall.StallBean;
import com.tool.btn.JpanelOnJalbelBtn;
import com.tool.imagemonitor.CreepsMonitor;
import com.tool.imagemonitor.NpcMonitor;
import com.tool.imagemonitor.PlayerMonitor;
import com.tool.imagemonitor.TaskMonitor;
import com.tool.tcpimg.UIUtils;
import come.tool.BangBattle.BangFight;
import come.tool.Scene.DNTGScene;
import come.tool.Scene.Scene;

//TODO 画图，所有图像数据，是画NPC的上级类
/**
 * 类说明
 * 
 * @author 洪毅豪
 * @date 2017年12月24日 新建
 * 
 * 
 *       所有的图像数据
 */
public class ImageMixDeal{
	
	public static ManimgAttribute userimg = null;// 玩家图像属性
	public static List<ManimgAttribute> npcimglist = new ArrayList<>();// npc图像属性;
	public static ConcurrentHashMap<String,ManimgAttribute> Playerimgmap = new ConcurrentHashMap<>();// 其他玩家图像属性
	public static String username;
	// 存定时刷新野怪
	public static List<ManimgAttribute> mapMonsterlist = new ArrayList<>();
	// 存任务怪
	public static List<ManimgAttribute> tasklist = new ArrayList<>();
	// 存地图的摊位信息
	public static List<StallBean> stalls = new ArrayList<>();
	public static Scene scene;
	// 判断是否隐藏判断
	public static boolean ISSTALL=true;
    //判断是否是影子模式
    public static boolean isShadow = true;



    public static boolean isDrawUserimg=true;
	public static List<ManimgAttribute> mapMonsterlistshang=new ArrayList<>();
	public static List<ManimgAttribute> mapMonsterlistxia=new ArrayList<>();
	public static List<ManimgAttribute> tasklistListshang=new ArrayList<>();
	public static List<ManimgAttribute> tasklistListxia=new ArrayList<>();
	public static List<ManimgAttribute> npcimglistshang=new ArrayList<>();
	public static List<ManimgAttribute> npcimglisttxia=new ArrayList<>();
	public static List<ManimgAttribute> Playerimgmapshang=new ArrayList<>();
	public static List<ManimgAttribute> Playerimgmapxia=new ArrayList<>();

	//场景切换特效
	public static int bjtimeFlag=0;//切换背景计数器
	public static BufferedImage screenshot;
	public static Image bjt=null;
	public static int i1=1;
	public static int i2=1;
	public static int istypeNum=1;
	public static float alpha=1.0f;

	/**画图 图层优化*/
	public static void Drawing(Graphics2D g2, long DieTime) {
		try {

			//场景切换特效
			if(istypeNum==0){
				extracted(g2);
			}
			mapMonsterlistshang=new ArrayList<>();
			mapMonsterlistxia=new ArrayList<>();
			tasklistListshang=new ArrayList<>();
			tasklistListxia=new ArrayList<>();
			npcimglistshang=new ArrayList<>();
			npcimglisttxia=new ArrayList<>();
			Playerimgmapshang=new ArrayList<>();
			Playerimgmapxia=new ArrayList<>();
			boolean PlayerimgmapshangFei=false;
			boolean PlayerimgmapxiaFei=false;
//			DieTime=150;
			ImageMixDeal.move(DieTime);
			Util.mapmodel.drawmap(g2);	
			if (scene==null) {
				 // 画野怪
				for (int i = mapMonsterlist.size()-1; i >=0 ; i--) {
					mapMonsterlist.get(i).move2(DieTime);
					if(isaMonsterShangBoolean(i)) {
						isDrawUserimg = false;
						mapMonsterlistshang.add(mapMonsterlist.get(i));
					}else if(isaMonsterXiaBoolean(i)){
						isDrawUserimg=false;
						mapMonsterlistxia.add(mapMonsterlist.get(i));
					}else{
						mapMonsterlist.get(i).Drawing(g2,DieTime);
					}
				}
				if (tasklist.size()!=0) {//画任务怪
					for (int i = tasklist.size()-1; i >=0 ; i--) {
						if (tasklist.get(i).getTaskdata().getType()==5) {
							tasklist.get(i).GS(userimg.getmove());
							tasklist.get(i).Drawing(g2,DieTime);
						}else if (Util.ditubianma==tasklist.get(i).getTaskdata().getMap()) {
							if(isaTaskShangBoolean(i)) {
								tasklistListshang.add(tasklist.get(i));
								isDrawUserimg = false;
							}else if(isaTaskXiaBoolean(i)){
								tasklistListxia.add(tasklist.get(i));
								isDrawUserimg=false;
							}else{
								tasklist.get(i).Drawing(g2,DieTime);
							}
						}
					}	
				}
				for (int i = npcimglist.size()-1; i >=0 ; i--) {
					if(isaNpcimgShangBoolean(i)){
						npcimglistshang.add(npcimglist.get(i));
						isDrawUserimg=false;
					}else if(isaNpcimgXiaBoolean(i)){
						npcimglisttxia.add(npcimglist.get(i));
						isDrawUserimg=false;
					}else{
						if(npcimglist.get(i)!=null)npcimglist.get(i).Drawing(g2,DieTime);
					}
				}
                for (ManimgAttribute value : Playerimgmap.values()) {
					//0<=自己y-其他y(不为负数)<70  后画
					//-70<自己y-其他y(负数)<0     先画
					if(isaPlayerimgShangBoolean(value)){
						Playerimgmapshang.add(value);
						isDrawUserimg=false;
						if(value.getRoleShow().getFeixing_id()>0)
							PlayerimgmapshangFei=true;
					}else if(isaPlayerimgXiaBoolean(value)){
						Playerimgmapxia.add(value);
						isDrawUserimg=false;
						if(value.getRoleShow().getFeixing_id()>0)
							PlayerimgmapxiaFei=true;
					}else{
						value.Drawing(g2, DieTime);
					}
                }

				//画在上方的其他图像
				for (int i = mapMonsterlistshang.size()-1; i >=0 ; i--) {
					mapMonsterlistshang.get(i).Drawing(g2,DieTime);
				}
				for (int i = tasklistListshang.size()-1; i >=0 ; i--) {
					tasklistListshang.get(i).Drawing(g2,DieTime);
				}
				for (int i = npcimglistshang.size()-1; i >=0 ; i--) {
					npcimglistshang.get(i).Drawing(g2,DieTime);
				}
				//=======================================================
				if(userimg.getRoleShow().getFeixing_id()==0&&(PlayerimgmapshangFei||PlayerimgmapxiaFei)) {
					//画自己
					userimg.Drawing(g2, DieTime);
					for (ManimgAttribute value : Playerimgmapshang) {
						value.Drawing(g2, DieTime);
					}
					for (ManimgAttribute value : Playerimgmapxia) {
						value.Drawing(g2, DieTime);
					}
				}else if((userimg.getRoleShow().getFeixing_id()==0&&!PlayerimgmapshangFei&&!PlayerimgmapxiaFei)||
						(userimg.getRoleShow().getFeixing_id()>0&&(PlayerimgmapshangFei||PlayerimgmapxiaFei))){
					for (ManimgAttribute value : Playerimgmapshang) {
						value.Drawing(g2, DieTime);
					}
					//画自己
					userimg.Drawing(g2, DieTime);
					for (ManimgAttribute value : Playerimgmapxia) {
						value.Drawing(g2, DieTime);
					}
				}else if(userimg.getRoleShow().getFeixing_id()>0&&!PlayerimgmapshangFei&&!PlayerimgmapxiaFei){
					for (ManimgAttribute value : Playerimgmapshang) {
						value.Drawing(g2, DieTime);
					}
					for (ManimgAttribute value : Playerimgmapxia) {
						value.Drawing(g2, DieTime);
					}
					//画自己
					userimg.Drawing(g2, DieTime);
				}
				//=======================================================
				//画在下方的其他图像
				for (int i = mapMonsterlistxia.size()-1; i >=0 ; i--) {
					mapMonsterlistxia.get(i).Drawing(g2,DieTime);
				}
				for (int i = tasklistListxia.size()-1; i >=0 ; i--) {
					tasklistListxia.get(i).Drawing(g2,DieTime);
				}
				for (int i = npcimglisttxia.size()-1; i >=0 ; i--) {
					npcimglisttxia.get(i).Drawing(g2,DieTime);
				}
				//摊位在人物上面显示
				if (ISSTALL) {
					g2.setFont(UIUtils.TEXT_MSG);
					g2.setColor(Color.CYAN);
					for (int i = stalls.size()-1; i >=0 ; i--) {
						stalls.get(i).draw(g2);
					}
				}
				userimg.draweffects(g2);
				BangFight.getBangFight().draw(g2);
				//场景切换特效
				if(istypeNum>0&&istypeNum<5){
					extracted(g2);
				}
			}else {
				scene.draw(g2, DieTime);
			}
		} catch (Exception e) {
             e.printStackTrace();
			System.out.println("画图异常:"+e.getMessage());
		}
	}

	private static ConcurrentHashMap<String, ManimgAttribute> filterImgMap(ConcurrentHashMap<String, ManimgAttribute> playerimgmap) {
		ConcurrentHashMap<String, ManimgAttribute> filterPlayerimgmap = new ConcurrentHashMap<>();
		if (playerimgmap == null || playerimgmap.isEmpty()) {
			return filterPlayerimgmap;
		}
		playerimgmap.entrySet().forEach(entry -> {
			String key = entry.getKey();
			ManimgAttribute value = entry.getValue();
			if(value.getRoleShow().getX()-userimg.getRoleShow().getX()<-400 || value.getRoleShow().getX()-userimg.getRoleShow().getX() > 400 ||
					value.getRoleShow().getY()-userimg.getRoleShow().getY()<-300 || value.getRoleShow().getY()-userimg.getRoleShow().getY() > 300){

			}else{
				filterPlayerimgmap.put(key, value);
			}
		});
		return filterPlayerimgmap;
	}

	//过滤屏幕内的图像
	private static  <T>List<T>  filterImg(List<T> input) {
		List<T> filteredList = new ArrayList<>();
		for (T item : input) {
			ManimgAttribute manimgAttribute = (ManimgAttribute) item;
				if (manimgAttribute.getX()-userimg.getRoleShow().getX()<-400 || manimgAttribute.getX()-userimg.getRoleShow().getX() > 400 ||
						manimgAttribute.getY()-userimg.getRoleShow().getY()<-300 || -userimg.getRoleShow().getY() > 300) {
					continue;
				}
			filteredList.add(item);
		}
		return filteredList;
	}

	//场景切换特效
	private static void extracted(Graphics2D g22) {
		switch (istypeNum){
			case 0:
//				if(bjtimeFlag<(ScrenceUntil.Screen_x==800?20:23)&&screenshot!=null&&bjt!=null) {
				if(bjtimeFlag<10&&screenshot!=null) {
					bjtimeFlag++;
					if(i2>ScrenceUntil.Screen_x) {
						i2 = 1;
					}else{
						i2+=80;
					}
//					Graphics2D g2 = (Graphics2D)g22.create();
					drawImg(screenshot, g22);
				}
				break;
			case 1:
				if(bjtimeFlag<80&&bjt!=null) {
					bjtimeFlag++;
					if(i1>ScrenceUntil.Screen_x) {
						i1 = 1;
					}else{
						i1+=10;
					}
					if (alpha >0.0250) {
						alpha-=0.0125;
					}else{
						alpha=1.0f;
					}
					Graphics2D g2 = (Graphics2D)g22.create();
					AlphaComposite ac = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha);
					g2.setComposite(ac);
					if(IntoGameControl.rondamNum==1){
						g2.drawImage(bjt, 0, 0, ScrenceUntil.Screen_x, ScrenceUntil.Screen_y, null);
					}else if(IntoGameControl.rondamNum==2){
						g2.drawImage(bjt, 0+i1+55, 0+i1-5, ScrenceUntil.Screen_x-i1, ScrenceUntil.Screen_y-i1+8, null);
					}else if(IntoGameControl.rondamNum==3){
						g2.drawImage(bjt, 0, 0+i1, ScrenceUntil.Screen_x, ScrenceUntil.Screen_y, null);
					}else if(IntoGameControl.rondamNum==4){
						g2.drawImage(bjt, 0+i1, 0, ScrenceUntil.Screen_x, ScrenceUntil.Screen_y, null);
					}
				}
				break;
		}
	}
	public static void movePixel(BufferedImage buffImg, int origX, int origY, int newX, int newY, Color color) {
		// 确保新坐标在图像范围内
		if (newX >= 0 && newX < buffImg.getWidth() && newY >= 0 && newY < buffImg.getHeight()) {
			buffImg.setRGB(newX, newY, color.getRGB());
		}
	}
	public static void drawImg(BufferedImage buffImg, Graphics gr) {
		int width = buffImg.getWidth();
		int height = buffImg.getHeight();
		BufferedImage newImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

		for (int i = 0; i < width; i ++) {
			for (int j = 0; j < height; j++) {
				int pixel = buffImg.getRGB(i, j);
				Color color = colorCache.computeIfAbsent(pixel, Color::new);
				switch (IntoGameControl.rondamNum) {
					case 1: //左上右下
						movePixel(newImage, i, j, (j % 60 < 30) ? i + i2 : i - i2, (j % 60 < 30) ? j + i2 : j - i2, color);
						break;
					case 2: //左右
						movePixel(newImage, i, j, (j % 60 < 30) ? i + i2 : i - i2, j, color);
						break;
					case 3: //不用
						movePixel(newImage, i, j, i + i2, j + i2, color);
						break;
					case 4: //上下
						movePixel(newImage, i, j, i, (i % 60 < 30) ? j + i2 : j - i2, color);
						break;
				}
			}
		}
		// 将处理后的图像数据绘制回原始图像（如果需要的话）
		gr.drawImage(newImage, 0, 0, null);
	}

	public static Map<Integer, Color> colorCache = new HashMap<>();


	/**
	 * move
	 */
	static String T=",";
	static StringBuffer buffer=new StringBuffer();
	public static void move(long DieTime) {
		for (ManimgAttribute value:Playerimgmap.values()) {
			value.move(DieTime);
		}
		if (userimg != null) {
			userimg.move(DieTime);
			if (userimg.getType() == 1|| userimg.getType() == 2|| userimg.getType()==0) {//飞行器 //左键走
//			if (userimg.getType() == 1) {
				buffer.setLength(0);
				buffer.append(userimg.getRoleShow().getX()/20);
				buffer.append(T);
				buffer.append(userimg.getRoleShow().getY()/20);
				ZhuJpanel.getxAndY().setText(buffer.toString());			
				Util.mapmodel.ShotMove(userimg.getRoleShow().getX(),userimg.getRoleShow().getY());
				if (Util.CREEPSMAP && userimg.getType() == 1) {//飞行器
					// 判断移动中是否会碰到野怪
					if (userimg.getTeams()!=null){
						Util.GotoCreeps();
					}
				}
			}else {
				Util.mapmodel.ShotMiddlex(userimg.getRoleShow().getX());
				Util.mapmodel.ShotMiddley(userimg.getRoleShow().getY());
			}
		}
		
	}
    /**move*/
	public static void move2(long DieTime) {
		for (int i = mapMonsterlist.size()-1; i >=0 ; i--) {
			mapMonsterlist.get(i).move2(DieTime);
		}
	}
	/**加载npc*/
	public static void NpcLoad(String npc) {
		npcimglist.clear();
		if (npc != null) {
			List<String> strings = SplitStringTool.splitString(npc);
			for (int i = 0; i < strings.size(); i++) {
				NpcInfoBean infoBean = UserMessUntil.getnpc(strings.get(i));
				if (infoBean == null)
					continue;
				if (infoBean.getNpctable().getNpctype().equals("2")) {
					List<Door> doors = new ArrayList<>();
					if (infoBean.getNpctable().getNpcway() != null) {
						List<String> strings1 = SplitStringTool.splitString(infoBean.getNpctable().getNpcway());
						for (int j = 0; j < strings1.size(); j++) {
							doors.add(UserMessUntil.getDoor(strings1.get(j)));
						}
					}
					infoBean.setDoors(doors);
				}
				npcimglist.add(new ManimgAttribute(infoBean));
			}
		}
	}

	/**获取指定名字的数据*/
	public static ManimgAttribute huoquLogin(String name) {
		if (name.equals(username))
			return userimg;
		return Playerimgmap.get(name);
	}
	/**获取指定id的数据*/
	public static ManimgAttribute huoquLogin(BigDecimal id) {
		if (userimg.getRoleShow().getRole_id().compareTo(id)==0){
			return userimg;
		}
		try {
			for (ManimgAttribute value : Playerimgmap.values()) {
				if (value.getRoleShow().getRole_id().compareTo(id)==0) {
					return value;
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		return null;
	}
	
	//TODO 鼠标悬停NPC名字变色（非战斗）
	/**
	 * 判断是否移动到了实体上，包括玩家、NPC、怪物，如果移动到了非自身单位则其他单位名字变色
	 */
	public static void colorName(int x, int y) {
		if (scene!=null&&scene.Monitor(x, y)) {
			return;
		}
		if (ImageMixDeal.userimg.getTeams()!=null) {
			try {
				ManimgAttribute attribute = null;		
				// npc
				for (int i = 0; i < npcimglist.size(); i++) {
					attribute = npcimglist.get(i);
					if (attribute.isContains(x, y)) {
						if (Util.hideTitle && MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE1)) {
							MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE13);
							attribute.setNameColor(UIUtils.COLOR_NPC_SELECT);
							attribute.setPart(SpriteFactory.createPart(attribute.getNpc().getNpctable().getSkin(), 2, 1, "gl"));//高亮
						}
						return;
					} else {
						if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE12) || MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE13)) {
							MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
						}
						attribute.setDefaultNameColor();
						attribute.setPart(SpriteFactory.createPart(attribute.getNpc().getNpctable().getSkin(), 2, 1, null));//高亮
					}
				}
				// 任务怪
				for (int i = 0; i < tasklist.size(); i++) {
					attribute = tasklist.get(i);
					if (attribute.isContains(x, y)) {
						if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE1)) {
							MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE12);
							attribute.setPart(SpriteFactory.createPart(attribute.getPart().getSkin(), 2, 1, "gl"));//高亮
							attribute.setNameColor(UIUtils.COLOR_NPC_SELECT);
						}
						return;
					} else {
						if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE12)) {
							MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
						}
						attribute.setDefaultNameColor();
						attribute.setPart(SpriteFactory.createPart(attribute.getPart().getSkin(), 2, 1, null));//高亮
					}
				}
				// 野怪
				for (int i = 0; i < mapMonsterlist.size(); i++) {
					attribute = mapMonsterlist.get(i);
					if (attribute.isContains(x, y)) {
						if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE1)) {
							MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE12);
							attribute.setPart(SpriteFactory.createPart(attribute.getPart().getSkin(), 2, 1, "gl"));//高亮
							attribute.setNameColor(UIUtils.COLOR_NPC_SELECT);
						}
						return;
					} else {
						if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE12)) {
							MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
						}
						attribute.setPart(SpriteFactory.createPart(attribute.getPart().getSkin(), 2, 1, null));//高亮
						attribute.setDefaultNameColor();
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			//帮战建筑物监听
//			if (BangFight.getBangFight().Monitor(x,y)){
//				return;
//			}
		}
		/**玩家监听*/
		if (userimg.part!=null) {//玩家自己
			if(userimg.isContains(x,userimg.getRoleShow().getFeixing_id()>0?y+100:y)){
				if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE1)) {
					MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE12);
					if(GameClient.roleType==1) {//高亮
						List<NewPart> newParts = new ArrayList<>();
						isPartIsNull(userimg.part, newParts);
						NewPart tempPart = makeNewPart(newParts, true);
						if (tempPart != null) userimg.setPart(tempPart);
					}
				}
				return;
			}else{
				if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE12)) {
					MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
				}
				if(GameClient.roleType==1) {//高亮
					List<NewPart> newParts = new ArrayList<>();
					isPartIsNull(userimg.part, newParts);
					NewPart tempPart = makeNewPart(newParts, false);
					if (tempPart != null) userimg.setPart(tempPart);
				}
			}
		}
		try {
			for (ManimgAttribute value : Playerimgmap.values()) {//其他玩家
				if (value.isContains(x, value.getRoleShow().getFeixing_id()>0?y+100:y)) {
					if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE1)) {
						MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE12);
						if(GameClient.roleType==1) {//高亮
							List<NewPart> newParts = new ArrayList<>();
							isPartIsNull(value.part, newParts);
							NewPart tempPart = makeNewPart(newParts, true);
							if (tempPart != null) value.setPart(tempPart);
						}
					}
					return;
				}else{
					if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE12)) {
						MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
					}
					if(GameClient.roleType==1) {//高亮
						List<NewPart> newParts = new ArrayList<>();
						isPartIsNull(value.part, newParts);
						NewPart tempPart = makeNewPart(newParts, false);
						if (tempPart != null) value.setPart(tempPart);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static NewPart makeNewPart(List<NewPart> newParts,boolean isGaoliang) {
		NewPart tempPart=null;
		for(NewPart pp:newParts){
			if((Xy2Util.MODEL.containsValue(pp.getSkin())||Xy2Util.MODEL.containsKey(pp.getSkin()))||Xy2Util.isNumeric(pp.getSkin())){
				if(isGaoliang){
					pp=(SpriteFactory.createPart(pp.getSkin(), pp.getAct(), pp.getLvl(), "gl"));
				}else{
					pp = (SpriteFactory.createPart(pp.getSkin(), pp.getAct(), pp.getLvl(), null));
				}
			}
			if(tempPart==null){
				tempPart=pp;
			}else{
				tempPart=tempPart.addPart(pp);
			}
		}
		return tempPart;
	}

	public static void isPartIsNull(NewPart userimg,List<NewPart> newParts){
		try {
			NewPart newPart1 = userimg.clonePart();
			BeanUtils.copyProperties(newPart1,userimg);
			newPart1.setPart(null);
			newParts.add(newPart1);
			if(userimg.getPart()!=null) {
				isPartIsNull(userimg.getPart(),newParts);
			}
		}catch (Exception e){
			System.out.println("获取图层异常:"+e);
		}
	}


	/**
	 * 判断是否点击到人物上 监听触发
	 */
	public static void MonitorTrigger(int x, int y) {
		// 触发次序 先npc 野怪 玩家自己 其他玩家
		if (scene!=null&&scene.Monitor(x, y)) {
			return;
		}
		if (ImageMixDeal.userimg.getTeams()!=null) {
			try {
				ManimgAttribute attribute = null;
				if (ISSTALL) {
					for (int i = stalls.size()-1; i >=0 ; i--) {
						StallBean bean=stalls.get(i);
						if (bean.isDJ(x, y)) {
						if (bean.getRoleid().compareTo(ImageMixDeal.userimg.getRoleShow().getRole_id())==0) {
								JpanelOnJalbelBtn.stall();
							}else {
							Mouselistener.yidong=false;
								//显示购买窗口
								FormsManagement.showForm(35);	
								//发送id	
								String sendMes=Agreement.getAgreement().stallgetAgreement(bean.getId()+"");
								SendMessageUntil.toServer(sendMes);
							}
							return;
						}
					}	
				}			
				// npc
				for (int i = 0; i < npcimglist.size(); i++) {
					attribute = npcimglist.get(i);
					if (attribute.isContains(x, y)) {
						Mouselistener.yidong=false;
						NpcMonitor.npc(attribute);
						return;
					}
				}
				// 任务怪
				for (int i = 0; i < tasklist.size(); i++) {
					attribute = tasklist.get(i);
					if (attribute.isContains(x, y)) {
						Mouselistener.yidong=false;
						TaskMonitor.TaskCreeps(attribute.getTaskdata());
						return;
					}
				}
				// 野怪
				for (int i = 0; i < mapMonsterlist.size(); i++) {
					attribute = mapMonsterlist.get(i);
					if (attribute.isContains(x, y)) {
						Mouselistener.yidong=false;
						CreepsMonitor.Creeps(attribute);
						return;
					}
				}
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			//帮战建筑物监听
			if (BangFight.getBangFight().Monitor(x,y)){
				return;
			}
		}
		/**玩家监听*/
		int pianyi=0;//飞行器
		int pianyi1=0;
		if(userimg.getRoleShow()!=null&&userimg.getRoleShow().getFeixing_id()>0){
			pianyi=userimg.yinzijuli;
		}
		if (userimg.isContains(x,y+pianyi)) {
			PlayerMonitor.Player(userimg);
			Mouselistener.yidong=false;
			return;
		}
		try {
			for (ManimgAttribute value : Playerimgmap.values()) {
				if(value.getRoleShow()!=null&&value.getRoleShow().getFeixing_id()>0){//飞行器
					pianyi1=value.yinzijuli;
				}
				if (value.isContains(x, y+pianyi1)) {
					Mouselistener.yidong=false;
					PlayerMonitor.Player(value);
					return;
				}
			}	
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}		
	}

	/**
	 * 图像监听 根据色素
	 */
	public static boolean toBufferedImage(Image image, int x, int y) {
		if (image == null) {
			return false;
		}
		if ((x >= 0 && x < image.getWidth(null))
				&& (y >= 0 && y < image.getHeight(null))) {
			BufferedImage bimage = null;
			if (image instanceof BufferedImage) {
				bimage = (BufferedImage) image;
			} else {
				return true;
			}
			return bimage.getRGB(x, y) != 0;
		}
		return false;
	}

	/**添加野怪*/
	public static void addMonster(TaskProgress progress) {
		if (progress.getSum()>=progress.getMax()){return;}		
		if (progress.getType()==1||progress.getType()==5) {
			tasklist.add(new ManimgAttribute(progress));
		}	
	}
	/**删除野怪*/
	public static void removeMonster(TaskProgress progress) {
		if (progress.getType()==1||progress.getType()==5) {
			for (int i = 0; i < tasklist.size(); i++) {
				if (tasklist.get(i).getName().equals(progress.getDName())) {
					tasklist.remove(i);
					return;
				}
			}	
		}	
	}
	/**副本信息展示*/
	public static void upScene(String sceneMsg){
		if (sceneMsg==null||sceneMsg.equals("")) {
			return;
		}
		String[] vs=sceneMsg.split("\\|");
		int sceneId=Integer.parseInt(vs[0]);
		if (vs.length==1) {
			if (scene!=null&&scene.getSceneId()==sceneId) {
				scene.end();
				scene=null;
			}
		}else if (scene!=null) {
			if (scene.getSceneId()==sceneId) {
				scene.UPData(vs);
			}else {
				scene.end();
				scene=null;
				initScene(sceneId, vs);
			}
		}else {
			initScene(sceneId, vs);
		}
	}
	/**初始化副本*/
	public static void initScene(int sceneId,String[] vs){
		if (sceneId==Scene.DNTGID) {
			scene=new DNTGScene(vs);
		}
	}
	//*摊位处理
	public static void stall(StallBean bean){
		if (bean.getState()==StallBean.NO) {//关门
			StallBuyJframe.getStallBuyJframe().getStallBuyJpanel().no(bean);
			ManimgAttribute attribute=huoquLogin(bean.getRole());
			if (attribute!=null) {
				attribute.getRoleShow().setBooth_id(null);
                if (attribute==userimg) {
                	//重置摆摊界面
                	BoothBoxJframe.getBoothboxjframe().getBoothboxjpanel().CId(bean);
				}
			}
			for (int i = stalls.size()-1; i >=0; i--) {
				if (stalls.get(i).getId()==bean.getId()) {
					stalls.remove(i);
					return;
				}
			}
		}else {
			ManimgAttribute attribute=huoquLogin(bean.getRole());
			if (attribute!=null) {
				attribute.getRoleShow().setBooth_id(new BigDecimal(bean.getId()));
			    if (attribute==userimg) {
					//重置摆摊界面
			    	BoothBoxJframe.getBoothboxjframe().getBoothboxjpanel().CId(bean);
				}
			}
			for (int i = stalls.size()-1; i >=0; i--) {
				if (stalls.get(i).getId()==bean.getId()) {
					stalls.set(i, bean);
					return;
				}
			}
			stalls.add(bean);
		}
	}
	/***/
	public static ManimgAttribute getNpc(String npc){
		for (int i = 0; i < npcimglist.size(); i++) {
			ManimgAttribute attribute = npcimglist.get(i);
			if (attribute.getNpc().getNpctable().getNpcid().equals(npc)) {
				return attribute;
			}
		}
		return null;
	}
	public static ManimgAttribute getTask(int id){
		for (int i = 0; i < tasklist.size(); i++) {
			ManimgAttribute attribute = tasklist.get(i);
			if (attribute.getTaskdata().getDId()==id) {
				return attribute;
			}
		}
		return null;
	}
	public static ManimgAttribute getMonster(int id){
		for (int i = mapMonsterlist.size()-1; i >=0 ; i--) {
			if (id==mapMonsterlist.get(i).getMapMonsterBean().getI()){
				return mapMonsterlist.get(i);
			}
		}
		return null;
	}
	public static void removeMonster(int id){
		for (int i = mapMonsterlist.size()-1; i >=0 ; i--) {
			if (id==mapMonsterlist.get(i).getMapMonsterBean().getI()){
				mapMonsterlist.remove(i);
				return;
			}
		}
	}


	//判断其他玩家是否在人物下方
	private static boolean isaPlayerimgXiaBoolean(ManimgAttribute value) {
		try {
			return userimg.getRoleShow().getY() - value.getRoleShow().getY() <= 0 && userimg.getRoleShow().getY() - value.getRoleShow().getY() > -70
					&& (userimg.getRoleShow().getX() - value.getRoleShow().getX() <= 0 && userimg.getRoleShow().getX() - value.getRoleShow().getX() > -40
					|| value.getRoleShow().getX() - userimg.getRoleShow().getX() <= 0 && value.getRoleShow().getX() - userimg.getRoleShow().getX() > -40);
		}catch (Exception e){
			return false;
		}
	}

	//判断其他玩家是否在人物上方
	private static boolean isaPlayerimgShangBoolean(ManimgAttribute value) {
		try {
			return userimg.getRoleShow().getY() - value.getRoleShow().getY() < 70 && userimg.getRoleShow().getY() - value.getRoleShow().getY() >= 0
					&& (userimg.getRoleShow().getX() - value.getRoleShow().getX() < 40 && userimg.getRoleShow().getX() - value.getRoleShow().getX() >= 0
					|| value.getRoleShow().getX() - userimg.getRoleShow().getX() < 40 && value.getRoleShow().getX() - userimg.getRoleShow().getX() >= 0);
		}catch (Exception e){
			return false;
		}
	}

	//判断npc是否在人物下方
	private static boolean isaNpcimgXiaBoolean(int i) {
		try {
			return userimg.getRoleShow().getY() - npcimglist.get(i).getY() <= 0 && userimg.getRoleShow().getY() - npcimglist.get(i).getY() > -70
					&& (userimg.getRoleShow().getX() - npcimglist.get(i).getX() <= 0 && userimg.getRoleShow().getX() - npcimglist.get(i).getX() > -40
					|| npcimglist.get(i).getX() - userimg.getRoleShow().getX() <= 0 && npcimglist.get(i).getX() - userimg.getRoleShow().getX() > -40);
		} catch (Exception e) {
			return false;
		}
	}


	//判断npc是否在人物上方
	private static boolean isaNpcimgShangBoolean(int i) {
		try {
			return userimg.getRoleShow().getY() - npcimglist.get(i).getY() < 70 && userimg.getRoleShow().getY() - npcimglist.get(i).getY() >= 0
					&& (userimg.getRoleShow().getX() - npcimglist.get(i).getX() < 40 && userimg.getRoleShow().getX() - npcimglist.get(i).getX() >= 0
					|| npcimglist.get(i).getX() - userimg.getRoleShow().getX() < 40 && npcimglist.get(i).getX() - userimg.getRoleShow().getX() >= 0);
		}catch (Exception e){
			return false;
		}

	}

	//判断任务怪是否在人物下方
	private static boolean isaTaskXiaBoolean(int i) {
		try {
			return userimg.getRoleShow().getY() - tasklist.get(i).getY() <= 0 && userimg.getRoleShow().getY() - tasklist.get(i).getY() > -70
					&& (userimg.getRoleShow().getX() - tasklist.get(i).getX() <= 0 && userimg.getRoleShow().getX() - tasklist.get(i).getX() > -40
					|| tasklist.get(i).getX() - userimg.getRoleShow().getX() <= 0 && tasklist.get(i).getX() - userimg.getRoleShow().getX() > -40);
		} catch (Exception e) {
			return false;
		}
	}

	//判断任务怪是否在人物上方
	private static boolean isaTaskShangBoolean(int i) {
		try {
			return userimg.getRoleShow().getY() - tasklist.get(i).getY() < 70 && userimg.getRoleShow().getY() - tasklist.get(i).getY() >= 0
					&& (userimg.getRoleShow().getX() - tasklist.get(i).getX() < 40 && userimg.getRoleShow().getX() - tasklist.get(i).getX() >= 0
					|| tasklist.get(i).getX() - userimg.getRoleShow().getX() < 40 && tasklist.get(i).getX() - userimg.getRoleShow().getX() >= 0);
		} catch (Exception e) {
			return false;
		}
	}

	//判断怪物是否在人物下方
	private static boolean isaMonsterXiaBoolean(int i) {
		try {
			return userimg.getRoleShow().getY() - mapMonsterlist.get(i).getY() < 0 && userimg.getRoleShow().getY() - mapMonsterlist.get(i).getY() > -70
					&& (userimg.getRoleShow().getX() - mapMonsterlist.get(i).getX() < 0 && userimg.getRoleShow().getX() - mapMonsterlist.get(i).getX() > -40
					|| mapMonsterlist.get(i).getX() - userimg.getRoleShow().getX() < 0 && mapMonsterlist.get(i).getX() - userimg.getRoleShow().getX() > -40);
		} catch (Exception e) {
			return false;
		}
	}

	//判断怪物是否在人物上方
	private static boolean isaMonsterShangBoolean(int i) {
		try {
			return userimg.getRoleShow().getY() - mapMonsterlist.get(i).getY() < 70 && userimg.getRoleShow().getY() - mapMonsterlist.get(i).getY() >= 0
					&& (userimg.getRoleShow().getX() - mapMonsterlist.get(i).getX() < 40 && userimg.getRoleShow().getX() - mapMonsterlist.get(i).getX() >= 0
					|| mapMonsterlist.get(i).getX() - userimg.getRoleShow().getX() < 40 && mapMonsterlist.get(i).getX() - userimg.getRoleShow().getX() >= 0);
		} catch (Exception e) {
			return false;
		}
	}
}
