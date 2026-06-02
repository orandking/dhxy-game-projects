package org.come.control;

import org.come.Frame.NPCJfram;
import org.come.action.FromServerAction;
import org.come.bean.NPCDialog;
import org.come.until.GsonUtil;

public class NPCDialogControl2 implements FromServerAction {
	
	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		
		NPCDialog npcDialog = GsonUtil.getGsonUtil().getgson().fromJson(mes, NPCDialog.class);
		if (npcDialog == null)
			return;
		
		NPCJfram.getNpcJfram().getNpcjpanel().npc(npcDialog);
	}

}
