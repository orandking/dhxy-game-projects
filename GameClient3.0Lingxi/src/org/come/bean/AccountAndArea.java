package org.come.bean;

import java.util.List;

/**
 * 登录成功 返回 玩家信息 以及 代理的所有区
 * 
 * @author zengr
 * 
 */
public class AccountAndArea {

	private Account myAcc;// 账号信息
	private List<OpenArea> areaList;// 登录信息
	private String flag;

	public Account getMyAcc() {
		return myAcc;
	}

	public void setMyAcc(Account myAcc) {
		this.myAcc = myAcc;
	}

	public List<OpenArea> getAreaList() {
		return areaList;
	}

	public void setAreaList(List<OpenArea> areaList) {
		this.areaList = areaList;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

}
