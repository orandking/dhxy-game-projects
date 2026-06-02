package org.come.Jpanel;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.*;

import com.tool.btn.TaoBaoBtn;
import com.tool.btn.VipShopBtn;
import com.tool.tcpimg.UIUtils;
import org.come.Frame.ContinuousRechargeJframe;
import org.come.Frame.MsgJframe;
import org.come.bean.ChongjipackBean;
import org.come.bean.LoginResult;
import org.come.bean.XXGDBean;
import org.come.entity.Goodstable;
import org.come.mouslisten.VipGoodsMouselistener;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.*;

import com.tool.btn.FormsOnOffBtn;
import com.tool.role.RoleData;
import org.come.xingpan.JframeXingCardMain;
import org.come.xingpan.XingBoxJframe;

/**
 * HGC-2019-11-21 连续充值
 * 
 * @author Administrator
 * 
 */
public class ContinuousRechargeJpanel extends JPanel {
	/**
	 * 物品List
	 */
	private List<ContinuousRechargeGoodsJpanel> goodsJpanelList;
	private List<ContinuousRechargeGoodsJpanel1> goodsJpanelList1;
	private JScrollPane scrollPane;
	private JScrollPane scrollPane1;

	private List<ChongjipackBean> chongjipackBeans;
	public ShuiPing shuiPing =null;
	public ShuiPing shuiPing1 =null;
	public ContinuousRechargeJpanel() {
		setPreferredSize(new Dimension(574, 356));
		setOpaque(false);
		setLayout(null);
		// 关闭按钮事件
//		FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/new/gift-close-btn.png", 1, 101);
//		offBtn.setBounds(538, 10, 25, 25);
//		this.add(offBtn);

		getScrollPane();
		add(getLeftButton());
		add(getRightButton());
		add(getLeftButton1());
		add(getRightButton1());
		getGoods();
	}



	private VipShopBtn leftButton,rightButton,leftButton1,rightButton1;

	/** 获取连续充值列表 */
	public void getGoods() {
		String sendmes = Agreement.getAgreement().DayforweekgradegetAgreement();
		SendMessageUntil.toServer(sendmes);
	}

