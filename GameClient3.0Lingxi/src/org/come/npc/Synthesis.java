package org.come.npc;

import org.come.Frame.ForgeJframe;
import org.come.Frame.ShuxingzhuanyiJframe;
import org.come.action.NpcMenuAction;
import org.come.until.FormsManagement;

/**
 * 合成
 * 
 * @author Administrator
 * 
 */
public class Synthesis implements NpcMenuAction {

    @Override
    public void menuControl(String type) {

        if (type.equals("符石")) {
            FormsManagement.showForm(70);
        } else if (type.equals("炼化属性转移")||type.equals("炼器属性转移")) { //属性转移 313611232
            FormsManagement.HideForm(812);
            ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().setType(type);
            ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().remove();
            ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().getBtndazao().setText("转移");
            FormsManagement.showForm(812);
        }else {
            FormsManagement.HideForm(26);
            ForgeJframe.getForgejframe().getForgejpanel().setType(type);
            ForgeJframe.getForgejframe().getForgejpanel().remove();
            if (type.equals("我要炼器")) {
                for (int i = 0; i < ForgeJframe.getForgejframe().getJpanel().getTopTitle().length; i++) {
                    if (i == 0) {
                        ForgeJframe.getForgejframe().getJpanel().getTopTitle()[i].setText("仙器");
                        continue;
                    }
                    ForgeJframe.getForgejframe().getJpanel().getTopTitle()[i].setText("材料");
                }
                ForgeJframe.getForgejframe().getJpanel().getBtndazao().setText("炼器");
            } else if (type.equals("我要培养饰品")) {
                for (int i = 0; i < ForgeJframe.getForgejframe().getJpanel().getTopTitle().length; i++) {
                    if (i == 0) {
                        ForgeJframe.getForgejframe().getJpanel().getTopTitle()[i].setText("主饰品");
                        continue;
                    }
                    ForgeJframe.getForgejframe().getJpanel().getTopTitle()[i].setText("副饰品");
                }
                ForgeJframe.getForgejframe().getJpanel().getBtndazao().setText("培养");
            } else if (type.equals("我要重铸饰品")) {
                for (int i = 0; i < ForgeJframe.getForgejframe().getJpanel().getTopTitle().length; i++) {
                    if (i == 0) {
                        ForgeJframe.getForgejframe().getJpanel().getTopTitle()[i].setText("饰品");
                    } else {
                        ForgeJframe.getForgejframe().getJpanel().getTopTitle()[i].setText("矿石");
                    }
                }
                ForgeJframe.getForgejframe().getJpanel().getBtndazao().setText("重铸");
            } else {
                for (int i = 0; i < ForgeJframe.getForgejframe().getJpanel().getTopTitle().length; i++) {
                    ForgeJframe.getForgejframe().getJpanel().getTopTitle()[i].setText("物品");
                }
                ForgeJframe.getForgejframe().getJpanel().getBtndazao().setText("打造");
            }
            FormsManagement.showForm(26);
        }

    }

}
