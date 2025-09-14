package com.stock.simulator;

import java.math.BigDecimal;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static Trader trader;

    public static void main(String[] args) {
        System.out.println("Welcome to the Java Stock Trading Simulator!");
        System.out.print("Please enter your name: ");
        String name = scanner.nextLine();
        trader = new Trader(name, new BigDecimal("10000.00"));

        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = scanner.nextLine();
            switch (choice.toLowerCase()) {
                case "1":
                case "buy":
                    buyStock();
                    break;
                case "2":
                case "sell":
                    sellStock();
                    break;
                case "3":
                case "view portfolio":
                    viewPortfolio();
                    break;
                case "4":
                case "view market":
                    viewMarket();
                    break;
                case "5":
                case "exit":
                    running = false;
                    System.out.println("Thank you for using the simulator. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.printf("Current Balance: $%.2f\n", trader.getBalance());
        System.out.println("1. Buy Stock");
        System.out.println("2. Sell Stock");
        System.out.println("3. View Portfolio");
        System.out.println("4. View Market");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void buyStock() {
        System.out.println("\n--- Buy Stock ---");
        viewMarket();
        System.out.print("Enter stock symbol to buy: ");
        String symbol = scanner.nextLine().toUpperCase();
        Stock stockToBuy = StockMarket.getStock(symbol);

        if (stockToBuy == null) {
            System.out.println("Invalid stock symbol. Please try again.");
            return;
        }

        try {
            System.out.print("Enter number of shares to buy: ");
            int quantity = Integer.parseInt(scanner.nextLine());
            if (quantity <= 0) {
                System.out.println("Quantity must be a positive number.");
                return;
            }

            BigDecimal cost = stockToBuy.getPrice().multiply(new BigDecimal(quantity));
            if (trader.getBalance().compareTo(cost) < 0) {
                System.out.println("Insufficient funds to complete the purchase.");
                return;
            }

            trader.setBalance(trader.getBalance().subtract(cost));
            trader.getPortfolio().addStock(symbol, quantity);
            System.out.printf("Successfully bought %d shares of %s for $%.2f.\n",
                              quantity, stockToBuy.getName(), cost);

        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity. Please enter a number.");
        }
    }

    private static void sellStock() {
        System.out.println("\n--- Sell Stock ---");
        viewPortfolio();
        System.out.print("Enter stock symbol to sell: ");
        String symbol = scanner.nextLine().toUpperCase();
        Stock stockToSell = StockMarket.getStock(symbol);

        if (stockToSell == null || !trader.getPortfolio().hasStock(symbol)) {
            System.out.println("You do not own this stock.");
            return;
        }

        try {
            System.out.print("Enter number of shares to sell: ");
            int quantity = Integer.parseInt(scanner.nextLine());
            int sharesOwned = trader.getPortfolio().getStocks().getOrDefault(symbol, 0);

            if (quantity <= 0 || quantity > sharesOwned) {
                System.out.println("Invalid quantity. You can only sell between 1 and " + sharesOwned + " shares.");
                return;
            }

            BigDecimal proceeds = stockToSell.getPrice().multiply(new BigDecimal(quantity));
            trader.setBalance(trader.getBalance().add(proceeds));
            trader.getPortfolio().removeStock(symbol, quantity);
            System.out.printf("Successfully sold %d shares of %s for $%.2f.\n",
                              quantity, stockToSell.getName(), proceeds);

        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity. Please enter a number.");
        }
    }

    private static void viewPortfolio() {
        System.out.printf("\n--- %s's Portfolio ---\n", trader.getName());
        System.out.printf("Current Balance: $%.2f\n", trader.getBalance());
        
        System.out.println("\n--- Your Stocks ---");
        if (trader.getPortfolio().getStocks().isEmpty()) {
            System.out.println("You do not own any stocks yet.");
        } else {
            trader.getPortfolio().getStocks().forEach((symbol, quantity) -> {
                Stock stock = StockMarket.getStock(symbol);
                if (stock != null) {
                    System.out.printf("- %s (%s): %d shares @ $%.2f each\n", 
                                      stock.getName(), stock.getSymbol(), quantity, stock.getPrice());
                }
            });
        }
    }

    private static void viewMarket() {
        System.out.println("\n--- Available Stocks ---");
        StockMarket.getAvailableStocks().forEach((symbol, stock) -> {
            System.out.println("- " + stock.toString());
        });
    }
}