package org.come.Jpanel;

import com.tool.btn.VipShopBtn;
import com.tool.tcpimg.RichLabel;
import com.tool.tcpimg.UIUtils;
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

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class EverydayRechargeGoodsJpanel1 extends JPanel {

	/** 图片 */
	private JLabel goodsImg;
	private JLabel GoodsListkuang;
	private JLabel goodsNum;
	private VipGoodsMouselistener mouselistener;


	public EverydayRechargeGoodsJpanel1() {
		this.setPreferredSize(new Dimension(62, 85));
		setOpaque(false);
		setLayout(null);
		getGoodsNum();
		getGoodsImg();
	}


	/** 展示物品 */
	public void showGoods(XXGDBean bean) {
		goodsImgsClear();
		Goodstable goodstable = UserMessUntil.getgoodstable(bean.getId());
		goodsNum.setText(bean.getSum() + "");
		goodsImg.setIcon(GoodsListFromServerUntil.imgpath2(goodstable.getSkin()));
		mouselistener.setGoodstable(goodstable);
		goodsNum.setVisible(true);
	}
	public void goodsImgsClear() {
		goodsNum.setText("");
		goodsNum.setVisible(false);
		goodsImg.setIcon(null);
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
	}

	public JLabel getGoodsImg() {
		if (goodsImg == null) {
			goodsImg = new JLabel();
			goodsImg.setOpaque(false);
			goodsImg.setBounds(5, 36, 50, 50);
			mouselistener = new VipGoodsMouselistener();
			goodsImg.addMouseListener(mouselistener);
			this.add(goodsImg);
			GoodsListkuang = new JLabel();
			GoodsListkuang.setIcon(CutButtonImage.getImage("inkImg/new/gift-item-border.png", 55, 55));
			GoodsListkuang.setBounds(0, 30, 55, 55);
			this.add(GoodsListkuang);
		}
		return goodsImg;
	}
	public void setGoodsImg(JLabel goodsImg) {
		this.goodsImg = goodsImg;
	}
	public JLabel getGoodsNum() {
		if (goodsNum == null) {
			goodsNum = new JLabel();
			goodsNum.setBounds(35, 33, 16, 16);
			goodsNum.setIcon(CutButtonImage.getImage("inkImg/background/S24.png", -1, -1));
			goodsNum.setVerticalTextPosition(SwingConstants.CENTER);
			goodsNum.setHorizontalTextPosition(SwingConstants.CENTER);
			goodsNum.setForeground(Color.GREEN);
			goodsNum.setFont(UIUtils.TEXT_FONT10);
			this.add(goodsNum);
		}
		return goodsNum;
	}

	public void setGoodsNum(JLabel goodsNum) {
		this.goodsNum = goodsNum;
	}

	public VipGoodsMouselistener getMouselistener() {
		return mouselistener;
	}

	public void setMouselistener(VipGoodsMouselistener mouselistener) {
		this.mouselistener = mouselistener;
	}


}
