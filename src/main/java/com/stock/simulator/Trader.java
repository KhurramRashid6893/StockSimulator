package com.stock.simulator;

import java.math.BigDecimal;

public class Trader {
    private String name;
    private BigDecimal balance;
    private Portfolio portfolio;

    public Trader(String name, BigDecimal initialBalance) {
        this.name = name;
        this.balance = initialBalance;
        this.portfolio = new Portfolio();
    }

    public String getName() {
        return name;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }
}