package org.come.entity;

import java.math.BigDecimal;

/**
 * 
 * @author 曾诏恒
 * @time 2019年7月17日14:16:18
 * 
 */
public class RegionResult implements Comparable<RegionResult>{

	// 地域名称
	private String RE_NAME;
	// 区域ID
	private BigDecimal RA_ID;
	// 区域名称
	private String RA_NAME;
	private String ip;
	private int port;
	private String DowPort;

	public RegionResult() {
		// TODO Auto-generated constructor stub
	}

	public String getRE_NAME() {
		return RE_NAME;
	}

	public void setRE_NAME(String rE_NAME) {
		RE_NAME = rE_NAME;
	}

	public BigDecimal getRA_ID() {
		return RA_ID;
	}

	public void setRA_ID(BigDecimal rA_ID) {
		RA_ID = rA_ID;
	}

	public String getRA_NAME() {
		return RA_NAME;
	}

	public void setRA_NAME(String rA_NAME) {
		RA_NAME = rA_NAME;
	}

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	public int getPort() {
		return port;
	}

	public void setPort(int port) {
		this.port = port;
	}

	public String getDowPort() {
		return DowPort;
	}

	public void setDowPort(String dowPort) {
		DowPort = dowPort;
	}

	@Override
	public int compareTo(RegionResult o) {
		return RA_ID.intValue()-o.getRA_ID().intValue();
	}
}
