package org.come.Jpanel;

import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.come.gltools.HuanPiConfig;
import org.come.mouslisten.RoleTxMouslisten;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.ImageDressBtn;
import com.tool.btn.SpecificBtn;
import com.tool.role.RoleTX;
import com.tool.tcpimg.UIUtils;

public class ImageDressJpanel extends JPanel {

	private SpecificBtn btnYjxc,// 一键卸除
			btnBcxx,// 保存形象
			btnJx,// 捐献
			btnDbggm,// 多宝阁购买
			btnLeft, btnRight, btnTop, btnBottom;

	private static JLabel[] labYcd = new JLabel[4];// 已穿戴的装扮
	private static JLabel[] labImages = new JLabel[25];// 已拥有的装扮

	private ImageDressBtn btnTx,// 特效
			btnZsp,// 装饰品
			btnZj,// 足迹
			btnWing; // 翅膀

	private ImageIcon icon0 = new ImageIcon("img/xy2uiimg/imagedress_0.png");
	private ImageIcon icon1 = new ImageIcon("img/xy2uiimg/imagedress_1.png");
	private ImageIcon icon2 = new ImageIcon("img/xy2uiimg/imagedress_2.png");
	private ImageIcon icon3 = new ImageIcon("img/xy2uiimg/imagedress_3.png");
	private ImageIcon icon4 = new ImageIcon("img/xy2uiimg/imagedress_4.png");
	private ImageIcon icon5 = new ImageIcon("img/xy2uiimg/imagedress_5.png");
	FormsOnOffBtn offBtn;
	public ImageDressJpanel() {
		this.setPreferredSize(new Dimension(622, 409));
		this.setLayout(null);
		this.setBackground(UIUtils.Color_BACK);
		// 关闭按钮事件
		offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 38);
		offBtn.setBounds(622-25, 0, 25, 25);
		this.add(offBtn);

		// 已穿戴的装扮
		for (int i = 0; i < labYcd.length; i++) {
			labYcd[i] = new JLabel();
			labYcd[i].addMouseListener(new RoleTxMouslisten(-(i + 1)));
			labYcd[i].setBounds(59, 108 + i * 45, 39, 39);
			this.add(labYcd[i]);
		}

		// 已拥有的装扮
		for (int i = 0; i < 25; i++) {
			int row = i % 5;
			int col = i / 5;
			labImages[i] = new JLabel();
			labImages[i].addMouseListener(new RoleTxMouslisten(i));
			labImages[i].setBounds(330 + row * 51, 97 + col * 51, 49, 49);
			this.add(labImages[i]);
		}

		// 一键卸除
		btnYjxc = new SpecificBtn("inkImg/button/49.png", 1,UIUtils.COLOR_BTNTEXT, "一键卸除", 2);
		btnYjxc.setBounds(108, 355, 68, 17);
		this.add(btnYjxc);

		// 保存形象
		btnBcxx = new SpecificBtn("inkImg/button/49.png", 1,UIUtils.COLOR_BTNTEXT, "保存形象", 3);
		btnBcxx.setBounds(239, 355, 68, 17);
		this.add(btnBcxx);

		// 捐献
//		btnJx = new SpecificBtn("inkImg/button/B59.png", 1,UIUtils.COLOR_BTNPUTONG,"捐献", 4);
//		btnJx.setBounds(325, 355, 68, 26);
//		this.add(btnJx);
		// 多宝阁购买
//		btnDbggm = new SpecificBtn("inkImg/button/B60.png", 1,UIUtils.COLOR_BTNPUTONG, "多宝阁购买", 5);
//		btnDbggm.setBounds(492, 355, 92, 26);
//		this.add(btnDbggm);

		btnLeft = new SpecificBtn("inkImg/button/12.png", 1, "", 6);
		btnLeft.setBounds(165+18, 356, 11, 15);
		this.add(btnLeft);

		btnRight = new SpecificBtn("inkImg/button/11.png", 1, "", 7);
		btnRight.setBounds(194+30, 356, 11, 15);
		this.add(btnRight);

		btnTop = new SpecificBtn("inkImg/button/B42.png", 1, "", 8);
		btnTop.setBounds(580, 300, 19, 20);
		this.add(btnTop);

		btnBottom = new SpecificBtn("inkImg/button/B43.png", 1, "", 9);
		btnBottom.setBounds(580, 320, 19, 20);
		this.add(btnBottom);

		// 特效
		btnTx = new ImageDressBtn("inkImg/button/B120.png", 1, 1, "", this);
		btnTx.setBounds(325, 85-26, 63, 26);
		this.add(btnTx);

		// 装饰品
		btnZsp = new ImageDressBtn("inkImg/button/B121.png", 1, 2, "", this);
		btnZsp.setBounds(325 + 65 * 1, 85-26, 63, 26);
		this.add(btnZsp);

