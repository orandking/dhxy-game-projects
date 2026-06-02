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
import org.come.until.EquipTool;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserMessUntil;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * HGC-2019-11-21 连续充值物品面板
 * 连续充值
 * @author Administrator
 * 
 */
public class ContinuousRechargeGoodsJpanel1 extends JPanel {

	/**
	 * 物品Label
	 */
	private JLabel GoodsList;
	private JLabel GoodsListkuang;
	private JLabel goodsNums;
	private VipGoodsMouselistener mouselistener;


	public ContinuousRechargeGoodsJpanel1() {
		setPreferredSize(new Dimension(62, 85));
		setOpaque(false);
		setLayout(null);
		getGoodsNums();
		getGoodsList();
	}

	public void showGoods(XXGDBean bean) {
		Goodstable goodstable = UserMessUntil.getgoodstable(bean.getId());
		goodsNums.setVisible(true);
		goodsNums.setText(bean.getSum() + "");
		GoodsList.setIcon(GoodsListFromServerUntil.imgpath2(goodstable.getSkin()));
		getMouselistener().setGoodstable(goodstable);
	}

	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		super.paintComponent(g);
	}

	public JLabel getGoodsList() {
		if (GoodsList == null) {
			GoodsList = new JLabel();
			GoodsListkuang = new JLabel();
			GoodsList = new JLabel();
			GoodsList.setOpaque(false);
			GoodsList.setBounds(5, 36, 50, 50);
			GoodsList.addMouseListener(getMouselistener());
			this.add(GoodsList);
			GoodsListkuang = new JLabel();
			GoodsListkuang.setIcon(CutButtonImage.getImage("inkImg/new/gift-item-border.png", 55, 55));
			GoodsListkuang.setBounds(0, 30, 55, 55);
			this.add(GoodsListkuang);
		}
		return GoodsList;
	}

	public void setGoodsList(JLabel goodsList) {
		GoodsList = goodsList;
	}

	public JLabel getGoodsNums() {
		if (goodsNums == null) {
			goodsNums = new JLabel();
			goodsNums = new JLabel();
			goodsNums.setBounds(35, 33, 16, 16);
			goodsNums.setIcon(CutButtonImage.getImage("inkImg/background/S24.png", -1, -1));
			goodsNums.setVerticalTextPosition(SwingConstants.CENTER);
			goodsNums.setHorizontalTextPosition(SwingConstants.CENTER);
			goodsNums.setForeground(Color.GREEN);
			goodsNums.setFont(UIUtils.TEXT_FONT10);
			this.add(goodsNums);
		}
		return goodsNums;
	}

	public void setGoodsNums(JLabel goodsNums) {
		this.goodsNums = goodsNums;
	}




	public VipGoodsMouselistener getMouselistener() {
		if (mouselistener == null) {
			mouselistener = new VipGoodsMouselistener();
		}
		return mouselistener;
	}

	public void setMouselistener(VipGoodsMouselistener mouselistener) {
		this.mouselistener = mouselistener;
	}


}
