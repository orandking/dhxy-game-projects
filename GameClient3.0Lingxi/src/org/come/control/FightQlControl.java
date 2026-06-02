package org.come.control;

import org.come.action.FromServerAction;
import org.come.until.GsonUtil;

import com.tool.btn.JpanelOnJalbelBtn;
import com.tool.role.Ql;
//点击人物抗性面板313611232
public class FightQlControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		
		try {
			if (mes==null||mes.equals("")) {
				return;
			}
			Ql ql = GsonUtil.getGsonUtil().getgson().fromJson(mes, Ql.class);
			JpanelOnJalbelBtn.testReflect(ql);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
