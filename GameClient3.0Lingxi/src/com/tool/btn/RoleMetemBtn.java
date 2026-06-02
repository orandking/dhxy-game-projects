package com.tool.btn;

import java.awt.event.MouseEvent;

import javax.swing.SwingConstants;

import org.come.Frame.RaceChangeMainJframe;
import org.come.Jpanel.RaceChangeMainJpanel;
import org.come.gltools.HuanPiConfig;
import org.come.until.CutButtonImage;

import com.tool.tcpimg.UIUtils;

public class RoleMetemBtn extends MoBanBtn {

    private RaceChangeMainJpanel roleMetempsychosisJpanel;
    private int caozuo;

    public RoleMetemBtn(String iconpath, int type, int caozuo, RaceChangeMainJpanel roleMetempsychosisJpanel) {
        super(iconpath, type);
        this.caozuo = caozuo;
        this.roleMetempsychosisJpanel = roleMetempsychosisJpanel;
        setHorizontalTextPosition(SwingConstants.CENTER);
        setVerticalTextPosition(SwingConstants.CENTER);
    }

    public RoleMetemBtn(String iconpath, int type, String text, int caozuo,
            RaceChangeMainJpanel roleMetempsychosisJpanel) {
        super(iconpath, type);
        this.caozuo = caozuo;
        this.roleMetempsychosisJpanel = roleMetempsychosisJpanel;
        setText(text);
        setFont(UIUtils.TEXT_HY16);
        setHorizontalTextPosition(SwingConstants.CENTER);
        setVerticalTextPosition(SwingConstants.CENTER);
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
        // TODO Auto-generated method stub
        RaceChangeMainJpanel raceChangeMainJpanel = RaceChangeMainJframe.getRaceChangeMainJframe()
                .getRaceChangeMainJpanel();
        switch (caozuo) {
        case 1:
            if (raceChangeMainJpanel.getRoleType() != 1 && raceChangeMainJpanel.getRoleType() != 2) {
                raceChangeMainJpanel.setRoleType(1);
                raceChangeMainJpanel.changSexNames();
            }
            changMenu(194);
            break;
        case 2:
            if (raceChangeMainJpanel.getRoleType() != 3 && raceChangeMainJpanel.getRoleType() != 4) {
                raceChangeMainJpanel.setRoleType(3);
                raceChangeMainJpanel.changSexNames();
            }
            changMenu(192);
            break;
        case 3:
            if (raceChangeMainJpanel.getRoleType() != 5 && raceChangeMainJpanel.getRoleType() != 6) {
                raceChangeMainJpanel.setRoleType(5);
                raceChangeMainJpanel.changSexNames();
            }
            changMenu(196);

            break;
        case 4:
            if (raceChangeMainJpanel.getRoleType() != 7 && raceChangeMainJpanel.getRoleType() != 8) {
                raceChangeMainJpanel.setRoleType(7);
                raceChangeMainJpanel.changSexNames();
            }
            changMenu(188);
            break;
        case 5:
            if (raceChangeMainJpanel.getRoleType() != 9 && raceChangeMainJpanel.getRoleType() != 10) {
                raceChangeMainJpanel.setRoleType(9);
                raceChangeMainJpanel.changSexNames();
            }
            changMenu(190);
            break;
        default:
            break;
        }

        raceChangeMainJpanel.reloadRace(raceChangeMainJpanel.getRoleType(), raceChangeMainJpanel.getNumber());
    }
//194=人族选中,192=魔族选中,196=仙族选中,188=鬼族选中,190=龙族选中
    //皮肤切换 313611232
    public void changMenu(int type) {
        try {
            if(HuanPiConfig.pifuType==1) {
                roleMetempsychosisJpanel.getMenuBtnHuman().setIcons(
                        CutButtonImage.cuts("inkImg/button/B" + (type == 194 ? 194 : 193) + ".png"));
                roleMetempsychosisJpanel.getMenuBtnInferno().setIcons(
                        CutButtonImage.cuts("inkImg/button/B" + (type == 192 ? 192 : 191) + ".png"));
                roleMetempsychosisJpanel.getMenuBtnImmortal().setIcons(
                        CutButtonImage.cuts("inkImg/button/B" + (type == 196 ? 196 : 195) + ".png"));
                roleMetempsychosisJpanel.getMenuBtnGhost().setIcons(
                        CutButtonImage.cuts("inkImg/button/B" + (type == 188 ? 188 : 187) + ".png"));
                roleMetempsychosisJpanel.getMenuBtnNagas().setIcons(
                        CutButtonImage.cuts("inkImg/button/B" + (type == 190 ? 190 : 189) + ".png"));
            }else{
                roleMetempsychosisJpanel.getMenuBtnHuman().setIcons(
                        CutButtonImage.cuts("img/xy2uiimg/一级选项卡_"+ (type == 194 ? "人族_选中" : "人族_未选中") + "_w84,h120.png"));
                roleMetempsychosisJpanel.getMenuBtnInferno().setIcons(
                        CutButtonImage.cuts("img/xy2uiimg/一级选项卡_" + (type == 192 ? "魔族_选中" : "魔族_未选中") + "_w84,h120.png"));
                roleMetempsychosisJpanel.getMenuBtnImmortal().setIcons(
                        CutButtonImage.cuts("img/xy2uiimg/一级选项卡_" + (type == 196 ? "仙族_选中" : "仙族_未选中") + "_w84,h120.png"));
                roleMetempsychosisJpanel.getMenuBtnGhost().setIcons(
                        CutButtonImage.cuts("img/xy2uiimg/一级选项卡_" + (type == 188 ? "鬼族_选中" : "鬼族_未选中") + "_w84,h120.png"));
                roleMetempsychosisJpanel.getMenuBtnNagas().setIcons(
                        CutButtonImage.cuts("img/xy2uiimg/一级选项卡_" + (type == 190 ? "龙族_选中" : "龙族_未选中") + "_w84,h120.png"));
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}
