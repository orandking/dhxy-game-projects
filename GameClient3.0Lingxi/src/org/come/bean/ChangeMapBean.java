package org.come.bean;

/**
 * 传送地图bean
 * @author 叶豪芳
 *
 */
public class ChangeMapBean {
	// 地图ID
	private String mapid;
	// 坐标
	private int mapx;
	private int mapy;
	private int type;
	public String getMapid() {
		return mapid;
	}
	public void setMapid(String mapid) {
		this.mapid = mapid;
	}
	public int getMapx() {
		return mapx;
	}
	public void setMapx(int mapx) {
		this.mapx = mapx;
	}
	public int getMapy() {
		return mapy;
	}
	public void setMapy(int mapy) {
		this.mapy = mapy;
	}
	public int getType() {
		return type;
	}
	public void setType(int type) {
		this.type = type;
	}
	
}
