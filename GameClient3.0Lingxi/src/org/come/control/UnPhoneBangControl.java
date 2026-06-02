package org.come.control;

import org.come.Frame.IphoneVerifyFrame;
import org.come.Frame.ZhuFrame;
import org.come.action.FromServerAction;

/**
 * HGC--2019-11-13 解绑手机号消息返回
 * 
 * @author Administrator
 * 
 */
public class UnPhoneBangControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		if ("1".equals(mes)) {
			ZhuFrame.getZhuJpanel().addPrompt2("安全码错误");
		} else if ("2".equals(mes)) {
			ZhuFrame.getZhuJpanel().addPrompt2("解绑的手机号不正确");// 该账户未绑定手机号
		} else if ("3".equals(mes)) {
			ZhuFrame.getZhuJpanel().addPrompt2("解绑成功");
			IphoneVerifyFrame.getIphoneVerifyFrame().getIphoneVerifyPanel().cleanText();
		}
	}
}
