package org.come.bean;

import java.util.List;

import org.come.model.Gamemap;
import org.come.model.Npctable;

/**
 * 返回地图信息和该地图所有NPC信息
 * 
 * @author 叶豪芳
 * @date : 2017年11月30日 下午2:38:26
 */
public class MapNpcResultBean {

	private Gamemap gamemap;
	private List<Npctable> npctables;

	public Gamemap getGamemap() {
		return gamemap;
	}

	public void setGamemap(Gamemap gamemap) {
		this.gamemap = gamemap;
	}

	public List<Npctable> getNpctables() {
		return npctables;
	}

	public void setNpctables(List<Npctable> npctables) {
		this.npctables = npctables;
	}

}