		// 足迹
		btnZj = new ImageDressBtn("inkImg/button/B123.png", 1, 3, "", this);
		btnZj.setBounds(325 + 65 * 2, 85-26, 63, 26);
		this.add(btnZj);

		// 翅膀
		btnWing = new ImageDressBtn("inkImg/button/B125.png", 1, 4, "", this);
		btnWing.setBounds(325 + 65 * 3, 85-26, 63, 26);
		this.add(btnWing);
	}

	private ImageIcon icon;

	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		super.paintComponent(g);
		if (icon == null) {
			icon = new ImageIcon("inkImg/background/S58.png");
		}
		if(HuanPiConfig.pifuType==1){
			g.drawImage(icon.getImage(), 0, 0, 622, 409, this);
		}else{
			g.drawImage(icon.getImage(), 0, 0, 596, 457, this);
		}
		RoleTX.getRoleTX().draw(g, 0);
	}

	public static JLabel[] getLabYcd() {
		return labYcd;
	}

	public static void setLabYcd(JLabel[] labYcd) {
		ImageDressJpanel.labYcd = labYcd;
	}

	public static JLabel[] getLabImages() {
		return labImages;
	}

	public static void setLabImages(JLabel[] labImages) {
		ImageDressJpanel.labImages = labImages;
	}

	public ImageDressBtn getBtnTx() {
		return btnTx;
	}

	public void setBtnTx(ImageDressBtn btnTx) {
		this.btnTx = btnTx;
	}

	public ImageDressBtn getBtnZsp() {
		return btnZsp;
	}

	public void setBtnZsp(ImageDressBtn btnZsp) {
		this.btnZsp = btnZsp;
	}

	public ImageDressBtn getBtnZj() {
		return btnZj;
	}

	public void setBtnZj(ImageDressBtn btnZj) {
		this.btnZj = btnZj;
	}

	public ImageDressBtn getBtnWing() {
		return btnWing;
	}

	public void setBtnWing(ImageDressBtn btnWing) {
		this.btnWing = btnWing;
	}

	public SpecificBtn getBtnYjxc() {
		return btnYjxc;
	}

	public void setBtnYjxc(SpecificBtn btnYjxc) {
		this.btnYjxc = btnYjxc;
	}

	public SpecificBtn getBtnBcxx() {
		return btnBcxx;
	}

	public void setBtnBcxx(SpecificBtn btnBcxx) {
		this.btnBcxx = btnBcxx;
	}

	public SpecificBtn getBtnJx() {
		return btnJx;
	}

	public void setBtnJx(SpecificBtn btnJx) {
		this.btnJx = btnJx;
	}

	public SpecificBtn getBtnDbggm() {
		return btnDbggm;
	}

	public void setBtnDbggm(SpecificBtn btnDbggm) {
		this.btnDbggm = btnDbggm;
	}

	public SpecificBtn getBtnLeft() {
		return btnLeft;
	}

	public void setBtnLeft(SpecificBtn btnLeft) {
		this.btnLeft = btnLeft;
	}

	public SpecificBtn getBtnRight() {
		return btnRight;
	}

	public void setBtnRight(SpecificBtn btnRight) {
		this.btnRight = btnRight;
	}

	public SpecificBtn getBtnTop() {
		return btnTop;
	}

	public void setBtnTop(SpecificBtn btnTop) {
		this.btnTop = btnTop;
	}

	public SpecificBtn getBtnBottom() {
		return btnBottom;
	}

	public void setBtnBottom(SpecificBtn btnBottom) {
		this.btnBottom = btnBottom;
	}

	public ImageIcon getIcon0() {
		return icon0;
	}

	public void setIcon0(ImageIcon icon0) {
		this.icon0 = icon0;
	}

	public ImageIcon getIcon1() {
		return icon1;
	}

	public void setIcon1(ImageIcon icon1) {
		this.icon1 = icon1;
	}

	public ImageIcon getIcon2() {
		return icon2;
	}

	public void setIcon2(ImageIcon icon2) {
		this.icon2 = icon2;
	}

	public ImageIcon getIcon3() {
		return icon3;
	}

	public void setIcon3(ImageIcon icon3) {
		this.icon3 = icon3;
	}

	public ImageIcon getIcon4() {
		return icon4;
	}

	public void setIcon4(ImageIcon icon4) {
		this.icon4 = icon4;
	}

	public ImageIcon getIcon5() {
		return icon5;
	}

	public void setIcon5(ImageIcon icon5) {
		this.icon5 = icon5;
	}

	public ImageIcon getIcon() {
		return icon;
	}

	public void setIcon(ImageIcon icon) {
		this.icon = icon;
	}

	public FormsOnOffBtn getOffBtn() {
		return offBtn;
	}

	public void setOffBtn(FormsOnOffBtn offBtn) {
		this.offBtn = offBtn;
	}

}
