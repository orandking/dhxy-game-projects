package org.skill.btn;
import com.tool.btn.MoBanBtn;
import com.tool.role.RoleData;
import come.tool.JDialog.TiShiUtil;
import org.come.Frame.OptionsJframe;
import org.come.Frame.ZhuFrame;
import org.come.bean.Skill;
import org.come.until.FormsManagement;
import org.come.until.UserMessUntil;
import org.skill.frame.FMSkillXlFrame;
import org.skill.panel.SkillFMGatePanel;
import org.skill.panel.SkillFMPanel;

import java.awt.*;
import java.awt.event.MouseEvent;
public class SkillFMBtn extends MoBanBtn {
    private int typeBtn;
    private SkillFMGatePanel skillFMGatePanel;
    private SkillFMPanel skillFMPanel;
    private String skillid;
    private String sl = "0";

    public SkillFMBtn(String iconpath, int type, Color[] colors, String text, Font font, int typeBtn, SkillFMGatePanel skillFMGatePanel, SkillFMPanel skillFMPanel) {
        super(iconpath, type, colors);
        setText(text);
        setFont(font);
        setHorizontalTextPosition(0);
        setVerticalTextPosition(0);
        setTypeBtn(typeBtn);
        this.skillFMGatePanel = skillFMGatePanel;
        this.skillFMPanel = skillFMPanel;
    }
    public void chooseyes() {
    }
    public void chooseno() {
    }
    public void nochoose(MouseEvent e) {
        if (this.typeBtn == 1) {
            if (RoleData.getRoleData().getLoginResult().getTurnAround() == 4) {
                this.skillFMPanel.selectSkills();
            } else {
                ZhuFrame.getZhuJpanel().addPrompt2("你的角色尚未飞升，无法选择法门！！！");
            }
        } else if (this.typeBtn == 2) {
            if (RoleData.getRoleData().getLoginResult().getSelectfm() != null) {
                if (!RoleData.getRoleData().getLoginResult().getSelectfm().equals("")) {
                    OptionsJframe.getOptionsJframe().getOptionsJpanel().showBox(TiShiUtil.FmReset, Integer.valueOf(1), "你确定要重置法门吗？");
                } else {
                    ZhuFrame.getZhuJpanel().addPrompt2("你还没有选中法门！！！");
                }
            } else {
                ZhuFrame.getZhuJpanel().addPrompt2("你还没有选中法门！！！");
            }
        } else if (this.typeBtn == 3) {
            if (this.skillid != null) {
                Skill skill = UserMessUntil.getSkillId(this.skillid);
                FMSkillXlFrame.getFMSkillXlFrame().getFmSkillXlPanel().panelGetData(skill, this.sl);
                FormsManagement.showForm(603);
            } else {
                ZhuFrame.getZhuJpanel().addPrompt2("选择修炼的法门技能！！！");
            }
        }
    }

    public int getTypeBtn() {
        return this.typeBtn;
    }

    public void setTypeBtn(int typeBtn) {
        this.typeBtn = typeBtn;
    }

    public String getSkillid() {
        return this.skillid;
    }

    public void setSkillid(String skillid) {
        this.skillid = skillid;
    }

    public String getSl() {
        return this.sl;
    }

    public void setSl(String sl) {
        this.sl = sl;
    }
}

