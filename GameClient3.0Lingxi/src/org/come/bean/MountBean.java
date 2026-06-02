package org.come.bean;

import java.math.BigDecimal;
import java.util.Map;

import org.come.entity.Mount;

/**
 * 坐骑表
 * 
 * @author 叶豪芳
 * @date 2017年12月25日 上午11:48:05
 * 
 */
public class MountBean {

	private Map<BigDecimal, Map<Integer, Mount>> allMount;

	public Map<BigDecimal, Map<Integer, Mount>> getAllMount() {
		return allMount;
	}

	public void setAllMount(Map<BigDecimal, Map<Integer, Mount>> allMount) {
		this.allMount = allMount;
	}

}
