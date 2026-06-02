package org.come.model;

import java.math.BigDecimal;

/**
 * @author HGC<br>
 * @time 2020年1月10日 下午2:14:22<br>
 * @class 类名:petExchange<br>
 */
public class petExchange {

    private int eId;// 兑换id
    private String type;// 分类
    private String consume;// 消耗
    private BigDecimal pid;// 召唤兽id
    private String name;// 召唤兽名称
    private String skin;// 皮肤
    private double grow;// 成长
    private int hp;// hp
    private int mp;// mp
    private int ap;// ap
    private int sp;// sp
    private String five;// 五行
    private String skill;// 天生技能

    public int geteId() {
        return eId;
    }

    public void seteId(int eId) {
        this.eId = eId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getConsume() {
        return consume;
    }

    public void setConsume(String consume) {
        this.consume = consume;
    }

    public BigDecimal getPid() {
        return pid;
    }

    public void setPid(BigDecimal pid) {
        this.pid = pid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGrow() {
        return grow;
    }

    public void setGrow(double grow) {
        this.grow = grow;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getMp() {
        return mp;
    }

    public void setMp(int mp) {
        this.mp = mp;
    }

    public int getAp() {
        return ap;
    }

    public void setAp(int ap) {
        this.ap = ap;
    }

    public int getSp() {
        return sp;
    }

    public void setSp(int sp) {
        this.sp = sp;
    }

    public String getFive() {
        return five;
    }

    public void setFive(String five) {
        this.five = five;
    }

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }

    public String getSkin() {
        return skin;
    }

    public void setSkin(String skin) {
        this.skin = skin;
    }

}
