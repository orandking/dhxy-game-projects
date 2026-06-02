package org.come.bean;

import org.come.action.FromServerAction;
import org.come.bean.BindingReturn;
import org.come.entity.UserTable;
import org.come.login.BindAccountTipView;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.GsonUtil;

import com.main.Main;

/**
 * 绑定信息返回
 * 
 * @date
 */
public class Account_BindingControl implements FromServerAction {
	@Override
	public void controlMessFromServer(String mes, String type) {

		BindingReturn bindingReturn = GsonUtil.getGsonUtil().getgson().fromJson(mes, BindingReturn.class);

		String returnType = bindingReturn.getType();
		if ("accountError".equals(returnType)) {
			// 信息提示
			BindAccountTipView accountTipView = Main.frame.getLoginJpanel().getAreaView().getAccountTipView();
			if (accountTipView == null) {
				accountTipView = new BindAccountTipView(Main.frame.getLoginJpanel());
				accountTipView.setBounds(150, 220, 530, 160);
				Main.frame.getLoginJpanel().getAreaView().setAccountTipView(accountTipView);
				Main.frame.getLoginJpanel().getAreaView().add(accountTipView, 0);
			}
			accountTipView.setVisible(false);
			
			Main.frame.getLoginJpanel().getAreaView().getLabMsgTip().setText(bindingReturn.getMessage());
		} else if ("gobinding".equals(returnType)) {
			// 去绑定
			BindAccountTipView accountTipView = Main.frame.getLoginJpanel().getAreaView().getAccountTipView();
			if (accountTipView == null) {
				accountTipView = new BindAccountTipView(Main.frame.getLoginJpanel());
				accountTipView.setBounds(150, 220, 530, 160);
				Main.frame.getLoginJpanel().getAreaView().setAccountTipView(accountTipView);
				Main.frame.getLoginJpanel().getAreaView().add(accountTipView, 0);
			} else {
				accountTipView.setVisible(!accountTipView.isVisible());
			}
		} else if ("goGame".equals(returnType)) {
			BindAccountTipView accountTipView = Main.frame.getLoginJpanel().getAreaView().getAccountTipView();
			if (accountTipView == null) {
				accountTipView = new BindAccountTipView(Main.frame.getLoginJpanel());
				accountTipView.setBounds(150, 220, 530, 160);
				Main.frame.getLoginJpanel().getAreaView().setAccountTipView(accountTipView);
				Main.frame.getLoginJpanel().getAreaView().add(accountTipView, 0);
			}
			accountTipView.setVisible(false);
			// 进入游戏
			UserTable usertable = bindingReturn.getUsertable();
			String res = GsonUtil.getGsonUtil().getgson().toJson(usertable);
//			System.out.println("goGame:"+res);
			String sendmes = Agreement.getAgreement().Account_GologinAgreement(res);
			SendMessageUntil.toServer(sendmes);
		}
	}
}
