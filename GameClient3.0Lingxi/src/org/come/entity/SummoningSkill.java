package org.come.entity;

import java.math.BigDecimal;

public class SummoningSkill {
	// 表ID
	private BigDecimal skiid;
	// 召唤兽ID
	private BigDecimal summoningid;
	// 技能ID
	private Integer skillid;
	// 技能名称
	private String skillname;
	// 技能类型
	private Integer skilltype;
	// 技能等级
	private Integer skilllevel;
	// 成长
	private Double grow;
	// 耗蓝介质
	private Integer dielectric;
	// 介值
	private Double value;
	// 阵营
	private Integer camp;
	// 技能关系
	private String skillralation;
	// 备注
	private String remark;
	// 熟练度
	private Integer skilled;
	public BigDecimal getSkiid() {
		return skiid;
	}
	public void setSkiid(BigDecimal skiid) {
		this.skiid = skiid;
	}
	public Integer getSkillid() {
		return skillid;
	}
	public void setSkillid(Integer skillid) {
		this.skillid = skillid;
	}
	public String getSkillname() {
		return skillname;
	}
	public void setSkillname(String skillname) {
		this.skillname = skillname;
	}
	public Integer getSkilltype() {
		return skilltype;
	}
	public void setSkilltype(Integer skilltype) {
		this.skilltype = skilltype;
	}
	public Integer getSkilllevel() {
		return skilllevel;
	}
	public void setSkilllevel(Integer skilllevel) {
		this.skilllevel = skilllevel;
	}
	public Integer getDielectric() {
		return dielectric;
	}
	public void setDielectric(Integer dielectric) {
		this.dielectric = dielectric;
	}
	public Integer getCamp() {
		return camp;
	}
	public void setCamp(Integer camp) {
		this.camp = camp;
	}
	public String getSkillralation() {
		return skillralation;
	}
	public void setSkillralation(String skillralation) {
		this.skillralation = skillralation;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public Integer getSkilled() {
		return skilled;
	}
	public void setSkilled(Integer skilled) {
		this.skilled = skilled;
	}
	public Double getGrow() {
		return grow;
	}
	public void setGrow(Double grow) {
		this.grow = grow;
	}
	public Double getValue() {
		return value;
	}
	public void setValue(Double value) {
		this.value = value;
	}
	public BigDecimal getSummoningid() {
		return summoningid;
	}
	public void setSummoningid(BigDecimal summoningid) {
		this.summoningid = summoningid;
	}
}