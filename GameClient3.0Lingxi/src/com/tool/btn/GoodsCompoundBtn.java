package com.tool.btn;

import com.tool.role.RoleData;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.GoodsCompoundJpanel;
import org.come.Jpanel.SummoningCompoundJpanel;
import org.come.bean.SuitOperBean;
import org.come.bean.SummonPetBean;
import org.come.entity.Goodstable;
import org.come.entity.PartJade;
import org.come.model.ItemExchange;
import org.come.model.petExchange;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.GsonUtil;
import org.come.until.UserMessUntil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;

/**物品兑换 313611232
 */
public class GoodsCompoundBtn extends MoBanBtn {

    private int caozuo;
    private GoodsCompoundJpanel compoundJpanel;

    public GoodsCompoundBtn(String iconpath, int type, Color[] colors, String text, Font font, int caozuo,
                            GoodsCompoundJpanel compoundJpanel) {
        super(iconpath, type, colors);
        setText(text);
        setFont(font);
        setVerticalTextPosition(SwingConstants.CENTER);
        setHorizontalTextPosition(SwingConstants.CENTER);
        this.caozuo = caozuo;
        this.compoundJpanel = compoundJpanel;
    }

    @Override
    public void chooseyes() {
        // TODO Auto-generated method stub

    }

    @Override
    public void chooseno() {
        // TODO Auto-generated method stub

    }

    @Override
    public void nochoose(MouseEvent e) {
        if (caozuo == 1) {
            int packNumber = GoodsListFromServerUntil.Surplussum("-1", "-1", 999);
            if (packNumber <= 1) {
                ZhuFrame.getZhuJpanel().addPrompt2("您的背包数量已满！！！");
                return;
            }
            ItemExchange itemExchange = compoundJpanel.getItemExchange();
            if (itemExchange == null) {
                ZhuFrame.getZhuJpanel().addPrompt2("没有选中物品");
                return;
            }
            if (RoleData.getRoleData().getLoginResult().getSavegold().compareTo(compoundJpanel.getMoney()) < 0) {
                ZhuFrame.getZhuJpanel().addPrompt2("金额不足");
                return;
            }
            String consume = itemExchange.getConsume();
            if (consume != null && !"".equals(consume)) {
                String[] split = consume.split("\\|");
                for (int i = 0; i < split.length; i++) {
                    if (split[i].startsWith("G")) {
                        String[] arrMoney = split[i].split("=");
                        Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(arrMoney[1]));
                        int needMum = Integer.parseInt(arrMoney[2]);//需要的数量
                        int goodNum = GoodsListFromServerUntil.getGoodNum(goodstable.getGoodsid());//拥有的数量
                        if (needMum > goodNum) {
                            ZhuFrame.getZhuJpanel().addPrompt2("兑换材料不足");
                            return;
                        }
                    }
                }
            }
            // 兑换物品
            SummonPetBean summonPetBean = new SummonPetBean();
            summonPetBean.setOpertype(3);
            summonPetBean.setPetid(new BigDecimal(itemExchange.geteId()));
            String mes = Agreement.getAgreement().summonpetAgreement(GsonUtil.getGsonUtil().getgson().toJson(summonPetBean));
            // 向服务器发送信息
            SendMessageUntil.toServer(mes);


        }
    }
}
