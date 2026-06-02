package com.tool.image;

import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;

import com.tool.role.RoleData;
import org.come.Jpanel.FrameMessageChangeJpanel;
import org.come.Jpanel.ZhuJpanel;
import org.come.bean.MapMonsterBean;
import org.come.bean.NpcInfoBean;
import org.come.bean.PathPoint;
import org.come.bean.RoleShow;
import org.come.feixingqi.Feixing;
import org.come.feixingqi.FeixingJPanel;
import org.come.model.Door;
import org.come.model.Robots;
import org.come.npc.TP;
import org.come.thread.TimeControlRunnable;
import org.come.until.*;

import com.tool.ModerateTask.TaskProgress;
import com.tool.tcp.GetTcpPath;
import com.tool.tcp.NewPart;
import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.Effects;
import com.tool.tcpimg.FloatPanel;
import com.tool.tcpimg.TxZJ;
import com.tool.tcpimg.UIUtils;
import come.tool.Fighting.FightingMixDeal;
import come.tool.Fighting.FightingMove2;
import come.tool.Fighting.Fightingimage;
import come.tool.Fighting.sidian;
import come.tool.handle.HandleState;
import io.netty.util.internal.StringUtil;

/**
 * 人物属性
 * 
 * @author Administrator
 */
public class ManimgAttribute {
	public  boolean ZOU = false;//左键走
	public static   boolean ISFLY=false;
	public static boolean IS=false;
	public  static String flyskin;
	public static boolean isdaiji=false;
	public static boolean ISTCP = true;
	public static boolean ISNAME = true;
	private RoleShow roleShow;
	private NpcInfoBean npc;// npc数据
	private MapMonsterBean mapMonsterBean;// 野怪数据
	private TaskProgress taskdata;// 任务怪数据
	private int leixing; // 0 玩家自己 1其他玩家 2npc 3召唤兽 4 宝宝 5 野怪 6任务怪
	private long time;
	private int dir;
	public NewPart part;
	private NewPart newPart2;
	private NewPart newPart3;
	private NewPart newPart4;
	private NewPart newPart5;
	public Feixing feixing;
	public static boolean fxbj;
	// 用了判断是否在屏幕内
	private Image image;
	private int x, y;
	/** 历史冒泡对话 */
	private List<FloatPanel> chatPanels = new ArrayList<>();
	// 名称
	private String name;
	// 名
	private String[] names;
	// 称谓
	private String[] appellation;

	// 明雷怪物绑定任务ID
	private String[] taskIds;
	/** 显示点击效果 */
	private static List<Effects> Effectslist = new ArrayList<>();

	// 名字颜色
	private Color nameColor = null;

	public Color getNameColor() {
		return nameColor;
	}

	public void setNameColor(Color nameColor) {
		this.nameColor = nameColor;
	}

	public void setDefaultNameColor() {
		this.nameColor = null;
	}

