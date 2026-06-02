package org.come.bean;

import java.util.List;

import org.come.action.FromServerAction;
import org.come.bean.Account;
import org.come.bean.AccountAndArea;
import org.come.bean.OpenArea;
import org.come.socket.SendMessageUntil;
import org.come.until.GsonUtil;

import com.main.Main;

/**
 * 登录结果
 * 
 * @date
 */
public class Account_LoginControl implements FromServerAction {
	@Override
	public void controlMessFromServer(String mes, String type) {
//		AccountAndArea info = GsonUtil.getGsonUtil().getgson().fromJson(mes, AccountAndArea.class);
//		Account myAcc = info.getMyAcc();// 账号信息
//		SendMessageUntil.account = myAcc;
//		List<OpenArea> areaList = info.getAreaList();// 区域信息
//		Main.frame.getLoginJpanel().framechange(1, areaList);
	}

}
