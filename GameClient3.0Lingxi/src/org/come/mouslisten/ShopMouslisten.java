package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Frame.ZhuFrame;
import org.come.Jpanel.ShoppingBuyJpanel;
import org.come.entity.Goodstable;
import org.come.model.Shop;
import org.come.until.UserMessUntil;

public class ShopMouslisten implements MouseListener{
	
	private int shopPlace;//商品的位置0-23
	private ShoppingBuyJpanel shoppingBuyJpanel;
	public ShopMouslisten(int shopPlace,ShoppingBuyJpanel shoppingBuyJpanel) {
		this.shoppingBuyJpanel=shoppingBuyJpanel;
		this.shopPlace=shopPlace;
	}
	
	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
               		      
	}
	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub鼠标点击
        Shop shop=shoppingBuyJpanel.getShop(shopPlace);
		if (shop!=null) {	
			shoppingBuyJpanel.xuanzhong(shop,shopPlace);
		}
	
	}
	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub鼠标移入
		
		
		Shop shop=shoppingBuyJpanel.getShop(shopPlace);
		if (shop!=null) {
			String text=shop.getShoptext();
			Goodstable goodstable=UserMessUntil.getgoodstable(shop.getShopiid());
			if (goodstable!=null&&goodstable.getType()==112) {
			    shop.setValue(goodstable.getValue());
			}
			shoppingBuyJpanel.PaintingText(shopPlace);
	    	 ZhuFrame.getZhuJpanel().creatgoodtext(shop);	
			}
	}
	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub鼠标离开
		shoppingBuyJpanel.ClearText(shopPlace);
		ZhuFrame.getZhuJpanel().cleargoodtext();
	}
	public int getShopPlace() {
		return shopPlace;
	}
	public void setShopPlace(int shopPlace) {
		this.shopPlace = shopPlace;
	}
  
	
	

	
	
}
