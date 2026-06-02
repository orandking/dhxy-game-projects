package org.come.bean;

import java.math.BigDecimal;

public class LaborRole {
    private BigDecimal roleId;
    private String name;
    private int lvl;
    private int cz;//充值金额
    private int cj;//抽奖金额
    public BigDecimal getRoleId() {
        return roleId;
    }
    public void setRoleId(BigDecimal roleId) {
        this.roleId = roleId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getLvl() {
        return lvl;
    }
    public void setLvl(int lvl) {
        this.lvl = lvl;
    }
    public int getCz() {
        return cz;
    }
    public void setCz(int cz) {
        this.cz = cz;
    }
    public int getCj() {
        return cj;
    }
    public void setCj(int cj) {
        this.cj = cj;
    }
    
    
}
