package org.come.control;

import java.util.List;

import org.come.Frame.ImpactGradeJframe;
import org.come.action.FromServerAction;
import org.come.bean.ChongjipackBean;
import org.come.until.GsonUtil;

import com.google.gson.reflect.TypeToken;

public class ChongjipackgetControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		List<ChongjipackBean> chongjipackBeans = GsonUtil.getGsonUtil().getgson().fromJson(mes, new TypeToken<List<ChongjipackBean>>(){}.getType());

		ImpactGradeJframe.getImpactGradeJframe().getImpactGradeJpanel().showGoods(chongjipackBeans);
	}

}
