package org.come.Jpanel;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.ImageIcon;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;

import com.tool.btn.VipShopBtn;
import org.come.Frame.EverydayRechargeJframe;
import org.come.bean.ChongjipackBean;
import org.come.bean.XXGDBean;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;
import org.come.until.SrcollPanelUI;

import com.tool.btn.FormsOnOffBtn;
import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;

/**
 * 每日充值
 * 
 * @author Administrator
 * 
 */
public class EverydayRechargeJpanel extends JPanel {

	private List<EverydayRechargeGoodsJpanel> goodsJpanels;
	private List<EverydayRechargeGoodsJpanel1> goodsJpanels1;
	private JScrollPane paneList;
	private JScrollPane paneList1;

	private List<ChongjipackBean> chongjipackBeans;

	public ShuiPing shuiPing =null;
	public ShuiPing shuiPing1 =null;
	private VipShopBtn leftButton,rightButton,leftButton1,rightButton1;

	public EverydayRechargeJpanel() {
		setPreferredSize(new Dimension(574, 356));
		setOpaque(false);
		setLayout(null);

		// 关闭按钮事件
//		FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/new/gift-close-btn.png", 1, 100);
//		offBtn.setBounds(538, 10, 25, 25);
//		this.add(offBtn);

		getPaneList();
		add(getLeftButton());
		add(getRightButton());
		add(getLeftButton1());
		add(getRightButton1());
		getGoods();
	}

	/**
	 * 获取每日充值列表
	 */
	public void getGoods() {
		String sendmes = Agreement.getAgreement().PaydaygradepayAgreement();
		SendMessageUntil.toServer(sendmes);
	}
	private int index=0;
	/**
	 * 展示每日充值列表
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
		getGoodsJpanels(chongjipackBeans.size());
		for (int i = 0; i < goodsJpanels.size(); i++) {
			if (i < chongjipackBeans.size()) {
				if (goodsJpanels.size() < chongjipackBeans.size()) {
					goodsJpanels.add(new EverydayRechargeGoodsJpanel());
				}
				if (ImpactGradeGoodsJpanel.checkYesOrNo(split, "2", chongjipackBeans.get(i).getPackgradetype() + "")) {
					goodsJpanels.get(i).getGetBtn().setBtn(-1);
					goodsJpanels.get(i).getGetBtn().setIcon(CutButtonImage.getImage("inkImg/new/gift-received-btn.png", -1, -1));
				} else {
					goodsJpanels.get(i).getGetBtn().setBtn(1);
					try {
						goodsJpanels.get(i).getGetBtn().setIcons(CutButtonImage.cuts("inkImg/new/gift-receive-btn.png"));
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
				goodsJpanels.get(i).showGoods(chongjipackBeans.get(i));
			} else {
				goodsJpanels.get(i).showGoods(null);
			}
		}
		libao();
		libao1(chongjipackBeans.get(index));

//		if (!EverydayRechargeJframe.getEverydayRechargeJframe().isVisible()) {
//			FormsManagement.showForm(100);
//		}
	}

	private void libao() {
		JPanel view = (JPanel) paneList.getViewport().getView();
		view.removeAll();
		view.repaint();
		for (int i = 0; i < goodsJpanels.size(); i++) {
			EverydayRechargeGoodsJpanel vipGoodsJpanel = goodsJpanels.get(i);
			vipGoodsJpanel.addMouseListener(new MListener(i));
			view.add(vipGoodsJpanel);
			if(i==index){
				vipGoodsJpanel.setGoodPosition(1);
			}else{
				vipGoodsJpanel.setGoodPosition(-1);
			}
		}
		paneList.updateUI();
		paneList.invalidate();
		paneList.validate();
		paneList.repaint();
	}

	private void libao1(ChongjipackBean chongjipackBean) {
		JPanel view = (JPanel) paneList1.getViewport().getView();
		view.removeAll();
		view.repaint();

		int size = ChongjipackBean.getGoods(chongjipackBean.getPackgoods()).size();
		goodsJpanels1=null;
		getGoodsJpanels1(size);
		List<XXGDBean> goodsImpactGrade = ChongjipackBean.getGoods(chongjipackBean.getPackgoods());
		for (int i = 0; i < goodsJpanels1.size(); i++) {
			EverydayRechargeGoodsJpanel1 vipGoodsJpanel = goodsJpanels1.get(i);
			vipGoodsJpanel.showGoods(goodsImpactGrade.get(i));
			view.add(vipGoodsJpanel);
		}
		paneList1.updateUI();
		paneList1.invalidate();
		paneList1.validate();
		paneList1.repaint();
	}
	/**
	 * 刷新面板
	 */
	public void refreshPanel() {
		showGoods(chongjipackBeans);
	}

