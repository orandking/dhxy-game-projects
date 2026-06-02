package org.come.control;

import java.util.ArrayList;
import java.util.List;

import org.come.Frame.ZhuFrame;
import org.come.action.FromServerAction;

import com.tool.btn.VipShopBtn;
import org.come.until.Music;
import org.come.until.Util;

//TODO  51大转盘老虎机
public class ViconControl implements FromServerAction {

    @Override
    public void controlMessFromServer(String mes, String type) {
        Music.addbeijing(Util.mapmodel.getGamemap().getMusic() + ".mp3");
        String[] split = mes.split("\\|");
        List<VipShopBtn> btnListVicon = ZhuFrame.getZhuJpanel().getBtnListVicon();
        if(btnListVicon== null){
            btnListVicon = new ArrayList<>();
            ZhuFrame.getZhuJpanel().setBtnListVicon(btnListVicon);
        }
        S:for (int i = 0; i < split.length; i++) {
            String substring = split[i].substring(1);
            for (int j = 0; j < btnListVicon.size(); j++) {
                if(btnListVicon.get(j).getVicon().equals(substring)){
                    if(split[i].startsWith("R")){
                        btnListVicon.remove(j);
                        ZhuFrame.getZhuJpanel().remove(btnListVicon.get(j));
                    }
                    continue S;
                }
            }
            if(split[i].startsWith("A")){
                //隐藏幸运大转盘图标 313611232
//                VipShopBtn btn = new VipShopBtn("inkImg/button/vicon"+substring+".png", 1, 55, substring);
//                ZhuFrame.getZhuJpanel().add(btn);
//                btnListVicon.add(btn);
            }
        }
        boolean is = ZhuFrame.getZhuJpanel().getShowVipBtn().isIs();
        for (int i = 0; i < btnListVicon.size(); i++) {
            VipShopBtn vipShopBtn = btnListVicon.get(i);
            vipShopBtn.setBounds(15 + 125 * ((2+i) % 3), 2, vipShopBtn.getIcon().getIconWidth(), vipShopBtn.getIcon().getIconHeight());
            vipShopBtn.setVisible(!is);
        }
    }
}
