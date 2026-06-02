package org.come.bean;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 
 * @author 黄建彬
 *
 *用来显示对应npc的菜单
 */
public class NpcMenuBean {
	//npc类型
	private String type;
	//对话信息
	private String talkMess;
	
	private NpcSureMenuBean sureBean;
	
	//固定的菜单(菜单名，actinID)   此处有顺序要求改用LinkedHashMap更快捷方便，不需要考虑多线程
	private Map<String, String> inittitle=new LinkedHashMap<String, String>();

	public String getTalkMess() {
		return talkMess;
	}

	public void setTalkMess(String talkMess) {
		this.talkMess = talkMess;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public NpcSureMenuBean getSureBean() {
		return sureBean;
	}

	public void setSureBean(NpcSureMenuBean sureBean) {
		this.sureBean = sureBean;
	}

	public Map<String, String> getInittitle() {
		return inittitle;
	}

	public void setInittitle(Map<String, String> inittitle) {
		this.inittitle = inittitle;
	}



}
