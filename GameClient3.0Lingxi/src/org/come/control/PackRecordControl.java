package org.come.control;

import java.util.List;

import org.come.Frame.AlreadyRecordedJframe;
import org.come.Jpanel.AlreadyRecordedJpanel;
import org.come.action.FromServerAction;
import org.come.until.UserMessUntil;

import com.tool.role.RoleData;

public class PackRecordControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String types) {
		// TODO Auto-generated method stub
		String cd = mes.substring(0, 1);
		String ab = mes.substring(1);
		int type = Integer.parseInt(cd);
		if (type == 0) {// 背包记录
		} else if (type == 1) {// 宝宝支援
		} else if (type == 2) {// 灵宝支援
		} else if (type == 3) {// 套装收录数量
		} else if (type == 4) {// 收录
			RoleData.getRoleData().getPackRecord().setCollect(ab);
			// 刷新面板
			AlreadyRecordedJframe.getAlreadyRecordedJframe().getRecordedJpanel().getListModel().removeAllElements();
			List<Integer> listSuit = RoleData.getRoleData().getPackRecord().accessCollect();
			AlreadyRecordedJpanel.suitNum = 0;
			if (listSuit != null && listSuit.size() > 0) {
				AlreadyRecordedJpanel.suitNum = listSuit.size();
				for (int i = 0; i < listSuit.size(); i++) {
					AlreadyRecordedJframe.getAlreadyRecordedJframe().getRecordedJpanel().getListModel().add(i, UserMessUntil.getAllSuit().getRolesuit().get(listSuit.get(i)).getSname());
				}
			}
		}
	}

}
