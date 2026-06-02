package org.come.Jpanel;

import com.tool.btn.FactionBtn;
import com.tool.btn.FormsOnOffBtn;

import javax.swing.*;
import java.awt.*;

/**
 * 帮派主面板 编号:48
 * 
 * @author HGC<br>
 * @time 2020年1月11日 上午10:12:59<br>
 * @class 类名:FactionMainJpanel<br>
 */
public class FactionMainJpanel extends JPanel {

    /**
     * 字段名:btnMenuPandect 帮派总览菜单按钮<br>
     * 字段名:btnMenuMember 帮派成员菜单按钮<br>
     * 字段名:btnMenuWar 帮派战报菜单按钮<br>
     */
    private FactionBtn btnMenuPandect, btnMenuMember, btnMenuWar;

    private FactionCardJpanel factionCardJpanel;
    FormsOnOffBtn offBtn;//皮肤切换 313611232

    public FormsOnOffBtn getOffBtn() {
        return offBtn;
    }

    public void setOffBtn(FormsOnOffBtn offBtn) {
        this.offBtn = offBtn;
    }

    public FactionMainJpanel() {
        setPreferredSize(new Dimension(662, 475));
        setOpaque(false);
        setLayout(null);

        // 关闭按钮事件
        offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 48);
        offBtn.setBounds(662 - 37, 10, 25, 25);
        this.add(offBtn);

        getBtnMenuMember();
        getBtnMenuPandect();
        getBtnMenuWar();
        factionCardJpanel = new FactionCardJpanel();
        factionCardJpanel.setBounds(0, 0, 662, 475);
        this.add(factionCardJpanel);
    }

    public FactionBtn getBtnMenuPandect() {
        if (btnMenuPandect == null) {
            btnMenuPandect = new FactionBtn("inkImg/button/B270.png", 1, 1, this);
            btnMenuPandect.setBounds(56, 15, 100, 35);
            this.add(btnMenuPandect);
        }
        return btnMenuPandect;
    }

    public void setBtnMenuPandect(FactionBtn btnMenuPandect) {
        this.btnMenuPandect = btnMenuPandect;
    }

    public FactionBtn getBtnMenuMember() {
        if (btnMenuMember == null) {
            btnMenuMember = new FactionBtn("inkImg/button/B267.png", 1, 2, this);
            btnMenuMember.setBounds(158, 15, 100, 35);
            this.add(btnMenuMember);
        }
        return btnMenuMember;
    }

    public void setBtnMenuMember(FactionBtn btnMenuMember) {
        this.btnMenuMember = btnMenuMember;
    }

    public FactionBtn getBtnMenuWar() {
        if (btnMenuWar == null) {
            btnMenuWar = new FactionBtn("inkImg/button/B269.png", 1, 3, this);
            btnMenuWar.setBounds(260, 15, 100, 35);
            this.add(btnMenuWar);
        }
        return btnMenuWar;
    }

    public void setBtnMenuWar(FactionBtn btnMenuWar) {
        this.btnMenuWar = btnMenuWar;
    }

    public FactionCardJpanel getFactionCardJpanel() {
        return factionCardJpanel;
    }

    public void setFactionCardJpanel(FactionCardJpanel factionCardJpanel) {
        this.factionCardJpanel = factionCardJpanel;
    }

}
