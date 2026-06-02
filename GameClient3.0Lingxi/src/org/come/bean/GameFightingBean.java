package org.come.bean;

/**
 * 类说明
 * 
 * @author 黄建彬
 * @date 2017年12月29日 新建
 * 
 *       此类用于战斗场景的bean类
 */

public class GameFightingBean {

	// 攻击位置L(表示从左边攻击到右边)
	private String location;

	// 被攻击者的位置
	private int beanFightint;

	// 攻击者的位置

	private int fightingLocation;

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public int getBeanFightint() {
		return beanFightint;
	}

	public void setBeanFightint(int beanFightint) {
		this.beanFightint = beanFightint;
	}

	public int getFightingLocation() {
		return fightingLocation;
	}

	public void setFightingLocation(int fightingLocation) {
		this.fightingLocation = fightingLocation;
	}

}
