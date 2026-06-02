package org.come.entity;

import java.math.BigDecimal;

/**
 * 
 * @author 曾诏恒
 * @time 2019年7月17日15:45:31
 * 
 */
public class CreateRoleRequest {

	// 用户ID
	private BigDecimal user_id;
	// 种类ID
	private BigDecimal species_id;
	// 区域ID
	private Integer ServerMeString;
	// 角色名
	private String rolename;

	public CreateRoleRequest() {
		// TODO Auto-generated constructor stub
	}

	public BigDecimal getUser_id() {
		return user_id;
	}

	public void setUser_id(BigDecimal user_id) {
		this.user_id = user_id;
	}

	public BigDecimal getSpecies_id() {
		return species_id;
	}

	public void setSpecies_id(BigDecimal species_id) {
		this.species_id = species_id;
	}

	public Integer getServerMeString() {
		return ServerMeString;
	}

	public void setServerMeString(Integer serverMeString) {
		ServerMeString = serverMeString;
	}

	public String getRolename() {
		return rolename;
	}

	public void setRolename(String rolename) {
		this.rolename = rolename;
	}

}
