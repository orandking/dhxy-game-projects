package come.tool.JDialog;

import org.come.Frame.ZhuFrame;
import org.come.entity.Goodstable;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.GoodsListFromServerUntil;

/**
 * 灵犀格开启确认
 * @author BigGreen
 *
 */
public class OpenLxJDialog implements TiShiChuLi{

	@Override
	public void tipBox(boolean tishi, Object object) {
		if (tishi) {
			for (int i = 0; i < GoodsListFromServerUntil.getGoodslist().length; i++) {
                Goodstable goodstable = GoodsListFromServerUntil.getGoodslist()[i];
                if (goodstable != null && goodstable.getGoodsid().longValue() == 66669) {
                	String sendmes = Agreement.getAgreement().LingXiAgreement("K&"+object);
                	SendMessageUntil.toServer(sendmes);
                	return;
                }
            }
			ZhuFrame.getZhuJpanel().addPrompt2("你的灵犀丹不够开启技能格所需的数量");
			return;
		}
	}
}
