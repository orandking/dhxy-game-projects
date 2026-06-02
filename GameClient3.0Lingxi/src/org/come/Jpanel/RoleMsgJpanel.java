package org.come.Jpanel;

import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;

import javax.swing.*;

import com.tool.btn.RoleMsgBtn;
import com.tool.role.RoleData;
import com.tool.role.SkillUtil;
import org.come.Frame.ZhuFrame;
import org.come.until.AnalysisString;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;

import com.tool.image.ImageMixDeal;
import com.tool.image.ManimgAttribute;
import com.tool.imagemonitor.PlayerMonitor;
import com.tool.tcpimg.UIUtils;

public class RoleMsgJpanel extends JPanel {

	private BigDecimal id;
	private String role;
	private JList<String> list1;
	private String[] vs;

	private JLabel labTx;//头像
	private JLabel labname;//名字
	private JLabel lablvl;//等级
	private JLabel roleId;//ID
	private JLabel labchenwei;//称谓
	private JLabel labgang;//职业
	private RoleMsgBtn btnzudui;//组队
	private RoleMsgBtn btnhaoyou;//好有
	private RoleMsgBtn btnjiaoyi;//交易
	private RoleMsgBtn guanbi;//关闭
	public RoleMsgJpanel() {
//		this.setPreferredSize(new Dimension(99, 147));
		this.setPreferredSize(new Dimension(160, 210));
		this.setLayout(null);
		this.setBackground(new Color(0, 0, 0, 0));
		labTx = new JLabel();
		this.add(labTx);
		labname = new JLabel();
		this.add(labname);
		lablvl = new JLabel();
		this.add(lablvl);
		labchenwei = new JLabel();
		this.add(labchenwei);
		labgang = new JLabel();
		this.add(labgang);
		roleId = new JLabel();
		this.add(roleId);

		btnzudui = new RoleMsgBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, "组队", 1);
		this.add(btnzudui);
		btnhaoyou = new RoleMsgBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, "好友", 3);
		this.add(btnhaoyou);
		btnjiaoyi = new RoleMsgBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, "交易", 2);
		this.add(btnjiaoyi);
		guanbi = new RoleMsgBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, "关闭", 8);
		this.add(guanbi);