	/** 修改人物皮肤 */
	public void changeskin(String skin) {
//		S:皮肤 X:特效 P:装饰品 J:足迹 B：翅膀 C:称谓特效
		boolean isZJ = false;
		boolean fxyingzi = false;
		part = null;
		if (roleShow != null) {
			if (roleShow.getSkin() != null && !roleShow.getSkin().equals("")) {
				String[] vs = roleShow.getSkin().split("\\|");
				for (int i = 0; i < vs.length; i++) {
					if (vs[i].startsWith("X") || vs[i].startsWith("P")) {
						String[] ts = vs[i].substring(1).split("_");
						NewPart newPart = SpriteFactory.createPart("tx/tx" + ts[0], -2, Integer.parseInt(ts[1]), null);
						if (part == null) {
							part = newPart;
						} else {
							part = part.addPart(newPart);
						}
					} else if (vs[i].startsWith("J")) {// 足迹
						isZJ = true;
						if (txZJ == null) {
							txZJ = new TxZJ("tx/tx" + vs[i].substring(1));
						} else {
							txZJ.setSkin("tx/tx" + vs[i].substring(1));
						}
					} else if (vs[i].startsWith("S")) {// 皮肤
						skin = vs[i].substring(1);
					} else if (vs[i].startsWith("C")&&Util.hideTitle) {// 称谓特效  隐藏称谓特效
						NewPart newPart = SpriteFactory.createPart("tx/" + vs[i].substring(1), -2, 6, null);
						if (part == null) {
							part = newPart;
						} else {
							part = part.addPart(newPart);
						}
					} else if (vs[i].startsWith("B")) {// 翅膀特效
						String cb = vs[i].substring(1);
						NewPart newPart = SpriteFactory.createPart("tx/" + cb + "0", -2, -5, null);
						if (part == null) {
							part = newPart;
						} else {
							part = part.addPart(newPart);
						}
						newPart = SpriteFactory.createPart("tx/" + cb + "1", -2, 5, null);
						part = part.addPart(newPart);
					}
				}
			}
		}
		if (skin != null && (roleShow == null || roleShow.getMount_id() == 0 || skin.length() < 10)) {
			NewPart newPart = SpriteFactory.createPart(skin, 2, 1, null);
            if(roleShow!=null && roleShow.getFeixing_id()!=0) {//飞行器
                int mountlvl =roleShow.getFeixinglorder()-1;
                Integer feixinglvl = Integer.valueOf(String.valueOf(mountlvl) + roleShow.getFeixing_id());
                fxyingzi = true;
                NewPart newPartf = SpriteFactory.createPart(150000 + feixinglvl, 2, 1, null);
                newPart3 = SpriteFactory.createPart(151000, 2, 1, null);
                newPart4 = SpriteFactory.createPart(151000, 2, 1, null);
                newPart5 = SpriteFactory.createPart(151000, 2, 1, null);
                newPart2 = SpriteFactory.createPart(150100 + feixinglvl, 2, 1, null);
                if(part == null) {
                    part = newPartf;
                    part = part.addPart(newPart);
                } else {
                    part = part.addPart(newPartf);
                    part = part.addPart(newPart);
                }
            }else{
                if (part == null) {
                    part = newPart;
                } else {
                    part = part.addPart(newPart);
                }
            }
		} else if (roleShow.getMount_id() != 0  && roleShow.getFeixing_id() <= 0 ) {
			NewPart newPart = SpriteFactory.createPart(((long) roleShow.getMount_id() << 40) | roleShow.getSpecies_id().longValue(), 2, 1, null);
			newPart3 = SpriteFactory.createPart(151000, 2, 1, null);
			if (part == null) {
				part = newPart;
			} else {
				part = part.addPart(newPart);
			}
		} else if(roleShow.getFeixing_id()!=0) {
			int mountlvl =roleShow.getFeixinglorder()-1;
			Integer feixinglvl = Integer.valueOf(String.valueOf(mountlvl) + roleShow.getFeixing_id());
			NewPart newPart1 = SpriteFactory.createPart(roleShow.getSpecies_id().longValue(), 2, 1, null);
			fxyingzi = true;
			NewPart newPart = SpriteFactory.createPart(150000 + feixinglvl, 2, 1, null);
			newPart3 = SpriteFactory.createPart(151000, 2, 1, null);
			newPart4 = SpriteFactory.createPart(151000, 2, 1, null);
			newPart5 = SpriteFactory.createPart(151000, 2, 1, null);
			newPart2 = SpriteFactory.createPart(150100 + feixinglvl, 2, 1, null);
			if(part == null) {
				part = newPart;
				part = part.addPart(newPart1);
			} else {
				part = part.addPart(newPart);
				part = part.addPart(newPart1);
			}
		} else {
			NewPart newPart = SpriteFactory.createPart(roleShow.getSpecies_id().longValue(), 2, 1, null);
			if (part == null) {
				part = newPart;
			} else {
				part = part.addPart(newPart);
			}
		}
		if (!isZJ||fxyingzi) {
			txZJ = null;
		}
		if(!fxyingzi)
			newPart2 = null;
	}


