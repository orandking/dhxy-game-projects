package org.come.bean;

import java.util.List;

/**
 * @author HGC<br>
 * @time 2020年4月28日 下午4:20:47<br>
 * @class 类名:LaborRank<br>
 */
public class LaborRank {
    private int type;//0全服累充  1抽奖次数
    private List<LaborRole> roles;//排行榜的数据
    private LaborRole role;//自己的数据
    private int rank;//自己的名次
    private String value;//额外数据备用字段
    public int getType() {
        return type;
    }
    public void setType(int type) {
        this.type = type;
    }
    public List<LaborRole> getRoles() {
        return roles;
    }
    public void setRoles(List<LaborRole> roles) {
        this.roles = roles;
    }
    public LaborRole getRole() {
        return role;
    }
    public void setRole(LaborRole role) {
        this.role = role;
    }
    public int getRank() {
        return rank;
    }
    public void setRank(int rank) {
        this.rank = rank;
    }
    public String getValue() {
        return value;
    }
    public void setValue(String value) {
        this.value = value;
    }
    
    
}
