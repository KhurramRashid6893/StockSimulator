package com.stock.simulator;

import java.util.HashMap;
import java.util.Map;

public class Portfolio {
    private final Map<String, Integer> stocks;

    public Portfolio() {
        this.stocks = new HashMap<>();
    }

    public void addStock(String symbol, int quantity) {
        stocks.put(symbol, stocks.getOrDefault(symbol, 0) + quantity);
    }

    public void removeStock(String symbol, int quantity) {
        int currentQuantity = stocks.getOrDefault(symbol, 0);
        if (currentQuantity - quantity <= 0) {
            stocks.remove(symbol);
        } else {
            stocks.put(symbol, currentQuantity - quantity);
        }
    }

    public Map<String, Integer> getStocks() {
        return new HashMap<>(stocks);
    }

    public boolean hasStock(String symbol) {
        return stocks.containsKey(symbol);
    }
}