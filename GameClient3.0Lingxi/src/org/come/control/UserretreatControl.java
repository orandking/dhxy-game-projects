package org.come.control;

import org.come.action.FromServerAction;

import com.tool.image.ImageMixDeal;

/**
 * 玩家退出
 * 
 * @author Administrator
 * 
 */
public class UserretreatControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		// 退出去的玩家信息
		String[] vs = mes.split("\\|");
		for (int i = 0; i < vs.length; i++) {
			ImageMixDeal.Playerimgmap.remove(vs[i]);
		}
	}
}
