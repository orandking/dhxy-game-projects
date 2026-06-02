package org.come.control;

import org.come.Frame.AddFriendJframe;
import org.come.action.FromServerAction;
import org.come.bean.Role_bean;
import org.come.socket.AgreementUtil;
import org.come.until.GsonUtil;

public class SearcahChatControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		// int wz = mes.indexOf("//");
		// if (wz == -1) {
		// return;
		// }
		// String type = mes.substring(0, wz);
		// String value = mes.substring(wz + 2);
		if (type.equals(AgreementUtil.searcahChatRoleId) || type.equals(AgreementUtil.searcahChatRoleName)) {
			// 好友角色ID搜索 //好友角色名称搜索
			Role_bean bean = GsonUtil.getGsonUtil().getgson().fromJson(mes, Role_bean.class);
			AgreementUtil.role_bean=bean;
			AddFriendJframe.getAddFriendJframe().getAddFriendJpanel().CF(bean);
		} else if (type.equals(AgreementUtil.searchChatRecorde)) {// 好友聊天记录

		}
	}

}
