package org.come.bean;

import java.util.HashMap;
import java.util.Map;

public class AllSuit {
	
	//所有套装信息
	private Map<Integer, RoleSuitBean> rolesuit=new HashMap<>();

	public Map<Integer, RoleSuitBean> getRolesuit() {
		return rolesuit;
	}
	public void setRolesuit(Map<Integer, RoleSuitBean> rolesuit) {
		this.rolesuit = rolesuit;
	}
}
