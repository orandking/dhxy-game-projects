package org.come.entity;

import java.math.BigDecimal;

/**
 * 
 * @author 曾诏恒
 * @time 2019年7月25日10:54:39
 * 
 */
public class RoleShopCart {

	// 购物车表ID
	private BigDecimal S_cart_Id;
	// 物品表ID
	private BigDecimal Goods_id;
	// 物品名称
	private String Goods_name;
	// 物品皮肤
	private String Skin;
	// 物品单价
	private String Price;
	// 物品数量
	private Integer Gnumber;
	// 角色ID
	private BigDecimal Role_id;
	// 购买类型 0商城 1npc商店 2积分 3限购
	private Integer Type;
	// 插入时间
	private String InTime;

	public RoleShopCart() {
		// TODO Auto-generated constructor stub
	}

	public BigDecimal getS_cart_Id() {
		return S_cart_Id;
	}

	public void setS_cart_Id(BigDecimal s_cart_Id) {
		S_cart_Id = s_cart_Id;
	}

	public BigDecimal getGoods_id() {
		return Goods_id;
	}

	public void setGoods_id(BigDecimal goods_id) {
		Goods_id = goods_id;
	}

	public String getGoods_name() {
		return Goods_name;
	}

	public void setGoods_name(String goods_name) {
		Goods_name = goods_name;
	}

	public String getSkin() {
		return Skin;
	}

	public void setSkin(String skin) {
		Skin = skin;
	}

	public String getPrice() {
		return Price;
	}

	public void setPrice(String price) {
		Price = price;
	}

	public Integer getGnumber() {
		return Gnumber;
	}

	public void setGnumber(Integer gnumber) {
		Gnumber = gnumber;
	}

	public BigDecimal getRole_id() {
		return Role_id;
	}

	public void setRole_id(BigDecimal role_id) {
		Role_id = role_id;
	}

	public String getInTime() {
		return InTime;
	}

	public void setInTime(String inTime) {
		InTime = inTime;
	}

	public Integer getType() {
		return Type;
	}

	public void setType(Integer type) {
		Type = type;
	}

}
