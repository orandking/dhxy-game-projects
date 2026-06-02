package org.come.npc;

import org.come.action.NpcMenuAction;

/**
 * 新手使者
 * @author Administrator
 *
 */
public class Npcgift implements NpcMenuAction{

	@Override
	public void menuControl(String type) {
		// TODO Auto-generated method stub	
//		if (ImageMixDeal.userimg.getLoginResult().getNewrole()==null||ImageMixDeal.userimg.getLoginResult().getNewrole()==0) {
//			ImageMixDeal.userimg.getLoginResult().setNewrole(1);
//			String mes = null;
//			try {
//				mes = Agreement.getAgreement().npcgiftAgreement("0");
//			} catch (Exception e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}	
//			SendMessageUntil.toServer(mes);		
//			ImageMixDeal.userimg.Dialogue("恭喜你获取了新人礼包！！");
//			 FrameMessageChangeJpanel.addtext(5, "恭喜你获取了新人礼包！！", null, null);
//		}else {
//			ImageMixDeal.userimg.Dialogue("不要这么贪心");
//			 FrameMessageChangeJpanel.addtext(5, "不要这么贪心", null, null);
//		}	
	}	
}
