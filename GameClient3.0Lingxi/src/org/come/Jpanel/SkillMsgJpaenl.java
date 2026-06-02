package org.come.Jpanel;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.event.InputEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;

import org.come.Frame.MsgJframe;
import org.come.Frame.SkillMsgJframe;
import org.come.Frame.ZhuFrame;
import org.come.bean.ImgZoom;
import org.come.bean.LoginResult;
import org.come.bean.Skill;
import org.come.entity.RoleSummoning;
import org.come.gltools.RendererTools;
import org.come.until.AnalysisString;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;
import org.come.until.MessagrFlagUntil;
import org.come.until.ScrenceUntil;
import org.come.until.UserMessUntil;

import com.gl.util.Xy2Util;
import com.tool.imagemonitor.FightingMonitor;
import com.tool.role.RoleData;
import com.tool.role.SkillUtil;
import com.tool.tcpimg.UIUtils;

import come.tool.Fighting.TypeState;

public class SkillMsgJpaenl extends JPanel {
	public class SkillMsg extends JList<String> {
		public String[] vs = new String[] { "测", "试" };
		public List<Image> imgs = new ArrayList<>();
		public List<TypeState> typeStates = new ArrayList<>();// 放置法术状态
		public DefaultListModel<String> skillModel;// 放置法术列表对象
		public SkillMsg SkillMsg;

		public SkillMsg() {
			// TODO Auto-generated constructor stub
			this.SkillMsg = this;
			this.skillModel = new DefaultListModel<String>();
			this.setSelectionBackground(new Color(33, 42, 52));
			this.setSelectionForeground(Color.WHITE);
			this.setOpaque(false);
			this.setForeground(Color.white);
			this.setBackground(new Color(0, 0, 0, 0));
			this.setModel(skillModel);
			this.setFont(UIUtils.TEXT_MSG);
			
			this.addMouseMotionListener(new MouseMotionListener() {
				@Override
				public void mouseMoved(MouseEvent e) {
					if (e.getY() / 20 < SkillMsg.getModel().getSize()) {
						SkillMsg.setSelectedIndex((e.getY() - 1) / 20);

						Skill skill = UserMessUntil.getskill1(skillModel.get((e.getY() - 1) / 20));
						if (skill == null) {
							return;
						}
						
						int lvl = RoleData.getRoleData().getLoginResult().getGrade();
						int lvltrue = AnalysisString.lvltrue(lvl);
						int grade = AnalysisString.lvlint(lvl);
						
						MsgJframe.getJframe().getJapnel().SM(skill, Xy2Util.getProficiency(lvltrue), grade);

					} else {
						SkillMsg.clearSelection();
						FormsManagement.HideForm(46);
					}
				}

				@Override
				public void mouseDragged(MouseEvent e) {
					// TODO Auto-generated method stub

				}
			});
			this.addMouseListener(new MouseAdapter() {
				  
				@Override
				public void mouseExited(MouseEvent e) {
					FormsManagement.HideForm(46);
				}
				
				
				@Override
				public void mousePressed(MouseEvent e) {
					JList list = (JList) e.getSource();
					if (list.locationToIndex(e.getPoint()) == -1 && !e.isShiftDown() && !isMenuShortcutKeyDown(e)) {
						list.clearSelection();
					}
					FormsManagement.HideForm(46);
					FormsManagement.HideForm(34);
					if (list.getSelectedIndex() == -1) {
						return;
					}
					if (e.getButton() == MouseEvent.BUTTON1) {
						try {
							int tmp = 0;
							int[] index = SkillMsg.getSelectedIndices();
							// index值，这些index值由一个int array返回.
							for (int i = 0; i < index.length; i++) {
								tmp = index[i];
							}
							if (!skillModel.get(tmp).equals("")) {
								FightingMonitor.mousesname = skillModel.get(tmp);
								FightingMonitor.mousestate = 1;
								MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE8);
								ZhuFrame.getZhuJpanel().HideBeastBtn();
							}
						} catch (Exception e2) {
							// TODO: handle exception
						}
					}
				}

				private boolean isMenuShortcutKeyDown(InputEvent event) {
					return (event.getModifiers() & Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()) != 0;
				}
			});
			this.setCellRenderer(new DefaultListCellRenderer() {
				@Override
				public Component getListCellRendererComponent(JList<?> list, Object value, int index,
						boolean isSelected, boolean cellHasFocus) {
					super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
					if (typeStates != null) {
						for (int i = 0, len = typeStates.size(); i < len; i++) {
							if (typeStates.get(i).getState() == 2 && i == index) {
								setForeground(Color.red);
							}
						}
					}
					return this;
				}
			});
		}

