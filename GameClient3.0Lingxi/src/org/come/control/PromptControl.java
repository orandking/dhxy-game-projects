package org.come.control;

import org.come.Frame.ZhuFrame;
import org.come.action.FromServerAction;
import org.come.until.FormsManagement;
import org.come.xingpan.JframeXingBackMain;
import org.come.xingpan.JframeXingCardMain;
import org.come.xingpan.JpanelXingBackMain;
import org.come.xingpan.JpanelXingCardMain;

public class PromptControl implements FromServerAction {
//帮派等级升级成功
	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		// String v=mes.split("//")[1];
		ZhuFrame.getZhuJpanel().addPrompt2(mes);
		//星盘 313611232
		if(FormsManagement.getInternalForm2(122)!=null){
			JpanelXingCardMain skillMainPanel = JframeXingCardMain.getJframeSummonEquipMain().getJpanelXingCardMain();
			skillMainPanel.changeBigMenuLeftView1(skillMainPanel.getBigType());
		}
		if(FormsManagement.getInternalForm2(121)!=null){
			JpanelXingBackMain skillMainPanel = JframeXingBackMain.getJframeSummonEquipMain().getJpanelXingBackMain();
			skillMainPanel.viewCultivateBtn();
		}
	}

}
