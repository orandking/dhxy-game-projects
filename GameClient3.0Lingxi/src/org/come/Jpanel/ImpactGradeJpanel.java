package org.come.Jpanel;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;

import org.come.Frame.ImpactGradeJframe;
import org.come.bean.ChongjipackBean;
import org.come.bean.XXGDBean;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;
import org.come.until.SrcollPanelUI;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.VipShopBtn;
import com.tool.role.RoleData;

/**
 * HGC-2019-11-22 冲级奖励主面板
 * 礼包中心
 * @author Administrator
 * 
 */
public class ImpactGradeJpanel extends JPanel {

	/**
	 * 免费冲级菜单按钮freeMenuBtn<br>
	 * 小资冲级菜单按钮smallMenuBtn<br>
	 * 豪华冲级菜单按钮luxuryMenuBtn<br>
	 */
	private VipShopBtn freeMenuBtn, smallMenuBtn, luxuryMenuBtn;
	private List<ImpactGradeGoodsJpanel> goodsJpanels;
	private List<ImpactGradeGoodsJpanel1> goodsJpanels1;
	private JScrollPane scrollPane;
	private JScrollPane scrollPane1;

	private List<ChongjipackBean> chongjipackBeans;

	public ShuiPing shuiPing =null;
	public ShuiPing shuiPing1 =null;
	private VipShopBtn leftButton,rightButton,leftButton1,rightButton1;
	public ImpactGradeJpanel() {
		setPreferredSize(new Dimension(574, 356));
		setOpaque(false);
		setLayout(null);

		// 关闭按钮事件
		FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/new/gift-close-btn.png", 1, 103);
		offBtn.setBounds(538, 10, 25, 25);
		this.add(offBtn);

		getFreeMenuBtn();
		getSmallMenuBtn();
		getLuxuryMenuBtn();
		getScrollPane();
		add(getLeftButton());
		add(getRightButton());
		add(getLeftButton1());
		add(getRightButton1());


	}

	/** 1.免费 2 小资 3土豪 */
	private int typeMenu = -1;

