package org.come.control;

import java.util.Vector;

import org.come.Frame.JoinBangJframe;
import org.come.action.FromServerAction;
import org.come.bean.GangListBean;
import org.come.until.FormsManagement;
import org.come.until.GsonUtil;

/**
 * 我要加入帮派
 * 
 * @author Administrator
 */
public class GanglistControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		GangListBean gangListBean = GsonUtil.getGsonUtil().getgson().fromJson(mes, GangListBean.class);
		int size = JoinBangJframe.getJoinBangjframe().getJoinBangjpanel().getTableModel().getRowCount();
		for (int j = 0; j < size; j++) {
			JoinBangJframe.getJoinBangjframe().getJoinBangjpanel().getTableModel().removeRow(0);
		}
		if (gangListBean.getGangs().size() != 0) {
			for (int i = 0; i < gangListBean.getGangs().size(); i++) {
				Vector<String> veStrings = new Vector<String>();
				veStrings.add(gangListBean.getGangs().get(i).getGangname());
				veStrings.add(gangListBean.getGangs().get(i).getFounder());
				veStrings.add(gangListBean.getGangs().get(i).getGanggrade() + "");
				veStrings.add(gangListBean.getGangs().get(i).getGangnumber() + "");
				JoinBangJframe.getJoinBangjframe().getJoinBangjpanel().getTableModel().addRow(veStrings);
			}
			JoinBangJframe.getJoinBangjframe().getJoinBangjpanel().setGangs(gangListBean.getGangs());
		}
		FormsManagement.showForm(28);
	}
}
