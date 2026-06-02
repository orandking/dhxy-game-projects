package org.come.bean;

public class UseCardBean {

	/** 常用卡牌 */
	private String lCard;
	
	private String name;
	
	private String type;
	
	private String skin;
	
	private String value;
	
	private long time;
	public UseCardBean(String name, String type, String skin, long time, String value) {
		super();
		this.name = name;
		this.type = type;
		this.skin = skin;
		this.time = time;
		this.value= value;
	}
	public String getlCard() {
		return lCard;
	}

	public void setlCard(String lCard) {
		this.lCard = lCard;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getSkin() {
		return skin;
	}

	public void setSkin(String skin) {
		this.skin = skin;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public long getTime() {
		return time;
	}

	public void setTime(long time) {
		this.time = time;
	}

}
