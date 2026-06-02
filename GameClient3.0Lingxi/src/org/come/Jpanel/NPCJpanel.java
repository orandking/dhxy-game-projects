package org.come.Jpanel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Insets;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.InputEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import org.come.Frame.NPCJfram;
import org.come.action.MapAction;
import org.come.bean.HeadImgBean;
import org.come.bean.MapMonsterBean;
import org.come.bean.NPCDialog;
import org.come.bean.NpcInfoBean;
import org.come.bean.NpcMenuBean;
import org.come.bean.PrivateData;
import org.come.entity.Goodstable;
import org.come.gltools.RendererTools;
import org.come.model.Door;
import org.come.model.Npctable;
import org.come.model.Talk;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;
import org.come.until.ScrenceUntil;
import org.come.until.SplitStringTool;
import org.come.until.UserMessUntil;
import org.come.until.Util;

import com.tool.ModerateTask.TaskData;
import com.tool.ModerateTask.TaskMixDeal;
import com.tool.ModerateTask.TaskProgress;
import com.tool.ModerateTask.TaskRoleData;
import com.tool.ModerateTask.TaskSet;
import com.tool.PlayerKill.PKSys;
import com.tool.image.ImageMixDeal;
import com.tool.image.ManimgAttribute;
import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;

import io.netty.util.internal.StringUtil;

// NPC对话框面板
public class NPCJpanel extends JPanel {
	private JTextArea testMes;// 用来显示聊天信息
	private List<Door> doors;// npc传送功能集合
	private String[] npcsStrings;// npc 功能集合
	private List<String> npcfunction = new ArrayList<>();
	private JList<String> list1;
	private int ys = 0;
	private String npctype;// npc类型
	private String pettype;// npc类型
	private MapMonsterBean mapMonsterBean;// 野怪数据
	private TaskProgress taskMonster;// 任务怪数据
	private Npctable npctable;
	private Goodstable good;
	private String[] Fvalue;
	/** 记录npc的数据 */
	private NpcInfoBean npcInfoBean;

