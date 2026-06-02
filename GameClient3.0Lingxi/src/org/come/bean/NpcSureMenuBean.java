package org.come.bean;

import java.util.HashMap;
import java.util.Map;

public class NpcSureMenuBean {
	//条件
	private String conditions;
	//菜单和执行方法
	private Map<String, String> menuAndMethod=new HashMap<String, String>();
	

	public String getConditions() {
		return conditions;
	}

	public void setConditions(String conditions) {
		this.conditions = conditions;
	}

	public Map<String, String> getMenuAndMethod() {
		return menuAndMethod;
	}

	public void setMenuAndMethod(Map<String, String> menuAndMethod) {
		this.menuAndMethod = menuAndMethod;
	}


}
