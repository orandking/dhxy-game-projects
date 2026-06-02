package org.come.bean;

public class PrivateData {
	private String taskComplete;// 记录完成次数
	private String taskData;// 记录任务数据
	// 技能集合 技能名字=熟练度|技能名字=熟练度 前缀#技能ID*熟练度#技能ID*熟练度|前缀#技能id*等级
	// S技能 T天演策 F法门 Q其他
	private String Skills;
	private String born;
	// 定时物品效果使用
	private String TimingGood;
	public String getTaskComplete() {
		return taskComplete;
	}
	public void setTaskComplete(String taskComplete) {
		this.taskComplete = taskComplete;
	}
	public String getTaskData() {
		return taskData;
	}
	public void setTaskData(String taskData) {
		this.taskData = taskData;
	}
	public String getSkills() {
		return Skills == null ? "" : Skills;
	}
	public String[] getSkill(String type) {
		if (Skills == null || Skills.equals("")) {
			return null;
		}
		String[] vs = Skills.split("\\|");
		for (int i = 0; i < vs.length; i++) {
			if (vs[i].startsWith(type)) {
				return vs[i].substring(1).split("#");
			}
		}
		return null;
	}
	/** 修改技能 */
	// 技能集合 前缀#技能ID*熟练度#技能ID*熟练度|前缀#技能id*等级
	// S技能 T天演策 F法门 Q其他
	public void setSkills(String type, String skill) {
		if (Skills == null || Skills.equals("")) {
			if (skill != null && !skill.equals("")) {
				Skills = type + skill;
			}
			return;
		}
		StringBuffer buffer = new StringBuffer();
		String[] vs = Skills.split("\\|");
		for (int i = 0; i < vs.length; i++) {
			if (!vs[i].startsWith(type)) {
				if (buffer.length() != 0) {
					buffer.append("|");
				}
				buffer.append(vs[i]);
			}
		}
		if (skill != null && !skill.equals("")) {
			if (buffer.length() != 0) {
				buffer.append("|");
			}
			buffer.append(type);
			buffer.append(skill);
		}
		this.Skills = buffer.toString();
	}
	public void setSkills(String skills) {
		Skills = skills;
	}
	public String getBorn() {
		return born;
	}
	public void setBorn(String born) {
		this.born = born;
	}
	public String getTimingGood() {
		return TimingGood;
	}
	public void setTimingGood(String timingGood) {
		TimingGood = timingGood;
	}
}
