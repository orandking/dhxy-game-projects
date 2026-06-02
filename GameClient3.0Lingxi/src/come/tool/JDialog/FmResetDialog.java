package come.tool.JDialog;

import com.tool.role.RoleData;
import org.come.Frame.ZhuFrame;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;

//法门重置 313611232
public class FmResetDialog
  implements TiShiChuLi {
    public void tipBox(boolean tishi, Object object) {
        if (tishi) {
            if (200000000L > RoleData.getRoleData().getLoginResult().getGold().longValue()) {
                ZhuFrame.getZhuJpanel().addPrompt2("你的银两不足以支付重置费用");
                return;
            }
            String mes = Agreement.getAgreement().rolechangeAgreement("F");
            SendMessageUntil.toServer(mes);
        }
    }
}
