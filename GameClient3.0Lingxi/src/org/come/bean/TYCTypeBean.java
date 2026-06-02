package org.come.bean;

import java.util.ArrayList;
import java.util.List;

import org.come.until.JmSum;

public class TYCTypeBean {
	/**第一境界总点数*/
	private Integer oneTotalPoint;
	/**前置技能id*/
	private Integer qZID;
	/**前置技能点数*/
	private Integer qZPoint;
	/**等级要求*/
	private Integer lvl;
	/**总点数集合*/
	private List<Integer> totalPoints;
	/**互斥技能*/
	private List<Integer> exclusiveSkills;
	public TYCTypeBean() {
		// TODO Auto-generated constructor stub
	}
	public Integer getOneTotalPoint() {
		if (oneTotalPoint == null)return oneTotalPoint;
		return (int) JmSum.MZ(oneTotalPoint);
	}
	public void setOneTotalPoint(Integer oneTotalPoint) {
		if (oneTotalPoint==null) {this.oneTotalPoint =oneTotalPoint;}
		else {this.oneTotalPoint = (int) JmSum.ZM(oneTotalPoint);}
	}
	public Integer getQZID() {
		if (qZID == null)return qZID;
		return (int) JmSum.MZ(qZID);
	}
	public void setQZID(Integer qZID) {
		if (qZID==null) {this.qZID =qZID;}
		else {this.qZID = (int) JmSum.ZM(qZID);}
	}
	public Integer getQZPoint() {
		if (qZPoint == null)return qZPoint;
		return (int) JmSum.MZ(qZPoint);
	}
	public void setQZPoint(Integer qZPoint) {
		if (qZPoint==null) {this.qZPoint =qZPoint;}
		else {this.qZPoint = (int) JmSum.ZM(qZPoint);}
	}
	public Integer getLvl() {
		if (lvl == null)return lvl;
		return (int) JmSum.MZ(lvl);
	}
	public void setLvl(Integer lvl) {
		if (lvl==null) {this.lvl =lvl;}
		else {this.lvl = (int) JmSum.ZM(lvl);}
	}
	public Integer getTotalPoint(int n) {
		if (totalPoints==null) {return null;}
		else{
			if (n<totalPoints.size()) {return (int) JmSum.MZ(totalPoints.get(n));}
			return null;
		}
	}
	public void setTotalPoint(Integer totalPoint) {
		if (totalPoint==null) {return;}
		if (totalPoints==null) {this.totalPoints=new ArrayList<>();}
		totalPoints.add((int)JmSum.ZM(totalPoint));
	}
	public void setExclusiveSkill(Integer exclusiveSkill) {
		if (exclusiveSkill==null) {return;}
		if (exclusiveSkills==null) {this.exclusiveSkills=new ArrayList<>();}
		exclusiveSkills.add((int)JmSum.ZM(exclusiveSkill));
	}
	public List<Integer> getTotalPoints() {
		return totalPoints;
	}
	public void setTotalPoints(List<Integer> totalPoints) {
		this.totalPoints = totalPoints;
	}
	public List<Integer> getExclusiveSkills() {
		return exclusiveSkills;
	}
	public void setExclusiveSkills(List<Integer> exclusiveSkills) {
		this.exclusiveSkills = exclusiveSkills;
	}
}
