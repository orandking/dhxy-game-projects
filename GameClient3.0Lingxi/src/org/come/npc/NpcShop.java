package org.come.npc;

import java.util.List;

import org.come.Frame.NPCJfram;
import org.come.Frame.ShoppingBuyJframe;
import org.come.action.NpcMenuAction;
import org.come.model.Shop;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.FormsManagement;
import org.come.until.UserMessUntil;

public class NpcShop implements NpcMenuAction {

	@Override
	public void menuControl(String type) {
		// TODO Auto-generated method stub
		if (NPCJfram.getNpcJfram().getNpcjpanel().getMapMonsterBean() != null
				&& NPCJfram.getNpcJfram().getNpcjpanel().getMapMonsterBean().getRobottype() == 2) {
			String senmes = Agreement.getAgreement().clickMonstersAgreement(
					NPCJfram.getNpcJfram().getNpcjpanel().getMapMonsterBean().getI() + "");
			SendMessageUntil.toServer(senmes);
			return;
		}
		String npctype = NPCJfram.getNpcJfram().getNpcjpanel().getNpcInfoBean().getNpctable().getNpctype();
		if (npctype.equals("1106") || npctype.equals("515") || npctype.equals("605")) {
			String senmes = Agreement.getAgreement().BuyNPCGoodsAgreement(npctype);
			SendMessageUntil.toServer(senmes);
			return;
		}
		List<Shop> npcshop = UserMessUntil.getNpcshop().getNpcShopMap().get(npctype);
		ShoppingBuyJframe.getShoppingBuyJframe().getShoppingBuyJpanel().showshop(npcshop, npctype, null);
		FormsManagement.showForm(23);
	}

}
