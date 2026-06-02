package org.come.entity;

import java.math.BigDecimal;
/**
 * 帮派bean
 * @author 叶豪芳
 * @date : 2017年11月27日 上午10:05:53
 */
public class Gang {
    private BigDecimal gangid;

    private String gangname;

    private BigDecimal gangnumber;

    private BigDecimal pkvalue;

    private BigDecimal builder;

    private BigDecimal property;

    private BigDecimal ganggrade;

    private String founder;

    private String gangbelong;

    private String introduction;

    public BigDecimal getGangid() {
        return gangid;
    }

    public void setGangid(BigDecimal gangid) {
        this.gangid = gangid;
    }

    public String getGangname() {
        return gangname;
    }

    public void setGangname(String gangname) {
        this.gangname = gangname == null ? null : gangname.trim();
    }

    public BigDecimal getGangnumber() {
        return gangnumber;
    }

    public void setGangnumber(BigDecimal gangnumber) {
        this.gangnumber = gangnumber;
    }

    public BigDecimal getPkvalue() {
        return pkvalue;
    }

    public void setPkvalue(BigDecimal pkvalue) {
        this.pkvalue = pkvalue;
    }

    public BigDecimal getBuilder() {
        return builder;
    }

    public void setBuilder(BigDecimal builder) {
        this.builder = builder;
    }

    public BigDecimal getProperty() {
        return property;
    }

    public void setProperty(BigDecimal property) {
        this.property = property;
    }

    public BigDecimal getGanggrade() {
        return ganggrade;
    }

    public void setGanggrade(BigDecimal ganggrade) {
        this.ganggrade = ganggrade;
    }

    public String getFounder() {
        return founder;
    }

    public void setFounder(String founder) {
        this.founder = founder == null ? null : founder.trim();
    }

    public String getGangbelong() {
        return gangbelong;
    }

    public void setGangbelong(String gangbelong) {
        this.gangbelong = gangbelong == null ? null : gangbelong.trim();
    }

    public String getIntroduction() {
        return introduction;
    }

    public void setIntroduction(String introduction) {
        this.introduction = introduction == null ? null : introduction.trim();
    }
}