package org.come.npc;

import org.come.action.NpcMenuAction;
import org.come.model.Door;

/**
 * 回到长安城
 * 
 * @author Administrator
 * 
 */
public class Gotochangan implements NpcMenuAction {

	@Override
	public void menuControl(String type) {
		// TODO Auto-generated method stub

		Door door = new Door();
		door.setDoormap("1207");
		door.setDoorpoint("4294|2887");
		if (type.equals("我想去死牢探监")) {
			door.setDoormap("3312");
			door.setDoorpoint("2373|1737");
		} else if (type.equals("我想去地牢探监")) {
			door.setDoormap("3313");
			door.setDoorpoint("162|1734");
		} else if (type.equals("我想去天牢探监")) {
			door.setDoormap("3314");
			door.setDoorpoint("361|1657");
		}

		try {
			TP.tp(door,2);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
