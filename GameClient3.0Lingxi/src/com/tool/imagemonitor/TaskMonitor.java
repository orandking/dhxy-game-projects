package com.tool.imagemonitor;

import come.tool.Fighting.FightingMove2;
import org.come.Frame.NPCJfram;
import org.come.Jpanel.NPCJpanel;

import com.tool.ModerateTask.TaskProgress;

public class TaskMonitor {

	/**任务怪监听*/
	public static void TaskCreeps(TaskProgress taskdata) {
		if (taskdata.getType()==1||taskdata.getType()==0) {
			NPCJpanel npcjpanel = NPCJfram.getNpcJfram().getNpcjpanel();
			npcjpanel.task(taskdata);
		}
	}
}
