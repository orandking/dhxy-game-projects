package org.come.bean;

import java.math.BigDecimal;

//战斗操作记录
public class FightOperation {
	//类型
	private int type;//0普通攻击(默认)1法术攻击 2物品使用 3保护 4捕捉5防御6逃跑7召回,8认输
	//阵营
	private int camp=-1;
	private int man=-1;
	//法术名称
	private String Spell;
	//物品id
	private BigDecimal good;
	//记录操作
	public void Record(int camp,int man,int type,String name){
		this.camp=camp;
		this.man=man;
		this.type=type;
		if (type==1) {
			Spell = name;
		}else if (type==2) {
			good  = new BigDecimal(name);
		}
	}
	public int getType() {
		return type;
	}
	public void setType(int type) {
		this.type = type;
	}
	public int getCamp() {
		return camp;
	}
	public void setCamp(int camp) {
		this.camp = camp;
	}
	public int getMan() {
		return man;
	}
	public void setMan(int man) {
		this.man = man;
	}
	public String getSpell() {
		return Spell;
	}
	public void setSpell(String spell) {
		Spell = spell;
	}
	public BigDecimal getGood() {
		return good;
	}
	public void setGood(BigDecimal good) {
		this.good = good;
	}
	
}
