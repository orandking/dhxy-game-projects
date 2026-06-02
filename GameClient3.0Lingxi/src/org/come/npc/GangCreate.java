package org.come.npc;

import java.math.BigDecimal;

import org.come.Frame.ZhuFrame;
import org.come.action.NpcMenuAction;
import org.come.until.FormsManagement;

import com.tool.role.RoleData;

public class GangCreate implements NpcMenuAction {

	@Override
	public void menuControl(String type) {
		// TODO Auto-generated method stub
		if (RoleData.getRoleData().getLoginResult().getGang_id() != null) {
			if (RoleData.getRoleData().getLoginResult().getGang_id().compareTo(BigDecimal.ZERO) == 0) {
				FormsManagement.showForm(25);
			} else {// 弹一个提示小框 你已经有帮派
				ZhuFrame.getZhuJpanel().addPrompt2("你已经有帮派了");
			}
		} else {
			FormsManagement.showForm(25);
		}

	}
}
