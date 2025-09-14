package com.stock.simulator;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class StockMarket {
    private static final Map<String, Stock> availableStocks = new HashMap<>();

    static {
        availableStocks.put("GOOGL", new Stock("GOOGL", "Alphabet Inc.", new BigDecimal("145.50")));
        availableStocks.put("AAPL", new Stock("AAPL", "Apple Inc.", new BigDecimal("180.25")));
        availableStocks.put("MSFT", new Stock("MSFT", "Microsoft Corp.", new BigDecimal("320.75")));
        availableStocks.put("AMZN", new Stock("AMZN", "Amazon.com Inc.", new BigDecimal("135.90")));
    }

    public static Map<String, Stock> getAvailableStocks() {
        return availableStocks;
    }

    public static Stock getStock(String symbol) {
        return availableStocks.get(symbol.toUpperCase());
    }
}