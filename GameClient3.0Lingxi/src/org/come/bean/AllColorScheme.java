package org.come.bean;

import java.util.Map;


public class AllColorScheme {
	// 所有变色的信息
	private Map<Integer, ColorScheme> allMap;
	public Map<Integer, ColorScheme> getAllMap() {
		return allMap;
	}
	public void setAllMap(Map<Integer, ColorScheme> allMap) {
		this.allMap = allMap;
	}
}
