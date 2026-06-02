package org.come.model;

import java.util.concurrent.ConcurrentHashMap;

/**
 * @author HGC<br>
 * @time 2020年1月10日 下午2:14:11<br>
 * @class 类名:allPetExchange<br>
 */
public class allPetExchange {
    private ConcurrentHashMap<Integer, petExchange> allPetExchange;

    public ConcurrentHashMap<Integer, petExchange> getAllPetExchange() {
        return allPetExchange;
    }

    public void setAllPetExchange(ConcurrentHashMap<Integer, petExchange> allPetExchange) {
        this.allPetExchange = allPetExchange;
    }

}
