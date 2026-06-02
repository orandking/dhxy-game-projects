package org.come.bean;

import java.math.BigDecimal;
import java.util.Map;

import org.come.entity.Goodstable;

/**
 * 物品bean按ID搜索
 * 
 * @author Administrator
 * 
 */
public class GoodsBean {
	private Map<BigDecimal, Goodstable> allGoodsMap;

	public Map<BigDecimal, Goodstable> getAllGoodsMap() {
		return allGoodsMap;
	}

	public void setAllGoodsMap(Map<BigDecimal, Goodstable> allGoodsMap) {
		this.allGoodsMap = allGoodsMap;
	}

}
