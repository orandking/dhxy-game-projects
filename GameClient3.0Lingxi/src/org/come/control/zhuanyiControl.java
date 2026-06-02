package org.come.control;

import com.tool.btn.BaptizeBtn;
import com.tool.role.RoleData;
import com.tool.role.RoleProperty;
import org.come.Frame.*;
import org.come.Jpanel.NewRefiningJpanel;
import org.come.Jpanel.WashJpanel;
import org.come.action.FromServerAction;
import org.come.bean.QualityClBean;
import org.come.bean.zhuanyiBean;
import org.come.entity.Goodstable;
import org.come.entity.RefiningValue;
import org.come.mouslisten.TransmuteMouslisten;
import org.come.starcard.JframeStarCardMain;
import org.come.summonequip.JframeReclaimSkillMain;
import org.come.summonequip.JframeSummonEquipMain;
import org.come.summonequip.JpanelSummonEquipMain;
import org.come.until.AccessSuitMsgUntil;
import org.come.until.FormsManagement;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.GsonUtil;

import javax.swing.*;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

/**
 * 属性转移 313611232
 */
public class zhuanyiControl implements FromServerAction {

    @Override
    public void controlMessFromServer(String mes, String type) {
        QualityClBean clBean = GsonUtil.getGsonUtil().getgson().fromJson(mes, QualityClBean.class);
        if (clBean == null) {
            return;
        }
        ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().TH(clBean);
        List<RefiningValue> values =ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().values;
        Iterator iterator= values.iterator();
        while (iterator.hasNext()){
            RefiningValue rv=(RefiningValue)iterator.next();
            if(rv.getType()==0||rv.getType()==1){
                iterator.remove();
            }
        }
        JLabel[] jLabels =ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().jLabels;
        for (int i = 0; i < jLabels.length; i++) {
            jLabels[i].setIcon(null);
            jLabels[i].setVisible(false);
        }
        Goodstable[] goods= TransmuteMouslisten.goods2;
        goods[0].goodxh(1);
        if(goods[0].getUsetime()>=0){
            GoodsListFromServerUntil.Deletebiaoid(goods[0].getRgid());
        }
        TransmuteMouslisten.goods2[0] = null;
        TransmuteMouslisten.goods2[1] = null;
        ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().getGoodsListLabel()[24].setIcon(null);
        ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().getGoodsListLabel()[25].setIcon(null);
        RoleData.getRoleData().getLoginResult().setCodecard(RoleData.getRoleData().getLoginResult().getCodecard().subtract(ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().getMoney1()));
        ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().setXinayu(RoleData.getRoleData().getLoginResult().getCodecard());
        GoodDetailedJframe.getGoodDetailedJframe().getGoodDetailedJpanel().getYonghuXianyu().setText(RoleData.getRoleData().getLoginResult().getCodecard() + "");
        TaobaoCourtMainJframe.getTaobaoCourtJframe().getTaobaoCourtMainJpanel().getJadeNum().setText(RoleData.getRoleData().getLoginResult().getCodecard() + "");

        ZhuFrame.getZhuJpanel().addPrompt2("属性转移成功!");
//        FormsManagement.HideForm(812);
    }
}
