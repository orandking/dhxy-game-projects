package org.come.Jpanel;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.tool.tcpimg.RichLabel;
import org.come.Frame.ZhuFrame;
import org.come.bean.ChongjipackBean;
import org.come.bean.PayvipBean;
import org.come.bean.XXGDBean;
import org.come.entity.Goodstable;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;

import com.tool.btn.VipShopBtn;
import com.tool.tcpimg.UIUtils;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserMessUntil;

/**
 * HGC-2019-11-21 VIP商品面板
 * 累充面板
 * @author Administrator
 * 
 */
public class VipGoodsJpanel extends JPanel {

	/**
	 * 领取按钮
	 */
	private VipShopBtn vipShopBtn;
	private RichLabel nameRich;
//	/** 描述 */
//	private RichLabel richLabel;
	/**
	 * 当前展示的物品
	 */
	private PayvipBean payvipBean;
	private JLabel libao;
	/** 最大数量 */
	private int maxNum;

	public VipGoodsJpanel() {
		setPreferredSize(new Dimension(135, 150));
		setOpaque(false);
		setLayout(null);
		libao = new JLabel();
		libao.setIcon(CutButtonImage.getImage("inkImg/new/gift-icon.png", -1, -1));
		libao.setBounds(30 , 10, 69, 96);
		this.add(libao);
		getVipShopBtn();
		getNameRich();
	}

	/**
	 * 展示物品
	 * 
	 * @param payvipBean
	 */
	public void showGoods(PayvipBean payvipBean) {
		this.payvipBean = payvipBean;
		maxNum = 0;
		if (payvipBean != null) {
//			richLabel.setText("#K" + payvipBean.getInstructiontext());
			nameRich.setText("#K累充#R"+payvipBean.getPaynum()+"#K元礼包");
//			if(payvipBean.getPaynum().intValue()>=20000){
//				nameRich.setBounds(this.getX()+13, this.getY()+90, 200, 30);
//			}
			List<XXGDBean> goods = ChongjipackBean.getGoods(payvipBean.getGivegoods());
			for (int i = 0; i < goods.size(); i++) {
				Goodstable goodstable = UserMessUntil.getgoodstable(goods.get(i).getId());
				if (goodstable == null) {
					continue;
				}
				maxNum += goods.get(i).getSum();
			}
		} else {
			vipShopBtn.setBtn(0);
		}
	}

	/**
	 * 兑换对应物品
	 */
	public void exchangeGoods() {
		if (payvipBean == null) {
			return;
		}
		if (GoodsListFromServerUntil.Surplussum("-1", "-1", maxNum) < maxNum) {
			ZhuFrame.getZhuJpanel().addPrompt2("你的背包不够");
			return;
		}
		String sendmes = Agreement.getAgreement().VipgradesureAgreement("v" + payvipBean.getGrade());
		SendMessageUntil.toServer(sendmes);
	}

	/**
	 * 移入移出
	 * 
	 * @author Administrator
	 * 
	 */
	class Mlistener implements MouseListener {
		
		private PayvipBean payvipBean;
		

		public Mlistener(PayvipBean payvipBean) {
			this.payvipBean = payvipBean;
		}

		@Override
		public void mouseClicked(MouseEvent e) {
			// TODO Auto-generated method stub

		}

		@Override
		public void mousePressed(MouseEvent e) {
			// TODO Auto-generated method stub

		}

		@Override
		public void mouseReleased(MouseEvent e) {
			// TODO Auto-generated method stub

		}

		@Override
		public void mouseEntered(MouseEvent e) {
			if(payvipBean == null)return;
			ZhuFrame.getZhuJpanel().creatgoodtext(payvipBean);
		}

		@Override
		public void mouseExited(MouseEvent e) {
			// TODO Auto-generated method stub
			FormsManagement.HideForm(24);
		}

		public PayvipBean getPayvipBean() {
			return payvipBean;
		}

		public void setPayvipBean(PayvipBean payvipBean) {
			this.payvipBean = payvipBean;
		}
		

	}
	public RichLabel getNameRich() {
		if (nameRich == null) {
			nameRich = new RichLabel("#K每日充值满#R1000#K元", UIUtils.TEXT_FONT1);
			Dimension d = nameRich.computeSize(136);
			nameRich.setSize(d);
			nameRich.setPreferredSize(d);
			nameRich.setBounds(this.getX()+15, this.getY()+90, 200, 30);
			this.add(nameRich);
		}
		return nameRich;
	}
	private ImageIcon iconBack;

	private ImageIcon iconGift, iconVip;
	private int goodPosition=-1;
	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		super.paintComponent(g);
		if(goodPosition!=-1){
			g.setColor(Color.red);
			int w=getNameRich().getWidth(),h=142;
			int x1=0,x2=getNameRich().getX()+w-90,y1=this.getY(),y2=y1+h;
//			if(payvipBean.getPaynum().intValue()>=20000){
//				x1=getNameRich().getX()-0;
//			}else{
				x1=getNameRich().getX()-15;
//			}
			g.drawLine(x1, y1, x2, y1);// 上横线/
			g.drawLine(x1, y1, x1, y2);// 左竖线
			g.drawLine(x2, y1, x2, y2);// 右竖线
			g.drawLine(x1, y2, x2, y2);// 下横线
		}
	}

	public VipShopBtn getVipShopBtn() {
		if (vipShopBtn == null) {
			vipShopBtn = new VipShopBtn("inkImg/button/B12.png", 1, 1, this);
			vipShopBtn.setBounds(this.getX()+30, this.getY()+120, 69, 24);
			this.add(vipShopBtn);
		}
		return vipShopBtn;
	}

	public void setVipShopBtn(VipShopBtn vipShopBtn) {
		this.vipShopBtn = vipShopBtn;
	}

	public ImageIcon getIconBack() {
		return iconBack;
	}

	public void setIconBack(ImageIcon iconBack) {
		this.iconBack = iconBack;
	}



	public ImageIcon getIconGift() {
		if (iconGift == null) {
			iconGift = new ImageIcon();
		}
		return iconGift;
	}

	public void setIconGift(ImageIcon iconGift) {
		this.iconGift = iconGift;
	}

	public ImageIcon getIconVip() {
		if (iconVip == null) {
			iconVip = new ImageIcon();
		}
		return iconVip;
	}

	public void setIconVip(ImageIcon iconVip) {
		this.iconVip = iconVip;
	}

	public PayvipBean getPayvipBean() {
		return payvipBean;
	}

	public void setPayvipBean(PayvipBean payvipBean) {
		this.payvipBean = payvipBean;
	}

	public int getGoodPosition() {
		return goodPosition;
	}

	public void setGoodPosition(int goodPosition) {
		this.goodPosition = goodPosition;
	}
}
