package org.skill.panel;

import java.math.BigDecimal;

import javax.swing.JPanel;

import org.come.bean.PrivateData;
import org.come.until.AnalysisString;

import com.tool.role.RoleData;
import com.tool.role.SkillUtil;

/**
 * 技能师门面板
 * 
 * @author Administrator
 * 
 */
public class SkillSMGatePanel extends JPanel {
	private SkillSMPanel[] skillSMPanels;

	public SkillSMGatePanel() {
		this.setBounds(49, 78, 600, 300);
		this.setOpaque(false);
		this.setLayout(null);
		skillSMPanels = new SkillSMPanel[3];
		for (int i = 0; i < skillSMPanels.length; i++) {
			skillSMPanels[i] = new SkillSMPanel(i);
			this.add(skillSMPanels[i]);
		}
	}

	/** 判断种族和性别 */
	public void getRaceSkillPanel(BigDecimal raceId, String sex) {
		String skillName="";String skillAddress="";
		// 10001 人 10002 魔 10003 仙 10004 鬼
		if (raceId.compareTo(new BigDecimal("10001")) == 0) {
			if (sexisMan(sex)) {
				skillName = "冰|睡|混";
				skillAddress = "大唐官府|方寸山|化生寺";
			} else {
				skillName = "冰|睡|毒";
				skillAddress = "大唐官府|方寸山|女儿村";
			}
		} else if (raceId.compareTo(new BigDecimal("10002")) == 0) {
			if (sexisMan(sex)) {
				skillName = "慑|牛|速";
				skillAddress = "幽冥地府|魔王寨|狮驼岭";
			} else {
				skillName = "慑|牛|盘";
				skillAddress = "幽冥地府|魔王寨|盘丝洞";
			}
		} else if (raceId.compareTo(new BigDecimal("10003")) == 0) {
			if (sexisMan(sex)) {
				skillName = "雷|水|风";
				skillAddress = "天宫|龙宫|五庄观";
			} else {
				skillName = "雷|水|火";
				skillAddress = "天宫|龙宫|普陀山";
			}
		} else if (raceId.compareTo(new BigDecimal("10004")) == 0) {
			if (sexisMan(sex)) {
				skillName = "忘|冥|蛊";
				skillAddress = "兰若寺|白骨洞|三尸派";
			} else {
				skillName = "忘|冥|魅";
				skillAddress = "兰若寺|白骨洞|阴都";
			}
		} else if (raceId.compareTo(new BigDecimal("10005")) == 0) {
			if (sexisMan(sex)) {
				skillName = "霹|霖|摇";
				skillAddress = "流洲|蓬莱|方壶";
			} else {
				skillName = "霹|霖|沧";
				skillAddress = "流洲|蓬莱|瀛洲";
			}
		}
		changeSkillBar(skillName,skillAddress);
	}

	/** 判断男女 */
	public static boolean sexisMan(String sex) {
		if ("男".equals(sex)) {
			return true;
		}
		return false;
	}

	public void changeSkillBar(String skillName,String skillAddress) {
		String[] skillNames = skillName.split("\\|");
		String[] skillAddresss = skillAddress.split("\\|");
		PrivateData data = RoleData.getRoleData().getPrivateData();
		String[] skills = data.getSkill("S");
		// 得出当前人物几转
		int lvltrue = AnalysisString.lvltrue(RoleData.getRoleData().getLoginResult().getGrade());
		double shulian = RoleData.getRoleData().getLoginResult().getMeridiansValue("法术熟练");
		if (shulian > 0 && skills != null) {
			for (int i = 0 ; i < skills.length ; i++) {
				String[] sk = skills[i].split("_");
				skills[i] = sk[0] + "_" + (Integer.valueOf(sk[1]) + (int)shulian); 
			}
		}
		for (int i = 0; i < skillNames.length; i++) {
			skillSMPanels[i].getSkillTitle().setText(skillNames[i]);
			skillSMPanels[i].getSkillAddress().setText(skillAddresss[i]);
			skillSMPanels[i].getSkillsName(SkillUtil.getSkillsAll(skillNames[i]), lvltrue, skills);
		}
	}

}
