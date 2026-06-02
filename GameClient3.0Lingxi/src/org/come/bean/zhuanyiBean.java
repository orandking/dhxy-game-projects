package org.come.bean;

import java.math.BigDecimal;

/**
 * 属性转移 313611232
 */
public class zhuanyiBean {
    private String rgids;// 物品id
    private int type;// 类型   1:炼化    2:炼器
    private String newAttr;// 新属性  xxxx&xx=xx&xx=xx
    private int lock; //锁

    public int getLock() {
        return lock;
    }

    public void setLock(int lock) {
        this.lock = lock;
    }
    public String getRgids() {
        return rgids;
    }

    public void setRgids(String rgids) {
        this.rgids = rgids;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getNewAttr() {
        return newAttr;
    }

    public void setNewAttr(String newAttr) {
        this.newAttr = newAttr;
    }
}
