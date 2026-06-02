package org.dh;


import java.math.BigDecimal;

/**
 * 兑换物品表
 */
public class GoodsExchange {

    private int eId;//兑换id
    private int type;//分类
    private String consume;//消耗
    private BigDecimal gid;//物品ID
    private String goodssname;//物品名称
    private String instruction;//说明
    private String[] instructions;//说明
private String skin;//皮肤
    private String value;//属性值
    public int geteId() {
        return eId;
    }
    public void seteId(int eId) {
        this.eId = eId;
    }
    public int getType() {
        return type;
    }
    public void setType(int type) {
        this.type = type;
    }
    public String getConsume() {
        return consume;
    }
    public void setConsume(String consume) {
        this.consume = consume;
    }
    public BigDecimal getGid() {
        return gid;
    }
    public void setGid(BigDecimal gid) {
        this.gid = gid;
    }
    public String getGoodssname() {
        return goodssname;
    }
    public void setGoodssname(String goodssname) {
        this.goodssname = goodssname;
    }

    public String getInstruction() {
        return instruction;
    }

    public void setInstruction(String instruction) {
        this.instruction = instruction;
    }

    public String[] getInstructions() {
        return instructions;
    }

    public void setInstructions(String[] instructions) {
        this.instructions = instructions;
    }

    public String getSkin() {
        return skin;
    }

    public void setSkin(String skin) {
        this.skin = skin;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
