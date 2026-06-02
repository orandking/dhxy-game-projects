package come.tool.JDialog;

import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;

/**
 * 藏宝阁购买确认
 * @author BigGreen
 *
 */
public class CBGBuyJDialog implements TiShiChuLi{

	@Override
	public void tipBox(boolean tishi, Object object) {
		if (tishi) {
			String sendmes = Agreement.getAgreement().goodsBuyAgreement(object + "");
        	SendMessageUntil.toServer(sendmes);
		}
	}
}