	/**
	 * 添加数据
	 * 
	 * @param chongjipackBeans
	 */
	public void showGoods(List<ChongjipackBean> chongjipackBeans) {
		if (chongjipackBeans == null) {
			chongjipackBeans = new ArrayList<>();
		}
		if(chongjipackBeans.size()>0){
			chongjipackBeans=chongjipackBeans.stream().sorted(Comparator.comparing(ChongjipackBean::getPackgradetype)) .collect(Collectors.toList());
		}
		this.chongjipackBeans = chongjipackBeans;
		String vipget = RoleData.getRoleData().getLoginResult().getVipget();
		String[] split = null;
		if (vipget != null) {
			split = vipget.split("&&");
		}
		getGoodsJpanelList(chongjipackBeans.size());
		for (int i = 0; i < goodsJpanelList.size(); i++) {
			if (i < chongjipackBeans.size()) {
				if (goodsJpanelList.size() < chongjipackBeans.size()) {
					goodsJpanelList.add(new ContinuousRechargeGoodsJpanel());
				}
				if (ImpactGradeGoodsJpanel.checkYesOrNo(split, "3", chongjipackBeans.get(i).getPackgradetype() + "")) {
					goodsJpanelList.get(i).getGetBtn().setBtn(-1);
					goodsJpanelList.get(i).getGetBtn().setIcon(CutButtonImage.getImage("inkImg/new/gift-received-btn.png", -1, -1));
				} else {
					goodsJpanelList.get(i).getGetBtn().setBtn(1);
					try {
						goodsJpanelList.get(i).getGetBtn().setIcons(CutButtonImage.cuts("inkImg/new/gift-receive-btn.png"));
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				goodsJpanelList.get(i).showGoods(chongjipackBeans.get(i));
			} else {
				goodsJpanelList.get(i).showGoods(null);
			}
		}
		libao();
		libao1(chongjipackBeans.get(index));
		addGoods();
	}

	//画滑动礼包
	private void libao() {
		JPanel view = (JPanel) scrollPane.getViewport().getView();
		view.removeAll();
		view.repaint();
		for (int i = 0; i < goodsJpanelList.size(); i++) {
			ContinuousRechargeGoodsJpanel vipGoodsJpanel = goodsJpanelList.get(i);
			vipGoodsJpanel.addMouseListener(new MListener(i));
			view.add(vipGoodsJpanel);
			if(i==index){
				vipGoodsJpanel.setGoodPosition(1);
			}else{
				vipGoodsJpanel.setGoodPosition(-1);
			}
		}
		scrollPane.updateUI();
		scrollPane.invalidate();
		scrollPane.validate();
		scrollPane.repaint();
	}
	private void libao1(ChongjipackBean chongjipackBean) {
		JPanel view = (JPanel) scrollPane1.getViewport().getView();
		view.removeAll();
		view.repaint();
		int size = ChongjipackBean.getGoods(chongjipackBean.getPackgoods()).size();
		goodsJpanelList1=null;
		getGoodsJpanelList1(size);
		for (int i = 0; i < goodsJpanelList1.size(); i++) {
			ContinuousRechargeGoodsJpanel1 vipGoodsJpanel = goodsJpanelList1.get(i);
			vipGoodsJpanel.showGoods(ChongjipackBean.getGoods(chongjipackBean.getPackgoods()).get(i));
			view.add(vipGoodsJpanel);
		}
		scrollPane1.updateUI();
		scrollPane1.invalidate();
		scrollPane1.validate();
		scrollPane1.repaint();
	}

	/**
	 * 刷新面板
	 */
	public void refreshPanel() {
		showGoods(chongjipackBeans);
	}

	/**
	 * 展示滚动条里面的列表
	 */
	public void addGoods() {
//		if (!ContinuousRechargeJframe.getContinuousRechargeJframe().isVisible()) {
//			FormsManagement.showForm(101);
//		}
	}

	private ImageIcon iconBack;
	private ImageIcon iconTop;

	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		super.paintComponent(g);
		if (iconBack == null) {
			iconBack = CutButtonImage.getImage("inkImg/new/gift.png", 574, 356);
		}
		// 底板_w682,h404
//		g.drawImage(iconBack.getImage(), 0, 0, 574, 356, this);
	}

	public List<ContinuousRechargeGoodsJpanel> getGoodsJpanelList(int size) {
		if (goodsJpanelList == null) {
			goodsJpanelList = new ArrayList<>();
			for (int i = 0; i < size; i++) {
				goodsJpanelList.add(new ContinuousRechargeGoodsJpanel());
			}
		}
		return goodsJpanelList;
	}
	public List<ContinuousRechargeGoodsJpanel1> getGoodsJpanelList1(int size) {
		if (goodsJpanelList1 == null) {
			goodsJpanelList1 = new ArrayList<>();
			for (int i = 0; i < size; i++) {
				goodsJpanelList1.add(new ContinuousRechargeGoodsJpanel1());
			}
		}
		return goodsJpanelList1;
	}

	public void setGoodsJpanelList(List<ContinuousRechargeGoodsJpanel> goodsJpanelList) {
		this.goodsJpanelList = goodsJpanelList;
	}
	// 得到向左滑动按钮
	public VipShopBtn getLeftButton() {
		if (leftButton == null) {
			leftButton = new VipShopBtn("inkImg/new/gift-left-btn.png", 1, 56, this);
			leftButton.setBounds(25,120,17,35);
		}
		return leftButton;
	}

	// 得到向右滑动按钮
	public VipShopBtn getRightButton() {
		if (rightButton == null) {
			rightButton = new VipShopBtn("inkImg/new/gift-right-btn.png", 1, 57, this);
		}
		rightButton.setBounds(525,120,17,35);
		return rightButton;
	}
	public VipShopBtn getLeftButton1() {
		if (leftButton1 == null) {
			leftButton1 = new VipShopBtn("inkImg/new/gift-left-btn.png", 1, 58, this);
			leftButton1.setBounds(60,245,17,35);
		}
		return leftButton1;
	}
	public VipShopBtn getRightButton1() {
		if (rightButton1 == null) {
			rightButton1 = new VipShopBtn("inkImg/new/gift-right-btn.png", 1, 59, this);
		}
		rightButton1.setBounds(490,245,17,35);
		return rightButton1;
	}


	public JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
			scrollPane.getViewport().setOpaque(false);
			scrollPane.setOpaque(false);
			scrollPane.setBounds(57,50,453,170);
			scrollPane.setBorder(BorderFactory.createEmptyBorder());
			scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
			JPanel jPanel = new JPanel();
			jPanel.setBackground(null);
			jPanel.setOpaque(false);
			jPanel.setBorder(null);
			scrollPane.setViewportView(jPanel);
			this.add(scrollPane);
			shuiPing=new ShuiPing(scrollPane);
		}
		if (scrollPane1 == null) {
			scrollPane1 = new JScrollPane();
			scrollPane1.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
			scrollPane1.getViewport().setOpaque(false);
			scrollPane1.setOpaque(false);
			scrollPane1.setBounds(83,200,400,110);
			scrollPane1.setBorder(BorderFactory.createEmptyBorder());
			scrollPane1.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
			JPanel jPanel = new JPanel();
			jPanel.setBackground(null);
			jPanel.setOpaque(false);
			jPanel.setBorder(null);
			scrollPane1.setViewportView(jPanel);
			this.add(scrollPane1);
			shuiPing1=new ShuiPing(scrollPane1);
		}
		return scrollPane;
	}

	public void setScrollPane(JScrollPane scrollPane) {
		this.scrollPane = scrollPane;
	}

	public ImageIcon getIconBack() {
		return iconBack;
	}

	public void setIconBack(ImageIcon iconBack) {
		this.iconBack = iconBack;
	}

	public ImageIcon getIconTop() {
		return iconTop;
	}

	public void setScrollPane1(JScrollPane scrollPane1) {
		this.scrollPane1 = scrollPane1;
	}

	public void setIconTop(ImageIcon iconTop) {
		this.iconTop = iconTop;
	}

	public List<ChongjipackBean> getChongjipackBeans() {
		return chongjipackBeans;
	}

	public void setChongjipackBeans(List<ChongjipackBean> chongjipackBeans) {
		this.chongjipackBeans = chongjipackBeans;
	}

	public void setLeftButton(VipShopBtn leftButton) {
		this.leftButton = leftButton;
	}

	public void setRightButton(VipShopBtn rightButton) {
		this.rightButton = rightButton;
	}
	private int index=0;
	class MListener implements MouseListener {
		private int libaoindex;
		public MListener(int num) {
			super();
			this.libaoindex = num;
		}
		@Override
		public void mouseClicked(MouseEvent e) {
			index=libaoindex;
			ChongjipackBean chongjipackBean = chongjipackBeans.get(libaoindex);
			libao1(chongjipackBean);
			for(int i=0;i<goodsJpanelList.size();i++){
				if(i==index){
					goodsJpanelList.get(i).setGoodPosition(1);
				}else{
					goodsJpanelList.get(i).setGoodPosition(-1);
				}
			}
		}
		@Override
		public void mousePressed(MouseEvent e) {
		}

		@Override
		public void mouseReleased(MouseEvent e) {

		}

		@Override
		public void mouseEntered(MouseEvent e) {
		}


		@Override
		public void mouseExited(MouseEvent e) {
		}
	}

	public ShuiPing getShuiPing() {
		return shuiPing;
	}

	public void setShuiPing(ShuiPing shuiPing) {
		this.shuiPing = shuiPing;
	}

	public ShuiPing getShuiPing1() {
		return shuiPing1;
	}

	public void setShuiPing1(ShuiPing shuiPing1) {
		this.shuiPing1 = shuiPing1;
	}

}