		@Override
		public int locationToIndex(Point location) {
			int index = super.locationToIndex(location);
			if (index != -1 && !getCellBounds(index, index).contains(location)) {
				return -1;
			} else {
				return index;
			}
		}

		public void addskill(TypeState typeState) {
			typeStates.add(typeState);
			skillModel.addElement(typeState.getType());
		}
	}
	// 鬼族的：冥 蛊 忘 魅 人族的：冰 睡 混 毒 仙：风 雷 水 火 魔族：慑 牛 速 盘
	// 师 师 师
	//
	//
	//
	// 法 天 其
	// 门 赋 他

	// 召 其
	// 唤 他
	// 兽
	private SkillMsg[] skillMsgs = new SkillMsg[6];
	
	// 当前法力值
	private JLabel mp;
//战斗技能面板大小设置313611232
	public SkillMsgJpaenl() {
		// TODO Auto-generated constructor stub
		this.setPreferredSize(new Dimension(420, 350));
		this.setLayout(null);
		this.setBackground(Color.BLACK);
		this.setBackground(new Color(0, 0, 0, 0));
		this.mp = new JLabel();
		this.add(mp);
		for (int i = 0; i < skillMsgs.length; i++) {
			skillMsgs[i] = new SkillMsg();
			int w = i % 3;
			int h = i / 3;
			skillMsgs[i].setBounds(55 + 140 * w, 30 + 170 * h, 75, 170);
			this.add(skillMsgs[i]);
		}
	}

	// 初始化界面
	public void showSkill(List<TypeState> list, int type) {
		this.type = type;
		for (int i = 0; i < skillMsgs.length; i++) {
			SkillMsg skillMsg = skillMsgs[i];
			skillMsg.skillModel.clear();
			skillMsg.imgs.clear();
			skillMsg.typeStates.clear();
		}
		if (type == 1) {
			// 画出当前法力值
			LoginResult loginResult = RoleData.getRoleData().getLoginResult();
			this.mp.setForeground(UIUtils.COLOR_PERSONAL);
			this.mp.setBackground(new Color(0, 0, 0, 0));
			this.mp.setBounds(55, 0, 150, 30);
			this.mp.setFont(UIUtils.TEXT_MSG);
			this.mp.setText("当前法力值：" + loginResult.getMp());
			
			
			List<String> list2 = new ArrayList<>();
			for (int i = 0; i < list.size(); i++) {
				if (list.get(i).getState() != 0) {
					continue;
				}
				String skilltype = SkillUtil.getSkillDoor(list.get(i).getType());
				int p = 5;
				if (skilltype != null) {
					boolean l = true;
					for (int j = list2.size() - 1; j >= 0; j--) {
						if (list2.get(j).equals(skilltype)) {
							p = j;
							l = false;
							break;
						}
					}
					if (l && list2.size() <= 3) {
						list2.add(skilltype);
						p = list2.size() - 1;
					}
				}
				boolean is = SkillUtil.isFm((list.get(i)).getType());
				if (is) {
					p = 3;
				}
				skillMsgs[p].addskill(list.get(i));
			}
			for (int i = 0; i < 3; i++) {
				if (i < list2.size()) {
					skillMsgs[i].vs = new String[] { list2.get(i) };
				} else {
					skillMsgs[i].vs = new String[] { "" };
				}
			}
			size = 6;
			bh = 350;
			bw = 420;
			SkillMsgJframe.getSkillMsgJframe().setBounds(ScrenceUntil.Screen_x - 490, 160, bw, bh);
			imgZoom.setMiddlew(bw - 2 * imgZoom.getEdgew());
			imgZoom.setMiddleh(bh - 2 * imgZoom.getEdgeh());
			skillMsgs[3].vs = new String[] { "法", "门" };
			skillMsgs[4].vs = new String[] { "天", "赋" };
			skillMsgs[5].vs = new String[] { "其", "他" };
		} else if (type == 2) {
			RoleSummoning pet = UserMessUntil.getChosePetMes();
			this.mp.setForeground(UIUtils.COLOR_PERSONAL);
			this.mp.setBackground(new Color(0, 0, 0, 0));
			this.mp.setBounds(55, 0, 150, 30);
			this.mp.setFont(UIUtils.TEXT_MSG);
			this.mp.setText("当前法力值：" + pet.getBasismp());
			
			size = 2;
			bh = 290;
			bw = 290;
			imgZoom.setMiddlew(bw - 2 * imgZoom.getEdgew());
			imgZoom.setMiddleh(bh - 2 * imgZoom.getEdgeh());
			SkillMsgJframe.getSkillMsgJframe().setBounds(ScrenceUntil.Screen_x - 490, 160, bw, bh);
			for (int i = 0; i < list.size(); i++) {
				if (list.get(i).getState() == 0) {
					skillMsgs[0].skillModel.addElement(list.get(i).getType());
					skillMsgs[0].typeStates.add(list.get(i));
				}
			}
			skillMsgs[0].vs = new String[] { "召", "唤", "兽" };
			skillMsgs[1].vs = new String[] { "其", "他" };
		}
//		初始化技能分类
//		1001-1005 混 1006-1010 冰 1011-1015 睡 1016-1020 毒
//		1021-1025 慑 1026-1030 牛 1031-1035 盘 1036-1040 速
//		1041-1045 风 1046-1050 雷 1051-1055 水 1056-1060 火
//		1061-1065 冥 1066-1070 蛊 1071-1075 忘 1086-1080 魅
		FormsManagement.showForm(34);
	}

	// 模式 1人 2召唤兽
	int type = 0;
	private ImgZoom imgZoom = CutButtonImage.cuts("img/xy2uiimg/tishikuang.png", 14, 7, true);
	Color color = Color.decode("0xCCCC99");
	static String[] vs = new String[] { "法", "门", "天", "赋", "其", "他", "召", "唤", "兽" };
	// 鬼族的：冥 蛊 忘 魅 人族的：冰 睡 混 毒 仙：风 雷 水 火 魔族：慑 牛 速 盘
	String[] vr = new String[] { "冥", "蛊", "忘" };
	int size = 0;
	int bh, bw;

	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		super.paintComponent(g);
//		if (icon==null)icon=new ImageIcon("img/xy2uiimg/tishikuang.png");
//		g.drawImage(icon.getImage(),0,0,100,350, this);

		Graphics2D g2d = (Graphics2D) g;
		g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		g2d.setFont(UIUtils.TEXT_FONT22);
		g2d.setColor(color);
		imgZoom.draw(g2d);
		for (int i = 0; i < size; i++) {
			SkillMsg skillMsg = skillMsgs[i];
			int w = i % 3;
			int h = i / 3;
			for (int j = 0; j < skillMsg.vs.length; j++) {
				g2d.drawString(skillMsg.vs[j], 10 + w * 140, 47 + h * 155 + j * 20);
			}
			for (int j = skillMsg.imgs.size() - 1; j >= 0; j--) {
//				skillMsgs[i].setBounds(55+140*w, 10+170*h, 75, 170);
				g2d.drawImage(skillMsg.imgs.get(j), 30 + 140 * w, 10 + 170 * h + j * 20, 20, 20, this);
			}
		}

	}
}
