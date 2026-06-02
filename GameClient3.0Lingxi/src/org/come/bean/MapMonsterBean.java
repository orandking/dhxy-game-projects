package org.come.bean;

import come.tool.Fighting.CreepsMovePath;


/**
 * 地图怪物bean
 * @author 叶豪芳
 * @date 2017年12月28日 上午1:31:02
 * 
 */ 
public class MapMonsterBean {
	// 怪物坐标
	private Integer x;
	private Integer y;
	// 怪物ID
	private Integer robotid;
	// 怪物名称
	private String robotname;
	// 怪物称谓
	private String robottitle;
	//跟随玩家名称
	private String follow;
	// 皮肤
	private String robotskin;
	//怪物类型
	private int robottype;
	// 位置标识
	private Integer i;
	// 状态标识
	private int type=0;
	private transient CreepsMovePath movePath;
	private transient PathPoint HP;
	//怪物特效
	private String tx;

	public String getTx() {
		return tx;
	}

	public void setTx(String tx) {
		this.tx = tx;
	}

	public CreepsMovePath getMovePath() {
		return movePath;
	}
	public void setMovePath(CreepsMovePath movePath) {
		this.movePath = movePath;
	}
	public Integer getX() {
		return x;
	}
	public void setX(Integer x) {
		this.x = x;
	}
	public Integer getY() {
		return y;
	}
	public void setY(Integer y) {
		this.y = y;
	}
	
	public Integer getRobotid() {
		return robotid;
	}
	public void setRobotid(Integer robotid) {
		this.robotid = robotid;
	}
	public String getRobotname() {
		return robotname;
	}
	public void setRobotname(String robotname) {
		this.robotname = robotname;
	}
	public String getRobotskin() {
		return robotskin;
	}
	public void setRobotskin(String robotskin) {
		this.robotskin = robotskin;
	}
	public Integer getI() {
		return i;
	}
	public void setI(Integer i) {
		this.i = i;
	}
	public int getType() {
		return type;
	}
	public void setType(int type) {
		this.type = type;
	}
	public int getRobottype() {
		return robottype;
	}
	public void setRobottype(int robottype) {
		this.robottype = robottype;
	}
	public String getRobottitle() {
		return robottitle;
	}
	public void setRobottitle(String robottitle) {
		this.robottitle = robottitle;
	}
	public String getFollow() {
		return follow;
	}
	public void setFollow(String follow) {
		this.follow = follow;
	}
	public PathPoint getHP() {
		return HP;
	}
	public void setHP(PathPoint hP) {
		HP = hP;
	}
	
}
