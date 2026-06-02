package org.come.Jpanel;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.VipShopBtn;
import org.come.Frame.EverydayRechargeJframe;
import org.come.Frame.TaobaoCourtMainJframe;
import org.come.Frame.VIPShopJframe;
import org.come.bean.ChongjipackBean;
import org.come.bean.LoginResult;
import org.come.bean.PayvipBean;
import org.come.bean.XXGDBean;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;
import org.come.until.SrcollPanelUI;

import com.tool.role.RoleData;

/**
 * HGC-2019-11-21 VIP面板主面板
 * 累充面板
 * @author Administrator
 * 
 */
public class VIPShopJpanel extends JPanel {

	/**
	 * 充值反馈礼包
	 */
	private List<VipGoodsJpanel> goodsList;
	private List<VipGoodsJpanel1> goodsList1;

	/**
	 * 滚动条
	 */
	private JScrollPane scrollPane;
	private JScrollPane scrollPane1;

	public ShuiPing shuiPing =null;
	public ShuiPing shuiPing1 =null;
	private VipShopBtn leftButton,rightButton,leftButton1,rightButton1;
	/**
	 * VIP等级
	 */
	int vipLvl = 0;
	
	private List<PayvipBean> payvipBeanList;

	public VIPShopJpanel() {
		this.setPreferredSize(new Dimension(574, 356));
		this.setOpaque(false);
		this.setLayout(null);
		// 关闭按钮事件
//		FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/new/gift-close-btn.png", 1, 113);
//		offBtn.setBounds(538, 10, 25, 25);
//		this.add(offBtn);
		getScrollPane();
		add(getLeftButton());
		add(getRightButton());
		add(getLeftButton1());
		add(getRightButton1());
		getShop();
	}

	/**
	 * 展示滚动条物品
	 */
	public void addGoods() {
		JPanel view = (JPanel) scrollPane.getViewport().getView();
		view.removeAll();
		view.repaint();
		for (int i = 0; i < goodsList.size(); i++) {
			VipGoodsJpanel vipGoodsJpanel = goodsList.get(i);
			if (vipGoodsJpanel.getPayvipBean() == null) {
				continue;
			}
			vipGoodsJpanel.addMouseListener(new MListener(i));
			view.add(vipGoodsJpanel);

			if(i==index){
				goodsList.get(i).setGoodPosition(1);
			}else{
				goodsList.get(i).setGoodPosition(-1);
			}
		}
		scrollPane.updateUI();
		scrollPane.invalidate();
		scrollPane.validate();
		scrollPane.repaint();
	}
	private void addGoods1(PayvipBean payvipBean) {
		JPanel view = (JPanel) scrollPane1.getViewport().getView();
		view.removeAll();
		view.repaint();

		int size = ChongjipackBean.getGoods(payvipBean.getGivegoods()).size();
		goodsList1=null;
		getGoodsList1(size);
		List<XXGDBean> goodsImpactGrade = ChongjipackBean.getGoods(payvipBean.getGivegoods());
		for (int i = 0; i < goodsList1.size(); i++) {
			VipGoodsJpanel1 vipGoodsJpanel1 = goodsList1.get(i);
			vipGoodsJpanel1.showGoods(goodsImpactGrade.get(i));
			view.add(vipGoodsJpanel1);
		}
		scrollPane1.updateUI();
		scrollPane1.invalidate();
		scrollPane1.validate();
		scrollPane1.repaint();
	}
	/**
	 * 获取数据
	 */
	public void getShop() {
		String sendmes = Agreement.getAgreement().GetvipgradepackAgreement();
		SendMessageUntil.toServer(sendmes);
	}

