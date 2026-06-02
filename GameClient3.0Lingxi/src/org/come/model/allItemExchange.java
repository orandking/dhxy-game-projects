package org.come.model;

import java.util.concurrent.ConcurrentHashMap;

public class allItemExchange {
	private ConcurrentHashMap<Integer, ItemExchange> allItemExchange;

	public ConcurrentHashMap<Integer, ItemExchange> getAllItemExchange() {
		return allItemExchange;
	}

	public void setAllItemExchange(ConcurrentHashMap<Integer, ItemExchange> allItemExchange) {
		this.allItemExchange = allItemExchange;
	}

	
}
