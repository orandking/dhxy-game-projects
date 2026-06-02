package org.come.control;

import org.come.action.FromServerAction;
import org.come.bean.RoleShow;
import org.come.until.GsonUtil;

import com.tool.image.ImageMixDeal;
import com.tool.image.ManimgAttribute;

public class UpRoleShowControl implements FromServerAction {
//	15841718789
	@Override
	public void controlMessFromServer(String mes, String type) {
		// 依据协议头进行划分方法
		RoleShow roleShow = GsonUtil.getGsonUtil().getgson().fromJson(mes, RoleShow.class);
		ManimgAttribute attribute=ImageMixDeal.huoquLogin(roleShow.getRolename());
		if (attribute!=null) {
			roleShow.setX(attribute.getRoleShow().getX());
			roleShow.setY(attribute.getRoleShow().getY());
			attribute.setRoleShow(roleShow);
			attribute.changeskin(null);
		}
	}
}
