package come.tool.JDialog;

import com.tool.btn.BaptizeBtn;
import org.come.Frame.ZhuFrame;
import org.come.bean.Bbuy;
import org.come.bean.GiveGoodsBean;
import org.come.entity.Goodstable;
import org.come.mouslisten.GoodsMouslisten;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.*;

/**
 * 一键回收绑玉 313611232
 * @author BIgGreen
 *
 */
public class HuiShouAllGoodJDialog implements TiShiChuLi{

	@Override
	public void tipBox(boolean tishi, Object object) {
		if (tishi) {
            huiShouAllBack();
		}
	}
	
	public void huiShouAllBack() {
		if(Util.isCanBuyOrno()){
            return;
        }
        Goodstable[]  Goodslist =GoodsListFromServerUntil.getGoodslist();
        int huishouNum =0;
        long huishouPrice=0;
        for(int i=0;i<Goodslist.length-1;i++){
            if(Goodslist[i] != null){
                Bbuy bbuy = UserMessUntil.getBbuy(Goodslist[i].getGoodsid());
                if (bbuy == null || (bbuy.getPrice2() == 0) ) {
                    continue;
                }
                //物品加锁不回收
                if (Goodslist[i].getGoodlock() == 1) {
                    continue;
                }
                //仙器回收特殊处理,只收78阶以上
                if(Goodtype.GodEquipment_xian(Goodslist[i].getType())){
                    if(!("7".equals(Goodslist[i].getValue().split("\\|")[0].split("=")[1]) ||  "8".equals(Goodslist[i].getValue().split("\\|")[0].split("=")[1]))){
                        continue;
                    }
                }
                //物品镶嵌宝石不回收
                if (Goodtype.EquipmentType(Goodslist[i].getType()) != -1) {
                    if (AccessSuitMsgUntil.getExtra(Goodslist[i].getValue(), BaptizeBtn.Extras[4]) != null) {
                        continue;
                    }
                }

                huishouNum++;
                huishouPrice+=bbuy.getPrice2();
                GiveGoodsBean givebean = new GiveGoodsBean();
                givebean.setType(2);
                givebean.setRgid(Goodslist[i].getRgid());
                givebean.setSum(Goodslist[i].getUsetime());
                String senmes = Agreement.getAgreement().giveAgreement(GsonUtil.getGsonUtil().getgson().toJson(givebean));
                SendMessageUntil.toServer(senmes);// 向服务器发送信息
            }
        }
        if(huishouNum==0){
            ZhuFrame.getZhuJpanel().addPrompt2("没有可回收的物品!");
            return;
        }
    }
}
