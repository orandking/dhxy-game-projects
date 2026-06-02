package org.come.bean;

import org.come.action.FromServerAction;
import org.come.bean.AccountBinding;
import org.come.bean.GetServerStatues;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.GsonUtil;

import com.main.Main;

/**
 * 获取服务器状态返回
 * 
 * @date
 */
public class AreaStatuesControl implements FromServerAction {
	@Override
	public void controlMessFromServer(String mes, String type) {
		/** zrika 2020 0415 */
//		GetServerStatues serverStatues = GsonUtil.getGsonUtil().getgson().fromJson(mes, GetServerStatues.class);
//
//		String ip = serverStatues.getIp();
//		String port = serverStatues.getPort();
//		String statues = serverStatues.getStatues();
//
//		if ("close".equals(statues)) {
//			// 提示服务器已关闭
//			Main.frame.getLoginJpanel().getAreaView().getLabMsgTip().setText("该服务器正在维护!");
//			return;
//		}
//
//		// 连接游戏服务器
//		try {
//			SendMessageUntil.gameServerKey = ip + "|" + port;
//			SendMessageUntil.getClientUntil(ip, Integer.valueOf(port), "service");
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		AccountBinding accountBinding = new AccountBinding();
//		accountBinding.setType("getbinding");
//		accountBinding.setFlag(SendMessageUntil.account.getAc_flag());
//		String res = GsonUtil.getGsonUtil().getgson().toJson(accountBinding);
//		// 获取账号的绑定信息
//		String content = Agreement.getAgreement().Account_BindingAgreement(res);
//		SendMessageUntil.toServer(content);

	}
}
