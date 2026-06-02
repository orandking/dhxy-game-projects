package org.come.thread;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.come.bean.MapMonsterBean;
import org.come.bean.PathPoint;
import org.come.until.AccessTeamInfoUntil;

import com.tool.image.ImageMixDeal;
import com.tool.image.ManimgAttribute;
import come.tool.Fighting.CreepsMovePath;

public class LoadYeguaiRunnable implements Runnable {
	// 怪物集合
	private String monster;
	public LoadYeguaiRunnable(String monster) {
		super();
		this.monster = monster;
	}
	@Override
	public void run() {
		// TODO Auto-generated method stub
		upMonster(monster, true);
	}
	
	/**修改野怪数据*/
	public static void upMonster(String monster,boolean is){
		if (is) {ImageMixDeal.mapMonsterlist.clear();}
		if (monster==null||monster.equals("")) {return;}
		Map<String,List<PathPoint>> pointMap = null;
		if (monster.startsWith("M")) {
			int path=monster.indexOf("|");
			if (path==-1) {return;}
			pointMap=new HashMap<>();
			String[] v=monster.substring(1, path).split("#");
			for (int i = 0; i < v.length; i++) {
				String[] vs=v[i].split("\\^");
				List<PathPoint> points=new ArrayList<>();
				for (int j = 1; j+1 < vs.length;) {
					PathPoint point=new PathPoint(Integer.parseInt(vs[j++]),Integer.parseInt(vs[j++]));
					points.add(point);
				}
				pointMap.put(vs[0], points);
			}
			monster=monster.substring(path+1);
		}
		String[] v=monster.split("\\|");
		for (int i = 0; i < v.length; i++) {
			String[] vs=v[i].split("#");
			String name=null,title=null;
			String[] names=null,appellation=null;
			int id=Integer.parseInt(vs[0]);
			int path=vs[1].indexOf("&");
			if (path==-1) {
				name=vs[1];
				names= AccessTeamInfoUntil.getss(name);
			}else {
				name=vs[1].substring(0,path);
				names= AccessTeamInfoUntil.getss(name);
				title=vs[1].substring(path+1);
				appellation=AccessTeamInfoUntil.getss(title);
			}
			//vs[4]任务ID，  123,324,546
			//vs[2]皮肤
			int robottype=Integer.parseInt(vs[3]);
			S:for (int j = 5; j < vs.length; j++) {
				String[] vss=vs[j].split("\\^");
				if (vss.length<3) {continue;}
				int I=Integer.parseInt(vss[0]);
				MapMonsterBean bean=new MapMonsterBean();
				bean.setRobotid(id);
				bean.setRobotname(name);
				bean.setRobottitle(title);
				//怪物特效
				bean.setRobotskin(vs[2].split("&")[0]);
				if(vs[2].split("&").length==2){
					bean.setTx(vs[2].split("&")[1]);
				}

				bean.setRobottype(robottype);
				bean.setI(I);
				bean.setX(Integer.parseInt(vss[1]));
				bean.setY(Integer.parseInt(vss[2]));
				bean.setType(0);
				for (int k = 3; k < vss.length; k++) {
					if (vss[k].startsWith("S")) {//状态
						bean.setType(Integer.parseInt(vss[k].substring(1)));
						if (bean.getType()==2) {continue S;}
					}else if (vss[k].startsWith("L")) {//移动
						if (pointMap!=null) {
							int HPath=vss[k].indexOf(",");
							if (HPath!=-1) {
								List<PathPoint> points=pointMap.get(vss[k].substring(1, HPath));
								if (points!=null) {
									CreepsMovePath movePath=new CreepsMovePath(bean.getX(), bean.getY(), Integer.parseInt(vss[k].substring(HPath+1)), points);
									bean.setMovePath(movePath);
								}	
							}	
						}
					}else if (vss[k].startsWith("H")) {//血量
						int HPath=vss[k].indexOf(",");
						if (HPath!=-1) {
							int x=Integer.parseInt(vss[k].substring(1, HPath));
							int y=Integer.parseInt(vss[k].substring(HPath+1));
		    	 			if (bean.getHP()!=null) {
		    	 				bean.getHP().setX(x);
								bean.getHP().setY(y);
							}else {
								bean.setHP(new PathPoint(x, y));
							}	
						}
					}else if (vss[k].startsWith("G")) {//跟随
						ManimgAttribute attribute=ImageMixDeal.huoquLogin(new BigDecimal(vss[k].substring(1)));
						if (attribute!=null) {
							bean.setFollow(attribute.getName());
						}
					}
				}
				ManimgAttribute attribute=new ManimgAttribute(bean,names,appellation,vs[4]);
				if (bean.getMovePath()!=null) {
					bean.getMovePath().isMove(attribute, 0, 0);
				}
				ImageMixDeal.mapMonsterlist.add(attribute);	
			}
		}
	}
}
