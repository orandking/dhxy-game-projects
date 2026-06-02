package org.come.model;

import java.math.BigDecimal;

/**
 * 商城类
 * 
 * @author 叶豪芳
 * @date : 2017年11月29日 下午3:21:29
 */
public class Shop {
	// 物品id
	private String shopid;
	// 物品id [1]
	private BigDecimal shopiid;
	// 名称
	private String shopname;
	// 类型
	private int shoptype;
	// 价格
	private long shopprice;
	// 皮肤
	private String shopskin;
	// 说明
	private String shoptext;
	private Boolean isPrice;// 是否刷新价格
	
	private String value;//goodstable的value
	public String getShopid() {
		return shopid;
	}
	public void setShopid(String shopid) {
		this.shopid = shopid;
	}
	public BigDecimal getShopiid() {
		return shopiid;
	}
	public void setShopiid(BigDecimal shopiid) {
		this.shopiid = shopiid;
	}
	public String getShopname() {
		return shopname;
	}
	public void setShopname(String shopname) {
		this.shopname = shopname;
	}
	public int getShoptype() {
		return shoptype;
	}
	public void setShoptype(int shoptype) {
		this.shoptype = shoptype;
	}
	public long getShopprice() {
		return shopprice;
	}
	public void setShopprice(long shopprice) {
		this.shopprice = shopprice;
	}
	public String getShopskin() {
		return shopskin;
	}
	public void setShopskin(String shopskin) {
		this.shopskin = shopskin;
	}
	public String getShoptext() {
		return shoptext;
	}
	public void setShoptext(String shoptext) {
		this.shoptext = shoptext;
	}
	public Boolean getIsPrice() {
		return isPrice;
	}
	public void setIsPrice(Boolean isPrice) {
		this.isPrice = isPrice;
	}
    public String getValue() {
        return value;
    }
    public void setValue(String value) {
        this.value = value;
    }
}
