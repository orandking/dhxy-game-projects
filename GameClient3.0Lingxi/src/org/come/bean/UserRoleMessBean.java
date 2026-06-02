package org.come.bean;

public class UserRoleMessBean {
	private String RACE_NAME;//种族名称
	private String ROLE_PATH;//角色图片路径
	private String ROLE_SEX;//角色性别
	private String ROLE_NAME;//用户创建的角色名字
	private int  USER_ID;//保存用户信息
	public String getRACE_NAME() {
		return RACE_NAME;
	}
	public void setRACE_NAME(String rACE_NAME) {
		RACE_NAME = rACE_NAME;
	}
	public String getROLE_PATH() {
		return ROLE_PATH;
	}
	public void setROLE_PATH(String rOLE_PATH) {
		ROLE_PATH = rOLE_PATH;
	}
	public String getROLE_SEX() {
		return ROLE_SEX;
	}
	public void setROLE_SEX(String rOLE_SEX) {
		ROLE_SEX = rOLE_SEX;
	}
	public String getROLE_NAME() {
		return ROLE_NAME;
	}
	public void setROLE_NAME(String rOLE_NAME) {
		ROLE_NAME = rOLE_NAME;
	}
	public int getUSER_ID() {
		return USER_ID;
	}
	public void setUSER_ID(int uSER_ID) {
		USER_ID = uSER_ID;
	}
}
