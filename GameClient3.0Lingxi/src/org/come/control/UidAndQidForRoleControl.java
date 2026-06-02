package org.come.control;

import org.come.action.FromServerAction;
import org.come.entity.RoleTableList;
import org.come.until.GsonUtil;

import com.main.Main;

/**
 * HGC-2019-12-04 <br>
 * 协议头：UidAndQidForRole <br>
 * 选区后返回的角色集合
 * 
 * @author Administrator
 * 
 */
public class UidAndQidForRoleControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		RoleTableList roleTableList = GsonUtil.getGsonUtil().getgson().fromJson(mes, RoleTableList.class);
		Main.frame.getLoginJpanel().loginSuccess(roleTableList);

	}

}
