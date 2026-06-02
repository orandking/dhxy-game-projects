package org.come.Jpanel;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.VipShopBtn;
import com.tool.role.RoleData;
import com.tool.tcpimg.RichLabel;
import com.tool.tcpimg.UIUtils;
import org.come.Frame.ContinuousRechargeJframe;
import org.come.Frame.EverydayRechargeJframe;
import org.come.Frame.VIPShopJframe;
import org.come.bean.ChongjipackBean;
import org.come.bean.PayvipBean;
import org.come.bean.XXGDBean;
import org.come.mouslisten.ZDCYMouslisten;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
public class QieHuanJpanel extends JPanel {

	private VipShopBtn leftButton,rightButton;
	public VIPShopJpanel vipShopJpanel;//累充
	public ContinuousRechargeJpanel continuousRechargeJpanel;//连冲
	public EverydayRechargeJpanel everydayRechargeJpanel;//每日充

	public FormsOnOffBtn vipBtn,lianBtn,EveryBtn;

	public JLabel chongzhi;
	public JLabel chongzhiLab;
	public RichLabel lianxu;//连续充值天数
	public RichLabel dayChongzhi;//日充金额
	public QieHuanJpanel() {
		this.setPreferredSize(new Dimension(574, 356));
		this.setOpaque(false);
		this.setLayout(null);
		// 关闭按钮事件
		FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/new/gift-close-btn.png", 1, 114);
		offBtn.setBounds(538, 10, 25, 25);
		this.add(offBtn);
//		continuousRechargeJpanel = new ContinuousRechargeJpanel();
//		continuousRechargeJpanel.setBounds(0,0,550,290);
//		this.add(continuousRechargeJpanel);
//		everydayRechargeJpanel=new EverydayRechargeJpanel();
//		everydayRechargeJpanel.setBounds(0,0,550,290);
//		this.add(everydayRechargeJpanel);
		vipBtn= new FormsOnOffBtn("inkImg/new/gift-btn-bg.png", 1, UIUtils.COLOR_BTNTEXT, "累计充值", 889);
		vipBtn.setBounds(130,300,87,17);
		this.add(vipBtn);
		lianBtn= new FormsOnOffBtn("inkImg/new/gift-btn-bg.png", 1, UIUtils.COLOR_BTNTEXT, "连续充值", 890);
		lianBtn.setBounds(230,300,87,17);
		this.add(lianBtn);
		EveryBtn= new FormsOnOffBtn("inkImg/new/gift-btn-bg.png", 1, UIUtils.COLOR_BTNTEXT, "每日充值", 891);
		EveryBtn.setBounds(330,300,87,17);
		this.add(EveryBtn);

		this.add(getchongzhi());
		this.add(getChongzhiLab());
		this.add(getLianxu());
		this.add(getDayChongzhi());
		vipShopJpanel=new VIPShopJpanel();
		vipShopJpanel.setBounds(0,0,550,290);
		add(vipShopJpanel);
	}


	public JLabel getChongzhiLab() {
		if (chongzhiLab == null) {
			chongzhiLab = new JLabel();
			chongzhiLab.setIcon(CutButtonImage.getImage("inkImg/cbg/bangyu.png", -1, -1));
			chongzhiLab.setOpaque(false);
			chongzhiLab.setBounds(20, 18, 100, 19);
			chongzhiLab.addMouseListener(new ZDCYMouslisten(24));
		}
		return chongzhiLab;
	}
	public JLabel getchongzhi() {
		if (chongzhi == null) {
			chongzhi = new JLabel(RoleData.getRoleData().getLoginResult().getTempPaysum() + "");
			chongzhi.setBounds(46, 20, 100, 15);
			chongzhi.setOpaque(false);
			chongzhi.setForeground(Color.white);
			chongzhi.setFont(UIUtils.TEXT_COM_FONT);
		}
		return chongzhi;
	}
	public RichLabel getLianxu() {
		if (lianxu == null) {
			lianxu=new RichLabel("#K连充:#R"+RoleData.getRoleData().getLoginResult().getDayandpayorno() + "#K天", UIUtils.TEXT_FONT1);
			Dimension d = lianxu.computeSize(136);
			lianxu.setSize(d);
			lianxu.setPreferredSize(d);
			lianxu.setBounds(400, 20, 100, 20);
			lianxu.setVisible(false);
		}
		return lianxu;
	}
	public RichLabel getDayChongzhi() {
		if (dayChongzhi == null) {
			dayChongzhi=new RichLabel("#K每日充值:#R"+RoleData.getRoleData().getLoginResult().getDaypaysum() + "#K元", UIUtils.TEXT_FONT1);
			Dimension d = dayChongzhi.computeSize(136);
			dayChongzhi.setSize(d);
			dayChongzhi.setPreferredSize(d);
			dayChongzhi.setBounds(400, 20, 100, 20);
			dayChongzhi.setVisible(false);
		}
		return dayChongzhi;
	}
	private ImageIcon iconTop;


	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		super.paintComponent(g);
		if (iconTop == null) {
			iconTop = CutButtonImage.getImage("inkImg/new/gift.png", 574, 356);
		}
		g.drawImage(iconTop.getImage(), 0, 0, 574, 356, this);
	}


	public ImageIcon getIconTop() {
		return iconTop;
	}

	public void setIconTop(ImageIcon iconTop) {
		this.iconTop = iconTop;
	}



	public VipShopBtn getLeftButton() {
		return leftButton;
	}

	public void setLeftButton(VipShopBtn leftButton) {
		this.leftButton = leftButton;
	}

	public VipShopBtn getRightButton() {
		return rightButton;
	}

	public void setRightButton(VipShopBtn rightButton) {
		this.rightButton = rightButton;
	}

	public VIPShopJpanel getVipShopJpanel() {
		return vipShopJpanel;
	}

	public void setVipShopJpanel(VIPShopJpanel vipShopJpanel) {
		this.vipShopJpanel = vipShopJpanel;
	}

	public ContinuousRechargeJpanel getContinuousRechargeJpanel() {
		return continuousRechargeJpanel;
	}

	public void setContinuousRechargeJpanel(ContinuousRechargeJpanel continuousRechargeJpanel) {
		this.continuousRechargeJpanel = continuousRechargeJpanel;
	}

	public EverydayRechargeJpanel getEverydayRechargeJpanel() {
		return everydayRechargeJpanel;
	}

	public void setEverydayRechargeJpanel(EverydayRechargeJpanel everydayRechargeJpanel) {
		this.everydayRechargeJpanel = everydayRechargeJpanel;
	}

	public FormsOnOffBtn getVipBtn() {
		return vipBtn;
	}

	public void setVipBtn(FormsOnOffBtn vipBtn) {
		this.vipBtn = vipBtn;
	}

	public FormsOnOffBtn getLianBtn() {
		return lianBtn;
	}

	public void setLianBtn(FormsOnOffBtn lianBtn) {
		this.lianBtn = lianBtn;
	}

	public FormsOnOffBtn getEveryBtn() {
		return EveryBtn;
	}

	public void setEveryBtn(FormsOnOffBtn everyBtn) {
		EveryBtn = everyBtn;
	}

}
