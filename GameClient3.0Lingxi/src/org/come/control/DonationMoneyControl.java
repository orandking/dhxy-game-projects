package org.come.control;

import org.come.action.NpcMenuAction;
import org.come.until.FormsManagement;

/**
 * npc捐钱
 * 
 * @author 黄建彬
 * 
 */
public class DonationMoneyControl implements NpcMenuAction {

	@Override
	public void menuControl(String type) {
		// 将面板现有的余额显示在面板上
		//DonationsJpanel.getCurrentSumMoney().setText(RoleData.getRoleData().getLoginResult().getGold().toString());
		FormsManagement.showForm(122);
	}

}
