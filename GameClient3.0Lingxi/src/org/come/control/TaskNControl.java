package org.come.control;

import org.come.action.FromServerAction;

import com.tool.ModerateTask.Hero;

public class TaskNControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		Hero.getHero().addTask(mes);		
	}

}
