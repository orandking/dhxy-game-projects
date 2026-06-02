package org.come.npc;

import org.come.Frame.ZhuFrame;
import org.come.action.NpcMenuAction;

import com.tool.role.RoleData;

/**
 * 帮派进入
 * @author Administrator
 *
 */
public class GangInto implements NpcMenuAction{
	@Override
	public void menuControl(String type) {
		// TODO Auto-generated method stub
        //以后根据帮派等级修改地图id
		if (RoleData.getRoleData().getLoginResult().getGang_id()!=null&&RoleData.getRoleData().getLoginResult().getGang_id().intValue()!=0) {
			TP.tp(TP.scdoor(3000+"", 300, 3000),4);	
		}else {
			ZhuFrame.getZhuJpanel().addPrompt2("你还没有帮派");
		}
	}
}
