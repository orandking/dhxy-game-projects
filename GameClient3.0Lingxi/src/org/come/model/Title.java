package org.come.model;
/**
 * 称谓
 * @author Administrator
 *
 */
public class Title {
	// id
	private Integer id;
	// 称谓名称
	private String titlename;
	// 条件
	private String exist;
    //描述
	private String text;
	//属性
	private String value;
	//特效皮肤
	private String skin;
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitlename() {
		return titlename;
	}

	public void setTitlename(String titlename) {
		this.titlename = titlename;
	}

	public String getExist() {
		return exist;
	}

	public void setExist(String exist) {
		this.exist = exist;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getSkin() {
		return skin;
	}

	public void setSkin(String skin) {
		this.skin = skin;
	}
	
	
}
