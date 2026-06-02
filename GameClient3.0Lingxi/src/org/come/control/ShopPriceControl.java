package org.come.control;

import org.come.Frame.ShoppingBuyJframe;
import org.come.action.FromServerAction;

public class ShopPriceControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		String[] v=mes.split("\\|");
		if (v[0].equals("1")) {
			ShoppingBuyJframe.getShoppingBuyJframe().getShoppingBuyJpanel().priceSX(v[1], Long.parseLong(v[2]));
		}
	}

}
