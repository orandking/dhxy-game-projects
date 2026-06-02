package org.come.npc;

import org.come.Frame.ZhuFrame;
import org.come.action.NpcMenuAction;
import org.come.good.Medicine;
import org.come.until.UserData;

import com.tool.image.ImageMixDeal;

public class Sleep implements NpcMenuAction{

	@Override
	public void menuControl(String type) {
		// TODO Auto-generated method stub
		if (type.equals("江湖救急啊，请救救我和我的宝宝吧")) {
			HelpOthers();
		}else if (type.equals("我要住店(扣除2000银两)")) {
			Hotel();
		}
	}
    
	
  /**
	* 江湖郎中
	*/
	public void HelpOthers(){
		if (ImageMixDeal.userimg.getRoleShow().getGrade()>30) {
			ZhuFrame.getZhuJpanel().addPrompt2("不属救助范围内");
			return;
		}
		Medicine.Red(0, 100);
		Medicine.Blue(0, 100);
		
	}
	/**
	 * 酒店老板
	 */
	public void Hotel(){
		if (UserData.uptael(2000)) {
			Medicine.Red(0, 100);
			Medicine.Blue(0, 100);		
		}else {
			ZhuFrame.getZhuJpanel().addPrompt2("2000块都没有");
		}
	}
	
}
