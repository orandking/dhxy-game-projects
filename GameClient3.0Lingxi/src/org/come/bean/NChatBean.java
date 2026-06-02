package org.come.bean;

import java.math.BigDecimal;

public class NChatBean {
	//0当前1队伍2帮派3世界4传音5系统6消息7系统加传音8广告滚动9系统滚动
	private int id;
	//发送者id
	private BigDecimal roleId;
	//战斗等待时间
	private BigDecimal petId;
	//发送者名称
	private String role;
	private String skin;
	//内容
	private String message;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public BigDecimal getRoleId() {
		return roleId;
	}
	public void setRoleId(BigDecimal roleId) {
		this.roleId = roleId;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getSkin() {
		return skin;
	}
	public void setSkin(String skin) {
		this.skin = skin;
	}

	public BigDecimal getPetId() {
		return petId;
	}

	public void setPetId(BigDecimal petId) {
		this.petId = petId;
	}
}
