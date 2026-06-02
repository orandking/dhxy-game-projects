package org.come.control;

import org.come.action.FromServerAction;

import come.tool.BangBattle.BangFight;
import come.tool.BangBattle.BangTZ;
import come.tool.Fighting.FightingMixDeal;
import come.tool.handle.HandleState;

//帮战挑战
public class BangCControl implements FromServerAction{
	@Override
	public void controlMessFromServer(String mes,String type) {
		// TODO Auto-generated method stub
		//时间|队伍1|队伍2
		//人物1=人物2=人物3
		//名称&等级&角色id
		String[] v=mes.split("\\|");
		if (v.length>1&&FightingMixDeal.State==HandleState.USUAL) {
			BangFight.getBangFight().tz=new BangTZ(v);	
		}
	}
}
