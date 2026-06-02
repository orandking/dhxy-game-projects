package org.come.control;

import org.come.Frame.BoothBoxJframe;
import org.come.Frame.StallBuyJframe;
import org.come.action.FromServerAction;
import org.come.until.GsonUtil;

import com.tool.Stall.Stall;
import com.tool.image.ImageMixDeal;

public class StallControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		Stall stall = GsonUtil.getGsonUtil().getgson().fromJson(mes, Stall.class);
		if (stall.getRoleid().compareTo(ImageMixDeal.userimg.getRoleShow().getRole_id()) == 0) {
			BoothBoxJframe.getBoothboxjframe().getBoothboxjpanel().shuaxing(stall);
		} else {
			StallBuyJframe.getStallBuyJframe().getStallBuyJpanel().initstall(stall);
		}
	}

}
