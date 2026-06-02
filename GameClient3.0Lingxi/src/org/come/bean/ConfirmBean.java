package org.come.bean;

public class ConfirmBean {
	private int type;
	private String MSG;
	private String value;//额外数据
	public int getType() {
		return type;
	}
	public void setType(int type) {
		this.type = type;
	}
	public String getMSG() {
		return MSG;
	}
	public void setMSG(String mSG) {
		MSG = mSG;
	}
    public String getValue() {
        return value;
    }
    public void setValue(String value) {
        this.value = value;
    }
	
}
