package org.come.feixingqi;
import java.math.BigDecimal;
import java.util.List;
public class Feixing {
    private BigDecimal mid;
    //飞行器id
    private Integer feixingid;
    //飞行器名字
    private String  feixingname;
    //飞行器等级
    private Integer feixinglvl;
    private Integer skilllvl;
    //燃灵
    private Integer feixingtili;
    //阶位
    private Integer feixinglorder;
    //经验
    private Integer exp;
    //角色id
    private BigDecimal roleid;


    public BigDecimal getMid() {
        return mid;
    }

    public void setMid(BigDecimal mid) {
        this.mid = mid;
    }

    public Integer getFeixingid() {
        return feixingid;
    }
    public void setFeixingid(Integer feixingid) {
        this.feixingid = feixingid;
    }

    public String getFeixingname() {
        return feixingname;
    }

    public void setFeixingname(String feixingname) {
        this.feixingname = feixingname;
    }

    public Integer getFeixinglvl() {
        return feixinglvl;
    }

    public void setFeixinglvl(Integer feixinglvl) {
        this.feixinglvl = feixinglvl;
    }

    public Integer getFeixingtili() {
        return feixingtili;
    }

    public void setFeixingtili(Integer feixingtili) {
        this.feixingtili = feixingtili;
    }

    public Integer getExp() {
        return exp;
    }

    public void setExp(Integer exp) {
        this.exp = exp;
    }

    public BigDecimal getRoleid() {
        return roleid;
    }

    public void setRoleid(BigDecimal roleid) {
        this.roleid = roleid;
    }

    public Integer getFeixinglorder() {
        return feixinglorder;
    }

    public void setFeixinglorder(Integer feixinglorder) {
        this.feixinglorder = feixinglorder;
    }

    public Integer getSkilllvl() {
        return skilllvl;
    }

    public void setSkilllvl(Integer skilllvl) {
        this.skilllvl = skilllvl;
    }
}