	public void changeMenuBtn(int type) {
		if (type == -1) {
			type = 1;
		}
		
		typeMenu = type;
		index=0;
		goodsJpanels=null;
//		shuiPing.leftmove();
		try {
			if (typeMenu == 1) {
				freeMenuBtn.setIcons(CutButtonImage.cuts("inkImg/button/B16.png"));
				smallMenuBtn.setIcons(CutButtonImage.cuts("inkImg/button/B17.png"));
				luxuryMenuBtn.setIcons(CutButtonImage.cuts("inkImg/button/B13.png"));
			} else if (typeMenu == 2) {
				freeMenuBtn.setIcons(CutButtonImage.cuts("inkImg/button/B15.png"));
				smallMenuBtn.setIcons(CutButtonImage.cuts("inkImg/button/B18.png"));
				luxuryMenuBtn.setIcons(CutButtonImage.cuts("inkImg/button/B13.png"));
			} else if (typeMenu == 3) {
				freeMenuBtn.setIcons(CutButtonImage.cuts("inkImg/button/B15.png"));
				smallMenuBtn.setIcons(CutButtonImage.cuts("inkImg/button/B17.png"));
				luxuryMenuBtn.setIcons(CutButtonImage.cuts("inkImg/button/B14.png"));
			}
			scrollPane.getVerticalScrollBar().setValue(21);
			getGoods();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void getGoods() {
		// (注:type 表示等级 1.免费 2 小资 3土豪)
		if (typeMenu == -1)
			return;
		String sendmes = Agreement.getAgreement().chongjipackgetAgreement(typeMenu + "");
		SendMessageUntil.toServer(sendmes);
	}
	private int index=0;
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
					goodsJpanels.add(new ImpactGradeGoodsJpanel());
				}
				if(ImpactGradeGoodsJpanel.checkYesOrNo(split, typeMenu == 1 ? "4" : "5", chongjipackBeans.get(i).getPackgradetype()+"")){
					goodsJpanels.get(i).getNameRich().setText(chongjipackBeans.get(i).getPackgrade());
					goodsJpanels.get(i).getGetBtn().setBtn(-1);
					goodsJpanels.get(i).getGetBtn().setIcon(CutButtonImage.getImage("inkImg/new/gift-received-btn.png", -1, -1));
				} else {
					goodsJpanels.get(i).getGetBtn().setBtn(1);
					try {
						goodsJpanels.get(i).getNameRich().setText(chongjipackBeans.get(i).getPackgrade());
						goodsJpanels.get(i).getGetBtn().setIcons(CutButtonImage.cuts("inkImg/new/gift-receive-btn.png"));
					} catch (Exception e) {
						// TODO Auto-generated catch block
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
		addGoods();
	}
	private void libao() {
		JPanel view = (JPanel) scrollPane.getViewport().getView();
		view.removeAll();
		view.repaint();
		for (int i = 0; i < goodsJpanels.size(); i++) {
			ImpactGradeGoodsJpanel vipGoodsJpanel = goodsJpanels.get(i);
			vipGoodsJpanel.addMouseListener(new MListener(i));
			view.add(vipGoodsJpanel);
			if(i==index){
				goodsJpanels.get(i).setGoodPosition(1);
			}else{
				goodsJpanels.get(i).setGoodPosition(-1);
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

		int size = ChongjipackBean.getGoodsImpactGrade(chongjipackBean.getPackgoods()).size();
		goodsJpanels1=null;
		getGoodsJpanels1(size);
        List<XXGDBean> goodsImpactGrade = ChongjipackBean.getGoodsImpactGrade(chongjipackBean.getPackgoods());
        System.out.println(this.index+"物品详情:"+chongjipackBean.getPackgoods());
        for (int i = 0; i < goodsJpanels1.size(); i++) {
			ImpactGradeGoodsJpanel1 vipGoodsJpanel = goodsJpanels1.get(i);
			vipGoodsJpanel.showGoods(goodsImpactGrade.get(i));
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
	 * 滚动条添加物品
	 */
	public void addGoods() {
		if (!ImpactGradeJframe.getImpactGradeJframe().isVisible()) {
			FormsManagement.showForm(103);
		}
	}

	private ImageIcon iconBack;

	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		super.paintComponent(g);

		if (iconBack == null) {
			iconBack = CutButtonImage.getImage("inkImg/new/gift.png", 574, 356);
		}
		g.drawImage(iconBack.getImage(), 0, 0, 574, 356, this);

	}

	public VipShopBtn getFreeMenuBtn() {
		if (freeMenuBtn == null) {
			freeMenuBtn = new VipShopBtn("inkImg/button/B16.png", 1, 5, this);
			freeMenuBtn.setBounds(57, 14, 130, 35);
			this.add(freeMenuBtn);
		}
		return freeMenuBtn;
	}

	public void setFreeMenuBtn(VipShopBtn freeMenuBtn) {
		this.freeMenuBtn = freeMenuBtn;
	}

	public VipShopBtn getSmallMenuBtn() {
		if (smallMenuBtn == null) {
			smallMenuBtn = new VipShopBtn("inkImg/button/B17.png", 1, 6, this);
			smallMenuBtn.setBounds(57 + 132, 14, 130, 35);
//			this.add(smallMenuBtn);
		}
		return smallMenuBtn;
	}

	public void setSmallMenuBtn(VipShopBtn smallMenuBtn) {
		this.smallMenuBtn = smallMenuBtn;
	}

	public VipShopBtn getLuxuryMenuBtn() {
		if (luxuryMenuBtn == null) {
			luxuryMenuBtn = new VipShopBtn("inkImg/button/B13.png", 1, 7, this);
			luxuryMenuBtn.setBounds(57 + 132 * 2, 14, 130, 35);
//			this.add(luxuryMenuBtn);
		}
		return luxuryMenuBtn;
	}

	public void setLuxuryMenuBtn(VipShopBtn luxuryMenuBtn) {
		this.luxuryMenuBtn = luxuryMenuBtn;
	}

	public ImageIcon getIconBack() {
		return iconBack;
	}

	public void setIconBack(ImageIcon iconBack) {
		this.iconBack = iconBack;
	}


	public JScrollPane getScrollPane() {
		if (scrollPane == null) {
			// 属性滚动条
			scrollPane = new JScrollPane();
			scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
			scrollPane.getViewport().setOpaque(false);
			scrollPane.setOpaque(false);
			scrollPane.setBounds(60,50,453,170);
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

	public List<ImpactGradeGoodsJpanel> getGoodsJpanels(int size) {
		if (goodsJpanels == null) {
			goodsJpanels = new ArrayList<>();
			for (int i = 0; i < size; i++) {
				goodsJpanels.add(new ImpactGradeGoodsJpanel());
			}
		}
		return goodsJpanels;
	}
	public List<ImpactGradeGoodsJpanel1> getGoodsJpanels1(int size) {
		if (goodsJpanels1 == null) {
			goodsJpanels1 = new ArrayList<>();
			for (int i = 0; i < size; i++) {
				goodsJpanels1.add(new ImpactGradeGoodsJpanel1());
			}
		}
		return goodsJpanels1;
	}

	public void setGoodsJpanels(List<ImpactGradeGoodsJpanel> goodsJpanels) {
		this.goodsJpanels = goodsJpanels;
	}

	public int getTypeMenu() {
		return typeMenu;
	}

	public void setTypeMenu(int typeMenu) {
		this.typeMenu = typeMenu;
	}
	public VipShopBtn getLeftButton() {
		if (leftButton == null) {
			leftButton = new VipShopBtn("inkImg/new/gift-left-btn.png", 1, 60, this);
			leftButton.setBounds(25,120,17,35);
		}
		return leftButton;
	}

	// 得到向右滑动按钮
	public VipShopBtn getRightButton() {
		if (rightButton == null) {
			rightButton = new VipShopBtn("inkImg/new/gift-right-btn.png", 1, 61, this);
		}
		rightButton.setBounds(525,120,17,35);
		return rightButton;
	}
	public VipShopBtn getLeftButton1() {
		if (leftButton1 == null) {
			leftButton1 = new VipShopBtn("inkImg/new/gift-left-btn.png", 1, 62, this);
			leftButton1.setBounds(60,245,17,35);
		}
		return leftButton1;
	}
	public VipShopBtn getRightButton1() {
		if (rightButton1 == null) {
			rightButton1 = new VipShopBtn("inkImg/new/gift-right-btn.png", 1, 63, this);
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

	public List<ImpactGradeGoodsJpanel> getGoodsJpanels() {
		return goodsJpanels;
	}

	public List<ImpactGradeGoodsJpanel1> getGoodsJpanels1() {
		return goodsJpanels1;
	}

	public void setGoodsJpanels1(List<ImpactGradeGoodsJpanel1> goodsJpanels1) {
		this.goodsJpanels1 = goodsJpanels1;
	}

	public JScrollPane getScrollPane1() {
		return scrollPane1;
	}

	public void setScrollPane1(JScrollPane scrollPane1) {
		this.scrollPane1 = scrollPane1;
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
