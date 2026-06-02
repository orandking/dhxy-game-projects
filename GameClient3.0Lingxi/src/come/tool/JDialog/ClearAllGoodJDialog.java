package come.tool.JDialog;

import com.tool.btn.BaptizeBtn;
import org.come.Frame.ZhuFrame;
import org.come.bean.GoodsResultArrBean;
import org.come.entity.Goodstable;
import org.come.mouslisten.GoodsMouslisten;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.*;

import java.util.ArrayList;
import java.util.List;

/**
 * 一键清包
 * @author BIgGreen
 *
 */
public class ClearAllGoodJDialog implements TiShiChuLi{

	@Override
	public void tipBox(boolean tishi, Object object) {
		if (tishi) {
			clearAllBack();
		}
	}
	
	//TODO 清包  当前打开背包物品全部丢弃
	public void clearAllBack() {
		if(Util.isCanBuyOrno()){
            return;
        }
	    // 当前打开的背包号，从0开始计算
	    int page = GoodsListFromServerUntil.Pagenumber;
        List<Goodstable> ll=new ArrayList<>();
        for (int i = 0; i < 24; i++) {
            // 先判断这个物品是否已加锁
            Goodstable good = GoodsListFromServerUntil.getGoodslist()[i + (page * 24)];
            if (good == null)
                continue;
            if (good.getGoodlock() == 1) {
                ZhuFrame.getZhuJpanel().addPrompt("物品#G"+good.getGoodsname()+"#Y已加锁，不可丢弃");
                continue;
            }
            if (Goodtype.EquipmentType(good.getType()) != -1) {
                if (AccessSuitMsgUntil.getExtra(good.getValue(), BaptizeBtn.Extras[4]) != null) {
                    ZhuFrame.getZhuJpanel().addPrompt2("物品#G"+good.getGoodsname()+"#Y已镶嵌宝石无法丢弃");
                    continue;
                }
            }
            good.setUsetime(0);
            GoodsMouslisten.gooduse(good, 1);
            GoodsListFromServerUntil.Delete(i + (page * 24));
            GoodsMouslisten.goodreplace(-1, -1);
            ll.add(good);
        }
        //一键清包数据存储 313611232
        GoodsResultArrBean goodarr = new GoodsResultArrBean();
        goodarr.setList(ll);
        String sendmes = Agreement.getAgreement().deleteGoodsInfoAgreement(GsonUtil.getGsonUtil().getgson().toJson(goodarr));
        SendMessageUntil.toServer(sendmes);
    }
}
