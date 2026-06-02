package org.come.control.festival;

import org.come.Frame.ZhuFrame;
import org.come.action.FromServerAction;
import org.come.entity.Goodstable;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.GsonUtil;

import com.tool.image.ImageMixDeal;

/**
 * 接收孵蛋奖励
 * 
 * @author Administrator
 * 
 */
public class GiveGoodsControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		Goodstable goodstable = GsonUtil.getGsonUtil().getgson().fromJson(mes, Goodstable.class);
		if (goodstable.getRole_id().compareTo(ImageMixDeal.userimg.getRoleShow().getRole_id()) != 0) {
			return;
		}
		// 判断角色背包格数是否够
		int sum = GoodsListFromServerUntil.Surplussum(goodstable != null ? goodstable.getType() + "" : "6500", goodstable.getGoodsid().toString(), 1);
		if (sum > 0) {
			if (goodstable.getUsetime() == null)
				goodstable.setUsetime(1);
			goodstable.setStatus(0);
			GoodsListFromServerUntil.addGood(goodstable);
			ZhuFrame.getZhuJpanel().addPrompt2("元旦孵蛋成功，恭喜你获得" + goodstable.getGoodsname() + "！！！");
		}
		// 背包不够
		else {
			ZhuFrame.getZhuJpanel().addPrompt2("背包不足，自动丢弃" + goodstable.getGoodsname() + "！！！");
		}
	}
}
