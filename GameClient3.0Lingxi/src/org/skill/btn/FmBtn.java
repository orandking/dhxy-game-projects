package org.skill.btn;

import com.tool.btn.MoBanBtn;
import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;
import org.come.Frame.ZhuFrame;
import org.come.action.MapAction;
import org.come.action.NpcMenuAction;
import org.come.bean.LoginResult;
import org.come.until.AnalysisString;
import org.come.until.NpcMenuUntil;
import org.come.until.SendRoleAndRolesummingUntil;
import org.come.until.UserData;
import org.skill.panel.FmPanel;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;

/**
 * 法门按钮  313611232
 */
public class FmBtn extends MoBanBtn {
      private int typeBtn;
      private FmPanel fmPanel;

      public FmBtn(String iconpath, int type, Color[] colors, String text, Font font, int typeBtn, FmPanel fmPanel) {
        super(iconpath, type, colors);
        setText(text);
        setFont(font);
        setHorizontalTextPosition(0);
        setVerticalTextPosition(0);
        this.typeBtn = typeBtn;
        this.fmPanel = fmPanel;
      }

      public void chooseyes() {}
      public void chooseno() {}

      public void nochoose(MouseEvent e) {
        LoginResult loginResult = RoleData.getRoleData().getLoginResult();
        BigDecimal raceId = loginResult.getRace_id();
        String sex = loginResult.getSex();
        if (!AnalysisString.lvlfull(ImageMixDeal.userimg.getRoleShow().getGrade().intValue(), "3转181")) {
//          ZhuFrame.getZhuJpanel().addPrompt2("飞升后才能学习法门");
//          return;
        }
        if (RoleData.getRoleData().getLoginResult().getGold().compareTo(new BigDecimal(500000000)) < 0) {
//          ZhuFrame.getZhuJpanel().addPrompt("需要5E大话币才能切换法门");
//          return;
        }
        if (RoleData.getRoleData().getLoginResult().getFmsld().intValue() > 10000) {
          ZhuFrame.getZhuJpanel().addPrompt("法门熟练度已满");
          return;
        }
        if(!UserData.uptael((new BigDecimal(500000000)).longValue())){
          return;
        }
        if (this.typeBtn == 0) {
          RoleData.getRoleData().getPrivateData().setSkills("F", null);
          SendRoleAndRolesummingUntil.sendRole(RoleData.getRoleData().getPrivateData());
          MapAction.npcmenuAction.get(NpcMenuUntil.FMSKILL).menuControl( FmPanel.getSkillfmSkillId()[0].getText());
          MapAction.npcmenuAction.get(NpcMenuUntil.FMSKILL).menuControl( FmPanel.getSkillfmSkillId()[3].getText());
          FmPanel.getSwitchBtn().setVisible(false);
          FmPanel.getSwitchBtn1().setVisible(true);
          FmPanel.getSwitchBtn1().setText("切换");
          FmPanel.getSwitchBtn2().setText("切换");
          FmPanel.getSwitchBtn2().setVisible(true);
        } else if (this.typeBtn == 1) {
          RoleData.getRoleData().getPrivateData().setSkills("F", null);
          SendRoleAndRolesummingUntil.sendRole(RoleData.getRoleData().getPrivateData());
          MapAction.npcmenuAction.get(NpcMenuUntil.FMSKILL).menuControl( FmPanel.getSkillfmSkillId()[1].getText());
          MapAction.npcmenuAction.get(NpcMenuUntil.FMSKILL).menuControl( FmPanel.getSkillfmSkillId()[4].getText());
          FmPanel.getSwitchBtn().setVisible(true);
          FmPanel.getSwitchBtn1().setVisible(false);
          FmPanel.getSwitchBtn2().setVisible(true);
          FmPanel.getSwitchBtn().setText("切换");
          FmPanel.getSwitchBtn2().setText("切换");
        } else if (this.typeBtn == 2) {
          RoleData.getRoleData().getPrivateData().setSkills("F", null);
          SendRoleAndRolesummingUntil.sendRole(RoleData.getRoleData().getPrivateData());
          MapAction.npcmenuAction.get(NpcMenuUntil.FMSKILL).menuControl( FmPanel.getSkillfmSkillId()[2].getText());
          MapAction.npcmenuAction.get(NpcMenuUntil.FMSKILL).menuControl( FmPanel.getSkillfmSkillId()[5].getText());
          FmPanel.getSwitchBtn().setVisible(true);
          FmPanel.getSwitchBtn1().setVisible(true);
          FmPanel.getSwitchBtn2().setVisible(false);
          FmPanel.getSwitchBtn().setText("切换");
          FmPanel.getSwitchBtn1().setText("切换");
        }
      }


      public static boolean sexisMan(String sex) {
        if ("男".equals(sex)) {
          return true;
        }
        return false;
      }
}