	/** 玩家的初始化方法 */
	public ManimgAttribute(RoleShow roleShow, int leixing) {
		super();
		try {
			this.name = roleShow.getRolename();
			this.names = AccessTeamInfoUntil.getss(name);
			this.appellation = AccessTeamInfoUntil.getss(roleShow.getTitle());
			this.leixing = leixing;
			this.roleShow = roleShow;
			initTeam();
			changeskin(null);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/** npc的初始化方法 */
	public ManimgAttribute(NpcInfoBean npcInfoBean) {
		super();
		try {
			changeskin(npcInfoBean.getNpctable().getSkin());
			this.name = npcInfoBean.getNpctable().getNpcname();
			this.names = AccessTeamInfoUntil.getss(name);
			this.leixing = 2;
			this.npc = npcInfoBean;
			x = Integer.parseInt(npc.getNpctable().getTx());
			y = Integer.parseInt(npc.getNpctable().getTy());
			this.appellation = AccessTeamInfoUntil.getss(npc.getNpctable().getTitle());
			this.dir = dirtiao(Integer.parseInt(npc.getNpctable().getDir()));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/** npc喊话 */
	public void npcmsg() {
		String text = npc.getNpctable().getTicktxt();
		if (text == null || text.equals(""))
			return;
		String jg = npc.getNpctable().getTick();
		if (jg == null || jg.equals("") || jg.equals("0"))
			return;
		int jgtime = Integer.parseInt(jg) * 1000;
		if (time > jgtime) {
			time = 0;
			if (chatPanels.size() == 0)
				chatPanels.add(new FloatPanel(text));
			FrameMessageChangeJpanel.addtext(0, text, null, name);
		}
	}

	/** npc方向调整 */
	public int dirtiao(int dir) {
		if (dir == 1)
			return 0;
		else if (dir == 3)
			return 5;
		else if (dir == 5)
			return 1;
		else if (dir == 7)
			return 7;
		return 1;
	}

	/** 野怪初始化5 */
	public ManimgAttribute(MapMonsterBean mapMonsterBean, String[] names, String[] appellation, String taskIds) {
//		
		try {
			this.name = mapMonsterBean.getRobotname();
			this.names = names;
			this.appellation = appellation;
			changeskin(mapMonsterBean.getRobotskin());
			this.leixing = 5;
			this.mapMonsterBean = mapMonsterBean;
			this.taskIds = taskIds.split(",");
			x = mapMonsterBean.getX();
			y = mapMonsterBean.getY();
		} catch (Exception e) {

		}
	}

	/** 任务怪初始化6 */
	public ManimgAttribute(TaskProgress progress) {
		try {
			this.name = progress.getDName();
			this.names = AccessTeamInfoUntil.getss(name);
			Robots robots = UserMessUntil.getRobot(progress.getDId() + "");
			changeskin(robots != null ? robots.getRobotskin() : "100");
			this.leixing = 6;
			this.taskdata = progress;
			x = progress.getX();
			y = progress.getY();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/** 判断是否在画布内 */
	public PathPoint isdraw() {
		PathPoint pathPoint = null;
		if (roleShow != null) {
			pathPoint = Util.mapmodel.path(roleShow.getX(), roleShow.getY());
		} else {
			pathPoint = Util.mapmodel.path(x, y);
		}
		return pathPoint;
	}
	//飞行器
	public static int value=0;
	public static int value1=0;
	public static int value2=0;
	int juli=0;
	int yinzijuli=0;
	// TODO 画图，画所有人物怪物NPC包括自己
	/** 传入画笔 所要显示的位置 */
	public boolean Drawing(Graphics g2, long DieTime) {
		PathPoint pathPoint = isdraw();
		if (pathPoint == null) {
//			if(npc!=null){
//				System.out.println("不画的img:"+npc.getNpctable().getNpcname());
//			}
			part.recycle();
			return false;
		}
		time += DieTime;
		//隐藏其他玩家
		if (!ISTCP && leixing == 1) {
			part.recycle();
			if (ISNAME)
				drawfonts(g2, pathPoint.getX(), pathPoint.getY());
			if (roleShow != null)
				drawTou(g2, pathPoint);
			return true;
		}
		//怪物特效
		if(mapMonsterBean != null &&mapMonsterBean.getTx()!=null){
			Sprite mouse = SpriteFactory.Prepare(GetTcpPath.MOUSE+"/tx/"+(mapMonsterBean.getTx())+GetTcpPath.WEI);
			if (mouse != null) {
				mouse.updateToTime(time, 0);
				mouse.draw(g2, pathPoint.getX(), pathPoint.getY());
			}
		}
		if (part != null) {
			if(roleShow != null && roleShow.getFeixing_id() > 0 && newPart2 != null) {
				if(isZiji()) {
					if (fxbj && newPart3 != null && newPart4 != null && newPart5 != null) {
						value++;
						value1++;
						value2++;
						if (value < 800)
							newPart3.draw(g2, 800 - value, 175, dir, time);//看别人速度过快,改成 ImageMixDeal.userimg.time
						if (value > 800)
							value = 0;
						if (value1 < 900)
							newPart4.draw(g2, value1, 275, dir, time);
						if (value1 > 900)
							value1 = 0;
						if (value2 < 1000)
							newPart5.draw(g2, 675 - value2, 400, dir, time);
						if (value2 > 1000)
							value2 = 0;
					}
					if(yinzijuli<100){
						yinzijuli++;
					}
					if(juli<100){
						juli++;
					}
				}else{
					if(yinzijuli<100){
						yinzijuli=100;
					}
					if(juli<100){
						juli=100;
					}
				}
				newPart2.draw(g2, pathPoint.getX(), pathPoint.getY() + yinzijuli, dir, time);
				part.draw(g2, pathPoint.getX(), pathPoint.getY() - juli, dir, time);
			}else if (Util.mapmodel.zhezhao(pathPoint.getX(), pathPoint.getY())) {
				if(roleShow!=null&&roleShow.getFeixing_id() <= 0) {
					if(juli>0) {
						if(isZiji()) {
							juli--;
							yinzijuli--;
						}else{
							juli=0;
							yinzijuli=0;
						}
						part.draw(g2, pathPoint.getX(), pathPoint.getY()-juli, dir, time,0.6f);
					}else{
						part.draw(g2, pathPoint.getX(), pathPoint.getY(), dir, time,0.6f);
					}
				}else {
					part.draw(g2, pathPoint.getX(), pathPoint.getY(), dir, time, 0.6f);
				}
			}else {
				if(roleShow!=null&&roleShow.getFeixing_id() <= 0) {
					if(juli>0) {
						if(isZiji()) {
							juli--;
							yinzijuli--;
						}else {
							juli=0;
							yinzijuli=0;
						}
						part.draw(g2, pathPoint.getX(), pathPoint.getY()-juli, dir, time);
					}else{
						//7阶坐骑飘云少
//						if(roleShow.getMount_id()==7&&roleShow.getRole_id().compareTo(RoleData.getRoleData().getLoginResult().getRole_id())==0){
//							if(newPart3!=null){
//								ImageMixDeal.value++;
//								if(ImageMixDeal.value<800)
//									newPart3.draw(g2, 800-ImageMixDeal.value, 175, dir, ImageMixDeal.userimg.time);
//								if(ImageMixDeal.value>800)
//									ImageMixDeal.value=0;
//							}
//						}
						if(ImageMixDeal.Playerimgmapxia.size()>0){
							for(ManimgAttribute player:ImageMixDeal.Playerimgmapxia){
								if(player.getPart()==part&&ImageMixDeal.userimg.getRoleShow().getFeixing_id()==0&&player.getRoleShow().getFeixing_id()==0){
									part.draw(g2, pathPoint.getX(), pathPoint.getY() - juli, dir, time,0.4f);
								}else{
									part.draw(g2, pathPoint.getX(), pathPoint.getY() - juli, dir, time);
								}
							}
						}else {
							part.draw(g2, pathPoint.getX(), pathPoint.getY(), dir, time);
						}
					}
				}else {
					if(ImageMixDeal.mapMonsterlistxia.size()>0||
							ImageMixDeal.tasklistListxia.size()>0||
							ImageMixDeal.npcimglisttxia.size()>0){
						for(ManimgAttribute mm:ImageMixDeal.mapMonsterlistxia){
							if(mm.getPart()==part){
								part.draw(g2, pathPoint.getX(), pathPoint.getY(), dir, time,0.4f);
								break;
							}else{
								part.draw(g2, pathPoint.getX(), pathPoint.getY(), dir, time);
							}
						}
						for(ManimgAttribute mm:ImageMixDeal.npcimglisttxia){
							if(mm.getPart()==part){
								part.draw(g2, pathPoint.getX(), pathPoint.getY(), dir, time,0.6f);
								break;
							}else{
								part.draw(g2, pathPoint.getX(), pathPoint.getY(), dir, time);
							}
						}
						for(ManimgAttribute mm:ImageMixDeal.tasklistListxia){
							if(mm.getPart()==part){
								part.draw(g2, pathPoint.getX(), pathPoint.getY(), dir, time,0.6f);
								break;
							}else{
								part.draw(g2, pathPoint.getX(), pathPoint.getY(), dir, time);
							}
						}
					}else{
						part.draw(g2, pathPoint.getX(), pathPoint.getY(), dir, time);
					}
				}
			}
			draw(g2, pathPoint.getX(), pathPoint.getY());
			if (roleShow != null) {
				drawTou(g2, pathPoint);
			} else if (mapMonsterBean != null && mapMonsterBean.getHP() != null && mapMonsterBean.getHP().getX() > 0) {
				int hp_bai = (int) (75D * mapMonsterBean.getHP().getX() / mapMonsterBean.getHP().getY());
				if (hp_bai > 75) {
					hp_bai = 75;
				} else if (hp_bai < 0) {
					hp_bai = 0;
				}
				g2.drawImage(Fightingimage.xuelans[0].getImage(), pathPoint.getX() - 35, pathPoint.getY() - 125, 75, 5,
						null);
				g2.drawImage(Fightingimage.xuelans[1].getImage(), pathPoint.getX() - 35, pathPoint.getY() - 125, hp_bai,
						5, null);
			}

			//头和名字
			if (ISNAME || leixing != 1)
				drawfonts(g2, pathPoint.getX(), pathPoint.getY());

			if (txZJ != null) {
				txZJ.draw(g2, DieTime);
			}

		}
		return true;
	}

	private boolean isZiji() {
		return roleShow.getRole_id().compareTo(ImageMixDeal.userimg.getRoleShow().getRole_id()) == 0;
	}

	/** 玩家头上动画 */
	public void drawTou(Graphics g2, PathPoint pathPoint) {
		// 判断是否在战斗
		if (roleShow.getFighting() != 0) {
			Sprite mouse = SpriteFactory.Prepare(GetTcpPath.PK);
			if (mouse != null) {
				mouse.updateToTime(time*3, 0);//移动小碎步 玩家头上战斗标识
				mouse.draw(g2, pathPoint.getX() - 15, pathPoint.getY() - 110);
			}
		} else {
			if (roleShow.getCaptian() == 1) {
				Sprite mouse = SpriteFactory.Prepare(GetTcpPath.LIN);
				if (mouse != null) {
					mouse.updateToTime(time, 0);
					mouse.draw(g2, pathPoint.getX() - 10+10, pathPoint.getY() - 165-yinzijuli+35);//飞行器
				}
			}
		}
	}

	private long movejiange = 0;
	private List<sidian> moves;

	public List<sidian> getMoves() {
		if (moves == null)
			moves = new ArrayList<>();
		return moves;
	}

	public void setMoves(List<sidian> moves) {
		this.moves = moves;
	}

	public sidian getmove() {
		if (getMoves().size() == 0)
			moves.add(new sidian(roleShow.getX(), roleShow.getY(), dir, part.getAct()));
		return moves.get(0);
	}

	/** 重置 */
	public void CZmove() {
		getMoves();
		for (int i = 0; i < moves.size(); i++) {
			moves.get(i).setsidian(roleShow.getX(), roleShow.getY(), dir, part.getAct());
		}
	}
////飞行器跟随处理
	public void addmove() {
		if (getMoves().size() >= 13) {
			if (part!=null&&(part.getAct() == 1||part.getAct() == 0|| (roleShow.getFeixing_id()>0&&part.getAct() == 2))) {//飞行器兼容
				if(roleShow.getCaptian()==1&&roleShow.getPlayer_Paths().size() <= 1){
					getmove().setW(2);
				}else{
					if((teams!=null&&teams.length>0&&ImageMixDeal.huoquLogin(teams[0]).getRoleShow().getPlayer_Paths().size() <= 1)){
						getmove().setW(2);
					}else{
						sidian sidian = moves.remove(0);
						sidian.setsidian(roleShow.getX(), roleShow.getY(), dir, part.getAct());
						if (txZJ != null) {
							txZJ.addZJ(roleShow.getX(), roleShow.getY(), dir);
						}
						moves.add(sidian);
					}
				}
			}else {
				getmove().setW(2);
			}
		} else {
			if (part!=null &&(part.getAct() == 1||part.getAct() == 0|| part.getAct() == 2) && txZJ != null) {
				txZJ.addZJ(roleShow.getX(), roleShow.getY(), dir);
			}
			if(part!=null)
				moves.add(new sidian(roleShow.getX(), roleShow.getY(), dir, part.getAct()));
		}
	}

	private String[] teams;

	public void initTeam() {
		teams = null;
		if (roleShow.getTroop_id() == null || roleShow.getTeamInfo() == null || roleShow.getTeamInfo().equals("")) {
			teams = new String[] { roleShow.getRolename() };
			roleShow.setCaptian(0);
		} else {
			teams = roleShow.getTeamInfo().split("\\|");
			if (!teams[0].equals(roleShow.getRolename())) {
				teams = null;
			}
			roleShow.setCaptian(teams != null ? 1 : 0);
		}
		if (leixing == 0 && teams == null) {
			TimeControlRunnable.removeScript();
		}
	}

	private TxZJ txZJ;

	/** 移动 */
	public void move(long time) {
		if (teams != null) {
			addmove();
			if (roleShow.getPlayer_Paths().size() <= 1) {
//				runSpeed=1;//移动小碎步
				setType(2);
			} else {
				if(roleShow.getFeixing_id() > 0) {////飞行器跟随处理
					setType(2);
				}else {
//					runSpeed=2;//移动小碎步
					if(isZOU()&&roleShow.getMount_id()<=0){//左键走
						setType(0);
					}else{
						setType(1);
					}
				}
				double speed=0.24d;
				if(roleShow.getFeixing_id()!=0){
					Integer feixinglorder = roleShow.getFeixinglorder();
					speed=feixinglorder==1?0.192:feixinglorder==2?0.24:feixinglorder==3?0.264:feixinglorder==4?0.288:feixinglorder==5?0.312:0.192;
				}else if(roleShow.getMount_id() == 7&&!isZOU()){//左键走
					speed=0.28;
				}else if(isZOU()){//左键走
					speed=0.11d;
				}

				this.movejiange = FightingMove2.getmovetime(this, roleShow, speed, getMovejiange(time), dir);
				if (leixing == 0) {
					DoorRect();
				}
//				if(leixing == 0 && roleShow.getFly_id() <= 0 && Util.CREEPSMAP) {
//					Util.GotoCreeps();
//				}
			}

			ManimgAttribute my = this;
			for (int i = 1; i < teams.length; i++) {
				ManimgAttribute manimgAttribute = ImageMixDeal.huoquLogin(teams[i]);
				if (manimgAttribute != null) {
					manimgAttribute.bh(my.getmove());
					my = manimgAttribute;
				}
			}
		}
	}

	/** 左键移动 */
	public void movezou(long time) {
		if (teams != null) {
			addmove();
			if (roleShow.getPlayer_Paths().size() <= 1) {
				setType(2);
			} else {
				if(leixing == 0) {
					if(roleShow.getMount_id() > 0) {
						setType(1);
					}else {
						setType(0);
					}
					movejiange = FightingMove2.getmovetime(this, roleShow, roleShow.getMount_id() > 7 ? 0.17 : 0.11,
							getMovejiange(time), dir);
					if (leixing == 0) {
						DoorRect();
					}
				}else {
					setType(1);
					movejiange = FightingMove2.getmovetime(this, roleShow, roleShow.getMount_id() > 7 ? 0.17 : 0.11,
							getMovejiange(time), dir);
					if (leixing == 0) {
						DoorRect();
					}
				}
				if (leixing == 0) {
					DoorRect();
				}
			}
			ManimgAttribute my = this;
			for (int i = 1; i < teams.length; i++) {
				ManimgAttribute manimgAttribute = ImageMixDeal.huoquLogin(teams[i]);
				if (manimgAttribute != null) {
					manimgAttribute.bh(my.getmove());
					my = manimgAttribute;
				}
			}
		}
	}

	/** 野怪移动 */
	public void move2(long time) {
		if (mapMonsterBean.getFollow() != null) {
			ManimgAttribute attribute = ImageMixDeal.huoquLogin(mapMonsterBean.getFollow());
			if (attribute != null) {
				GSM(attribute.getmove());
				return;
			}
		}
		if (mapMonsterBean.getMovePath() == null || mapMonsterBean.getType() != 0) {

		} else if (mapMonsterBean.getMovePath().isMove(this, time, dir)) {
			setType(2);
			mapMonsterBean.setMovePath(null);
		}
	}

	/** 队员坐标变化 */
	public void bh(sidian sidian) {
		addmove();
		roleShow.setX(sidian.getX());
		roleShow.setY(sidian.getY());
		setDir(sidian.getZ());
		//飞行器跟随处理
		if(roleShow.getFeixing_id() > 0) {
			setType(2);
		}else {
//			setType(sidian.getW());
			if((roleShow.getTeamInfo()!=null&&ImageMixDeal.huoquLogin(roleShow.getTeamInfo().split("\\|")[0]).getRoleShow().getPlayer_Paths().size() <= 1)){
				setType(2);
			}else{
				if(roleShow.getTeamInfo()!=null&&ImageMixDeal.huoquLogin(roleShow.getTeamInfo().split("\\|")[0]).isZOU()){
					setType(0);
				}else {
					setType(1);
				}
			}
		}
	}

	/** 跟随处理 */
	public void GS(sidian sidian) {
		x = sidian.getX();
		y = sidian.getY();
		setDir(sidian.getZ());
		setType(sidian.getW());
	}

	/** 野怪跟随处理 */
	public void GSM(sidian sidian) {
		x = sidian.getX() + 5;
		y = sidian.getY() + 5;
		setDir(sidian.getZ());
		setType(sidian.getW());
	}

	/** 判断是否进入door矩阵内 */
	public void DoorRect() {
		int size = roleShow.getPlayer_Paths().size();
		if (size > 1) {
			PathPoint point = roleShow.getPlayer_Paths().get(size-1);
			if (Math.abs(point.getX() - roleShow.getX()) > 81 || Math.abs(point.getY() - roleShow.getY()) > 81) {
				// 寻路途中的路径如果不是最终路径则不通过传送
				return;
			}
		}
		Door door = Util.mapmodel.tp(roleShow.getX(), roleShow.getY());
		if (door == null)
			return;
		roleShow.getPlayer_Paths().clear();
		TP.tp(door, 0);
	}

	public void draw(Graphics g, int x, int y) {
		if (chatPanels.size() != 0) {
			int py = part.getPy();
			if (py != -1) {// 人物冒泡对话内容
				int chatY = y - py;
				for (int i = chatPanels.size() - 1; i >= 0; i--) {
					FloatPanel chatPanel = chatPanels.get(i);
					if (shouldDisplay(chatPanel)) {
						int chatX = x - chatPanel.getWidth() / 2;
						chatY -= chatPanel.getHeight() + 2;
						g.translate(chatX, chatY);
						chatPanel.paint(g);
						g.translate(-chatX, -chatY);
					} else {
						chatPanel.remove();
						chatPanels.remove(i);
					}
				}
			}
		}
	}

	public void draweffects(Graphics g) {
		for (int i = Effectslist.size() - 1; i >= 0; i--) {
			Effects effects = Effectslist.get(i);
			effects.addTime(15);
			if (EffectsDisplay(effects)) {
				PathPoint pathPoint = Util.mapmodel.path(Effectslist.get(i).getX(), Effectslist.get(i).getY());
				if (pathPoint == null) {
					continue;
				}
				Sprite sprite1 = SpriteFactory.Prepare(GetTcpPath.getMouseTcp(effects.getEffectsName()));
				if (sprite1 == null) {
					continue;
				}
				sprite1.updateToTime(effects.getTime(), 0);
				sprite1.draw(g, pathPoint.getX(), pathPoint.getY());
			} else {
				Effectslist.remove(i);
			}
		}
	}

	public static boolean shouldDisplay(FloatPanel chatPanel) {
		return Util.getTime() - chatPanel.getCreateTime() < Util.TIME_CHAT;
	}

	public static boolean EffectsDisplay(Effects effects) {
		if (effects.getEffectsName().equals("升级")) {
			return effects.getTime() < Util.TIME_CHAT / 2;
		}
		return effects.getTime() < Util.TIME_CHAT / 10;
	}

	// 徽章图片
	public static Image[] hzImgs = new Image[7];
	static {
		hzImgs[0] = new ImageIcon("img/head/hz_0.png").getImage();
		hzImgs[1] = new ImageIcon("img/head/hz_1.png").getImage();
		hzImgs[2] = new ImageIcon("img/head/hz_2.png").getImage();
		hzImgs[3] = new ImageIcon("img/head/hz_3.png").getImage();
		hzImgs[4] = new ImageIcon("img/head/hz_4.png").getImage();
		hzImgs[5] = new ImageIcon("img/head/hz_5.png").getImage();
		hzImgs[6] = new ImageIcon("img/head/hz_6.png").getImage();
	}

	public static Image getHzImg(int i) {
		if (i >= hzImgs.length) {
			i = hzImgs.length - 1;
		}
		return hzImgs[i];
	}

//	public static void main(String[] args) {
//
//	}

	/**
	 * 画字体
	 */
	int size1;

	public void drawfonts(Graphics g, int x, int y) {
		if (names == null) {
			return;
		}
		Graphics2D g2d = (Graphics2D) g.create();
		g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		
		g2d.setFont(UIUtils.nameFont);
		int textY = y + 50;
		if (size1 == 0) {
			size1 = g2d.getFontMetrics().stringWidth(name) / 2;
		}

		int textX = x - size1;

		if (leixing == 0 || leixing == 1) {
			if (roleShow.getSkill_id() != null) {
				Image hz = getHzImg(roleShow.getSkill_id());
				g2d.drawImage(hz, textX - 28, textY -9-yinzijuli, null);
			}
			if(roleShow.getFeixing_id() > 0 && fxbj && leixing == 0) {
				Image fx = (new ImageIcon("img/icon/fxbj1.png")).getImage();
				g2d.drawImage(fx, 0, 0, null);
			}
			textY += 9;
			FontMetrics fm = g2d.getFontMetrics();
			for (int i = 0; i < names.length; i++) {
				// 黑
				g2d.setColor(UIUtils.COLOR_NAME8);
				g2d.drawString(names[i], textX + 1, textY -yinzijuli);
				// 浅
				g2d.setColor(UIUtils.getcolor(roleShow.getTurnAround()));
				g2d.drawString(names[i], textX, textY -yinzijuli);
				textX += fm.stringWidth(names[i]) - 1;
			}

			if (Util.hideTitle) {
				if (appellation != null && roleShow.getTitle() != null) {
					textY -= 19;
					textX = x - g2d.getFontMetrics().stringWidth(roleShow.getTitle()) / 2;
					
					for (int i = 0; i < appellation.length; i++) {
						g2d.setColor(UIUtils.COLOR_NAME8);
						g2d.drawString(appellation[i], textX + 1, textY -yinzijuli);
						g2d.setColor(UIUtils.COLOR_title2);
						g2d.drawString(appellation[i], textX, textY -yinzijuli);
						textX += fm.stringWidth(appellation[i]) - 1;
					}
				}
			}
		} else {
			// TODO 1名字错位调整
			if (npc != null && npc.getNpctable() != null && !StringUtil.isNullOrEmpty(npc.getNpctable().getSkin())) {
				if ("300057".equals(npc.getNpctable().getSkin())) {
					textX -= 15;
				}
				if ("300056".equals(npc.getNpctable().getSkin())) {
					textX += 10;
				}
				if ("400062".equals(npc.getNpctable().getSkin())) {
					textX += 17;
				}
			}

			if (appellation != null) {
				textY -= 5;
			} else {
				textY -= 20;
			}
			FontMetrics fm = g2d.getFontMetrics();
			for (int i = 0; i < names.length; i++) {
				// 黑
				g2d.setColor(UIUtils.COLOR_NAME8);
				g2d.drawString(names[i], textX + 1, textY + 1);
				// 浅
				g2d.setColor(nameColor == null ? UIUtils.COLOR_NPC1 : nameColor); // TODO NPC名字变色
				g2d.drawString(names[i], textX, textY);
				textX += fm.stringWidth(names[i]) - 1;
			}
			if (appellation != null) {
				if (npc != null) {
					textX = x - g2d.getFontMetrics().stringWidth(npc.getNpctable().getTitle()) / 2;
				} else if (mapMonsterBean != null) {
					textX = x - g2d.getFontMetrics().stringWidth(mapMonsterBean.getRobottitle()) / 2;
				}
				for (int i = 0; i < appellation.length; i++) {
					g2d.setColor(UIUtils.COLOR_NAME8);
					g2d.drawString(appellation[i], textX + 1, textY - 19);
					g2d.setColor(UIUtils.COLOR_title2);
					g2d.drawString(appellation[i], textX, textY - 20);
					textX += fm.stringWidth(appellation[i]) - 1;
				}
			}
		}
		g2d.dispose();
	}

	/**
	 * 添加对话内容
	 * 
	 * @return
	 */
	public void Dialogue(String text) {
		if (FightingMixDeal.State == HandleState.USUAL) {
			chatPanels.add(new FloatPanel(text));
		} else {
			FightingMixDeal.Dialogue(roleShow.getRolename(), text);
		}
	}

	/**
	 * 添加特效内容
	 * 
	 * @return
	 */
	public static void addEffects(String text, int x, int y) {
		for (int i = 0; i < Effectslist.size(); i++) {
			if (!Effectslist.get(i).getEffectsName().equals(text))
				continue;
			Effectslist.get(i).setX(x);
			Effectslist.get(i).setY(y);
			Effectslist.get(i).setTime(0);
			return;
		}
		Effectslist.add(new Effects(text, x, y));
	}

	public RoleShow getRoleShow() {
		return roleShow;
	}

	public void setRoleShow(RoleShow roleShow) {
		this.roleShow = roleShow;
		initTeam();
	}

	public MapMonsterBean getMapMonsterBean() {
		return mapMonsterBean;
	}

	public void setMapMonsterBean(MapMonsterBean mapMonsterBean) {
		this.mapMonsterBean = mapMonsterBean;
	}

	public int getDir() {
		return dir;
	}

	public void setDir(int dir) {
		this.dir = dir;
	}

	public int getType() {
		if(part==null){
			return 1;
		}
		return part.getAct();
	}

	public void setType(int type) {
		if(this.part==null){
			return;
		}
			if (this.part.getAct() == type) {
				return;
			}
			this.part.setAct(type);

	}

	public long getMovejiange(long movejiange) {
		return this.movejiange += movejiange;
	}

	public void setMovejiange(long movejiange) {
		this.movejiange = movejiange;
	}

	public NpcInfoBean getNpc() {
		return npc;
	}

	public void setNpc(NpcInfoBean npc) {
		this.npc = npc;
	}

	public long getTime() {
		return time;
	}

	public void setTime(long time) {
		this.time += time;
	}

	public Image getImage() {
		return image;
	}

	public void setImage(Image image) {
		this.image = image;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.size1 = 0;
		this.name = name;
		this.names = AccessTeamInfoUntil.getss(this.name);
	}

	public TaskProgress getTaskdata() {
		return taskdata;
	}

	public void setTaskdata(TaskProgress taskdata) {
		this.taskdata = taskdata;
	}

	public String[] getNames() {
		return names;
	}

	public void setNames(String[] names) {
		this.names = names;
	}

	public String[] getAppellation() {
		return appellation;
	}

	public void setAppellation(String chang) {
		this.appellation = AccessTeamInfoUntil.getss(chang);
	}

	public String[] getTeams() {
		return teams;
	}

	public void setTeams(String[] teams) {
		this.teams = teams;
	}

	public int getLeixing() {
		return leixing;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public String[] getTaskIds() {
		return taskIds;
	}

	public void setTaskIds(String[] taskIds) {
		this.taskIds = taskIds;
	}

	/**
	 * 判断是否点击内
	 * 
	 * @return
	 */
	public boolean isContains(int x, int y) {
		if (roleShow != null) {
			return part.contains(x - roleShow.getX(), y - roleShow.getY());
		} else {
			return part.contains(x - this.x, y - this.y);
		}
	}

	public static boolean isISFLY() {
		return ISFLY;
	}

	public static void setISFLY(boolean ISFLY) {
		ManimgAttribute.ISFLY = ISFLY;
	}

	public static boolean isIS() {
		return IS;
	}

	public static void setIS(boolean IS) {
		ManimgAttribute.IS = IS;
	}

	public static String getFlyskin() {
		return flyskin;
	}

	public static void setFlyskin(String flyskin) {
		ManimgAttribute.flyskin = flyskin;
	}

	public static boolean isIsdaiji() {
		return isdaiji;
	}

	public static void setIsdaiji(boolean isdaiji) {
		ManimgAttribute.isdaiji = isdaiji;
	}

	public static boolean isISTCP() {
		return ISTCP;
	}

	public static void setISTCP(boolean ISTCP) {
		ManimgAttribute.ISTCP = ISTCP;
	}

	public static boolean isISNAME() {
		return ISNAME;
	}

	public static void setISNAME(boolean ISNAME) {
		ManimgAttribute.ISNAME = ISNAME;
	}

	public void setLeixing(int leixing) {
		this.leixing = leixing;
	}

	public NewPart getPart() {
		return part;
	}

	public void setPart(NewPart part) {
		this.part = part;
	}

	public NewPart getNewPart2() {
		return newPart2;
	}

	public void setNewPart2(NewPart newPart2) {
		this.newPart2 = newPart2;
	}

	public NewPart getNewPart3() {
		return newPart3;
	}

	public void setNewPart3(NewPart newPart3) {
		this.newPart3 = newPart3;
	}

	public NewPart getNewPart4() {
		return newPart4;
	}

	public void setNewPart4(NewPart newPart4) {
		this.newPart4 = newPart4;
	}

	public NewPart getNewPart5() {
		return newPart5;
	}

	public void setNewPart5(NewPart newPart5) {
		this.newPart5 = newPart5;
	}

	public Feixing getFeixing() {
		return feixing;
	}

	public void setFeixing(Feixing feixing) {
		this.feixing = feixing;
	}

	public static boolean isFxbj() {
		return fxbj;
	}

	public static void setFxbj(boolean fxbj) {
		ManimgAttribute.fxbj = fxbj;
	}

	public List<FloatPanel> getChatPanels() {
		return chatPanels;
	}

	public void setChatPanels(List<FloatPanel> chatPanels) {
		this.chatPanels = chatPanels;
	}

	public void setAppellation(String[] appellation) {
		this.appellation = appellation;
	}

	public static List<Effects> getEffectslist() {
		return Effectslist;
	}

	public static void setEffectslist(List<Effects> effectslist) {
		Effectslist = effectslist;
	}


	public int getJuli() {
		return juli;
	}

	public void setJuli(int juli) {
		this.juli = juli;
	}

	public int getYinzijuli() {
		return yinzijuli;
	}

	public void setYinzijuli(int yinzijuli) {
		this.yinzijuli = yinzijuli;
	}

	public long getMovejiange() {
		return movejiange;
	}

	public TxZJ getTxZJ() {
		return txZJ;
	}

	public void setTxZJ(TxZJ txZJ) {
		this.txZJ = txZJ;
	}

	public static Image[] getHzImgs() {
		return hzImgs;
	}

	public static void setHzImgs(Image[] hzImgs) {
		ManimgAttribute.hzImgs = hzImgs;
	}

	public int getSize1() {
		return size1;
	}

	public void setSize1(int size1) {
		this.size1 = size1;
	}

	public boolean isZOU() {
		return ZOU;
	}

	public void setZOU(boolean ZOU) {
		this.ZOU = ZOU;
	}
}
