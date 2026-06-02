package org.come.control;

import java.util.ArrayList;
import java.util.List;

import com.google.gson.reflect.TypeToken;
import org.come.Frame.EveryDayOddsJframe;
import org.come.action.FromServerAction;
import org.come.bean.ChongjipackBean;
import org.come.until.GsonUtil;

/**
 * 每日特惠
 * 
 * @author Administrator
 * 
 */
public class DayforonegetControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
//		System.out.println(mes);
//		{"id":34,"packtype":6,"packgradetype":1,"packgrade":"0","packgoods":"物品\u003d0\u002681306$1$100","getnumber":1,"datetime":"2020-4-10 20:17:4","canpaymoney":200000,"huitime":"2020-04-10"}
//		List<ChongjipackBean> chongjipackBeans = GsonUtil.getGsonUtil().getgson().fromJson(mes, new TypeToken<List<ChongjipackBean>>() {}.getType());
		ChongjipackBean chongjipackBean = GsonUtil.getGsonUtil().getgson().fromJson(mes, ChongjipackBean.class);
		List<ChongjipackBean> chongjipackBeans=new ArrayList<>();
		chongjipackBeans.add(chongjipackBean);
//		List<ChongjipackBean> chongjipackBeans = GsonUtil.getGsonUtil().getgson().fromJson(mes, new TypeToken<List<ChongjipackBean>>(){}.getType());
		EveryDayOddsJframe.getEveryDayOddsJframe().getEveryDayOddsJpanel().showGoods(chongjipackBeans);
	}

}
