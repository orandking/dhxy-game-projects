package org.come.npc;

import org.come.Frame.NPCJfram;
import org.come.action.NpcMenuAction;

/**
 * 打开技能学习列表
 * 
 * @author Administrator
 * 
 */
public class SkillLearnMsg implements NpcMenuAction {

	@Override
	public void menuControl(String type) {
		// TODO Auto-generated method stub
		NPCJfram.getNpcJfram().getNpcjpanel().showskill(Integer.parseInt(NPCJfram.getNpcJfram().getNpcjpanel().getNpctype()));
	}

}
