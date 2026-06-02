package org.come.model;

import java.math.BigDecimal;

/**
 * 静态物品表
 * 
 * @author 叶豪芳
 * @date : 2017年11月29日 下午3:05:48
 */
public class Goods {
	private BigDecimal goodsid;

	private String goodsname;

	private String skin;

	private Long type;

	private Long quality;

	private String value;

	private String instruction;

	private BigDecimal price;

	public BigDecimal getGoodsid() {
		return goodsid;
	}

	public void setGoodsid(BigDecimal goodsid) {
		this.goodsid = goodsid;
	}

	public String getGoodsname() {
		return goodsname;
	}

	public void setGoodsname(String goodsname) {
		this.goodsname = goodsname == null ? null : goodsname.trim();
	}

	public String getSkin() {
		return skin;
	}

	public void setSkin(String skin) {
		this.skin = skin;
	}

	public Long getType() {
		return type;
	}

	public void setType(Long type) {
		this.type = type;
	}

	public Long getQuality() {
		return quality;
	}

	public void setQuality(Long quality) {
		this.quality = quality;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value == null ? null : value.trim();
	}

	public String getInstruction() {
		return instruction;
	}

	public void setInstruction(String instruction) {
		this.instruction = instruction == null ? null : instruction.trim();
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}
}