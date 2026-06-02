package org.come.control;

import org.come.Frame.ShoppingBuyJframe;
import org.come.action.FromServerAction;
import org.come.bean.ShopGoodsBean;
import org.come.until.FormsManagement;
import org.come.until.GsonUtil;

public class ShopGoodsControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub

		ShopGoodsBean shopGoodsBean = GsonUtil.getGsonUtil().getgson().fromJson(mes, ShopGoodsBean.class);
		ShoppingBuyJframe.getShoppingBuyJframe().getShoppingBuyJpanel().getShopGoods(shopGoodsBean);
		FormsManagement.showForm(23);
	}

}
