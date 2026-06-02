package org.come.control;

import com.tool.pet.PetProperty;
import com.tool.role.BaseXingpans;
import com.tool.role.RoleProperty;
import org.come.Frame.AlchemyJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.ZhuJpanel;
import org.come.action.FromServerAction;
import org.come.entity.Goodstable;
import org.come.entity.RoleSummoning;
import org.come.mouslisten.GoodsMouslisten;
import org.come.mouslisten.PetAddPointMouslisten;
import org.come.until.FormsManagement;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.Music;
import org.come.until.UserMessUntil;
import org.come.xingpan.JframeXingBackMain;
import org.come.xingpan.JframeXingCardMain;
import org.come.xingpan.JpanelXingBackMain;
import org.come.xingpan.JpanelXingCardMain;
//修复召唤兽刷属性
public class LianyaoControl implements FromServerAction {
    @Override
    public void controlMessFromServer(String mes, String type) {
        /**
         * A炼妖
         */
        if(mes.startsWith("A")){
            int index = AlchemyJframe.getAlchemyjframe().getalchemyJpanel().getListpet().getSelectedIndex();
            RoleSummoning pet = UserMessUntil.getPetListTable().get(index);
            String V = mes.substring(1, 2);
            if("1".equals(V)){//炼妖
                pet.setAlchemynum(pet.getAlchemynum() + 1);
                pet.setLyk(mes.substring(2));
            }else if("2".equals(V)){//// 卧龙丹
                pet.setAlchemynum(0);
                pet.setLyk("");
            }else if("3".equals(V)){//龙凤石
                pet.setResistance(mes.substring(2));
            }
            ZhuFrame.getZhuJpanel().addPrompt("恭喜您，您的召唤兽炼化成功！！！");
            ZhuJpanel.setGoodstableAl(null);
            AlchemyJframe.getAlchemyjframe().getalchemyJpanel().getLabRefined().setIcon(null);
            // 更新面板
            PetAddPointMouslisten.showPetValue();
            // 刷新召唤兽抗性面板
            if (FormsManagement.getframe(58).isVisible()) {
                PetProperty.ShowQl(UserMessUntil.getChosePetMes());
            }
        }else if(mes.startsWith("B")){
            // 进行面板刷新
            PetAddPointMouslisten.showPetValue();
            Music.addyinxiao("战斗、站立、行走使用药品.mp3");// 药品使用监听
        }else if(mes.startsWith("H")){
            ZhuFrame.getZhuJpanel().addPrompt2("你的使用了"+mes.substring(1));
            PetAddPointMouslisten.showPetValue();
        }
    }
}