	private ImageIcon iconBack;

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
	public List<EverydayRechargeGoodsJpanel> getGoodsJpanels(int size) {
		if (goodsJpanels == null) {
			goodsJpanels = new ArrayList<>();
			for (int i = 0; i < size; i++) {
				goodsJpanels.add(new EverydayRechargeGoodsJpanel());
			}
		}
		return goodsJpanels;
	}
	public List<EverydayRechargeGoodsJpanel1> getGoodsJpanels1(int size) {
		if (goodsJpanels1 == null) {
			goodsJpanels1 = new ArrayList<>();
			for (int i = 0; i < size; i++) {
				goodsJpanels1.add(new EverydayRechargeGoodsJpanel1());
			}
		}
		return goodsJpanels1;
	}

	public void setGoodsJpanels(List<EverydayRechargeGoodsJpanel> goodsJpanels) {
		this.goodsJpanels = goodsJpanels;
	}

	public ImageIcon getIconBack() {
		return iconBack;
	}

	public void setIconBack(ImageIcon iconBack) {
		this.iconBack = iconBack;
	}


	public JScrollPane getPaneList() {
		if (paneList == null) {
			paneList = new JScrollPane();
			paneList.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
			paneList.getViewport().setOpaque(false);
			paneList.setOpaque(false);
			paneList.setBounds(60,50,450,170);
			paneList.setBorder(BorderFactory.createEmptyBorder());
			paneList.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
			this.add(paneList);
			JPanel jPanel = new JPanel();
			jPanel.setBackground(null);
			jPanel.setOpaque(false);
			jPanel.setBorder(null);
			paneList.setViewportView(jPanel);
			shuiPing=new ShuiPing(paneList);
		}
		if (paneList1 == null) {
			paneList1 = new JScrollPane();
			paneList1.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
			paneList1.getViewport().setOpaque(false);
			paneList1.setOpaque(false);
			paneList1.setBounds(83,200,400,110);
			paneList1.setBorder(BorderFactory.createEmptyBorder());
			paneList1.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
			this.add(paneList1);
			JPanel jPanel = new JPanel();
			jPanel.setBackground(null);
			jPanel.setOpaque(false);
			jPanel.setBorder(null);
			paneList1.setViewportView(jPanel);
			shuiPing1=new ShuiPing(paneList1);
		}
		return paneList;
	}
	public VipShopBtn getLeftButton() {
		if (leftButton == null) {
			leftButton = new VipShopBtn("inkImg/new/gift-left-btn.png", 1, 64, this);
			leftButton.setBounds(25,120,17,35);
		}
		return leftButton;
	}

	// 得到向右滑动按钮
	public VipShopBtn getRightButton() {
		if (rightButton == null) {
			rightButton = new VipShopBtn("inkImg/new/gift-right-btn.png", 1, 65, this);
		}
		rightButton.setBounds(525,120,17,35);
		return rightButton;
	}
	public VipShopBtn getLeftButton1() {
		if (leftButton1 == null) {
			leftButton1 = new VipShopBtn("inkImg/new/gift-left-btn.png", 1, 66, this);
			leftButton1.setBounds(60,245,17,35);
		}
		return leftButton1;
	}
	public VipShopBtn getRightButton1() {
		if (rightButton1 == null) {
			rightButton1 = new VipShopBtn("inkImg/new/gift-right-btn.png", 1, 67, this);
		}
		rightButton1.setBounds(490,245,17,35);
		return rightButton1;
	}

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
			for(int i=0;i<goodsJpanels.size();i++){
				if(i==index){
					goodsJpanels.get(i).setGoodPosition(1);
				}else{
					goodsJpanels.get(i).setGoodPosition(-1);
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
	public void setPaneList(JScrollPane paneList) {
		this.paneList = paneList;
	}

	public List<EverydayRechargeGoodsJpanel> getGoodsJpanels() {
		return goodsJpanels;
	}

	public List<EverydayRechargeGoodsJpanel1> getGoodsJpanels1() {
		return goodsJpanels1;
	}

	public void setGoodsJpanels1(List<EverydayRechargeGoodsJpanel1> goodsJpanels1) {
		this.goodsJpanels1 = goodsJpanels1;
	}

	public JScrollPane getPaneList1() {
		return paneList1;
	}

	public void setPaneList1(JScrollPane paneList1) {
		this.paneList1 = paneList1;
	}

	public List<ChongjipackBean> getChongjipackBeans() {
		return chongjipackBeans;
	}

	public void setChongjipackBeans(List<ChongjipackBean> chongjipackBeans) {
		this.chongjipackBeans = chongjipackBeans;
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

	public int getIndex() {
		return index;
	}

	public void setIndex(int index) {
		this.index = index;
	}
}
