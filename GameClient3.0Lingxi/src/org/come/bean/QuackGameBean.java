package org.come.bean;

import java.math.BigDecimal;

public class QuackGameBean {
	private int type; //1： 5个   2：21个     3抽奖界面5个奖池   4抽奖结果      
	private String petmsg; //图片信息
	private BigDecimal money; //中奖的金额
	private String petmsg2;
	public int getType() {
		return type;
	}
	public void setType(int type) {
		this.type = type;
	}
	public String getPetmsg() {
		return petmsg;
	}
	public void setPetmsg(String petmsg) {
		this.petmsg = petmsg;
	}
	public BigDecimal getMoney() {
		return money;
	}
	public void setMoney(BigDecimal money) {
		this.money = money;
	}
	public String getPetmsg2() {
		return petmsg2;
	}
	public void setPetmsg2(String petmsg2) {
		this.petmsg2 = petmsg2;
	}
	
}
