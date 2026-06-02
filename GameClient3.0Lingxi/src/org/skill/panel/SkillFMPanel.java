package org.skill.panel;

import com.tool.role.SkillUtil;
import com.tool.tcpimg.UIUtils;
import org.come.Frame.MsgJframe;
import org.come.action.MapAction;
import org.come.action.NpcMenuAction;
import org.come.bean.Skill;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.*;
import org.skill.btn.SkillFMBtn;
import org.skill.frame.SkillMainFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class SkillFMPanel extends JPanel {
    private JLabel skillTitle;
    private JLabel skillinfo;
    private JLabel bg;
    private JLabel Shelter;
    private JLabel[] skillName;
    private JLabel[] skillType;
    private JLabel[] skillValue;
    private JLabel[] skillArt;
    private JLabel[] skillIcon;
    private SkillFMBtn selectBtn;
    private SkillFMBtn[] xlBtns;
    private int proficiencyMax = 10000;
    private int[] ids;

    public SkillFMPanel(int py) {
        setBounds(176 * py, 0, 170, 300);
        setOpaque(false);
        setLayout(null);
        ids = new int[2];
        bg = new JLabel();
        skillTitle = new JLabel("速");
        skillinfo = new JLabel("这是描述");
        Shelter = new JLabel();
        skillName = new JLabel[2];
        skillType = new JLabel[2];
        skillValue = new JLabel[2];
        skillArt = new JLabel[2];
        skillIcon = new JLabel[2];
        xlBtns = new SkillFMBtn[2];
        for (int i = 0; i < 2; i++) {
            this.skillValue[i] = new JLabel(i + "/100000");
            this.skillArt[i] = new JLabel();
            this.skillIcon[i] = new JLabel();
            this.skillName[i] = new JLabel("技能名称");
            this.skillType[i] = new JLabel("技能类型");
            this.xlBtns[i] = new SkillFMBtn(null, 1, UIUtils.COLOR_YELLOW, "修炼", UIUtils.TEXT_FONT1, 3, null, this);
        }
        this.selectBtn = new SkillFMBtn(null, 1, UIUtils.COLOR_BTNPUTONG, "选定", UIUtils.TEXT_HY16, 1, null, this);
        this.selectBtn.setBounds(53, 260, 60, 26);
        add(this.selectBtn);
        try {
            this.selectBtn.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.selectBtn.setBtn(1);
        this.skillTitle.setForeground(new Color(251, 216, 51));
        this.skillinfo.setForeground(Color.white);
        for (int i = 0; i < this.skillValue.length; i++) {
            this.skillName[i].setForeground(Color.white);
            this.skillType[i].setForeground(Color.white);
            this.skillValue[i].setForeground(Color.white);
        }
        this.skillTitle.setFont(UIUtils.TEXT_HY34);
        this.skillinfo.setFont(new Font("宋体", 0, 12));
        for (int i = 0; i < this.skillValue.length; i++) {
            this.skillName[i].setFont(new Font("宋体", 0, 14));
            this.skillType[i].setFont(new Font("宋体", 0, 14));
            this.skillValue[i].setFont(new Font("宋体", 0, 12));
            this.xlBtns[i].setFont(new Font("宋体", 0, 12));
        }
        this.bg.setIcon(CutButtonImage.getImage("inkImg/background/S288.png", -1, -1));
        for (int i = 0; i < 2; i++) {
            this.skillArt[i].setIcon(CutButtonImage.getImage("inkImg/button/27.png", 141, 10));
            try {
                this.xlBtns[i].setIcons(CutButtonImage.cuts("inkImg/button/2.png"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.bg.setBounds(0, 0, 170, 300);
        this.skillTitle.setBounds(0, 0, 170, 40);
        this.skillinfo.setBounds(13, 47, 155, 80);
        for (int i = 0; i < 2; i++) {
            this.skillArt[i].setBounds(15, 82 + i * 48, 100, 10);
            this.skillValue[i].setBounds(13, 79 + i * 48, 143, 13);
            this.skillName[i].setBounds(62, 148 + i * 55, 143, 15);
            this.skillType[i].setBounds(62, 170 + i * 55, 159, 15);
            this.skillIcon[i].setBounds(12, 145 + i * 55, 40, 40);
            this.xlBtns[i].setBounds(123, 188 + i * 82, 34, 17);
        }
        this.bg.setOpaque(false);
        this.skillTitle.setOpaque(false);
        this.skillinfo.setOpaque(false);
        for (int i = 0; i < 2; i++) {
            this.skillName[i].setOpaque(false);
            this.skillType[i].setOpaque(false);
            this.skillValue[i].setOpaque(false);
            this.skillIcon[i].setOpaque(false);
            this.xlBtns[i].setOpaque(false);
        }
        this.skillTitle.setHorizontalAlignment(0);
        for (int i = 0; i < this.skillValue.length; i++) {
            this.skillValue[i].setHorizontalAlignment(0);
        }
        this.Shelter.setVisible(false);
        for (int i = 0; i < 2; i++) {
            this.skillValue[i].setVisible(false);
            this.skillArt[i].setVisible(false);
            this.xlBtns[i].setVisible(false);
        }
        add(this.skillTitle);
        add(this.skillinfo);
        for (int i = 0; i < 2; i++) {
            add(this.skillName[i]);
            add(this.skillValue[i]);
            add(this.skillArt[i]);
            add(this.skillType[i]);
            add(this.skillIcon[i]);
            add(this.xlBtns[i]);
        }
        add(this.bg);
        for (int i = 0; i < this.skillIcon.length; i++) {
            MouseAdapter l = new MouseAdapter() {
                private int numType;
                public void mouseClicked(MouseEvent e) {
                    if (!SkillFMPanel.this.skillName[this.numType].isVisible()) {
                        ((NpcMenuAction) MapAction.npcmenuAction.get(NpcMenuUntil.SKILL)).menuControl(SkillFMPanel.this.skillName[this.numType].getText());
                        SkillMainFrame.getSkillMainFrame().getSkillMainPanel().changeBtnPanel(0);
                    }
                }
                public void mouseEntered(MouseEvent e) {
                    if (SkillFMPanel.this.skillName[this.numType].isVisible()) {
                        Skill skill = UserMessUntil.getskill1(SkillFMPanel.this.skillName[this.numType].getText());
                        if (skill == null) {
                            return;
                        }
                        MsgJframe.getJframe().getJapnel().FM(skill.getSkillname(), skill.getRemark());
                    }
                }
                public void mouseExited(MouseEvent e) {
                    FormsManagement.HideForm(46);
                }
            };
            this.skillIcon[i].addMouseListener(l);
        }
    }

    public void openXl() {
    }

    public void selectSkills() {
        StringBuffer sb = new StringBuffer();
        sb.append("F");
        sb.append(this.ids[0]);
        sb.append("-");
        sb.append(this.ids[1]);

        String skill = sb.toString();
        String mes = Agreement.getAgreement().rolechangeAgreement(skill);
        SendMessageUntil.toServer(mes);
    }

    public void refresh(boolean is) {
        if (is) {
            this.bg.setIcon(CutButtonImage.getImage("inkImg/background/S287.png", -1, -1));
            for (int i = 0; i < 2; i++) {
                this.skillArt[i].setBounds(18, 191 + i * 82, 141, 12);
                this.skillValue[i].setBounds(13, 191 + i * 82, 143, 13);
                this.skillName[i].setBounds(62, 148 + i * 80, 143, 15);
                this.skillType[i].setBounds(62, 170 + i * 80, 159, 15);
                this.skillIcon[i].setBounds(12, 145 + i * 80, 40, 40);
                this.skillArt[i].setVisible(true);
                this.skillValue[i].setVisible(true);
                this.xlBtns[i].setVisible(true);
            }
            this.selectBtn.setVisible(false);
            this.Shelter.setVisible(false);
        } else {
            this.bg.setIcon(CutButtonImage.getImage("inkImg/background/S288.png", -1, -1));
            for (int i = 0; i < 2; i++) {
                this.skillArt[i].setBounds(15, 82 + i * 48, 141, 10);
                this.skillValue[i].setBounds(13, 79 + i * 48, 143, 13);
                this.skillName[i].setBounds(62, 148 + i * 55, 143, 15);
                this.skillType[i].setBounds(62, 170 + i * 55, 159, 15);
                this.skillIcon[i].setBounds(12, 145 + i * 55, 40, 40);
                this.skillArt[i].setVisible(false);
                this.skillValue[i].setVisible(false);
                this.xlBtns[i].setVisible(false);
            }
            this.selectBtn.setVisible(false);
            this.Shelter.setVisible(true);
        }
    }

    public void init() {
        this.bg.setIcon(CutButtonImage.getImage("inkImg/background/fmg.png", -1, -1));
        for (int i = 0; i < 2; i++) {
            this.skillArt[i].setBounds(15, 82 + i * 48, 141, 10);
            this.skillValue[i].setBounds(13, 79 + i * 48, 143, 13);
            this.skillName[i].setBounds(62, 148 + i * 55, 143, 15);
            this.skillType[i].setBounds(62, 170 + i * 55, 159, 15);
            this.skillIcon[i].setBounds(12, 145 + i * 55, 40, 40);
            this.skillArt[i].setVisible(false);
            this.skillValue[i].setVisible(false);
            this.xlBtns[i].setVisible(false);
        }
        this.selectBtn.setVisible(true);
        this.Shelter.setVisible(false);
    }

    public void getSkillsName(String str, String[] vs) {
        this.Shelter.setVisible(false);
        String[] skills = SkillUtil.getFMSkill(str);
        for (int i = 0; i < skills.length; i++) {
            String[] a = skills[i].split("\\|");
            String name = a[0];
            String id = a[1];
            this.ids[i] = Integer.parseInt(id);
            String type = i == 0 ? "主动技能" : "被动技能";
            this.skillName[i].setText(name);
            this.skillType[i].setText(type);
            this.skillIcon[i].setIcon(CutButtonImage.FmSkill(id));
            this.xlBtns[i].setSkillid(id);
            this.xlBtns[i].setSl("0");
        }
        if ((vs != null) && (vs.length > 0)) {
            for (int i = 0; i < vs.length; i++) {
                String[] vss = vs[i].split("=");
                Skill skill = UserMessUntil.getSkillId(vss[0]);
                if (skill != null) {
                    for (int j = 0; j < skills.length; j++) {
                        String name = skills[j].split("\\|")[0];
                        if (name.equals(skill.getSkillname())) {
                            refresh(true);

                            this.skillValue[j].setText(vss[1] + "/" + this.proficiencyMax);
                            int parseInt = Integer.parseInt(vss[1]);
                            int witNum = (int) Math.round(Arith.mul(Arith.div(Double.valueOf(parseInt).doubleValue(), Double.valueOf(this.proficiencyMax).doubleValue(), 1), 140.0D));
                            witNum = witNum > 0 ? witNum : 1;
                            witNum = witNum >= 100 ? 100 : witNum;
                            this.skillArt[j].setSize(witNum, this.skillArt[j].getHeight());
                            this.skillArt[j].setIcon(CutButtonImage.getImage("img/soaringSkill/技能条w140,h8px.png", witNum, 8));
                            this.xlBtns[j].setSl(vss[1]);
                            break;
                        }
                        refresh(false);
                    }
                }
            }
        } else {
            init();
        }
    }

    public JLabel getSkillTitle() {
        return this.skillTitle;
    }

    public void setSkillTitle(JLabel skillTitle) {
        this.skillTitle = skillTitle;
    }

    public JLabel getSkillinfo() {
        return this.skillinfo;
    }

    public void setSkillinfo(JLabel skillinfo) {
        this.skillinfo = skillinfo;
    }

    public JLabel getShelter() {
        return this.Shelter;
    }

    public void setShelter(JLabel shelter) {
        this.Shelter = shelter;
    }

    public JLabel[] getSkillName() {
        return this.skillName;
    }

    public void setSkillName(JLabel[] skillName) {
        this.skillName = skillName;
    }

    public JLabel[] getSkillType() {
        return this.skillType;
    }

    public void setSkillType(JLabel[] skillType) {
        this.skillType = skillType;
    }

    public JLabel[] getSkillValue() {
        return this.skillValue;
    }

    public void setSkillValue(JLabel[] skillValue) {
        this.skillValue = skillValue;
    }

    public JLabel[] getSkillArt() {
        return this.skillArt;
    }

    public void setSkillArt(JLabel[] skillArt) {
        this.skillArt = skillArt;
    }

    public JLabel[] getSkillIcon() {
        return this.skillIcon;
    }

    public void setSkillIcon(JLabel[] skillIcon) {
        this.skillIcon = skillIcon;
    }

    public int getProficiencyMax() {
        return this.proficiencyMax;
    }

    public void setProficiencyMax(int proficiencyMax) {
        this.proficiencyMax = proficiencyMax;
    }
}
