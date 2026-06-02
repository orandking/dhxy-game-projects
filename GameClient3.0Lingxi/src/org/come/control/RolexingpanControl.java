package org.come.control;

import com.tool.role.BaseXingpans;
import com.tool.role.RoleData;
import com.tool.role.RoleProperty;
import org.come.action.FromServerAction;
import org.come.entity.Goodstable;
import org.come.until.FormsManagement;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserMessUntil;
import org.come.xingpan.*;

import java.awt.*;
import java.math.BigDecimal;

/**
 * @class 类名:RolechangeControl 人物 星盘 修炼返回数据<br>
 */
public class RolexingpanControl implements FromServerAction {

    @Override
    public void controlMessFromServer(String mes, String type) {
        //修改LoginResult 中的数据
        BaseXingpans upXingpans = RoleProperty.getRoleProperty().upXingpans(mes.replaceAll("\"", ""));
        RoleProperty.ResetEw();

        if(upXingpans !=null){
            RoleData.getRoleData().getLoginResult().setXingpans(mes.replaceAll("\"", ""));
            if(FormsManagement.getInternalForm2(122)!=null){
                JpanelXingCardMain skillMainPanel = JframeXingCardMain.getJframeSummonEquipMain().getJpanelXingCardMain();
                skillMainPanel.serverRefreshView(upXingpans);
                if(FormsManagement.getInternalForm2(126)!=null){
                    XingBoxJpanel xingBoxJpanel = XingBoxJframe.xingBoxJframe().getXingBoxJpanel();
                    Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(51000+xingBoxJpanel.getChooseNum()));
                    int goodNum = GoodsListFromServerUntil.getGoodNum(goodstable.getGoodsid());
                    if(goodNum>0){
                        xingBoxJpanel.getShuliang().setForeground(Color.white);
                    }else{
                        xingBoxJpanel.getShuliang().setForeground(Color.red);
                    }
                    xingBoxJpanel.getShuliang().setText(""+goodNum);
                }
            }
            if(FormsManagement.getInternalForm2(121)!=null){
                JpanelXingBackMain skillMainPanel = JframeXingBackMain.getJframeSummonEquipMain().getJpanelXingBackMain();
                skillMainPanel.viewCultivateBtn1(upXingpans);
            }
        }
    }
}