	/**
	 * 获取VIP礼包列表
	 * 
	 * @param payvipBeanList
	 */
	public void showGoodsList(List<PayvipBean> payvipBeanList) {
		if(payvipBeanList.size()>0){
			payvipBeanList=payvipBeanList.stream().sorted(Comparator.comparing(PayvipBean::getGrade)) .collect(Collectors.toList());
		}
		this.payvipBeanList = payvipBeanList;
		getGoodsList(payvipBeanList.size());
		if (payvipBeanList.size() == 0) {
			for (int i = 0; i < goodsList.size(); i++) {
				goodsList.get(i).showGoods(null);
			}
		} else {
			String vipget = RoleData.getRoleData().getLoginResult().getVipget();
			String[] split = null;
			if(vipget!=null) {
				split = vipget.split("&&");
			}
			for (int i = 0; i < goodsList.size(); i++) {
				if (i > payvipBeanList.size()) {
					goodsList.get(i).showGoods(null);
				} else if (i < payvipBeanList.size()) {
					if (goodsList.size() < payvipBeanList.size()) {
						goodsList.add(new VipGoodsJpanel());
					}
					if (ImpactGradeGoodsJpanel.checkYesOrNo(split, "1", payvipBeanList.get(i).getGrade() + "")) {
						goodsList.get(i).getVipShopBtn().setBtn(-1);
						goodsList.get(i).getVipShopBtn().setIcon(CutButtonImage.getImage("inkImg/new/gift-received-btn.png", -1, -1));
					} else {
						goodsList.get(i).getVipShopBtn().setBtn(1);
						try {
							goodsList.get(i).getVipShopBtn().setIcons(CutButtonImage.cuts("inkImg/new/gift-receive-btn.png"));
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
					goodsList.get(i).showGoods(payvipBeanList.get(i));
				}
			}
		}
		addGoods();
		addGoods1(payvipBeanList.get(index));
//		if (!VIPShopJframe.getVIPShopJframe().isVisible()) {
//			FormsManagement.showForm(113);
//		}
	}
	/**
	 * 刷新面板
	 */
	public void refreshPanel(){
		showGoodsList(payvipBeanList);
	}
	



	/** 当前VIP进度 */

	private ImageIcon iconTop;

	private ImageIcon iconBack;

	private ImageIcon iconPlan;

	private List<ImageIcon> iconVip;

	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		super.paintComponent(g);
		if (iconTop == null) {
			iconTop = CutButtonImage.getImage("inkImg/new/gift.png", 574, 356);
		}
//		g.drawImage(iconTop.getImage(), 0, 0, 574, 356, this);

	}

	public JScrollPane getScrollPane() {
		if (scrollPane == null) {
			// 属性滚动条
			scrollPane = new JScrollPane();
			scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
			scrollPane.getViewport().setOpaque(false);
			scrollPane.setOpaque(false);
			scrollPane.setBounds(60,50,450,170);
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
			this.add(scrollPane1);
			JPanel jPanel = new JPanel();
			jPanel.setBackground(null);
			jPanel.setOpaque(false);
			jPanel.setBorder(null);
			scrollPane1.setViewportView(jPanel);
			shuiPing1=new ShuiPing(scrollPane1);
		}
		return scrollPane;
	}

	public void setScrollPane(JScrollPane scrollPane) {
		this.scrollPane = scrollPane;
	}

	public ImageIcon getIconTop() {
		return iconTop;
	}

	public void setIconTop(ImageIcon iconTop) {
		this.iconTop = iconTop;
	}

	public List<VipGoodsJpanel> getGoodsList(int size) {
		if (goodsList == null) {
			goodsList = new ArrayList<>();
			for (int i = 0; i < size; i++) {
				goodsList.add( new VipGoodsJpanel());
			}
		}
		return goodsList;
	}
	public List<VipGoodsJpanel1> getGoodsList1(int size) {
		if (goodsList1 == null) {
			goodsList1 = new ArrayList<>();
			for (int i = 0; i < size; i++) {
				goodsList1.add(new VipGoodsJpanel1());
			}
		}
		return goodsList1;
	}
	public void setGoodsList(List<VipGoodsJpanel> goodsList) {
		this.goodsList = goodsList;
	}

	public ImageIcon getIconBack() {
		return iconBack;
	}

	public void setIconBack(ImageIcon iconBack) {
		this.iconBack = iconBack;
	}

	public ImageIcon getIconPlan() {
		return iconPlan;
	}

	public void setIconPlan(ImageIcon iconPlan) {
		this.iconPlan = iconPlan;
	}

	public List<ImageIcon> getIconVip() {
		if (iconVip == null) {
			iconVip = new ArrayList<>();
			for (int i = 0; i < 15; i++) {
				iconVip.add(CutButtonImage.getImage("img/item/S" + (i + 201) + ".png", 30, 25));
			}
		}
		return iconVip;
	}

	public void setIconVip(List<ImageIcon> iconVip) {
		this.iconVip = iconVip;
	}
	public VipShopBtn getLeftButton() {
		if (leftButton == null) {
			leftButton = new VipShopBtn("inkImg/new/gift-left-btn.png", 1, 68, this);
			leftButton.setBounds(25,120,17,35);
		}
		return leftButton;
	}

	// 得到向右滑动按钮
	public VipShopBtn getRightButton() {
		if (rightButton == null) {
			rightButton = new VipShopBtn("inkImg/new/gift-right-btn.png", 1, 69, this);
		}
		rightButton.setBounds(525,120,17,35);
		return rightButton;
	}
	public VipShopBtn getLeftButton1() {
		if (leftButton1 == null) {
			leftButton1 = new VipShopBtn("inkImg/new/gift-left-btn.png", 1, 70, this);
			leftButton1.setBounds(60,245,17,35);
		}
		return leftButton1;
	}
	public VipShopBtn getRightButton1() {
		if (rightButton1 == null) {
			rightButton1 = new VipShopBtn("inkImg/new/gift-right-btn.png", 1, 71, this);
		}
		rightButton1.setBounds(490,245,17,35);
		return rightButton1;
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
			PayvipBean payvipBean = payvipBeanList.get(libaoindex);
			addGoods1(payvipBean);
			for(int i=0;i<goodsList.size();i++){
				if(i==index){
					goodsList.get(i).setGoodPosition(1);
				}else{
					goodsList.get(i).setGoodPosition(-1);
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

	public List<VipGoodsJpanel> getGoodsList() {
		return goodsList;
	}


	public JScrollPane getScrollPane1() {
		return scrollPane1;
	}

	public void setScrollPane1(JScrollPane scrollPane1) {
		this.scrollPane1 = scrollPane1;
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

	public void setLeftButton(VipShopBtn leftButton) {
		this.leftButton = leftButton;
	}

	public void setRightButton(VipShopBtn rightButton) {
		this.rightButton = rightButton;
	}

	public void setLeftButton1(VipShopBtn leftButton1) {
		this.leftButton1 = leftButton1;
	}

	public void setRightButton1(VipShopBtn rightButton1) {
		this.rightButton1 = rightButton1;
	}

	public int getVipLvl() {
		return vipLvl;
	}

	public void setVipLvl(int vipLvl) {
		this.vipLvl = vipLvl;
	}

	public List<PayvipBean> getPayvipBeanList() {
		return payvipBeanList;
	}

	public void setPayvipBeanList(List<PayvipBean> payvipBeanList) {
		this.payvipBeanList = payvipBeanList;
	}


	public int getIndex() {
		return index;
	}

	public void setIndex(int index) {
		this.index = index;
	}
}
