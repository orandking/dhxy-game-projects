package org.come.bean;

import java.util.Map;

/**
 * 人物技能集合
 * @author 叶豪芳
 * @date 2018年1月30日 下午4:50:26
 * 
 */ 
public class SkillBean {
	private Map<String, Skill> skillMap;

	public Map<String, Skill> getSkillMap() {
		return skillMap;
	}

	public void setSkillMap(Map<String, Skill> skillMap) {
		this.skillMap = skillMap;
	}

	
	
}