	public NPCJpanel() {
		this.setPreferredSize(new Dimension(600, 200));
		this.setOpaque(false);
		
		testMes = new JTextArea();
		testMes.setMargin(new Insets(13, 10, 18, 10));
		testMes.setLineWrap(true);// 自动换行
		testMes.setOpaque(false);
		testMes.setFont(UIUtils.TEXT_FONT1);
		testMes.setForeground(Color.white);
		testMes.setText("");
		list1 = new JList() {
			@Override
			public int locationToIndex(Point location) {
				int index = super.locationToIndex(location);
				if (index != -1 && !getCellBounds(index, index).contains(location)) {
					return -1;
				} else {
					return index;
				}
			}
		};
		list1.setOpaque(false);
		list1.setBackground(UIUtils.Color_BACK);
		list1.setForeground(Color.green);
		list1.setFont(UIUtils.TEXT_FONT1);
		list1.setSelectionForeground(Color.green);
		list1.setSelectionBackground(UIUtils.Color_BACK);
		
		list1.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
            	list1.setCellRenderer(new RendererTools(list1.locationToIndex( e.getPoint()), new Color(135,135,135,100)));
            }
        });
		
		
		
		list1.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				JList list = (JList) e.getSource();
				if (list.locationToIndex(e.getPoint()) == -1 && !e.isShiftDown() && !isMenuShortcutKeyDown(e)) {
					list.clearSelection();
				}
				FormsManagement.HideForm(27);
				if (list.getSelectedIndex() == -1) {
					return;
				} else {
					for (int i = 0 ; i <= list1.getMaxSelectionIndex() ; i++) {
						list1.setCellRenderer(new RendererTools(i, new Color(0,0,0,0)));
					}
				}
				if (!npcsStrings[list.getSelectedIndex()].equals("我什么都不做")) {
					MapAction.npcmenuAction.get("菜单").menuControl(npcsStrings[list.getSelectedIndex()]);
				}
			}
			private boolean isMenuShortcutKeyDown(InputEvent event) {
				return (event.getModifiers() & Toolkit.getDefaultToolkit()
						.getMenuShortcutKeyMask()) != 0;
			}
		});
		this.setLayout(new BorderLayout());
		this.add(testMes, BorderLayout.NORTH);
		JTextArea testMes1 = new JTextArea();
		testMes1.setBounds(10, 10, 20, 100);
		testMes1.setOpaque(false);
		testMes1.setMargin(new Insets(0, 10, 0, 0));
		this.add(testMes1, BorderLayout.WEST);
		JTextArea testMes2 = new JTextArea();
		testMes2.setBounds(10, 10, 20, 100);
		testMes2.setOpaque(false);
		testMes2.setMargin(new Insets(0, 10, 0, 0));
		this.add(testMes2, BorderLayout.EAST);
		this.add(list1, BorderLayout.CENTER);
	}

	public static ImageIcon icon;
	/** 字段名:headImg NPC头像<br> */
	private ImageIcon headImg;
	/** 字段名:headHeight 头像图片高度<br> */
	private int headHeight = 0;

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		// 画出背景图(npc聊天背景)
		if (icon == null)
			icon = new ImageIcon("inkImg/background/S117.png");
		if (headImg != null) {
			g.drawImage(headImg.getImage(), 2, 1, headImg.getIconWidth(),headImg.getIconHeight(), this);
		}
		g.drawImage(icon.getImage(), 0, headHeight, 600, 200, this);		
	}

	/** 打开传送器的对话界面 */
	public void FlightMsg(Goodstable good) {
		String[] vs = good.getValue().split("\\|");
		String[] path = vs[0].split("=")[1].split(",");
		String wz = path[1] + "(" + path[2] + "," + path[3] + ")";
		testMes.setText("你真的要去" + wz + "吗？");
		this.good = good;
		Fvalue = new String[] { wz };
		FormsManagement.HideForm(27);
		npcfunction.clear();
		npcfunction.add("快送我去");
		npcfunction.add("重新做路标");
		npcfunction.add("我什么都不想做");
		npcsStrings = new String[npcfunction.size()];
		for (int i = 0; i < npcsStrings.length; i++) {
			npcsStrings[i] = npcfunction.get(i);
		}
		list1.setListData(npcsStrings);
		changeImage(null);
	}

	/** 打开多坐标传送器 */
	public void FlightMsgS(Goodstable good) {
		FormsManagement.HideForm(27);
		this.good = good;
		testMes.setText("记录多个坐标的飞行棋");
		// 传送=1209,长安杂货店,466,378|可用次数=99
		npcfunction.clear();
		String[] vs = good.getValue().split("\\|");
		for (int i = 0; i < vs.length; i++) {
			if (vs[i].startsWith("传送")) {
				vs[i] = vs[i].split("=")[1];
				String[] path = vs[i].split(",");
				npcfunction.add(path[1] + "(" + path[2] + "," + path[3] + ")");
			} else {
				vs[i] = null;
			}
		}
		Fvalue = vs;
		if (vs.length < 6) {
			npcfunction.add("新增坐标");
		}
		showList(null);
	}

	/** 检测是否点到飞行棋的坐标 */
	public boolean FlightMsgSD(String value) {
		if (good == null || Fvalue == null) {
			return false;
		}
		for (int i = 0; i < Fvalue.length - 1; i++) {
			if (Fvalue[i] != null) {
				String[] path = Fvalue[i].split(",");
				String wz = path[1] + "(" + path[2] + "," + path[3] + ")";
				if (value.equals(wz)) {
					Fvalue = new String[] { wz };
					FormsManagement.HideForm(27);
					testMes.setText("你真的要去" + value + "吗？");
					npcfunction.clear();
					npcfunction.add("快送我去");
					npcfunction.add("删除路标");
					npcfunction.add("重新做路标");
					showList(null);
					return true;
				}
			}
		}
		return false;
	}

	/** 根据不同师傅显示技能列表 */
	public void showskill(int npctype) {
		npcfunction.clear();
		switch (npctype) {
		case 19:
			npcfunction.add("雷霆霹雳");
			npcfunction.add("日照光华");
			npcfunction.add("雷神怒击");
			npcfunction.add("电闪雷鸣");
			npcfunction.add("天诛地灭");
			break;
		case 20:
			npcfunction.add("地狱烈火");
			npcfunction.add("天雷怒火");
			npcfunction.add("三味真火");
			npcfunction.add("烈火骄阳");
			npcfunction.add("九阴纯火");
			break;
		case 21:
			npcfunction.add("飞砂走石");
			npcfunction.add("乘风破浪");
			npcfunction.add("太乙生风");
			npcfunction.add("风雷涌动");
			npcfunction.add("袖里乾坤");
			break;
		case 22:
			npcfunction.add("龙卷雨击");
			npcfunction.add("龙腾水溅");
			npcfunction.add("龙啸九天");
			npcfunction.add("蛟龙出海");
			npcfunction.add("九龙冰封");
			break;
		case 23:
			npcfunction.add("作茧自缚");
			npcfunction.add("金蛇缠丝");
			npcfunction.add("天罗地网");
			npcfunction.add("作壁上观");
			npcfunction.add("四面楚歌");
			break;
		case 24:
			npcfunction.add("催眠咒");
			npcfunction.add("瞌睡咒");
			npcfunction.add("离魂咒");
			npcfunction.add("迷魂醉");
			npcfunction.add("百日眠");
			break;
		case 25:
			npcfunction.add("蛇蝎美人");
			npcfunction.add("追魂迷香");
			npcfunction.add("断肠烈散");
			npcfunction.add("鹤顶红粉");
			npcfunction.add("万毒攻心");
			break;
		case 26:
			npcfunction.add("反间之计");
			npcfunction.add("情真意切");
			npcfunction.add("谗言相加");
			npcfunction.add("借刀杀人");
			npcfunction.add("失心狂乱");
			break;
		case 27:
			npcfunction.add("夺命勾魂");
			npcfunction.add("追神摄魄");
			npcfunction.add("魔音摄心");
			npcfunction.add("销魂蚀骨");
			npcfunction.add("阎罗追命");
			break;
		case 28:
			npcfunction.add("妖之魔力");
			npcfunction.add("力神复苏");
			npcfunction.add("狮王之怒");
			npcfunction.add("兽王神力");
			npcfunction.add("魔神附身");
			break;
		case 29:
			npcfunction.add("红袖添香");
			npcfunction.add("莲步轻舞");
			npcfunction.add("楚楚可怜");
			npcfunction.add("魔神护体");
			npcfunction.add("含情脉脉");
			break;
		case 30:
			npcfunction.add("魔之飞步");
			npcfunction.add("急速之魔");
			npcfunction.add("魔神飞舞");
			npcfunction.add("天外飞魔");
			npcfunction.add("乾坤借速");
			break;
		case 72:
			npcfunction.add("幽冥鬼火");
			npcfunction.add("火影迷踪");
			npcfunction.add("冥烟销骨");
			npcfunction.add("落日熔金");
			npcfunction.add("血海深仇");
			break;
		case 73:
			npcfunction.add("吸血水蛭");
			npcfunction.add("六翅毒蝉");
			npcfunction.add("啮骨抽髓");
			npcfunction.add("血煞之蛊");
			npcfunction.add("吸星大法");
			break;
		case 74:
			npcfunction.add("麻沸散");
			npcfunction.add("鬼失惊");
			npcfunction.add("乱魂钉");
			npcfunction.add("失心疯");
			npcfunction.add("孟婆汤");
			break;
		case 75:
			npcfunction.add("幽怜魅影");
			npcfunction.add("醉生梦死");
			npcfunction.add("一曲销魂");
			npcfunction.add("秦丝冰雾");
			npcfunction.add("倩女幽魂");
			break;
		default:
			break;
		}
		npcfunction.add("我什么都不想做");
		npcsStrings = new String[npcfunction.size()];
		for (int i = 0; i < npcsStrings.length; i++) {
			npcsStrings[i] = npcfunction.get(i);
		}
		list1.setListData(npcsStrings);
	    FormsManagement.showForm(27);
	}

	public JTextArea getTestMes() {
		return testMes;
	}

	public void setTestMes(JTextArea testMes) {
		this.testMes = testMes;
	}

	public List<Door> getDoors() {
		return doors;
	}

	public void setDoors(List<Door> doors) {
		doors = null;
		this.doors = doors;
	}

	/**
	 * 
	 * @time 2019年12月27日 上午11:19:33<br>
	 * @param skin
	 */
	public void changeImage(String skin) {
		FormsManagement.showForm(27);
		headImg = null;
		headHeight = 0;
		if (skin != null) {
			HeadImgBean npcHeadImg = CutButtonImage.getNPCHeadImg(skin);
			if (npcHeadImg!=null) {
				headImg = npcHeadImg.getHeadImg();
				headHeight = headImg.getIconHeight();
			}
		}
		testMes.setMargin(new Insets(13 + headHeight, 10, 18, 10));
		NPCJfram.getNpcJfram().setBounds(150,(ScrenceUntil.Screen_y-(headHeight + 200))/3,600,headHeight + 200);

	}
	/** 弹出npc对话 */
	public void npc(NpcMenuBean npcMenu,int type) {
		removedizi();
		npctype = type+"";
		FormsManagement.HideForm(27);
		npcfunction.clear();
		if (npcMenu != null) {
			if (npcMenu.getSureBean() != null) {
				if (npcMenu.getSureBean().getConditions() != null) {// 目前只有法术有判断
					String[] vs = npcMenu.getSureBean().getConditions().split("-");
					for (int i = 0; i < vs.length; i++) {
						if (vs[i].equals(ImageMixDeal.userimg.getRoleShow().getSpecies_id().toString())) {
							Iterator<String> iter = npcMenu.getSureBean().getMenuAndMethod().keySet().iterator();
							while (iter.hasNext()) {
								String key = iter.next();
								npcfunction.add(key);
							}
						}
					}
				}
			}
			Iterator<String> iter = npcMenu.getInittitle().keySet().iterator();
			while (iter.hasNext()) {
				String key = iter.next();
				npcfunction.add(key);
			}
		}
		testMes.setText("");
		showList(null);
	}
	/** 真弹出npc对话 */
	public void npc(NpcMenuBean npcMenu, NpcInfoBean npcInfoBean) {
		removedizi();
		npctype = npcInfoBean.getNpctable().getNpctype();
		this.npcInfoBean = npcInfoBean;
		FormsManagement.HideForm(27);
		if (npctype.equals("101")) {GetOut();return;}
		if (npctype.equals("102")) {ZiShou();return;}
		npcfunction.clear();
		if (npcMenu != null) {
			if (npcMenu.getSureBean() != null) {
				if (npcMenu.getSureBean().getConditions() != null) {
					// 目前只有法术有判断
					String[] vs = npcMenu.getSureBean().getConditions()
							.split("-");
					for (int i = 0; i < vs.length; i++) {
						if (vs[i].equals(ImageMixDeal.userimg.getRoleShow()
								.getSpecies_id().toString())) {
							Iterator<String> iter = npcMenu.getSureBean()
									.getMenuAndMethod().keySet().iterator();
							while (iter.hasNext()) {
								String key = iter.next();
								npcfunction.add(key);
							}
						}
					}
				}
			}
			Iterator<String> iter = npcMenu.getInittitle().keySet().iterator();
			while (iter.hasNext()) {
				String key = iter.next();
				npcfunction.add(key);
			}
		}
		if (npcInfoBean.getDoors() != null) {
			for (int i = 0; i < npcInfoBean.getDoors().size(); i++) {
				if (npcInfoBean.getDoors().get(i) != null
						&& npcInfoBean.getDoors().get(i).getDoorkey() != null) {
					npcfunction.add(npcInfoBean.getDoors().get(i).getDoorkey());
				}
			}
		}
		
		String npcway = npcInfoBean.getNpctable().getNpcway();
		if (!npctype.equals("2") && npcway != null && !npcway.equals("")) {
			String[] v = npcway.split(" ");
			for (int i = 0; i < v.length; i++) {
				List<String> tasks = SplitStringTool.splitString(v[i]);
				String task = TaskMixDeal.taskoption(tasks.get(0));
				if (task != null) {
					//剧情任务做过了就不显示
					TaskData taskData=UserMessUntil.getTaskData(Integer.parseInt(tasks.get(0)));
					if(isAddFunction(task,taskData)){
						npcfunction.add(task);
					}
				}
			}
		}
		TaskProgress taskdata=TaskMixDeal.KillNpc(Integer.parseInt(npcInfoBean.getNpctable().getNpcid()));
		TaskData data=taskdata!=null?taskdata.getTask().getTaskData():null;
		if (data!=null) {
			npcfunction.add("我是来击杀你的");
			for (int i = 1; i <=data.getNd(); i++) {
				if (i==1) {npcfunction.add("我是来击杀你的(困难难度)");}
				else if (i==2) {npcfunction.add("我是来击杀你的(卓越难度)");}
				else if (i==3) {npcfunction.add("我是来击杀你的(地狱难度)");}
				else if (i==4) {npcfunction.add("我是来击杀你的(天堂难度)");}
			}
		}
//		for (int i = 0; i < npcfunction.size(); i++) {
//			if (npcfunction.get(i).equals("我什么都不做")) {
//				npcfunction.remove(i);
//				npcfunction.add("我什么都不做");
//				break;
//			}
//		}
		if (npcInfoBean.getTalks() != null && npcInfoBean.getTalks().size() != 0) {
			Talk talk = npcInfoBean.getTalks().get(Util.random.nextInt(npcInfoBean.getTalks().size()));
			if (talk != null) {
				testMes.setText(talk.getTalktext() +  (npctype.equals("801") ? "   （本日已完成 " + TaskRoleData.SumReceive(801, 2) + "/"+UserMessUntil.getTaskSet(Integer.parseInt(npctype)).getSumlimit()+"）" : ""));
				// 判断元旦孵蛋任务，添加孵化值
				if (npcInfoBean.getNpctable().getNpcid().equals("400102")) {
					// 向服务器要孵化值
					SendMessageUntil.toServer(Agreement.getAgreement().HatchvalueAgreement(""));
				}
			} else {
				testMes.setText("");
			}
		} else {
			testMes.setText("");
		}
		showList(npcInfoBean.getNpctable().getSkin());
	}

	private boolean isAddFunction(String task,TaskData taskData) {
		if(taskData.getTaskSetID()==1321) {
			Integer titlePlot = RoleData.getRoleData().getLoginResult().getTitlePlot();
			if ((titlePlot.compareTo(0) == 0 && task.contains("一称")) ||
					(titlePlot.compareTo(1) == 0 && task.contains("二称")) ||
					(titlePlot.compareTo(2) == 0 && task.contains("三称")) ||
					(titlePlot.compareTo(3) == 0 && task.contains("四称")) ||
					(titlePlot.compareTo(4) == 0 && task.contains("五称")) ||
					(titlePlot.compareTo(5) == 0 && task.contains("六称")) ||
					(titlePlot.compareTo(6) == 0 && task.contains("七称")) ||
					(titlePlot.compareTo(7) == 0 && task.contains("八称")) ||
					(titlePlot.compareTo(8) == 0 && task.contains("九称")) ||
					(titlePlot.compareTo(9) == 0 && task.contains("十称"))
			) {
				return true;
			}else{
				return false;
			}
		}
		return true;
	}

	// 弹出npc对话
	public void npc(NPCDialog npcDialog) {
		removedizi();

		testMes.setLineWrap(true); 
		testMes.setText(npcDialog.getMsg());
		if (npcDialog.getType() != null) {
			if (npcDialog.getType().startsWith("N")) {
				npctype = npcDialog.getType().substring(1);
			} else if (npcDialog.getType().startsWith("M")) {
				int I = Integer.parseInt(npcDialog.getType().substring(1));
				List<ManimgAttribute> mapMonsterlist = ImageMixDeal.mapMonsterlist;
				if (mapMonsterlist == null) {
					return;
				}
				for (int i = mapMonsterlist.size() - 1; i >= 0; i--) {
					MapMonsterBean bean = mapMonsterlist.get(i)
							.getMapMonsterBean();
					if (bean.getI() == I) {
						mapMonsterBean = bean;
						break;
					}
				}
				if (mapMonsterBean == null) {
					return;
				}
			}
		}
		if (npcDialog.getFunctions() != null) {
			npcsStrings = new String[npcDialog.getFunctions().size()];
			for (int i = 0; i < npcsStrings.length; i++) {
				npcsStrings[i] = npcDialog.getFunctions().get(i);
			}
			list1.setListData(npcsStrings);
		} else {
			npcsStrings = new String[1];
			npcsStrings[0] = "我什么都不做";
			list1.setListData(npcsStrings);
		}
		
		if (npctype != null && StringUtil.isNullOrEmpty(npcDialog.getMsg())) {
			for(ManimgAttribute attr : ImageMixDeal.npcimglist) {
				if(attr.getNpc().getNpctable().getNpctype().equals(npctype)) {
					if (attr.getNpc().getTalks() != null && attr.getNpc().getTalks().size() != 0) {
						Talk talk = attr.getNpc().getTalks().get(Util.random.nextInt(attr.getNpc().getTalks().size()));
						if (talk != null) {
							testMes.setText(talk.getTalktext());
						}
					}
					changeImage(attr.getNpc().getNpctable().getSkin());
					return;
				}
			}
		}
		changeImage(null);
	}

	/**
	 * 清空静态地址
	 */
	public void removedizi() {
		mapMonsterBean = null;// 野怪数据
		taskMonster = null;// 任务怪数据
		npcInfoBean = null;
		good = null;
		Fvalue = null;
		pettype = null;
		npctype = null;
	}

	/** 任务结束弹出对话 */
	public void taskend(String text) {
		removedizi();
//		FormsManagement.HideForm(27);
		if (text == null || text.equals(""))
			return;
		npcsStrings = new String[0];
		list1.setListData(npcsStrings);
		testMes.setText(text);
		changeImage(null);
	}
	
	/**
	 * 点击野怪弹出的对话框（未领取任务）
	 * 
	 * @return
	 */
	public void yeguai2(MapMonsterBean monsterBean) {
		removedizi();
		mapMonsterBean = monsterBean;
		FormsManagement.HideForm(27);
		npcfunction.clear();
		npcsStrings = new String[] {"你等着，我这就去领"};
		list1.setListData(npcsStrings);
		testMes.setText("任务都没领也想来挑战我？");
		changeImage(monsterBean.getRobotskin());
	}

	/**
	 * 点击野怪弹出的对话框
	 * 
	 * @return
	 */
	public void yeguai(MapMonsterBean monsterBean) {
		removedizi();
		mapMonsterBean = monsterBean;
		FormsManagement.HideForm(27);

		npcfunction.clear();
		int robotType = monsterBean.getRobottype();
		if (robotType == 2) {
			npcfunction.add("我想买点东西");
		} else if ((robotType == 4 || robotType == 132)
				&& monsterBean.getFollow() != null) {
			npcfunction.add("我是来劫道的");
		} else {
			npcfunction.add("满地宝物先抢一个在说");
		}
		npcfunction.add("我什么都不想做");
		npcsStrings = new String[npcfunction.size()];
		for (int i = 0; i < npcsStrings.length; i++) {
			npcsStrings[i] = npcfunction.get(i);
		}
		list1.setListData(npcsStrings);
		testMes.setText("想要我身上的宝物吗? 想要就来抢啊!");
		changeImage(monsterBean.getRobotskin());
	}

	/** 点击任务怪弹出的对话框 */
	public void task(TaskProgress taskdata) {
		FormsManagement.HideForm(27);
		removedizi();
		
		taskMonster=taskdata;
		npcfunction.clear();
		
		npcfunction.add("我是来击杀你的");
		TaskData data=taskdata.getTask().getTaskData();
		if (data!=null) {
			for (int i = 1; i <=data.getNd(); i++) {
				if (i==1) {npcfunction.add("我是来击杀你的(困难难度)");}
				else if (i==2) {npcfunction.add("我是来击杀你的(卓越难度)");}
				else if (i==3) {npcfunction.add("我是来击杀你的(地狱难度)");}
				else if (i==4) {npcfunction.add("我是来击杀你的(天堂难度)");}
			}
		}
		npcfunction.add("我什么都不想做");
		npcsStrings = new String[npcfunction.size()];
		for (int i = 0; i < npcsStrings.length; i++) {
			npcsStrings[i] = npcfunction.get(i);
		}
		list1.setListData(npcsStrings);
		testMes.setText("这里风景还不差");
		changeImage(null);
	}

	/** 召唤兽第二次飞升选择是否改变皮肤弹出的对话框 */
	public void whetherChange(BigDecimal petId) {
		removedizi();
		pettype = petId.toString();
		FormsManagement.HideForm(27);
		npcfunction.clear();
		npcfunction.add("是");
		npcfunction.add("否");
		npcsStrings = new String[npcfunction.size()];
		for (int i = 0; i < npcsStrings.length; i++) {
			npcsStrings[i] = npcfunction.get(i);
		}
		list1.setListData(npcsStrings);
		testMes.setText("是否变化该召唤兽的造型");
		changeImage(null);
	}

	/** 召唤兽第三次飞升弹出的对话框 */
	public void selectValue(BigDecimal petId, int value) {
		removedizi();
		pettype = petId + "|" + value;
		FormsManagement.HideForm(27);
		npcfunction.clear();
		npcfunction.add("HP");
		npcfunction.add("MP");
		npcfunction.add("AP");
		npcfunction.add("SP");
		npcsStrings = new String[npcfunction.size()];
		for (int i = 0; i < npcsStrings.length; i++) {
			npcsStrings[i] = npcfunction.get(i);
		}
		list1.setListData(npcsStrings);
		testMes.setText("请选择下面其中一项增加" + value + "点的基础值");
		changeImage(null);
	}

	/** 强制离婚 */
	public void compulsoryDivorce() {
		FormsManagement.HideForm(27);
		npcfunction.clear();
		npcfunction.add("确定");
		npcfunction.add("我再考虑考虑");
		npcsStrings = new String[npcfunction.size()];
		for (int i = 0; i < npcsStrings.length; i++) {
			npcsStrings[i] = npcfunction.get(i);
		}
		list1.setListData(npcsStrings);
		testMes.setText("您的对象没有一起过来，您确定要单方面强制离婚（离婚费用：5000W两）。 ");
		changeImage(null);
	}

	/** 选择打开吉祥如意蛋的方式 */
	public void openJxryd() {
		FormsManagement.HideForm(27);
		npcfunction.clear();
		npcfunction.add("直接打开");
		npcfunction.add("祈福（500W金币）");
		npcsStrings = new String[npcfunction.size()];
		for (int i = 0; i < npcsStrings.length; i++) {
			npcsStrings[i] = npcfunction.get(i);
		}
		list1.setListData(npcsStrings);
		testMes.setText("选择打开吉祥如意蛋的方式（祈福奖励更丰富）");
		changeImage(null);
	}

	/**处理不同出狱的npc弹窗*/
	public void GetOut() {
		PKSys pkSys = PKSys.getPkSys();
		if (pkSys.getPk2() == 0) {
			testMes.setText("一个良民瞎点啥,在闹请你进去");
			npcsStrings = new String[] {"我要回长安"};
		} else {
			if (pkSys.getPk1() != 0) {
				StringBuffer buffer = new StringBuffer();
				buffer.append(ImageMixDeal.userimg.getRoleShow().getRolename());
				buffer.append(",你还有");
				buffer.append(pkSys.getPk1());
				buffer.append("点PK标志未清除");
				testMes.setText(buffer.toString());
				npcsStrings = new String[] { "我什么都不做" };
			} else if (pkSys.getPk2() == 1) {
				testMes.setText("今天又收到红色炸弹了。哎日子难过啊");
				npcsStrings = new String[] {"这是8888W,小小意识","别愁,我去帮你筹点钱","哦?大爷是来办理出狱手续" };
			} else {
				testMes.setText("今天天气真好,是出狱的好日子");
				npcsStrings = new String[] { "我是来办理出狱手续" };
			}
		}
		list1.setListData(npcsStrings);
		changeImage(null);
	}

	// 自首
	public void ZiShou() {
		PKSys pkSys = PKSys.getPkSys();
		if (pkSys.getPk1() == 0) {
			testMes.setText("一个良民瞎点啥,在闹请你进去");
			npcsStrings = new String[] {"我想去死牢探监","我想去地牢探监","我想去天牢探监"};
		} else {
			StringBuffer buffer = new StringBuffer();
			buffer.append(ImageMixDeal.userimg.getRoleShow().getRolename());
			buffer.append(",你还有");
			buffer.append(pkSys.getPk1());
			buffer.append("点PK标志自首可以减轻罪行");
			testMes.setText(buffer.toString());
			npcsStrings = new String[] { "我是来自首的", "我什么都不做" };
		}
		list1.setListData(npcsStrings);
		changeImage(null);
	}

	/** 显示召唤兽饰品列表 */
	public void showCJS(Goodstable goodstable) {
		NPCJfram.getNpcJfram().getNpcjpanel().setNpcInfoBean(null);//npc操作距离
		good = goodstable;
		testMes.setText("将彩晶石装换为对应的召唤兽饰品");
		npcfunction.clear();
		npcfunction.add("龙马饰品");
		npcfunction.add("白龙帝饰品");
		npcfunction.add("瀚威猫将的大刀");
		npcfunction.add("棕小仙饰品");
		npcfunction.add("罗刹鬼姬饰品");
		npcfunction.add("冥雷饰品");
		npcfunction.add("西域响马饰品");
		npcfunction.add("金不换饰品");
		npcfunction.add("松鼠饰品");
		npcfunction.add("拨浪鼓饰品");
		npcfunction.add("哥俩好饰品");
		npcfunction.add("孔雀明王饰品");
		npcfunction.add("赭炎饰品");
		npcfunction.add("画皮娘子饰品");
		npcfunction.add("冥灵妃子饰品");
		npcfunction.add("黄金兽饰品");
		npcfunction.add("剑精灵饰品");
		npcfunction.add("泥石怪饰品");
		npcfunction.add("冰雪魔饰品");
		npcfunction.add("蝴蝶仙子饰品");
		npcfunction.add("凤凰饰品");
		npcfunction.add("冲冲虫饰品");
		npcfunction.add("猪怪饰品");
		npcfunction.add("符咒女娲饰品");
		npcfunction.add("精卫饰品");
		npcfunction.add("猴精饰品");
		npcfunction.add("天龙女饰品");
		npcfunction.add("吉祥果饰品");
		npcfunction.add("狮虎兽饰品");
		npcfunction.add("妙音鸾女饰品");
		npcfunction.add("碧水精魄饰品");
		npcfunction.add("俏娘子饰品");
		npcfunction.add("木甲人饰品");
		showList(null);
	}

	/** 万能化形丹 */
	public void showWNHX(Goodstable goodstable) {
		NPCJfram.getNpcJfram().getNpcjpanel().setNpcInfoBean(null);//npc操作距离
		good = goodstable;
		testMes.setText("选择自己喜欢的外形");
		npcfunction.clear();
		String value = goodstable.getValue();
		String[] split = value.split("\\|");
		for(String name:split){
			npcfunction.add(name.split("=")[0]+"化形");
		}
		showList(null);
	}
	/** 展示星卡补充信息 */
	public void showStarCardSupplement(Goodstable goodstable) {
		String warPower = goodstable.getValue().split("\\|")[2].split("=")[1];
		npcfunction.clear();
		testMes.setText("该星卡当前战力为:" + warPower + ",可以选择以下两种补充战力");
		npcfunction.add("星芒恢复(10点=100点战力)");
		npcfunction.add("金币恢复(100万=100点战力)");
		showList(null);
	}
	/** 显示对话列表 */
	public void showList(String skin) {
		ys = 0;
		if (npcfunction.size() <= 7) {
			npcsStrings = new String[npcfunction.size()];
			for (int i = 0; i < npcfunction.size(); i++) {
				npcsStrings[i] = npcfunction.get(i);
			}
			list1.setListData(npcsStrings);
			changeImage(skin);
		} else {
			changeImage(skin);
			FY(0);
		}
	}

	/** 上一页 -1|下一页 1 */
	public void FY(int value) {
		ys += value;
		int max = (npcfunction.size() - 1) / 5;
		if (ys > max) {
			ys = max;
		} else if (ys < 0) {
			ys = 0;
		}
		int Smin = ys * 5;
		int Smax = (ys + 1) * 5;
		if (Smax > npcfunction.size()) {
			Smax = npcfunction.size();
		}
		int size = Smax - Smin;
		size++;
		if (ys != 0 && ys != max) {
			size++;
		}
		npcsStrings = new String[size];
		if (ys != 0) {
			npcsStrings[0] = "上一页";
		}
		for (int i = Smin; i < Smax; i++) {
			int p = i % 5;
			if (ys != 0) {
				p++;
			}
			npcsStrings[p] = npcfunction.get(i);
		}
		if (ys != max) {
			npcsStrings[npcsStrings.length - 1] = "下一页";
		}
		list1.setListData(npcsStrings);
		changeImage(null);
	}

	public String[] getNpcsStrings() {
		return npcsStrings;
	}

	public void setNpcsStrings(String[] npcsStrings) {
		this.npcsStrings = npcsStrings;
	}

	public List<String> getNpcfunction() {
		return npcfunction;
	}

	public void setNpcfunction(List<String> npcfunction) {
		this.npcfunction = npcfunction;
	}

	public JList<String> getList1() {
		return list1;
	}

	public void setList1(JList<String> list1) {
		this.list1 = list1;
	}

	public int getYs() {
		return ys;
	}

	public void setYs(int ys) {
		this.ys = ys;
	}

	public String getNpctype() {
		return npctype;
	}

	public void setNpctype(String npctype) {
		this.npctype = npctype;
	}

	public String getPettype() {
		return pettype;
	}

	public void setPettype(String pettype) {
		this.pettype = pettype;
	}

	public MapMonsterBean getMapMonsterBean() {
		return mapMonsterBean;
	}

	public void setMapMonsterBean(MapMonsterBean mapMonsterBean) {
		this.mapMonsterBean = mapMonsterBean;
	}

	public TaskProgress getTaskMonster() {
		return taskMonster;
	}

	public void setTaskMonster(TaskProgress taskMonster) {
		this.taskMonster = taskMonster;
	}

	public Npctable getNpctable() {
		return npctable;
	}

	public void setNpctable(Npctable npctable) {
		this.npctable = npctable;
	}

	public Goodstable getGood() {
		return good;
	}

	public void setGood(Goodstable good) {
		this.good = good;
	}

	public String[] getFvalue() {
		return Fvalue;
	}

	public void setFvalue(String[] fvalue) {
		Fvalue = fvalue;
	}

	public NpcInfoBean getNpcInfoBean() {
		return npcInfoBean;
	}

	public void setNpcInfoBean(NpcInfoBean npcInfoBean) {
		this.npcInfoBean = npcInfoBean;
	}

	public ImageIcon getIcon() {
		return icon;
	}

	public void setIcon(ImageIcon icon) {
		NPCJpanel.icon = icon;
	}

}
