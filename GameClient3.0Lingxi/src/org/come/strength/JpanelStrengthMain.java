package org.come.strength;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.math.BigDecimal;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import org.come.bean.Skill;
import org.come.until.CutButtonImage;
import org.come.until.UserMessUntil;

import com.tool.btn.FormsOnOffBtn;
import com.tool.image.ImageMixDeal;
import com.tool.tcpimg.UIUtils;
import come.tool.Scene.DNTGScene;
import come.tool.Scene.Scene;

public class JpanelStrengthMain extends JPanel {

    private SkillLabel[] skillLabels;

    public JpanelStrengthMain() {
        setPreferredSize(new Dimension(546, 395));//
        setOpaque(false);
        setLayout(null);

        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 98);
        offBtn.setBounds(546 - 37, 10, 25, 25);
        this.add(offBtn);

        getSkillLabels();
        showSkills();
    }

    /**
     * 展示技能
     */
    public void showSkills() {
        for (int i = 0; i < 8; i++) {
            Skill skill = UserMessUntil.getSkillId("" + (10001 + i));
            skillLabels[i].showSkill(skill);
        }
    }

    /**
     * 更新玩家技能等级
     * 
     * @param value
     *            ID$LVL&ID$LVL
     */
    public void refreshSkills(String value) {
        clearSkill();
        if (value != null && !"".equals(value)) {
            String[] skills = value.split("&");
            for (int i = 0; i < skills.length; i++) {
                String[] split = skills[i].split("\\$");
                for (int j = 0; j < skillLabels.length; j++) {
                    if (split[0].equals(skillLabels[j].getSkill().getSkillid())) {
                        skillLabels[j].showLevel(Integer.parseInt(split[1]));
                    }
                }
            }
        }
    }

    /**
     * 清空等级
     */
    public void clearSkill() {
        for (int j = 0; j < skillLabels.length; j++) {
            skillLabels[j].showLevel(0);
        }
    }

    /**
     * 单个技能面板
     * 
     * @author Administrator
     * 
     */
    class SkillLabel extends JPanel {
        private JLabel imgLab, expNumLab, nameLab;// expImgLab, , moneyLab
        private BtnStrengthMain upgradeBtn;

        private Skill skill;
        private int level, expNum;
        private int base;
        private MouseListenerStrengthMain strengthMain;

        public SkillLabel() {
            this.setPreferredSize(new Dimension(220, 64));
            this.setOpaque(false);
            this.setLayout(null);

            getImgLab();
            getExpNumLab();
            getNameLab();
            getUpgradeBtn();
        }

        /**
         * 刷新等级
         * 
         * @param level
         */
        public void showLevel(int level) {
            this.level = level;
            getExpNumLab().setText(level + "/20");
            if (skill != null) {
                int intValue = (new BigDecimal(level).divide(new BigDecimal(skill.getSkilllevel()), 3,
                        BigDecimal.ROUND_DOWN).multiply(new BigDecimal(98))).intValue();
                expNum = intValue > 98 ? 98 : intValue;
            }
        }

        /**
         * 展示技能
         * 
         * @param skill
         */
        public void showSkill(Skill skill) {
            if (skill == null) {
                return;
            }
            this.skill = skill;
            this.base=(int) Double.parseDouble(skill.getDielectric());
            getNameLab().setText(skill.getSkillname());
            getExpNumLab().setText(skill.getSkilllevel());
            getImgLab().setIcon(CutButtonImage.getImage("img/skill/" + skill.getSkillid() + ".png", -1, -1));
        }

        private ImageIcon expImg;

        @Override
        protected void paintComponent(Graphics g) {
            // TODO Auto-generated method stub
            super.paintComponent(g);
            if (skill != null) {
                g.setColor(Color.white);
                g.setFont(UIUtils.TEXT_FONT);
                g.drawString((level + 1) * base + "金币", 140 + 13, 30);
            }
            if (expImg == null) {
                expImg = CutButtonImage.getImage("inkImg/background/S28.png", -1, -1);
            }
            g.drawImage(expImg.getImage(), 62 + 11, 42, expNum, 12, this);
        }

        public JLabel getImgLab() {
            if (imgLab == null) {
                imgLab = new JLabel();
                imgLab.setBounds(9, 7, 48, 48);
                strengthMain = new MouseListenerStrengthMain(this);
                imgLab.addMouseListener(strengthMain);
                this.add(imgLab);
            }
            return imgLab;
        }

        public void setImgLab(JLabel imgLab) {
            this.imgLab = imgLab;
        }

        public JLabel getExpNumLab() {
            if (expNumLab == null) {
                expNumLab = new JLabel("0/20", SwingConstants.CENTER);
                expNumLab.setBounds(62 + 11, 42, 98, 12);
                expNumLab.setForeground(Color.white);
                expNumLab.setFont(UIUtils.TEXT_FONT);
                this.add(expNumLab);
            }
            return expNumLab;
        }

        public void setExpNumLab(JLabel expNumLab) {
            this.expNumLab = expNumLab;
        }

        public JLabel getNameLab() {
            if (nameLab == null) {
                nameLab = new JLabel("安身立命", SwingConstants.CENTER);
                nameLab.setBounds(61 + 13, 13, 74, 25);
                nameLab.setForeground(Color.white);
                nameLab.setFont(UIUtils.TEXT_FONT1);
                this.add(nameLab);
            }
            return nameLab;
        }

        public void setNameLab(JLabel nameLab) {
            this.nameLab = nameLab;
        }
        public BtnStrengthMain getUpgradeBtn() {
            if (upgradeBtn == null) {
                upgradeBtn = new BtnStrengthMain("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, 0,
                        "升级", this);
                upgradeBtn.setBounds(145 + 32, 40, 34, 17);
                this.add(upgradeBtn);
            }
            return upgradeBtn;
        }

        public void setUpgradeBtn(BtnStrengthMain upgradeBtn) {
            this.upgradeBtn = upgradeBtn;
        }

        public Skill getSkill() {
            return skill;
        }

        public void setSkill(Skill skill) {
            this.skill = skill;
        }

        public int getLevel() {
            return level;
        }

        public void setLevel(int level) {
            this.level = level;
        }

    }

    private ImageIcon iconBack;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (iconBack == null) {
            iconBack = new ImageIcon("inkImg/background/S18.png");
        }
        g.drawImage(iconBack.getImage(), 0, 0, 546, 395, this);
        if (ImageMixDeal.scene != null && ImageMixDeal.scene.getSceneId() == Scene.DNTGID) {
            g.setColor(Color.WHITE);
            DNTGScene scene = (DNTGScene) ImageMixDeal.scene;
            g.drawString(scene.getDN_JB().toString(), 107 + 6, 40);
        }
    }

    public ImageIcon getIconBack() {
        return iconBack;
    }

    public void setIconBack(ImageIcon iconBack) {
        this.iconBack = iconBack;
    }

    public SkillLabel[] getSkillLabels() {
        if (skillLabels == null) {
            skillLabels = new SkillLabel[8];
            for (int i = 0; i < skillLabels.length; i++) {
                skillLabels[i] = new SkillLabel();
                skillLabels[i].setBounds(48 + 4 + i % 2 * 235, 91 - 27 + i / 2 * 76 + (i <= 1 ? 1 : 0), 220, 64);
                this.add(skillLabels[i]);
            }
        }
        return skillLabels;
    }

    public void setSkillLabels(SkillLabel[] skillLabels) {
        this.skillLabels = skillLabels;
    }
}
