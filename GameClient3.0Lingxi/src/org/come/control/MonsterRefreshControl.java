package org.come.control;

import org.come.action.FromServerAction;
import org.come.thread.LoadYeguaiRunnable;

/**
 * 刷怪
 * 
 * @author 黄建彬
 * 
 */
public class MonsterRefreshControl implements FromServerAction {
	@Override
	public void controlMessFromServer(String mes, String type) {
		LoadYeguaiRunnable.upMonster(mes, false);
	}

}
