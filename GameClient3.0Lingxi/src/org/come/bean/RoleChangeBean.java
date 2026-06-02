package org.come.bean;

import java.math.BigDecimal;

/**
 * 角色转换和角色转身bean
 * 
 * @author Administrator
 * 
 */
public class RoleChangeBean {

	// 种族名称
	private String race_name;
	// 种类ID
	private BigDecimal species_id;

	public String getRace_name() {
		return race_name;
	}

	public void setRace_name(String race_name) {
		this.race_name = race_name;
	}

	public BigDecimal getSpecies_id() {
		return species_id;
	}

	public void setSpecies_id(BigDecimal species_id) {
		this.species_id = species_id;
	}

}
