package org.come.control;

import org.come.Frame.IphoneVerifyFrame;
import org.come.action.FromServerAction;
import org.come.bean.PhoneNumberSGBean;
import org.come.until.GsonUtil;

/**
 * HGC--2019-11-13 获取手机号是否绑定
 * 
 * @author Administrator
 * 
 */
public class PhoneNumberIsNoGetControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		PhoneNumberSGBean numberSGBean = GsonUtil.getGsonUtil().getgson().fromJson(mes, PhoneNumberSGBean.class);
		IphoneVerifyFrame.getIphoneVerifyFrame().getIphoneVerifyPanel().judgePhone(numberSGBean);
	}
}
