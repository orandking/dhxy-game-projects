package org.come.Jpanel;

import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.come.until.CutButtonImage;

import com.tool.btn.SpecificBtn;

public class FundBuyGoodsJpanel extends JPanel {

	private SpecificBtn btnBuy;// 购买按钮
	private JLabel labBorder,// 背景框
			labImg;// 特效图片展示
	private String name,// 特效名字
			value;// 价值多少仙玉

	public ImageIcon icon = CutButtonImage.getImage("inkImg/background/52.png", -1, -1);

	// private AddTeXiaoMouslisten xiaoMouslisten;

	public FundBuyGoodsJpanel() {
		this.setPreferredSize(new Dimension(178, 48));
		this.setLayout(null);
		this.setOpaque(false);
		// this.setBackground(UIUtils.Color_BACK);

		// xiaoMouslisten = new AddTeXiaoMouslisten();
		// 特效图片展示
		// labImg = new JLabel();
		// labImg.setBounds(100, 10, 100, 100);
		// labImg.addMouseListener(xiaoMouslisten);
		// this.add(labImg);

		// 购买按钮
		btnBuy = new SpecificBtn("inkImg/button/2.png", 1, "购买", 10);
		btnBuy.setBounds(140, 20, 34, 17);
		this.add(btnBuy);

		// 背景框
		labBorder = new JLabel();
		labBorder.setBounds(0, 0, 178, 48);
		labBorder.setIcon(icon);
		this.add(labBorder);

		// g.setFont(UIUtils.TEXT_FONT2);
		// g.setColor(Color.black);
		// g.setColor(Color.red);

	}

	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		super.paintComponent(g);
	}

	/*
	 * 清空界面的方法
	 */
	// public void clearWindow() {
	// name = "";
	// value = "";
	// labImg.setIcon(null);
	// btnBuy.setBtn(0);
	// btnBuy.setIcon(null);
	// btnBuy.setText("");
	// labBorder.setIcon(null);
	// // xiaoMouslisten.setEshop(null);
	// // btnBuy.setEshop(null);
	// }

	// public JLabel getLabImg() {
	// return labImg;
	// }
	//
	// public void setLabImg(JLabel labImg) {
	// this.labImg = labImg;
	// }
	//
	// public String getName() {
	// return name;
	// }
	//
	// public void setName(String name) {
	// this.name = name;
	// }
	//
	// public String getValue() {
	// return value;
	// }
	//
	// public void setValue(String value) {
	// this.value = value;
	// }
	//
	// public JLabel getLabBorder() {
	// return labBorder;
	// }
	//
	// public void setLabBorder(JLabel labBorder) {
	// this.labBorder = labBorder;
	// }
	// public AddTeXiaoMouslisten getXiaoMouslisten() {
	// return xiaoMouslisten;
	// }
	// public void setXiaoMouslisten(AddTeXiaoMouslisten xiaoMouslisten) {
	// this.xiaoMouslisten = xiaoMouslisten;
	// }
}
