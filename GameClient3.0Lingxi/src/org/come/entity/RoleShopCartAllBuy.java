package org.come.entity;

import java.math.BigDecimal;

/**
 * 
 * @author 曾诏恒
 * @time 2019年7月25日16:02:32
 * 
 */
public class RoleShopCartAllBuy {

	// 购买数量
	private Integer sum;
	// 角色 ID
	private BigDecimal roleID;
	// 购买的物品 ID
	private BigDecimal cd;
	// 表 ID
	private BigDecimal S_cart_Id;
	// 购买类型
	private Integer type;

	public RoleShopCartAllBuy() {
		// TODO Auto-generated constructor stub
	}

	public Integer getSum() {
		return sum;
	}

	public void setSum(Integer sum) {
		this.sum = sum;
	}

	public BigDecimal getRoleID() {
		return roleID;
	}

	public void setRoleID(BigDecimal roleID) {
		this.roleID = roleID;
	}

	public BigDecimal getCd() {
		return cd;
	}

	public void setCd(BigDecimal cd) {
		this.cd = cd;
	}

	public BigDecimal getS_cart_Id() {
		return S_cart_Id;
	}

	public void setS_cart_Id(BigDecimal s_cart_Id) {
		S_cart_Id = s_cart_Id;
	}

	public Integer getType() {
		return type;
	}

	public void setType(Integer type) {
		this.type = type;
	}

}
