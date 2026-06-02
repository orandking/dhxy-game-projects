package com.tool.tcpimg;

/**
 * 点击 升级 特效
 * @author Administrator
 *
 */
public class Effects {
     /**特效名 */
	private String EffectsName;
	 /**特效已存在时间*/	
	private long time;
	private int x;
	private int y;
	
	public Effects(String effectsName, int x, int y) {
		super();
		EffectsName = effectsName;
		this.time = 0;
		this.x = x;
		this.y = y;
	}
 
	public String getEffectsName() {
		return EffectsName;
	}
	public void setEffectsName(String effectsName) {
		EffectsName = effectsName;
	}
	public long getTime() {
		return time;
	}
	public void setTime(long time) {
		this.time = time;
	}
	public void addTime(long time) {
		this.time+=time;
	}
	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}
	
	
}
