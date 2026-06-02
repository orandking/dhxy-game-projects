package org.come.until;

import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;

import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;

/**
 * 
 * @author 黄建彬 用来计算宝宝成长和生长的状态
 * 
 * 
 */

public class BabyUntil {
	public static void calculateBaby() {
		// 进行备孕期限
		babyBirth();
	}
	/**宝宝备孕的时候*/
	public static void babyBirth() {
		if (RoleData.getRoleData().getLoginResult().getHavebaby() > 0) {
			RoleData.getRoleData().getLoginResult().setHavebaby(RoleData.getRoleData().getLoginResult().getHavebaby() - 500);
			if (RoleData.getRoleData().getLoginResult().getHavebaby() <= 0) {
				String mesServer = Agreement.getAgreement().babyborn(" ");
				SendMessageUntil.toServer(mesServer);
				ImageMixDeal.userimg.Dialogue("生孩子啦！！！");
			}
		} else {
			// 宝宝产生的时间到了,告诉服务器产宝宝了，服务器返回抚养权选择问题
			String mesServer = Agreement.getAgreement().babyborn(" ");
			SendMessageUntil.toServer(mesServer);
			ImageMixDeal.userimg.Dialogue("生孩子啦！！！");
		}
	}
}
