package org.come.control;

import org.come.action.FromServerAction;
import org.come.until.GsonUtil;

import com.tool.Stall.StallBean;
import com.tool.image.ImageMixDeal;

public class StallStateControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		StallBean bean = GsonUtil.getGsonUtil().getgson().fromJson(mes, StallBean.class);
		ImageMixDeal.stall(bean);
	}

}
