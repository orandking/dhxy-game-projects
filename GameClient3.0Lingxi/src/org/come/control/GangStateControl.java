package org.come.control;

import org.come.action.FromServerAction;

import come.tool.BangBattle.BangFight;

public class GangStateControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		BangFight.getBangFight().init(mes);
	}

}
