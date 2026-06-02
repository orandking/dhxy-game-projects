package org.come.bean;

import java.math.BigDecimal;

/**
 * 开区表
 * 
 * @author zengr
 * 
 */
public class OpenArea {

	private BigDecimal ot_id;// 表id
	private BigDecimal ot_areaid;// 区域id
	private String ot_areaname;// 区名
	private String ot_belong;// 区归属id
	private String ot_atid;// 代理推荐码
	private String ot_ip;// ip地址
	private String ot_prot;// netty端口
	private String ot_project;// 项目名
	private String ot_memo;// 备用

	public BigDecimal getOt_id() {
		return ot_id;
	}

	public void setOt_id(BigDecimal ot_id) {
		this.ot_id = ot_id;
	}

	public BigDecimal getOt_areaid() {
		return ot_areaid;
	}

	public void setOt_areaid(BigDecimal ot_areaid) {
		this.ot_areaid = ot_areaid;
	}

	public String getOt_areaname() {
		return ot_areaname;
	}

	public void setOt_areaname(String ot_areaname) {
		this.ot_areaname = ot_areaname;
	}

	public String getOt_belong() {
		return ot_belong;
	}

	public void setOt_belong(String ot_belong) {
		this.ot_belong = ot_belong;
	}

	public String getOt_atid() {
		return ot_atid;
	}

	public void setOt_atid(String ot_atid) {
		this.ot_atid = ot_atid;
	}

	public String getOt_ip() {
		return ot_ip;
	}

	public void setOt_ip(String ot_ip) {
		this.ot_ip = ot_ip;
	}

	public String getOt_prot() {
		return ot_prot;
	}

	public void setOt_prot(String ot_prot) {
		this.ot_prot = ot_prot;
	}

	public String getOt_project() {
		return ot_project;
	}

	public void setOt_project(String ot_project) {
		this.ot_project = ot_project;
	}

	public String getOt_memo() {
		return ot_memo;
	}

	public void setOt_memo(String ot_memo) {
		this.ot_memo = ot_memo;
	}

}
