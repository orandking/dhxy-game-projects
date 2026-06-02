package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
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
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserMessUntil;

import com.tool.btn.VipShopBtn;
import com.tool.tcpimg.RichLabel;
import com.tool.tcpimg.UIUtils;

public class EverydayRechargeGoodsJpanel extends JPanel {


	/** 领取按钮 */
	private VipShopBtn getBtn;

	private ChongjipackBean chongjipackBean;
	/**
	 * 充值条件nameRich<br>
	 * 
	 */
	private RichLabel nameRich;

	/** 最大数量 */
	private int maxNum;
	private JLabel libao;
	public EverydayRechargeGoodsJpanel() {
		this.setPreferredSize(new Dimension(135, 150));
		setOpaque(false);
		setLayout(null);
		libao = new JLabel();
		libao.setIcon(CutButtonImage.getImage("inkImg/new/gift-icon.png", -1, -1));
		libao.setBounds(30 , 10, 69, 96);
		this.add(libao);
		getGetBtn();
		getNameRich();
	}

	/**
	 * 兑换物品
	 */
	public void exchangeGoods() {
		if (chongjipackBean == null) {
			return;
		}
		if (GoodsListFromServerUntil.Surplussum("-1", "-1", maxNum) < maxNum) {
			ZhuFrame.getZhuJpanel().addPrompt2("你的背包不够");
			return;
		}
		String sendmes = Agreement.getAgreement().PaydaygradesureAgreement("v" + chongjipackBean.getPackgradetype());
		SendMessageUntil.toServer(sendmes);
	}

	/** 展示物品 */
	public void showGoods(ChongjipackBean chongjipackBean) {
		this.chongjipackBean = chongjipackBean;
		maxNum = 0;
		if (chongjipackBean != null) {
			nameRich.setText("#K每日充值满#R" + chongjipackBean.getCanpaymoney() + "#K元");
			List<XXGDBean> goods = ChongjipackBean.getGoods(chongjipackBean.getPackgoods());
			for (int i = 0; i < goods.size(); i++) {
				Goodstable goodstable = UserMessUntil.getgoodstable(goods.get(i).getId());
				if (goodstable == null) {
					continue;
				}
				maxNum += goods.get(i).getSum();
			}
		}
	}

	private int goodPosition=-1;
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		if(goodPosition!=-1){
			g.setColor(Color.red);
			int w=getNameRich().getWidth(),h=142;
			int x1=getNameRich().getX()-15,x2=getNameRich().getX()+w-90,y1=this.getY(),y2=y1+h;
			g.drawLine(x1, y1, x2, y1);// 上横线/
			g.drawLine(x1, y1, x1, y2);// 左竖线
			g.drawLine(x2, y1, x2, y2);// 右竖线
			g.drawLine(x1, y2, x2, y2);// 下横线
		}
	}


	public VipShopBtn getGetBtn() {
		if (getBtn == null) {
			getBtn = new VipShopBtn("inkImg/button/B12.png", 1, 3, this);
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

	public void setNameRich(RichLabel nameRich) {
		this.nameRich = nameRich;
	}


	public int getMaxNum() {
		return maxNum;
	}

	public void setMaxNum(int maxNum) {
		this.maxNum = maxNum;
	}

	public int getGoodPosition() {
		return goodPosition;
	}

	public void setGoodPosition(int goodPosition) {
		this.goodPosition = goodPosition;
	}
}
