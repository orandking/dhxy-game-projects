package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;

import org.come.until.SrcollPanelUI;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.SupportBtn;
import com.tool.tcpimg.UIUtils;

public class SupportListJpanel extends JPanel {

	private JScrollPane jScrollPane; // 召唤兽列表滚动条
	private JList<String> listpet;// 召唤兽列表
	private DefaultListModel<String> listModel;// 放置召唤兽的对象
	private SupportBtn btntop,// 向上图标
			btnbottom,// 向下图标
			btntopset,// 置顶图标
			btnbottomset;// 置底图标

	public SupportListJpanel() {

		this.setPreferredSize(new Dimension(246, 308));
		this.setLayout(null);
		this.setBackground(UIUtils.Color_BACK);

		// 关闭按钮事件
		FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 62);
		offBtn.setBounds(221, 5, 25, 25);
		this.add(offBtn);

		listModel = new DefaultListModel<String>();

		// 召唤兽列表
		listpet = new JList<String>() {
			{
				setOpaque(false);
			} // instance initializer
		};
		listpet.setSelectionBackground(new Color(33, 42, 52));
		listpet.setFont(new Font("微软雅黑", 1, 14));
		listpet.setBackground(UIUtils.Color_BACK); // 设置列表框为透明背景
		listpet.setForeground(Color.green);
		listpet.setSelectionForeground(Color.green);
		listpet.setModel(listModel);

		// 召唤兽列表滚动条
		jScrollPane = new JScrollPane(listpet);
		jScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
		jScrollPane.getVerticalScrollBar().setUI(new SrcollPanelUI());
		jScrollPane.getViewport().setOpaque(false);
		jScrollPane.setOpaque(false);
		jScrollPane.setBounds(51, 47, 155, 210);
		jScrollPane.setBorder(BorderFactory.createEmptyBorder());
		jScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		this.add(jScrollPane);

		// 向上图标
		btntop = new SupportBtn("inkImg/button/B42.png", 1, 0, this);
		btntop.setBounds(208, 84, 17, 17);
		this.add(btntop);
		// 向下图标
		btnbottom = new SupportBtn("inkImg/button/B43.png", 1, 1, this);
		btnbottom.setBounds(208, 113, 17, 17);
		this.add(btnbottom);
		// 置顶图标
		btntopset = new SupportBtn("inkImg/button/19.png", 1, 2,"顶", this);
		btntopset.setBounds(208, 167, 18, 18);
		this.add(btntopset);
		// 置底图标
		btnbottomset = new SupportBtn("inkImg/button/19.png", 1, 3,"底", this);
		btnbottomset.setBounds(208, 196, 18, 18);
		this.add(btnbottomset);
	}

	private ImageIcon icon;

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		if (icon == null)
			icon = new ImageIcon("inkImg/background/S66.png");
		// 背景
		g.drawImage(icon.getImage(), 0, 0, 246, 308, this);
	}

	// 初始列表
	public void init(List<String> list) {
		listModel.clear();
		for (int i = 0; i < list.size(); i++) {
			listModel.addElement(list.get(i));
		}
	}

	public DefaultListModel<String> getListModel() {
		return listModel;
	}

	public void setListModel(DefaultListModel<String> listModel) {
		this.listModel = listModel;
	}

	public JList<String> getListpet() {
		return listpet;
	}

	public void setListpet(JList<String> listpet) {
		this.listpet = listpet;
	}

}
