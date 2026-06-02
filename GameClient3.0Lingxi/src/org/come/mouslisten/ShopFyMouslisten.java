package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JLabel;

import org.come.Jpanel.RewardHallJpanel;
import org.come.Jpanel.ShoppingBuyJpanel;


public class ShopFyMouslisten implements MouseListener{

	private JLabel jLabel;
	private ShoppingBuyJpanel buyJpanel;
	private RewardHallJpanel rewardHallJpanel;
	public ShopFyMouslisten() {
		// TODO Auto-generated constructor stub
	}
	
	public ShopFyMouslisten(JLabel jLabel,ShoppingBuyJpanel buyJpanel,RewardHallJpanel rewardHallJpanel) {
		super();
		this.jLabel=jLabel;
        this.buyJpanel=buyJpanel;
        this.rewardHallJpanel = rewardHallJpanel;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
		//购买界面
		if(buyJpanel != null){
			int i=0;
			if (jLabel.getText().equals("首页")) {
				i=0;
			}else if (jLabel.getText().equals("尾页")) {
				i=(buyJpanel.getShops().size()-1)/24;
			}else {
				i=Integer.parseInt(jLabel.getText())-1;
			}
			if (i!=buyJpanel.getIndex()) buyJpanel.ShoppingsetIcon(i);
		}
		//赏功堂界面
		if(rewardHallJpanel != null){
			int i=0;
			if (jLabel.getText().equals("首页")) {
				i=0;
			}else if (jLabel.getText().equals("尾页")) {
				i=(rewardHallJpanel.getListGoods().size()-1)/24;
			}else {
				i=Integer.parseInt(jLabel.getText())-1;
			}
			if (i!=rewardHallJpanel.getIndex()) rewardHallJpanel.ShoppingsetIcon(i);
		}
		
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	
}
