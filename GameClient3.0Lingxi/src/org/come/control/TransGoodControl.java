package org.come.control;

import org.come.Frame.TransJframe;
import org.come.action.FromServerAction;
import org.come.bean.GoodTrans2;
import org.come.until.GsonUtil;

public class TransGoodControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		GoodTrans2 goodTrans2 = GsonUtil.getGsonUtil().getgson().fromJson(mes, GoodTrans2.class);
		TransJframe.getTransJframe().getTransJpanel().changTransGood(goodTrans2);
	}

}
