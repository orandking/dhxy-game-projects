package org.cbg.bean;

import java.math.BigDecimal;

/**
 * 订单查询bean
 * @author Administrator
 *
 */
public class SearchOrderBean {
    /**
     * 状态（1未付钱  2超时 3已付钱 4已取货 5 所有订单 ）
     */
    private Integer status;
    
    /**
     * 查询时间（1一周内  2一个月内 3一个月前）
     */
    private Integer time;
    
    /**
     * 页数
     */
    private Integer pageNum;
    
    /**
     * 角色ID
     */
	private BigDecimal role_id;
	
	
	/**
	 *  角色ID
	 * @return
	 */
	public BigDecimal getRole_id() {
		return role_id;
	}
	/**
	 *  角色ID
	 * @param role_id
	 */
	public void setRole_id(BigDecimal role_id) {
		this.role_id = role_id;
	}

	/**
	 * 状态（1未付钱  2超时 3已付钱 4已取货 5 所有订单 ）
	 * @return
	 */
	public Integer getStatus() {
		return status;
	}
	/**
	 * 状态（1未付钱  2超时 3已付钱 4已取货 5 所有订单 ）
	 * @param status
	 */
	public void setStatus(Integer status) {
		this.status = status;
	}

	/**
	 * 查询时间（1一周内  2一个月内 3一个月前）
	 * @return
	 */
	public Integer getTime() {
		return time;
	}

	/**
	 * 查询时间（1一周内  2一个月内 3一个月前）
	 * @param time
	 */
	public void setTime(Integer time) {
		this.time = time;
	}

	/**
	 * 页数
	 * @return
	 */
	public Integer getPageNum() {
		return pageNum;
	}

	/**
	 * 页数
	 * @param pageNum
	 */
	public void setPageNum(Integer pageNum) {
		this.pageNum = pageNum;
	}
    
}
