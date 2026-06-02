package org.come.until;

import org.come.bean.PrivateData;
import org.come.entity.RoleSummoning;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;

/**
 * @author 黄建彬
 * 当召唤兽的信息和人物角色的信息改变了，发送信息给服务器
 * 发送当前物品给服务器
 */
public class SendRoleAndRolesummingUntil {
	/**将改变的召唤兽信息发送给服务器*/
	public static void sendRoleSumming(RoleSummoning roleSummoning) {
		if (roleSummoning!=null) {// 当发送的召唤兽信息不为null的时候，发送给服务端
			String serverMes = Agreement.getAgreement().petchangeAgreement(GsonUtil.getGsonUtil().getgson().toJson(roleSummoning));
			SendMessageUntil.toServer(serverMes);
		}
	}
	/**修改玩家私密数据*/
	public static void sendRole(PrivateData data) {
		if (data!=null) {
			String serverMes = Agreement.getAgreement().rolePrivateAgreement(GsonUtil.getGsonUtil().getgson().toJson(data));
			SendMessageUntil.toServer(serverMes);
		}
	}

	//修复召唤兽刷属性
	public static void sendRoleSumming(String message) {
		if (message!=null) {
			String serverMes = Agreement.getAgreement().NewpetchangeAgreement(message);
			SendMessageUntil.toServer(serverMes);
		}
	}
}
