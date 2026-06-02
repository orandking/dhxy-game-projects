package org.come.control;

import java.util.List;

import org.come.action.FromServerAction;
import org.come.entity.ChooseArea;
import org.come.entity.RegionResult;
import org.come.socket.Agreement;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;
import org.come.until.GsonUtil;

import com.google.gson.reflect.TypeToken;
import com.main.Main;

/**
 * HGC-2019-12-04
 * 
 * @author Administrator 返回区域信息
 */
public class RetareaControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		List<RegionResult> regionResultList = GsonUtil.getGsonUtil().getgson().fromJson(mes, new TypeToken<List<RegionResult>>() {
		}.getType());
		//原登录后返回区服信息改成登录后继续请求获取角色信息 313611232
		ChooseArea chooseArea = new ChooseArea();
		chooseArea.setQid(GameClient.tempreId.toString());
		chooseArea.setUid(Main.frame.getLoginJpanel().getLogin_uid());
		Main.frame.getLoginJpanel().setRa_id(GameClient.tempreId.toString());
		String sendmes = Agreement.getAgreement().uidAndQidForRoleAgreement(GsonUtil.getGsonUtil().getgson().toJson(chooseArea));
		SendMessageUntil.toServer(sendmes);
//		Main.frame.getLoginJpanel().framechange(1, regionResultList);
	}

}
