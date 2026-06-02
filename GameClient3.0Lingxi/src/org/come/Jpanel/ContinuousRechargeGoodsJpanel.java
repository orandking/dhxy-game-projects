package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import org.come.Frame.ZhuFrame;
import org.come.bean.ChongjipackBean;
import org.come.bean.XXGDBean;
import org.come.entity.Goodstable;
import org.come.mouslisten.VipGoodsMouselistener;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.CutButtonImage;
import org.come.until.EquipTool;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserMessUntil;

import com.tool.btn.VipShopBtn;
import com.tool.tcpimg.RichLabel;
import com.tool.tcpimg.UIUtils;

/**
 * HGC-2019-11-21 连续充值物品面板
 * 连续充值
 * @author Administrator
 * 
 */
public class ContinuousRechargeGoodsJpanel extends JPanel {

	/** 领取按钮 */
	private VipShopBtn getBtn;
	/** 达成条件 */

	private ChongjipackBean chongjipackBean;

	private RichLabel richLabel;

	/** 领取的总数量 */
	private int numMax;

	private JLabel libao;

	public ContinuousRechargeGoodsJpanel() {
		setPreferredSize(new Dimension(110, 150));
		setOpaque(false);
		setLayout(null);
		libao = new JLabel();
		libao.setIcon(CutButtonImage.getImage("inkImg/new/gift-icon.png", -1, -1));
		libao.setBounds(30 , 10, 69, 96);
		this.add(libao);
		getGetBtn();
		getRichLabel();
	}

	/**
	 * 兑换物品
	 */
	public void exchangeGoods() {
		if (chongjipackBean == null) {
			return;
		}
		if (GoodsListFromServerUntil.Surplussum("-1", "-1", numMax) < numMax) {
			ZhuFrame.getZhuJpanel().addPrompt2("你的背包不够");
			return;
		}
		String sendmes = Agreement.getAgreement().DayforweekgradesureAgreement("v" + chongjipackBean.getPackgradetype());
		SendMessageUntil.toServer(sendmes);
	}

	/**
	 * 展示连续充值数据
	 * 
	 * @param chongjipackBean
	 */
	public void showGoods(ChongjipackBean chongjipackBean) {
		this.chongjipackBean = chongjipackBean;
		if (chongjipackBean != null) {
			richLabel.setText("#K连续充值#R" + chongjipackBean.getPackgradetype() + "#K天");
			List<XXGDBean> goods = ChongjipackBean.getGoods(chongjipackBean.getPackgoods());
			numMax = 0;
			for (int i = 0; i < goods.size(); i++) {
				Goodstable goodstable = UserMessUntil.getgoodstable(goods.get(i).getId());
				if (EquipTool.isEquip(goodstable.getType())) {
					numMax+=goods.get(i).getSum();
				}else {
					numMax+=1;
				}
			}
		}
	}


	private ImageIcon iconBack;
	private int goodPosition=-1;
	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		super.paintComponent(g);
		if(goodPosition!=-1){
			g.setColor(Color.red);
			int w=getRichLabel().getWidth()+30,h=142;
			int x1=getRichLabel().getX()-10,x2=getRichLabel().getX()+w-71,y1=this.getY(),y2=y1+h;
			g.drawLine(x1, y1, x2, y1);// 上横线/
			g.drawLine(x1, y1, x1, y2);// 左竖线
			g.drawLine(x2, y1, x2, y2);// 右竖线
			g.drawLine(x1, y2, x2, y2);// 下横线
		}
	}



	public ImageIcon getIconBack() {
		return iconBack;
	}

	public void setIconBack(ImageIcon iconBack) {
		this.iconBack = iconBack;
	}

	public VipShopBtn getGetBtn() {
		if (getBtn == null) {
			getBtn = new VipShopBtn("inkImg/button/B12.png", 1, 2, this);
			getBtn.setBounds(this.getX()+30, this.getY()+120, 69, 24);
			this.add(getBtn);
		}
		return getBtn;
	}

	public void setGetBtn(VipShopBtn getBtn) {
		this.getBtn = getBtn;
	}

	public ChongjipackBean getChongjipackBean() {
		return chongjipackBean;
	}

	public void setChongjipackBean(ChongjipackBean chongjipackBean) {
		this.chongjipackBean = chongjipackBean;
	}

	public RichLabel getRichLabel() {
		if (richLabel == null) {
			richLabel = new RichLabel("#K连续充值#R21#K天", UIUtils.TEXT_FONT1);
			Dimension d = richLabel.computeSize(136);
			richLabel.setSize(d);
			richLabel.setPreferredSize(d);
			richLabel.setBounds(this.getX()+30, this.getY()+100, 120, 40);
			this.add(richLabel);
		}
		return richLabel;
	}

	public void setRichLabel(RichLabel richLabel) {
		this.richLabel = richLabel;
	}


	public int getNumMax() {
		return numMax;
	}

	public void setNumMax(int numMax) {
		this.numMax = numMax;
	}

	public int getGoodPosition() {
		return goodPosition;
	}

	public void setGoodPosition(int goodPosition) {
		this.goodPosition = goodPosition;
	}
}
