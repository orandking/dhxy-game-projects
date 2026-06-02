package org.skill.btn;



import com.tool.btn.MoBanBtn;
import com.tool.role.RoleData;
import org.come.Frame.ZhuFrame;
import org.come.bean.LoginResult;
import org.come.until.FormsManagement;
import org.skill.panel.FMSkillXlPanel;

import java.awt.*;
import java.awt.event.MouseEvent;

public class FMSkillXlBtn extends MoBanBtn {
    private int typeBtn;
    private FMSkillXlPanel fmSkillXlPanel;
    private String skillid;

    public FMSkillXlBtn(String iconpath, int type, Color[] colors, String text, Font font, int typeBtn, FMSkillXlPanel fmSkillXlPanel) {
      super(iconpath, type, colors);
      setText(text);
      setFont(font);
      setHorizontalTextPosition(0);
      setVerticalTextPosition(0);
      setTypeBtn(typeBtn);
      this.fmSkillXlPanel = fmSkillXlPanel;
    }
    public int getTypeBtn() {
      return this.typeBtn;
    }
    public void setTypeBtn(int typeBtn) {
      this.typeBtn = typeBtn;
    }
    public void chooseyes() {}
    public void chooseno() {}
    public void nochoose(MouseEvent e) {
      if (this.typeBtn == 1) {
        LoginResult login = RoleData.getRoleData().getLoginResult();
        if (30000000L <= login.getGold().longValue()) {
          if (50000000L <= login.getExperience().longValue()) {
            this.fmSkillXlPanel.XlSkill();
          } else {
            ZhuFrame.getZhuJpanel().addPrompt2("你的经验不够了！！！");
          }
        }else {
          ZhuFrame.getZhuJpanel().addPrompt2("你的银两不够了！！！");
        }
      }else if (this.typeBtn == 2){
        FormsManagement.HideForm(603);
      }
    }
}