//		list1 = new JList() {
//			@Override
//			public int locationToIndex(Point location) {
//				int index = super.locationToIndex(location);
//				if (index != -1 && !getCellBounds(index, index).contains(location)) {
//					return -1;
//				} else {
//					return index;
//				}
//			}
//		};
//		list1.setOpaque(false);
//		list1.setBackground(UIUtils.Color_BACK);
//		list1.setForeground(Color.white);
//		list1.setFont(UIUtils.TEXT_FONT1);
//		list1.setSelectionForeground(Color.white);
//		list1.setSelectionBackground(UIUtils.Color_BACK);
//		list1.addMouseListener(new MouseAdapter() {
//			@Override
//			public void mousePressed(MouseEvent e) {
//				JList list = (JList) e.getSource();
//
//				if (list.locationToIndex(e.getPoint()) == -1 && !e.isShiftDown() && !isMenuShortcutKeyDown(e)) {
//					list.clearSelection();
//				}
//				FormsManagement.HideForm(77);
//				int v = list.getSelectedIndex();
//				if (v == -1 || v == 3) {
//					return;
//				} else if (v == 2) {// 加好友
//					PlayerMonitor.addFriend(id, role);
//					return;
//				} else if (v == 1) {// "组队"
//					PlayerMonitor.teamApply(id);
//					return;
//				}
//				ManimgAttribute attribute = ImageMixDeal.huoquLogin(role);
//				if (attribute == null) {
//					ZhuFrame.getZhuJpanel().addPrompt2("玩家离你太远了");
//					return;
//				}
//				if (role.equals(ImageMixDeal.userimg.getRoleShow().getRolename())) {
//					ZhuFrame.getZhuJpanel().addPrompt2("不能对自己操作");
//					return;
//				}
//				if (v == 0) {// "交易"
//					PlayerMonitor.transApply(role);
//				}
//			}
//
//			private boolean isMenuShortcutKeyDown(InputEvent event) {
//				return (event.getModifiers() & Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()) != 0;
//			}
//		});
//		vs = new String[] { "交易", "组队", "加好友", "关闭" };
//		list1.setListData(vs);
//		list1.setBounds(1, 3, 94, 140);
//		this.add(list1);
	}

	private ImageIcon icon;

	/** 人物显示 */
	public void show(BigDecimal id, String name) {
		this.id = id;
		this.role = name;
		try {
			final ManimgAttribute bug = ImageMixDeal.Playerimgmap.get(name);
			labchenwei.setForeground(Color.green);
			labchenwei.setText(bug.getRoleShow().getTitle());
			labchenwei.setFont(new Font("宋体", 0, 13));
			labgang.setForeground(Color.white);
			labgang.setText(SkillUtil.getSepciesN(RoleData.getRoleData().getLoginResult().getSpecies_id()));
			labgang.setFont(new Font("宋体", 0, 13));
			lablvl.setForeground(Color.white);
			lablvl.setText(AnalysisString.lvl(bug.getRoleShow().getGrade().intValue()) + "级");
			lablvl.setFont(new Font("宋体", 0, 13));
			roleId.setForeground(Color.white);
			roleId.setText(id+"");
			roleId.setFont(new Font("宋体", 0, 13));
			labname.setText(name);
			labname.setForeground(UIUtils.getcolor(bug.getRoleShow().getTurnAround()));
			labname.setFont(new Font("宋体", 0, 13));
			labTx.setIcon( CutButtonImage.getImage("img/head/s" + bug.getRoleShow().getSpecies_id() + ".png", 40, 40));
		}
		catch (Exception ex) {}
	}
	private ImageIcon iconx;//头像框
	private ImageIcon icont;//功能背景框
	@Override
	public void paint(Graphics g) {
		if (icon == null) {
//			icon = new ImageIcon("img/xy2uiimg/rolemsg.png");
			icon = new ImageIcon("inkImg/background/S600.png");
		}
		g.drawImage(icon.getImage(), 0, 0, 160, 90,null);
		if (iconx == null) {
			iconx = new ImageIcon("inkImg/background/S155.png");
		}
		g.drawImage(iconx.getImage(), 5, 9, 52, 52, null);
		if (icont == null) {
			icont = new ImageIcon("inkImg/background/S601.png");
		}
		g.drawImage(icont.getImage(), 33, 90, 96, 118, null);
		this.labTx.setBounds(11, 15, 40, 40);
		this.labname.setBounds(61, 5, 120, 15);
		this.roleId.setBounds(61, 20, 120, 15);
		this.lablvl.setBounds(61, 35, 120, 15);
		this.labgang.setBounds(61, 50, 120, 15);
		this.labchenwei.setBounds(61, 65, 120, 15);
		this.btnzudui.setBounds(89, 95, 37, 17);
		this.btnhaoyou.setBounds(89, 117, 34, 17);
		this.btnjiaoyi.setBounds(89, 139, 34, 17);
		this.guanbi.setBounds(89, 187, 34, 17);
		super.paint(g);
	}

	public BigDecimal getId() {
		return id;
	}

	public void setId(BigDecimal id) {
		this.id = id;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public JList<String> getList1() {
		return list1;
	}

	public void setList1(JList<String> list1) {
		this.list1 = list1;
	}

	public String[] getVs() {
		return vs;
	}

	public void setVs(String[] vs) {
		this.vs = vs;
	}

	public JLabel getLabTx() {
		return labTx;
	}

	public void setLabTx(JLabel labTx) {
		this.labTx = labTx;
	}

	public JLabel getLabname() {
		return labname;
	}

	public void setLabname(JLabel labname) {
		this.labname = labname;
	}

	public JLabel getLablvl() {
		return lablvl;
	}

	public void setLablvl(JLabel lablvl) {
		this.lablvl = lablvl;
	}

	public JLabel getLabchenwei() {
		return labchenwei;
	}

	public void setLabchenwei(JLabel labchenwei) {
		this.labchenwei = labchenwei;
	}

	public JLabel getLabgang() {
		return labgang;
	}

	public void setLabgang(JLabel labgang) {
		this.labgang = labgang;
	}

	public RoleMsgBtn getBtnzudui() {
		return btnzudui;
	}

	public void setBtnzudui(RoleMsgBtn btnzudui) {
		this.btnzudui = btnzudui;
	}

	public RoleMsgBtn getBtnhaoyou() {
		return btnhaoyou;
	}

	public void setBtnhaoyou(RoleMsgBtn btnhaoyou) {
		this.btnhaoyou = btnhaoyou;
	}

	public RoleMsgBtn getBtnjiaoyi() {
		return btnjiaoyi;
	}

	public void setBtnjiaoyi(RoleMsgBtn btnjiaoyi) {
		this.btnjiaoyi = btnjiaoyi;
	}

	public ImageIcon getIcon() {
		return icon;
	}

	public void setIcon(ImageIcon icon) {
		this.icon = icon;
	}

	public ImageIcon getIconx() {
		return iconx;
	}

	public void setIconx(ImageIcon iconx) {
		this.iconx = iconx;
	}

	public ImageIcon getIcont() {
		return icont;
	}

	public void setIcont(ImageIcon icont) {
		this.icont = icont;
	}
}
