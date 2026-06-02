package org.come.bean;

import java.math.BigDecimal;

public class Quipportname {
    /**
     * 区ID
     */
    private BigDecimal qid;

    /**
     * IP地址
     */
    private String ip;

    /**
     * 端口号netty
     */
    private String port;

    /**
     * 区域名称
     */
    private String qname;

    /**
     * tomcat端口号,充值地址
     */
    private String tport;

    /**
     * 项目名
     */
    private String project;

    /**
     * 区ID
     * @return QID 区ID
     */
    public BigDecimal getQid() {
        return qid;
    }

    /**
     * 区ID
     * @param qid 区ID
     */
    public void setQid(BigDecimal qid) {
        this.qid = qid;
    }

    /**
     * IP地址
     * @return IP IP地址
     */
    public String getIp() {
        return ip;
    }

    /**
     * IP地址
     * @param ip IP地址
     */
    public void setIp(String ip) {
        this.ip = ip == null ? null : ip.trim();
    }

    /**
     * 端口号netty
     * @return PORT 端口号netty
     */
    public String getPort() {
        return port;
    }

    /**
     * 端口号netty
     * @param port 端口号netty
     */
    public void setPort(String port) {
        this.port = port == null ? null : port.trim();
    }

    /**
     * 区域名称
     * @return QNAME 区域名称
     */
    public String getQname() {
        return qname;
    }

    /**
     * 区域名称
     * @param qname 区域名称
     */
    public void setQname(String qname) {
        this.qname = qname == null ? null : qname.trim();
    }

    /**
     * tomcat端口号
     * @return TPORT tomcat端口号
     */
    public String getTport() {
        return tport;
    }

    /**
     * tomcat端口号
     * @param tport tomcat端口号
     */
    public void setTport(String tport) {
        this.tport = tport == null ? null : tport.trim();
    }

    /**
     * 项目名
     * @return PROJECT 项目名
     */
    public String getProject() {
        return project;
    }

    /**
     * 项目名
     * @param project 项目名
     */
    public void setProject(String project) {
        this.project = project == null ? null : project.trim();
    }
}