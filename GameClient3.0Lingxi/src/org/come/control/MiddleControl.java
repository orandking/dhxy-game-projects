package org.come.control;

import org.come.Frame.ActivityJframe;
import org.come.Frame.TesttaskJframe;
import org.come.action.FromServerAction;
import org.come.bean.LoginResult;
import org.come.bean.Middle;
import org.come.bean.PrivateData;
import org.come.until.FormsManagement;
import org.come.until.GsonUtil;

import com.tool.role.RoleData;

public class MiddleControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		Middle middle = GsonUtil.getGsonUtil().getgson().fromJson(mes, Middle.class);
		LoginResult loginResult = RoleData.getRoleData().getLoginResult();
		PrivateData data = RoleData.getRoleData().getPrivateData();
		loginResult.setTaskDaily(middle.getTaskDaily());
		data.setTaskComplete(middle.getTaskComplete());
		
		loginResult.setDaypaysum(middle.getDaypaysum());
		loginResult.setDaygetorno(middle.getDaygetorno());
		loginResult.setDayandpayorno(middle.getDayandpayorno());
		loginResult.setVipget(middle.getVipget());
		loginResult.setDayfirstinorno(middle.getDayfirstinorno());
		
		if (FormsManagement.getInternalForm2(40) != null) {
            if (FormsManagement.getframe(40).isVisible()) {
                ActivityJframe.getActivityJframe().getActivityJpanel().refreshView();
            }
        }
	}
}
