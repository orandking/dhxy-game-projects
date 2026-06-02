package org.come.npc;

import org.come.action.NpcMenuAction;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;

/**
 * 我要加入帮派
 * 
 * @author Administrator
 */
public class GangInformation implements NpcMenuAction {
	@Override
	public void menuControl(String type) {
		try {
			String sendMes = Agreement.getAgreement().ganglistAgreement("aaaa");
			// 向服务器发送信息
			SendMessageUntil.toServer(sendMes);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
