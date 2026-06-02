package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;

import javax.swing.ImageIcon;

import org.come.Frame.CollectionJadeJframe;
import org.come.Frame.ExchangeValueJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.ExchangeValueJpanel;
import org.come.entity.Goodstable;
import org.come.until.AccessSuitMsgUntil;
import org.come.until.GoodsListFromServerUntil;

public class YuFuGoodsMouslisten implements MouseListener {

	private int goodPlace;// 物品的位置
	private ExchangeValueJpanel valueJpanel;

	public YuFuGoodsMouslisten(int goodPlace, ExchangeValueJpanel valueJpanel) {
		this.goodPlace = goodPlace;
		this.valueJpanel = valueJpanel;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mousePressed(MouseEvent e) {

		if (valueJpanel == null) {
			return;
		}

		// 判断是右键才可以点击
		if (e.getButton() == MouseEvent.BUTTON3) {
			// 获取这个物品
			Goodstable goodstable = GoodsListFromServerUntil.getGoodslist()[goodPlace + GoodsListFromServerUntil.Pagenumber * 24];
			// 判断这个物品不为空
			if (goodstable != null) {
				// 判断是不是九天玄玉这个物品
				if (goodstable.getType() == 505) {
					// 将图片放上去
					valueJpanel.getLabTzyf().setIcon(
							new ImageIcon(new ImageIcon("img/item/" + goodstable.getSkin() + ".png").getImage()
									.getScaledInstance(54, 51, 10)));
					// 默认兑换数量是一
					valueJpanel.getTextNum().setText("1");
					// 可以兑换的灵修值
					ExchangeValueJpanel.khdlxz = new BigDecimal(AccessSuitMsgUntil.exvalue);

					valueJpanel.getJadeorGoodstableBean().setType(6);
					valueJpanel.getJadeorGoodstableBean().setGoodstable(goodstable);
					valueJpanel.getJadeorGoodstableBean().setPartJade(null);
				} else {
					// 将图片放上去
					valueJpanel.getLabTzyf().setIcon(null);
					// 默认兑换数量是一
					valueJpanel.getTextNum().setText("");
					// 可以兑换的灵修值
					ExchangeValueJpanel.khdlxz = null;

					valueJpanel.getJadeorGoodstableBean().setType(0);
					valueJpanel.getJadeorGoodstableBean().setGoodstable(null);
					valueJpanel.getJadeorGoodstableBean().setPartJade(null);
				}
			}
		}
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// 位置
		int index = goodPlace + GoodsListFromServerUntil.Pagenumber * 24;

		if (GoodsListFromServerUntil.getGoodslist()[index] != null) {
			if (valueJpanel != null) {
				ExchangeValueJframe.getExchangeValueJframe().getValueJpanel().PaintingText(goodPlace);
			} else {
				CollectionJadeJframe.getCollectionJadeJframe().getJadeJpanel().PaintingText(goodPlace);
			}

			Goodstable goodstable = GoodsListFromServerUntil.getGoodslist()[index];
			ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
		}

	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		if (valueJpanel != null) {
			ExchangeValueJframe.getExchangeValueJframe().getValueJpanel().ClearText();
		} else {
			CollectionJadeJframe.getCollectionJadeJframe().getJadeJpanel().ClearText();
		}
		ZhuFrame.getZhuJpanel().cleargoodtext();
	}

}
