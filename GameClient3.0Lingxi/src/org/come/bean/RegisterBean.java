package org.come.bean;

public class RegisterBean {

	private String userName;// 创建用户名

	private String password;// 用户密码

	private String safeCode;// 安全码

	private long Idcard;// 身份证

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getSafeCode() {
		return safeCode;
	}

	public void setSafeCode(String safeCode) {
		this.safeCode = safeCode;
	}

	public long getIdcard() {
		return Idcard;
	}

	public void setIdcard(long idcard) {
		Idcard = idcard;
	}

}
