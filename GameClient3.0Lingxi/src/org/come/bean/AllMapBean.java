package org.come.bean;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.collections.CollectionUtils;
import org.come.model.Gamemap;

public class AllMapBean {
	// 所有地图的信息
	private Map<String, Gamemap> allMap;

	public Map<String, Gamemap> getAllMap() {
		return allMap;
	}

	public void setAllMap(Map<String, Gamemap> allMap) {
		this.allMap = allMap;
	}

	//世界地图
	public Gamemap getMapByName(String name){
		List<Gamemap> collect = allMap.values().stream().filter(e -> e.getMapname().equals(name)).collect(Collectors.toList());
		if (CollectionUtils.isNotEmpty(collect)){
			return collect.get(0);
		}
		return null;
	}
}
