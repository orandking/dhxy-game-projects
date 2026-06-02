package org.skill.panel;
import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;
import org.come.until.CutButtonImage;
import org.skill.btn.SkillFMBtn;

import javax.swing.*;
import java.math.BigDecimal;

public class SkillFMGatePanel extends JPanel {
    private SkillFMPanel[] skillFMPanels;
    private SkillFMBtn resetBtn;

    public SkillFMGatePanel() {
        setBounds(49, 78, 560, 350);
        setOpaque(false);
        setLayout(null);

        this.resetBtn = new SkillFMBtn(null, 1, UIUtils.COLOR_BTNPUTONG, "重置", UIUtils.TEXT_HY16, 2, this, null);
        this.resetBtn.setBounds(460, 305, 60, 26);
        add(this.resetBtn);
        try {
            this.resetBtn.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.resetBtn.setBtn(1);

        this.skillFMPanels = new SkillFMPanel[3];
        for (int i = 0; i < this.skillFMPanels.length; i++) {
            this.skillFMPanels[i] = new SkillFMPanel(i);
            add(this.skillFMPanels[i]);
        }
    }

    public void getRaceSkillPanel(BigDecimal raceId, String sex) {
        if (raceId.compareTo(new BigDecimal("10001")) == 0) {
            if (sexisMan(sex)) {
                String skillName = "守中|血刃|乱神";
                String skillInfo = "<html>适合血抗型人族<br/>使用技能提高自身的受到的伤害减免和仙法鬼火物理抗性，提高自身的生存能力。</html>|<html>适合辅助型人族<br/>使敌方目标在受到伤害时受到额外的伤害，提高队伍的输出能力。</html>|<html>适合控制型人族<br/>降低敌方目标师门法术的命中率，提高自身的控制能力。</html>";
                changeSkillBar(skillName, skillInfo, raceId, sex);
            } else {
                String skillName = "守中|乱神|神力";
                String skillInfo = "<html>适合血抗型人族<br/>使用技能提高自身的受到的伤害减免和仙法鬼火物理抗性，提高自身的生存能力。</html>|<html>适合控制型人族<br/>降低敌方目标师门法术的命中率，提高自身的控制能力。</html>|<html>适合物理型人族<br/>提高自身攻击力忽视防御和命中，攻击时有几率额外分裂攻击和忽视敌方躲闪反需和反击。</html>";
                changeSkillBar(skillName, skillInfo, raceId, sex);
            }
        } else if (raceId.compareTo(new BigDecimal("10002")) == 0) {
            if (sexisMan(sex)) {
                String skillName = "机变|神力|御兽";
                String skillInfo = "<html>适合综合型魔族<br/>增加自身和队友的法术命中率和法术躲闪率，提:升队伍整体战斗力。</html>|<html>适合物理型魔族<br/>提高自身攻击力和速度，攻击时有几率额外分裂攻击和回复己方单位气血。</html>|<html>适合辅助型魔族<br/>增加己方召唤兽的属性和进场的机会，提升自己的辅助能力。</html>";
                changeSkillBar(skillName, skillInfo, raceId, sex);
            } else {
                String skillName = "戒定|神力|御兽";
                String skillInfo = "<html>适合防御型魔族<br/>增加自身及队友的法术躲闪几率和伤害减兔，提升队伍的防御能力。</html>|<html>适合物理型魔族<br/>提高自身攻击力和速度，攻击时有几率额外分裂攻击和回复己方单位气血。</html>|<html>适合辅助型魔族<br/>增加己方召唤兽的属性和进场的机会，提升自己的辅助能力。</html>";
                changeSkillBar(skillName, skillInfo, raceId, sex);
            }
        } else if (raceId.compareTo(new BigDecimal("10003")) == 0) {
            if (sexisMan(sex)) {
                String skillName = "灵光|攻坚|破壁";
                String skillInfo = "<html>适合压制型仙族<br/>增加自身及队友.的法术命中和法术暴击几率，提升队伍的持续战斗能力。</html>|<html>适合爆发型仙族<br/>加深敌方受到自己和队友的伤害，提升队伍的整体输出能力。</html>|<html>适合稳定型仙族<br/>使自己造成的伤害按一定百分比转化为至圣伤害，提升自己的输出能力。</html>";
                changeSkillBar(skillName, skillInfo, raceId, sex);
            } else {
                String skillName = "灵光|攻坚|破壁";
                String skillInfo = "<html>适合压制型仙族<br/>增加自身及队友.的法术命中和法术暴击几率，提升队伍的持续战斗能力。</html>|<html>适合爆发型仙族<br/>加深敌方受到自己和队友的伤害，提升队伍的整体输出能力。</html>|<html>适合稳定型仙族<br/>使自己造成的伤害按一定百分比转化为至圣伤害，提升自己的输出能力。</html>";
                changeSkillBar(skillName, skillInfo, raceId, sex);
            }
        } else if (raceId.compareTo(new BigDecimal("10004")) == 0) {
            if (sexisMan(sex)) {
                String skillName = "攻坚|护持|正心";
                String skillInfo = "<html>适合爆发型仙族<br/>加深敌方受到自己和队友的伤害，提升队伍的整体输出能力。</html>|<html>适合回复型鬼族<br/>为己方单位回复气血时额外增加护盾，提升队伍的生存能力。</html>|<html>适合血抗型鬼族<br/>增加自身人法抗性、法术躲闪几率和反震，提高自身的生存能力。</html>";
                changeSkillBar(skillName, skillInfo, raceId, sex);
            } else {
                String skillName = "戒定|攻坚|禁咒";
                String skillInfo = "<html>适合防御型鬼族<br/>增加自身及队友的法术躲闪几率和伤害减兔，提升队伍的防御能力。</html>|<html>适合爆发型鬼族<br/>加深敌方受到自己和队友的伤害，提升队伍的整体输出能力。</html>|<html>适合控制型鬼族<br/>降低敌方目标造成的伤害，提升队伍的整体防御能力。</html>";
                changeSkillBar(skillName, skillInfo, raceId, sex);
            }
        } else if (raceId.compareTo(new BigDecimal("10005")) == 0) {
            if (sexisMan(sex)) {
                String skillName = "潜龙|亢龙|惊龙";
                String skillInfo = "<html>适合辅助型龙族<br/>使己方单位击杀敌方单位时可回复己方气血，提高队伍的生存能力。</html>|<html>适合输出型龙族<br/>使自己造成的物理伤害转化为至圣伤害，提升自己的输出能力。</html>|<html>适合输出型龙族<br/>提高自己连击时的伤害和连击率，提升自己的输出能力。</html>";
                changeSkillBar(skillName, skillInfo, raceId, sex);
            } else {
                String skillName = "潜龙|亢龙|惊龙";
                String skillInfo = "<html>适合辅助型龙族<br/>使己方单位击杀敌方单位时可回复己方气血，提高队伍的生存能力。</html>|<html>适合输出型龙族<br/>使自己造成的物理伤害转化为至圣伤害，提升自己的输出能力。</html>|<html>适合输出型龙族<br/>提高自己连击时的伤害和连击率，提升自己的输出能力。</html>";
                changeSkillBar(skillName, skillInfo, raceId, sex);
            }
        }
    }

    public static boolean sexisMan(String sex) {
        if ("男".equals(sex)) {
            return true;
        }
        return false;
    }

    public void changeSkillBar(String skillName, String skillInfo, BigDecimal raceId, String sex) {
        String[] skillNames = skillName.split("\\|");
        String[] skillInfos = skillInfo.split("\\|");
        String selectfm = RoleData.getRoleData().getLoginResult().getSelectfm();
        String[] skills = null;
        if ((selectfm != null) && (!selectfm.equals(""))) {
            skills = selectfm.split("-");
        }
        for (int i = 0; i < skillNames.length; i++) {
            this.skillFMPanels[i].getSkillTitle().setText(skillNames[i]);
            this.skillFMPanels[i].getSkillinfo().setText(skillInfos[i]);
            String str = raceId + "|" + sex + "|" + skillNames[i];
            this.skillFMPanels[i].getSkillsName(str, skills);
        }
    }
}
