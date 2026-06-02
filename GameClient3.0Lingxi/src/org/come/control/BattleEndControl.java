package org.come.control;

import org.come.Frame.DreamlandTrialMainJframe;
import org.come.Jpanel.DreamlandTrialMainJpanel;
import org.come.action.FromServerAction;
import org.come.until.GsonUtil;

import come.tool.Fighting.FightingMixDeal;
import come.tool.FightingData.BattleEnd;
import come.tool.handle.HandleState;

public class BattleEndControl implements FromServerAction{

	private int fber=0;
	@Override
	public void controlMessFromServer(String mes,String type) {
		// TODO Auto-generated method stub
		BattleEnd battleEnd=GsonUtil.getGsonUtil().getgson().fromJson(mes,BattleEnd.class);
		if (FightingMixDeal.FightingNumber!=battleEnd.getFightingNumber()||FightingMixDeal.FightingNumber==-1)return;
		if (fber==battleEnd.getFightingNumber()) {return;}
		fber=battleEnd.getFightingNumber();
			
		//快速结束播放
		while (FightingMixDeal.State==HandleState.HANDLE_PLAY) {
			FightingMixDeal.PalyProgress(36);
		}
		FightingMixDeal.FightingEnd(battleEnd);
	}

}
