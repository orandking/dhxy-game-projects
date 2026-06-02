package org.come.bean;

import java.util.List;

import org.come.entity.Goodstable;

/**
 * 
 * @author 黄建彬
 * 典当的背包信息
 *
 */
public class ListPawnBean {
	
	private List<Goodstable> PawnList;

	public List<Goodstable> getPawnList() {
		return PawnList;
	}

	public void setPawnList(List<Goodstable> pawnList) {
		PawnList = pawnList;
	}

}
