package org.come.control;

import org.come.action.FromServerAction;
import org.come.login.RegisterView;

import com.main.Main;

public class PhoneNumberControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		String[] split = mes.split(",");
		if ("error".equals(split[0])) {
			Main.frame.getLoginJpanel().getLoginView().getRegisterView().getLabMsgTip().setText("手机号不正确");
		} else {
			RegisterView registerView = Main.frame.getLoginJpanel().getLoginView().getRegisterView();
//			registerView.setPhoneNum(split[1]);
//			registerView.setCodeNum(split[0]);
		}
	}
}
