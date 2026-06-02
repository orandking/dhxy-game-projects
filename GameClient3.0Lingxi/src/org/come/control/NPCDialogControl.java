package org.come.control;

import org.come.Frame.NPCJfram;
import org.come.action.FromServerAction;
import org.come.bean.NpcInfoBean;
import org.come.bean.NpcMenuBean;
import org.come.bean.NpcSureMenuBean;
import org.come.until.ControlNpcXmlUntil;
import org.come.until.UserMessUntil;

public class NPCDialogControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		NpcInfoBean infoBean = UserMessUntil.getnpc(mes);
		if (infoBean == null)
			return;
		ControlNpcXmlUntil.setNpcmenubean(new NpcMenuBean());
		ControlNpcXmlUntil.setSureBean(new NpcSureMenuBean());
		ControlNpcXmlUntil.setType(infoBean.getNpctable().getNpctype());
		try {
			ControlNpcXmlUntil.GetXmlPath("npcMenu.xml");
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		NPCJfram.getNpcJfram().getNpcjpanel().npc(ControlNpcXmlUntil.getNpcmenubean(), infoBean);
	}

}
