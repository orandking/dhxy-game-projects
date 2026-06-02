package org.come.control;

import java.math.BigDecimal;

import org.come.Frame.BoothBoxJframe;
import org.come.Frame.OptionsJframe;
import org.come.Frame.TransJframe;
import org.come.action.FromServerAction;
import org.come.until.FormsManagement;

import come.tool.JDialog.TiShiUtil;

public class TransStateControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		// 请求交易0|角色名 同意交易1|角色名 取消交易2  锁定3 取消锁定4 确定5
		String[] vs = mes.split("\\|");
		int zhi = Integer.parseInt(vs[0]);
		// 玩家
		if (zhi == 0) {
			OptionsJframe.getOptionsJframe().getOptionsJpanel().
			showBox(TiShiUtil.trans, vs[1],"#G玩家#R" + vs[1] + "#G请求交易");
		} else if (zhi == 1) {
			if (BoothBoxJframe.getBoothboxjframe().isVisible()) {
				BoothBoxJframe.getBoothboxjframe().getBoothboxjpanel().QXJ();
			}
			TransJframe.getTransJframe().getTransJpanel().transReset(vs.length > 2 ? new BigDecimal(vs[2]) : null, vs[1]);
		} else if (zhi == 2) {
			TransJframe.getTransJframe().getTransJpanel().transClose(false);
			FormsManagement.HideForm(14);
		} else if (zhi == 3 || zhi == 4 || (zhi == 5 && vs.length == 2)) {
			TransJframe.getTransJframe().getTransJpanel().CState(zhi, vs[1]);
		} else if (zhi == 5) {
			TransJframe.getTransJframe().getTransJpanel().transClose(true);
			FormsManagement.HideForm(14);
		}
	}
}
