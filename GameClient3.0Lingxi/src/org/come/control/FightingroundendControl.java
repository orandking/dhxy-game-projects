package org.come.control;

import org.come.action.FromServerAction;

import come.tool.Fighting.FightingMixDeal;
import come.tool.handle.HandleState;

/**
 * 战斗回合结束
 * 
 * @author Administrator
 * 
 */
public class FightingroundendControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		String[] vs = mes.split("\\|");
		int fight = Integer.parseInt(vs[0]);
		if (FightingMixDeal.FightingNumber != fight)
			return;
		// 快速结束播放
		while (FightingMixDeal.State == HandleState.HANDLE_PLAY) {
			FightingMixDeal.PalyProgress(36);
		}
		System.out.println("战斗回合结束");
		FightingMixDeal.RoundDecision();
	}
}
