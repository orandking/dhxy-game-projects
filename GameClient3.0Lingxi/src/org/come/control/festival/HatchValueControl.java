package org.come.control.festival;

import org.come.Frame.NPCJfram;
import org.come.action.FromServerAction;
import org.come.until.Util;

/**
 * 接收孵化值
 * 
 * @author Administrator
 * 
 */
public class HatchValueControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// 孵化值
		int hatch = Integer.parseInt(mes);
		// 面板显示孵化值
		NPCJfram.getNpcJfram().getNpcjpanel().getTestMes().setText(NPCJfram.getNpcJfram().getNpcjpanel().getNpcInfoBean().getTalks().get(Util.random.nextInt(NPCJfram.getNpcJfram().getNpcjpanel().getNpcInfoBean().getTalks().size())).getTalktext() + "\r\n孵化进度：" + hatch + "/50");
	}
}
