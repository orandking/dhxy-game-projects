package org.skill.panel;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.PetLxBtn;
import com.tool.role.RoleData;
import com.tool.role.SkillUtil;
import com.tool.tcpimg.UIUtils;
import come.tool.JDialog.TiShiUtil;
import io.netty.util.internal.StringUtil;
import org.apache.commons.lang.StringUtils;
import org.come.Frame.MsgJframe;
import org.come.Frame.OptionsJframe;
import org.come.Frame.ZhuFrame;
import org.come.bean.LoginResult;
import org.come.bean.LxPointBean;
import org.come.bean.Skill;
import org.come.bean.SkillBean;
import org.come.entity.RoleSummoning;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;
import org.come.until.Music;
import org.come.until.UserMessUntil;
import org.skill.btn.FmBtn;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


/**
 * f法门 313611232
 */
public class FmPanel extends JPanel {
    private static int gd;
    private static JLabel[] skillValue;
    private static JLabel[] skillBar;
    private static JLabel[] skillArt;
    private static JLabel[] skillfmName;
    private static JLabel[] skillfmSkillId;
    private static ImageIcon icon;
    private static FmBtn switchBtn;
    private static FmBtn switchBtn1;
    private static FmBtn switchBtn2;

    public FmPanel() {
        skillValue = new JLabel[6];
        skillArt = new JLabel[6];
        skillBar = new JLabel[6];
        skillfmName = new JLabel[6];
        skillfmSkillId = new JLabel[6];
        int i;
        for (i = 0; i < 6; i++) {
            skillBar[i] = new JLabel();
            skillValue[i] = new JLabel();
            skillArt[i] = new JLabel();
            skillfmName[i] = new JLabel();
            skillfmSkillId[i] = new JLabel();
        }

        for (i = 0; i < skillValue.length; i++) {
            skillValue[i].setForeground(Color.white);
            skillfmName[i].setForeground(Color.white);
        }

        for (i = 0; i < skillValue.length; i++) {
            skillValue[i].setFont(new Font("宋体", 0, 12));
            skillfmName[i].setFont(new Font("宋体", 0, 12));
        }

        for (i = 0; i < 6; i++) {
            skillBar[i].setIcon(CutButtonImage.getImage("inkImg/background/55.png", 148, 15));
            skillArt[i].setIcon(CutButtonImage.getImage("inkImg/button/27.png", 141, 10));
        }

        for (i = 0; i < 6; i++) {
            skillBar[i].setBounds((11 + i * 176 > 500) ? (11 + i * 176 - 528) : (11 + i * 176), (i > 2) ? 273 : 189, 148, 15);
            skillArt[i].setBounds((15 + i * 176 > 500) ? (15 + i * 176 - 528) : (15 + i * 176), (i > 2) ? 275 : 191, 141, 10);
            skillValue[i].setBounds((13 + i * 176 > 500) ? (13 + i * 176 - 528) : (13 + i * 176), (i > 2) ? 273 : 189, 143, 12);
            skillfmName[i].setBounds((90 + i * 178 > 500) ? (90 + i * 176 - 526) : (90 + i * 178), (i > 2) ? 235 : 152, 60, 12);
        }
        for (i = 0; i < 5; i++) {
            skillBar[i].setOpaque(false);
            skillArt[i].setOpaque(false);
            skillValue[i].setOpaque(false);
            skillfmName[i].setOpaque(false);
        }
        for (i = 0; i < skillValue.length; i++) {
            skillValue[i].setHorizontalAlignment(0);
        }
        for (i = 0; i < 6; i++) {
            add(skillValue[i]);
            add(skillArt[i]);
            add(skillBar[i]);
            add(skillfmName[i]);
        }
        LoginResult loginResult = RoleData.getRoleData().getLoginResult();
        gd = loginResult.getFmsld().intValue()/70 ;
        for (int j = 0; j < 6; j++) {
            skillArt[j].setSize(gd, skillArt[j].getHeight());
            skillValue[j].setText(loginResult.getFmsld() + "/10000");
            skillArt[j].setIcon(CutButtonImage.getImage("img/soaringSkill/技能条w140,h8px.png", 140, 8));
        }
        setBounds(49, 78, 600, 300);
        setOpaque(false);
        setLayout(null);

        String[] skills= RoleData.getRoleData().getPrivateData().getSkill("F");
        String tt="切换";
        if(skills==null || skills.length==0){
            tt="学习";
        }
        this.switchBtn = new FmBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, tt, UIUtils.TEXT_FONT, 0, this);
        this.switchBtn.setBounds(65, 130, 34, 17);
        add(this.switchBtn);
        this.switchBtn1 = new FmBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, tt, UIUtils.TEXT_FONT, 1, this);
        this.switchBtn1.setBounds(245, 130, 34, 17);
        add(this.switchBtn1);
        this.switchBtn2 = new FmBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, tt, UIUtils.TEXT_FONT, 2, this);
        this.switchBtn2.setBounds(425, 130, 34, 17);
        add(this.switchBtn2);

        class MListener extends MouseAdapter {
            private int numType;
            public MListener(int numType) {
                this.numType = numType;
            }
            public void mouseEntered(MouseEvent e) {
                if (FmPanel.skillfmName[this.numType].isVisible()) {
                    Skill skill = UserMessUntil.getSkillId(FmPanel.skillfmSkillId[this.numType].getText());
                    if (skill == null) {
                        return;
                    }
                    MsgJframe.getJframe().getJapnel().SM1(skill);
                }
            }
            public void mouseExited(MouseEvent e) {
                FormsManagement.HideForm(46);
            }
        };
        for (int j = 0; j < skillfmName.length; j++) {
            MListener l = new MListener(j);
            skillfmName[j].addMouseListener(l);
        }
    }
    //设置切换按钮
    public void setxxx(){
        String[] skills= RoleData.getRoleData().getPrivateData().getSkill("F");
        String skillId="";
        if(skills!=null &&skills.length>0){
            skillId= skills[0].split("_")[0];
        }
        String tt="切换";
        if(skills==null || skills.length==0){
            tt="学习";
        }
        switchBtn.setText(tt);
        switchBtn1.setText(tt);
        switchBtn2.setText(tt);
        switchBtn.setVisible(true);
        switchBtn1.setVisible(true);
        switchBtn2.setVisible(true);
        for(int i=0;i<skillfmName.length;i++){
            Skill skill = UserMessUntil.getskill1(skillfmName[i].getText());
            if((i==0||i==3)&&skill!=null&&skill.getSkillid().equals(skillId)){
                switchBtn.setVisible(false);
                switchBtn1.setVisible(true);
                switchBtn2.setVisible(true);
            }else if((i==1||i==4)&&skill!=null&&skill.getSkillid().equals(skillId)){
                switchBtn.setVisible(true);
                switchBtn1.setVisible(false);
                switchBtn2.setVisible(true);
            }else if((i==2||i==5)&&skill!=null&&skill.getSkillid().equals(skillId)){
                switchBtn.setVisible(true);
                switchBtn1.setVisible(true);
                switchBtn2.setVisible(false);
            }
        }
    }
    public void changeSkillBar(String skillName,BigDecimal raceId, String sex) {
        String[] skillNames = skillName.split("\\|");
        for (int i = 0; i < skillNames.length; i++) {
            String str = raceId + "|" + sex + "|" + skillNames[i];
            String[] skills = SkillUtil.getFMSkill(str);
            for (int j = 0; j < skills.length; j++) {
                String[] a = skills[j].split("\\|");
                String name = a[0];
                String id = a[1];
                if(i==0 && j==0){
                    skillfmName[0].setText(name);
                    skillfmSkillId[0].setText(id);
                }else if(i==0 && j==1){
                    skillfmName[3].setText(name);
                    skillfmSkillId[3].setText(id);
                }
                if(i==1 && j==0){
                    skillfmName[1].setText(name);
                    skillfmSkillId[1].setText(id);
                }else if(i==1 && j==1){
                    skillfmName[4].setText(name);
                    skillfmSkillId[4].setText(id);
                }
                if(i==2 && j==0){
                    skillfmName[2].setText(name);
                    skillfmSkillId[2].setText(id);
                }else if(i==2 && j==1){
                    skillfmName[5].setText(name);
                    skillfmSkillId[5].setText(id);
                }
            }
        }
    }
    public void getRaceSkillPanel(BigDecimal raceId, String sex) {
        if (raceId.compareTo(new BigDecimal("10001")) == 0) {
            if (sexisMan(sex)) {
                setIcon(CutButtonImage.getImage("inkImg/background/fmr.png", 524, 340));
                String skillName = "守中|血刃|乱神";
                changeSkillBar(skillName,raceId,sex);
//                skillfmName[0].setText(SkillUtil.getFMSkills(0,0).split("\\|")[0]);//"清心静气"
//                skillfmName[1].setText(SkillUtil.getFMSkills(1,0).split("\\|")[0]);//利刃加身
//                skillfmName[2].setText(SkillUtil.getFMSkills(2,0).split("\\|")[0]);//神不守舍
//                skillfmName[3].setText(SkillUtil.getFMSkills(0,1).split("\\|")[0]);//以静制动
//                skillfmName[4].setText(SkillUtil.getFMSkills(1,1).split("\\|")[0]);//积羽沉舟
//                skillfmName[5].setText(SkillUtil.getFMSkills(2,1).split("\\|")[0]);//扑朔迷离
            } else {
                setIcon(CutButtonImage.getImage("inkImg/background/fmr2.png", 524, 340));
                String skillName = "守中|乱神|神力";
                changeSkillBar(skillName,raceId,sex);
//                skillfmName[0].setText(SkillUtil.getFMSkills(0,0).split("\\|")[0]);//"清心静气"
//                skillfmName[1].setText(SkillUtil.getFMSkills(2,0).split("\\|")[0]);//神不守舍
//                skillfmName[2].setText(SkillUtil.getFMSkills(5,0).split("\\|")[0]);//神力加身
//                skillfmName[3].setText(SkillUtil.getFMSkills(0,1).split("\\|")[0]);//以静制动
//                skillfmName[4].setText(SkillUtil.getFMSkills(2,1).split("\\|")[0]);//扑朔迷离
//                skillfmName[5].setText(SkillUtil.getFMSkills(5,1).split("\\|")[0]);//云飞烟灭
            }
            setxxx();
        } else if (raceId.compareTo(new BigDecimal("10002")) == 0) {
            if (sexisMan(sex)) {
                setIcon(CutButtonImage.getImage("inkImg/background/fmm.png", 524, 340));
                String skillName = "机变|神力|御兽";
                changeSkillBar(skillName,raceId,sex);
//                skillfmName[0].setText(SkillUtil.getFMSkills(6,0).split("\\|")[0]);//幻影迷踪
//                skillfmName[1].setText(SkillUtil.getFMSkills(7,0).split("\\|")[0]);//力挽狂澜
//                skillfmName[2].setText("兽魂俯首");
//                skillfmName[3].setText("心无旁骛");
//                skillfmName[4].setText("披荆斩棘");
//                skillfmName[5].setText("困兽之斗");
            } else {
                setIcon(CutButtonImage.getImage("inkImg/background/fmm3.png", 524, 340));
                String skillName = "戒定|神力|御兽";
                changeSkillBar(skillName,raceId,sex);
//                skillfmName[0].setText("刚柔兼备");
//                skillfmName[1].setText("势如破竹");
//                skillfmName[2].setText("兽魂俯首");
//                skillfmName[3].setText("妙法莲华");
//                skillfmName[4].setText("暴虎冯河");
//                skillfmName[5].setText("困兽之斗");
            }
            setxxx();
        } else if (raceId.compareTo(new BigDecimal("10003")) == 0) {
            if (sexisMan(sex)) {
                setIcon(CutButtonImage.getImage("inkImg/background/fmx.png", 524, 340));
                String skillName = "灵光|攻坚|破壁";
                changeSkillBar(skillName,raceId,sex);
//                skillfmName[0].setText("凝神一击");
//                skillfmName[1].setText("无坚不摧");
//                skillfmName[2].setText("气吞山河");
//                skillfmName[3].setText("一气呵成");
//                skillfmName[4].setText("韬光养晦");
//                skillfmName[5].setText("催筋断骨");
            } else {
                setIcon(CutButtonImage.getImage("inkImg/background/fmx.png", 524, 340));
                String skillName = "灵光|攻坚|破壁";
                changeSkillBar(skillName,raceId,sex);
//                skillfmName[0].setText("凝神一击");
//                skillfmName[1].setText("无坚不摧");
//                skillfmName[2].setText("气吞山河");
//                skillfmName[3].setText("一气呵成");
//                skillfmName[4].setText("韬光养晦");
//                skillfmName[5].setText("催筋断骨");
            }
            setxxx();
        } else if (raceId.compareTo(new BigDecimal("10004")) == 0) {
            if (sexisMan(sex)) {
                setIcon(CutButtonImage.getImage("inkImg/background/fmg.png", 524, 340));
                String skillName = "攻坚|护持|正心";
                changeSkillBar(skillName,raceId,sex);
//                skillfmName[0].setText("法魂护体");
//                skillfmName[1].setText("无坚不摧");
//                skillfmName[2].setText("气聚神凝");
//                skillfmName[3].setText("血蛊佑身");
//                skillfmName[4].setText("韬光养晦");
//                skillfmName[5].setText("明镜止水");
            } else {
                setIcon(CutButtonImage.getImage("inkImg/background/fmm2.png", 524, 340));
                String skillName = "戒定|攻坚|禁咒";
                changeSkillBar(skillName,raceId,sex);
//                skillfmName[0].setText("失魂落魄");
//                skillfmName[1].setText("无坚不摧");
//                skillfmName[2].setText("刚柔兼备");
//                skillfmName[3].setText("人鬼殊途");
//                skillfmName[4].setText("韬光养晦");
//                skillfmName[5].setText("妙法莲华");
            }
            setxxx();
        } else if (raceId.compareTo(new BigDecimal("10005")) == 0) {
            if (sexisMan(sex)) {
                setIcon(CutButtonImage.getImage("inkImg/background/fml.png", 524, 340));
                String skillName = "潜龙|亢龙|惊龙";
                changeSkillBar(skillName,raceId,sex);
//                skillfmName[0].setText("鱼龙潜跃");
//                skillfmName[1].setText("神龙摆尾");
//                skillfmName[2].setText("行气如虹");
//                skillfmName[3].setText("虎踞龙蟠");
//                skillfmName[4].setText("积健为雄");
//                skillfmName[5].setText("浩气凌云");
            } else {
                setIcon(CutButtonImage.getImage("inkImg/background/fml.png", 524, 340));
                String skillName = "潜龙|亢龙|惊龙";
                changeSkillBar(skillName,raceId,sex);
//                skillfmName[0].setText("鱼龙潜跃");
//                skillfmName[1].setText("神龙摆尾");
//                skillfmName[2].setText("行气如虹");
//                skillfmName[3].setText("虎踞龙蟠");
//                skillfmName[4].setText("积健为雄");
//                skillfmName[5].setText("浩气凌云");
            }
            setxxx();
        }
    }

    public void changeBtn(int typeBtn) throws Exception {
        this.switchBtn.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
        this.switchBtn1.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
        this.switchBtn2.setIcons(CutButtonImage.cuts("inkImg/button/32.png"));
    }


    public static boolean sexisMan(String sex) {
        if ("男".equals(sex)) {
            return true;
        }
        return false;
    }
    public void changeSkillBar(String skillName) {
        String[] skillNames = skillName.split("\\|");
        for (int i = 0; i < skillNames.length; i++);
    }
    public static JLabel[] getSkillValue() {
        return skillValue;
    }

    public static FmBtn getSwitchBtn() {
        return switchBtn;
    }

    public static void setSwitchBtn(FmBtn switchBtn) {
        FmPanel.switchBtn = switchBtn;
    }

    public static FmBtn getSwitchBtn1() {
        return switchBtn1;
    }

    public static void setSwitchBtn1(FmBtn switchBtn1) {
        FmPanel.switchBtn1 = switchBtn1;
    }

    public static FmBtn getSwitchBtn2() {
        return switchBtn2;
    }

    public static void setSwitchBtn2(FmBtn switchBtn2) {
        FmPanel.switchBtn2 = switchBtn2;
    }

    public static void setSkillValue(JLabel[] skillValue) {
        FmPanel.skillValue = skillValue;
    }
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null) {
            icon = CutButtonImage.getImage("inkImg/background/fmg.png", -1, -1);
        }
        g.drawImage(icon.getImage(), 0, 0, 525, 340, this);
    }
    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        FmPanel.icon = icon;
    }

    public static JLabel[] getSkillBar() {
        return skillBar;
    }

    public static void setSkillBar(JLabel[] skillBar) {
        FmPanel.skillBar = skillBar;
    }

    public static JLabel[] getSkillArt() {
        return skillArt;
    }

    public static void setSkillArt(JLabel[] skillArt) {
        FmPanel.skillArt = skillArt;
    }

    public static JLabel[] getSkillfmName() {
        return skillfmName;
    }

    public static void setSkillfmName(JLabel[] skillfmName) {
        FmPanel.skillfmName = skillfmName;
    }

    public static JLabel[] getSkillfmSkillId() {
        return skillfmSkillId;
    }

    public static void setSkillfmSkillId(JLabel[] skillfmSkillId) {
        FmPanel.skillfmSkillId = skillfmSkillId;
    }
}
