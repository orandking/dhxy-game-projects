package come.tool.JDialog;

import com.tool.btn.BaptizeBtn;
import org.come.Frame.ZhuFrame;
import org.come.bean.Bbuy;
import org.come.bean.GiveGoodsBean;
import org.come.entity.Goodstable;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.*;

/**
 * 删除角色提示 313611232
 * @author BIgGreen
 *
 */
public class ShanchuRoleJDialog implements TiShiChuLi{

	@Override
	public void tipBox(boolean tishi, Object object) {
		if (tishi) {
            shanchuBack(object);
		}
	}
	
	public void shanchuBack(Object object) {
        String sendmes = Agreement.getAgreement().deleteRoleAgreement(object.toString());
        SendMessageUntil.toServer(sendmes);
    }
}
