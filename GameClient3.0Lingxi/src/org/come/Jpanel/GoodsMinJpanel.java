package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.come.Frame.TaobaoCourtMainJframe;
import org.come.model.Eshop;
import org.come.mouslisten.ShopingImgBorderMosulisten;
import org.come.until.CutButtonImage;

import com.tool.btn.ShopBuyBtn;
import com.tool.tcpimg.UIUtils;

/**
 * @author 黄建彬
 * @date : 2017年12月13日 下午4:41:29
 * 
 *       用来设置在线商城物品小面板
 */
public class GoodsMinJpanel extends JPanel {
	private JLabel buyCount, goodsImg, labBorder;// 购买金额,物品图片,背景框
	private ShopBuyBtn buyBtn; // 购买按钮
	private String name, // 商品名称
			value; // 商品价格

	private ShopingImgBorderMosulisten borderMosulisten;

	public GoodsMinJpanel(Eshop eshop) {

		this.setPreferredSize(new Dimension(802, 538));
		this.setLayout(null);
		this.setOpaque(false);

		borderMosulisten = new ShopingImgBorderMosulisten(eshop);
		name = eshop.getEshopname();
		value = eshop.getEshopprice() + "仙玉";
		// 设置控件信息
		buyBtn = new ShopBuyBtn("inkImg/cbg/goodskAJ.png", 1, "", 1, eshop);
		buyBtn.setBounds(0, 1, 130, 84);

		labBorder = new JLabel();
		labBorder.setBounds(130, 0, 77, 85);
		labBorder.setOpaque(false);
		labBorder.setIcon(CutButtonImage.getImage("inkImg/cbg/goodsk1.png", -1, -1));

		// 设置放置物品图片
		goodsImg = new JLabel();
		goodsImg.setBounds(130, 5, 75, 75);
		ImageIcon image = CutButtonImage.getImage("img/item/" + eshop.getEshopskin() + ".png", 75, 75);
		goodsImg.setIcon(image);
		goodsImg.addMouseListener(borderMosulisten);

		this.add(buyBtn);
		this.add(goodsImg);
		this.add(labBorder);
	}

	/** 清空数据 */
	public void clearView() {
		buyBtn.setBtn(0);
		buyBtn.setIcon(null);
		buyBtn.setText("");
		buyBtn.setEshop(null);
		goodsImg.setIcon(null);
		borderMosulisten.setEshop(null);
		labBorder.setIcon(null);
		name = "";
		value = "";
	}

	/** 获取物品数据展示在面板上 */
	public void addEshopMessage(Eshop eshop) {
		if (eshop == null) {
			return;
		}
		buyBtn.setEshop(eshop);
		buyBtn.setBtn(1);
		buyBtn.setText("");
		try {
			buyBtn.setIcons(CutButtonImage.cuts("inkImg/cbg/goodskAJ.png"));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		borderMosulisten.setEshop(eshop);
		if (TaobaoCourtMainJframe.getTaobaoCourtJframe().getTaobaoCourtMainJpanel().getTaobaoCourtCardJpanel().getShopOnlineJpanel().getShopType() == 11) {
			value = eshop.getEshopprice() + "积分";
		} else {
			value = eshop.getEshopprice() + "仙玉";
		}
		// value = (eshop.getEshopprice() + "仙玉");
		name = eshop.getEshopname();
		labBorder.setIcon(CutButtonImage.getImage("inkImg/cbg/goodsk1.png", -1, -1));
		goodsImg.setIcon(CutButtonImage.getImage("img/item/" + eshop.getEshopskin() + ".png", 75, 75));
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.setFont(UIUtils.TEXT_FONT);
		g.setColor(Color.black);
		// 商品名称
		g.drawString(name, 17, 34);
		g.setColor(Color.red);
		// 商品价格
		g.drawString(value, 31, 74);
	}

	public ShopBuyBtn getBuyBtn() {
		return buyBtn;
	}

	public void setBuyBtn(ShopBuyBtn buyBtn) {
		this.buyBtn = buyBtn;
	}

	public JLabel getBuyCount() {
		return buyCount;
	}

	public void setBuyCount(JLabel buyCount) {
		this.buyCount = buyCount;
	}

	public JLabel getGoodsImg() {
		return goodsImg;
	}

	public void setGoodsImg(JLabel goodsImg) {
		this.goodsImg = goodsImg;
	}

	public JLabel getLabBorder() {
		return labBorder;
	}

	public void setLabBorder(JLabel labBorder) {
		this.labBorder = labBorder;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public void setName(String name) {
		this.name = name;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public ShopingImgBorderMosulisten getBorderMosulisten() {
		return borderMosulisten;
	}

	public void setBorderMosulisten(ShopingImgBorderMosulisten borderMosulisten) {
		this.borderMosulisten = borderMosulisten;
	}

}
