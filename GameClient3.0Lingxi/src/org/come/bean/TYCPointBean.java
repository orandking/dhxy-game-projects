package org.come.bean;

import org.come.until.JmSum;


public class TYCPointBean {
	/**行*/
	private Integer row;
	/**列*/
	private Integer rank;
	/**表ID*/
	private Integer tableId;
	/**最大点数*/
	private Integer maxPoint;
	/**当前学习点数*/
	private Integer nowPoint;
	/**条件类型*/
	private TYCTypeBean  tycTypeBean;
	
	public Integer getRow() {
		if (row == null)setRow(0);
		return (int) JmSum.MZ(row);
	}

	public void setRow(Integer row) {
		this.row = (int) JmSum.ZM(row);
	}

	public Integer getRank() {
		if (rank == null)setRank(0);
		return (int) JmSum.MZ(rank);
	}

	public void setRank(Integer rank) {
		this.rank = (int) JmSum.ZM(rank);
	}

	public Integer getTableId() {
		if (tableId == null)setTableId(0);
		return (int) JmSum.MZ(tableId);
	}

	public void setTableId(Integer tableId) {
		this.tableId = (int) JmSum.ZM(tableId);
	}

	public Integer getMaxPoint() {
		if (maxPoint == null)setMaxPoint(0);
		return (int) JmSum.MZ(maxPoint);
	}

	public void setMaxPoint(Integer maxPoint) {
		this.maxPoint = (int) JmSum.ZM(maxPoint);
	}

	public Integer getNowPoint() {
		if (nowPoint == null)setNowPoint(0);
		return (int) JmSum.MZ(nowPoint);
	}

	public void setNowPoint(Integer nowPoint) {
		this.nowPoint = (int) JmSum.ZM(nowPoint);
	}

	public TYCTypeBean getTycTypeBean() {
		return tycTypeBean;
	}

	public void setTycTypeBean(TYCTypeBean tycTypeBean) {
		this.tycTypeBean = tycTypeBean;
	}

	public String setPoint(Integer nowPoint) {
		setNowPoint(nowPoint);
		if (getNowPoint()>getMaxPoint()) {
			nowPoint=maxPoint;
			return getMaxPoint().toString();
		}
		return getNowPoint()+"/"+getMaxPoint();
	}
}
