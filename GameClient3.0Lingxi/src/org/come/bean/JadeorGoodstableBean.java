package org.come.bean;

import org.come.entity.Goodstable;
import org.come.entity.PartJade;

public class JadeorGoodstableBean {
	
	private Goodstable goodstable;
	private PartJade partJade;
	private int type; //1-5表示玉符的5种品质   6表示九天玄玉
	
	public Goodstable getGoodstable() {
		return goodstable;
	}
	public void setGoodstable(Goodstable goodstable) {
		this.goodstable = goodstable;
	}
	public PartJade getPartJade() {
		return partJade;
	}
	public void setPartJade(PartJade partJade) {
		this.partJade = partJade;
	}
	public int getType() {
		return type;
	}
	public void setType(int type) {
		this.type = type;
	}
}
