package org.come.strength;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;

import javax.swing.SwingConstants;

import org.come.Frame.ZhuFrame;
import org.come.bean.Skill;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.strength.JpanelStrengthMain.SkillLabel;

import com.tool.btn.MoBanBtn;
import com.tool.image.ImageMixDeal;
import come.tool.Scene.DNTGScene;
import come.tool.Scene.Scene;

public class BtnStrengthMain extends MoBanBtn {

    private int caozuo;
    private SkillLabel skillLabel;

    public BtnStrengthMain(String iconpath, int type, Color[] colors, Font font, int caozuo, String text,
            SkillLabel skillLabel) {
        super(iconpath, type, colors);
        this.caozuo = caozuo;
        setText(text);
        setFont(font);
        setHorizontalTextPosition(SwingConstants.CENTER);
        setVerticalTextPosition(SwingConstants.CENTER);
        this.skillLabel = skillLabel;
    }

    @Override
    public void chooseyes() {

    }

    @Override
    public void chooseno() {

    }

    @Override
    public void nochoose(MouseEvent e) {
        if (caozuo == 0) {
            if (ImageMixDeal.scene != null && ImageMixDeal.scene.getSceneId() == Scene.DNTGID) {
                DNTGScene scene = (DNTGScene) ImageMixDeal.scene;
                int dn_JB = scene.getDN_JB().intValue();// 金币
                Skill skill = skillLabel.getSkill();
                BigDecimal multiply = new BigDecimal(skillLabel.getLevel() + 1).multiply(new BigDecimal(skill
                        .getDielectric()));
                if (multiply.compareTo(new BigDecimal(dn_JB)) > 0) {
                    ZhuFrame.getZhuJpanel().addPrompt2("金币不足，无法升级");
                    return;
                }

                String sendmes = Agreement.getAgreement().sceneAgreement(Scene.DNTGID + "|L" + skill.getSkillid());
                SendMessageUntil.toServer(sendmes);
            }
        }
    }
}
