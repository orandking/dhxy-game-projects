package org.dh;

import java.util.concurrent.ConcurrentHashMap;

//TODO 物品兑换
public class allGoodsExchange {
    private ConcurrentHashMap<Integer, GoodsExchange> allGoodsExchange;

    public ConcurrentHashMap<Integer, GoodsExchange> getAllGoodsExchange() {
        return allGoodsExchange;
    }

    public void setAllGoodsExchange(ConcurrentHashMap<Integer, GoodsExchange> allGoodsExchange) {
        this.allGoodsExchange = allGoodsExchange;
    }

}
