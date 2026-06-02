package org.come.control;

import come.tool.Fighting.FightingMixDeal;
import come.tool.Fighting.Fightingimage;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.FrameMessageChangeJpanel;
import org.come.Jpanel.GameJpanel;
import org.come.action.FromServerAction;
import org.come.bean.NChatBean;
import org.come.socket.GameClient;
import org.come.until.GsonUtil;

import com.tool.image.ImageMixDeal;
import com.tool.image.ManimgAttribute;

import java.util.List;

public class NChatControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		NChatBean nChatBean = GsonUtil.getGsonUtil().getgson().fromJson(mes, NChatBean.class);
		if (nChatBean.getId() == 0 || nChatBean.getId() == 1) {
			ManimgAttribute attribute = ImageMixDeal.huoquLogin(nChatBean.getRole());
			if (attribute != null) {
				attribute.Dialogue(nChatBean.getMessage());
			}
		}else if (nChatBean.getId() == 8 || nChatBean.getId() == 9) {
//			GameJpanel.getGameJpanel().addBox(nChatBean.getMessage(), nChatBean.getId(), nChatBean.getSkin());
			ZhuFrame.getZhuJpanel().addPrompt4("#A"+nChatBean.getMessage());////获取物品提示
			return;
		}
		if(nChatBean.getId()!=20){
			if(((nChatBean.getId()==10||nChatBean.getId()==11)&& GameClient.isTiShi)||
					(nChatBean.getId()!=10&&nChatBean.getId()!=11)){
				FrameMessageChangeJpanel.addtext(nChatBean.getId(), nChatBean.getMessage(), nChatBean.getRoleId(), nChatBean.getRole());
			}
		}
		//战斗等待时间
		if(nChatBean.getId()==20||nChatBean.getId()==10){
			for (int i = FightingMixDeal.CurrentData.size() - 1; i >= 0; i--) {
				if(FightingMixDeal.CurrentData.get(i).getFightingManData().getCamp()==FightingMixDeal.camp&&
						(FightingMixDeal.CurrentData.get(i).getFightingManData().getId()==nChatBean.getRoleId().longValue()
						||(nChatBean.getPetId()!=null&&FightingMixDeal.CurrentData.get(i).getFightingManData().getId()==nChatBean.getPetId().longValue()))){
					FightingMixDeal.CurrentData.get(i).getFightingManData().setIsCaozuo(1);
				}
			}
		}
	}

}
