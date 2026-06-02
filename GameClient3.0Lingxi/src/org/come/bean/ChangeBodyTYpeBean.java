package org.come.bean;

/**
 * 
 * @author 黄建彬
 *用来存放变身卡的属性
 * @date
 */
public class ChangeBodyTYpeBean {

	
	private String skin;
	
	private int location;//方向
	
	private  String type;//变身卡类型，人，妖
	
	private Integer cardgrade; //卡片等级

	public String getSkin() {
		return skin;
	}

	public void setSkin(String skin) {
		this.skin = skin;
	}

	public int getLocation() {
		return location;
	}

	public void setLocation(int location) {
		this.location = location;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Integer getCardgrade() {
		return cardgrade;
	}

	public void setCardgrade(Integer cardgrade) {
		this.cardgrade = cardgrade;
	}
	
	
}
