package org.come.control;

import java.util.List;

import org.come.Frame.ContinuousRechargeJframe;
import org.come.Frame.QieHuanJframe;
import org.come.action.FromServerAction;
import org.come.bean.ChongjipackBean;
import org.come.until.GsonUtil;

import com.google.gson.reflect.TypeToken;

/**
 * 连续充值列表
 * 
 * @author Administrator
 * 
 */
public class DayforweekgradegetControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		List<ChongjipackBean> chongjipackBeans = GsonUtil.getGsonUtil().getgson().fromJson(mes, new TypeToken<List<ChongjipackBean>>() {
		}.getType());
//		ContinuousRechargeJframe.getContinuousRechargeJframe().getContinuousRechargeJpanel().showGoods(chongjipackBeans);
		QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getContinuousRechargeJpanel().showGoods(chongjipackBeans);
	}
}
