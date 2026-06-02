package org.come.model;

public class Achieve {
	
	private int id;//ID
	private String name;//名称
	private String skin;//皮肤  路径在item文件夹
	private int num;//目标数
	private String color;//展示的颜色
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSkin() {
		return skin;
	}
	public void setSkin(String skin) {
		this.skin = skin;
	}
	public int getNum() {
		return num;
	}
	public void setNum(int num) {
		this.num = num;
	}
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
	
}
