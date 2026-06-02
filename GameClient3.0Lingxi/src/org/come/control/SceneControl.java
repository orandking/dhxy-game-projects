package org.come.control;

import org.come.action.FromServerAction;

import com.tool.image.ImageMixDeal;

public class SceneControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		ImageMixDeal.upScene(mes);
	}
}
