package org.skill.panel;

import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;
import org.come.Frame.ZhuFrame;
import org.come.bean.Skill;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.CutButtonImage;
import org.come.until.Util;
import org.skill.btn.FMSkillXlBtn;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class FMSkillXlPanel extends JPanel {
  private JLabel skillName;
  private JLabel currSl;
  private JLabel needExp;
  private JLabel selfExp;
  private JLabel needMoney;
  private JLabel selfMoney;
  private FMSkillXlBtn sureBtn;
  private FMSkillXlBtn cancelBtn;
  private BigDecimal needMoneyNum = new BigDecimal("3000000");
  private BigDecimal needExperienceNum = new BigDecimal("5000000");
  private int numExp;
  private String skillid;
  private String skillsl;
  private ImageIcon icon;
  private ImageIcon iconExp;

  public FMSkillXlPanel() {
    setBounds(176, 0, 388, 374);
    setOpaque(false);
    setLayout(null);
    this.skillName = new JLabel();
    this.currSl = new JLabel();
    this.needExp = new JLabel(String.valueOf(this.needExperienceNum));
    this.selfExp = new JLabel();
    this.needMoney = new JLabel(String.valueOf(this.needMoneyNum));
    this.selfMoney = new JLabel();
    this.sureBtn = new FMSkillXlBtn(null, 1, UIUtils.COLOR_BTNPUTONG, "修炼", UIUtils.TEXT_HY16, 1, this);
    this.cancelBtn = new FMSkillXlBtn(null, 1, UIUtils.COLOR_BTNPUTONG, "取消", UIUtils.TEXT_HY16, 2, this);
    try {
      this.sureBtn.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
      this.cancelBtn.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
    } catch (Exception e) {
      e.printStackTrace();
    }
    this.skillName.setBounds(210, 44, 100, 18);
    this.currSl.setBounds(188, 71, 150, 16);
    this.needExp.setBounds(188, 164, 150, 16);
    this.selfExp.setBounds(188, 189, 150, 16);
    this.needMoney.setBounds(188, 214, 150, 16);
    this.sureBtn.setBounds(106, 317, 60, 26);
    this.cancelBtn.setBounds(254, 317, 60, 26);
    this.skillName.setHorizontalAlignment(0);
    this.currSl.setHorizontalAlignment(0);
    this.needExp.setHorizontalAlignment(0);
    this.selfExp.setHorizontalAlignment(0);
    this.needMoney.setHorizontalAlignment(0);
    this.selfMoney.setHorizontalAlignment(0);
    this.skillName.setForeground(Color.YELLOW);
    this.currSl.setForeground(Color.white);
    this.needExp.setForeground(Color.white);
    this.selfExp.setForeground(Color.white);
    this.needMoney.setForeground(Color.white);
    this.selfMoney.setForeground(Color.white);
    this.skillName.setFont(UIUtils.TEXT_FONT_17);
    this.currSl.setFont(UIUtils.TEXT_FONT1);
    this.needExp.setFont(UIUtils.TEXT_FONT1);
    this.selfExp.setFont(UIUtils.TEXT_FONT1);
    this.needMoney.setFont(UIUtils.TEXT_FONT1);
    this.selfMoney.setFont(UIUtils.TEXT_FONT1);
    this.skillName.setOpaque(false);
    this.currSl.setOpaque(false);
    this.needExp.setOpaque(false);
    this.selfExp.setOpaque(false);
    this.needMoney.setOpaque(false);
    this.selfMoney.setOpaque(false);
    add(this.skillName);
    add(this.currSl);
    add(this.needExp);
    add(this.selfExp);
    add(this.needMoney);
    add(this.selfMoney);
    add(this.sureBtn);
    add(this.cancelBtn);
  }

  public void XlSkill() {
    if ((getSkillid() == null) || (getSkillid().equals(""))) {
      ZhuFrame.getZhuJpanel().addPrompt2("界面错误，请重新打开！！！");
      return;
    }
    if (Integer.parseInt(this.skillsl) >= 10000) {
      ZhuFrame.getZhuJpanel().addPrompt2("当前法门技能熟练度已达最大值！！！");
      return;
    }
    String skill = "L" + getSkillid();

    String mes = Agreement.getAgreement().rolechangeAgreement(skill);
    SendMessageUntil.toServer(mes);
  }

  public void panelGetData(Skill skill, String sl) {
    this.skillid = skill.getSkillid();
    this.skillsl = sl;
    this.skillName.setText(skill.getSkillname());
    this.currSl.setText(sl);
    this.needExp.setText(String.valueOf(this.needExperienceNum));
    this.selfExp.setText(String.valueOf(RoleData.getRoleData().getLoginResult().getExperience()));
    this.needMoney.setText(String.valueOf(this.needMoneyNum));
    this.selfMoney.setText(String.valueOf(RoleData.getRoleData().getLoginResult().getGold()));
  }

  protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    if (this.icon == null) {
      this.icon = new ImageIcon("inkImg/background/S265.png");
    }
    g.drawImage(this.icon.getImage(), 0, 0, 388, 374, this);
    if (this.iconExp == null) {
      this.iconExp = new ImageIcon("img/soaringSkill/exp.png");
    }
    g.drawImage(this.iconExp.getImage(), 193, 71, this.numExp, 19, null);
    Util.drawMoney(g, drawCenteredString(g, RoleData.getRoleData().getLoginResult().getGold().toString(), 130, 188, UIUtils.TEXT_FONT1), 252);
  }

  public int drawCenteredString(Graphics g, String text, int getX, int lonX, Font font) {
    FontMetrics metrics = g.getFontMetrics(font);
    int x = lonX + (getX - metrics.stringWidth(text)) / 2;
    return x;
  }

  public JLabel getSkillName() {
    return this.skillName;
  }

  public void setSkillName(JLabel skillName) {
    this.skillName = skillName;
  }

  public JLabel getCurrSl() {
    return this.currSl;
  }

  public void setCurrSl(JLabel currSl) {
    this.currSl = currSl;
  }

  public JLabel getNeedExp() {
    return this.needExp;
  }

  public void setNeedExp(JLabel needExp) {
    this.needExp = needExp;
  }

  public JLabel getSelfExp() {
    return this.selfExp;
  }

  public void setSelfExp(JLabel selfExp) {
    this.selfExp = selfExp;
  }

  public JLabel getNeedMoney() {
    return this.needMoney;
  }

  public void setNeedMoney(JLabel needMoney) {
    this.needMoney = needMoney;
  }

  public JLabel getSelfMoney() {
    return this.selfMoney;
  }

  public void setSelfMoney(JLabel selfMoney) {
    this.selfMoney = selfMoney;
  }

  public FMSkillXlBtn getSureBtn() {
    return this.sureBtn;
  }

  public void setSureBtn(FMSkillXlBtn sureBtn) {
    this.sureBtn = sureBtn;
  }

  public FMSkillXlBtn getCancelBtn() {
    return this.cancelBtn;
  }

  public void setCancelBtn(FMSkillXlBtn cancelBtn) {
    this.cancelBtn = cancelBtn;
  }

  public String getSkillid() {
    return this.skillid;
  }

  public void setSkillid(String skillid) {
    this.skillid = skillid;
  }
}