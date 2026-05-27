import java.util.*;

public class Portfolio {
    private double balance;
    private HashMap<String, Integer> holdings;
    private ArrayList<Transaction> transactions;

    public Portfolio(double balance) {
        this.balance = balance;
        holdings = new HashMap<>();
        transactions = new ArrayList<>();
    }

    public void buyStock(Stock stock, int quantity) {
        double totalCost = stock.getPrice() * quantity;

        if (totalCost > balance) {
            System.out.println("Insufficient balance!");
            return;
        }

        balance -= totalCost;

        holdings.put(stock.getSymbol(),
                holdings.getOrDefault(stock.getSymbol(), 0) + quantity);

        transactions.add(new Transaction("BUY", stock.getSymbol(), quantity));

        System.out.println("Stock purchased successfully!");
    }

    public void sellStock(Stock stock, int quantity) {
        int owned = holdings.getOrDefault(stock.getSymbol(), 0);

        if (owned < quantity) {
            System.out.println("Not enough stocks to sell!");
            return;
        }

        balance += stock.getPrice() * quantity;

        holdings.put(stock.getSymbol(), owned - quantity);

        transactions.add(new Transaction("SELL", stock.getSymbol(), quantity));

        System.out.println("Stock sold successfully!");
    }

    public void showPortfolio() {
        System.out.println("\n===== PORTFOLIO =====");
        System.out.println("Balance: ₹" + balance);

        for (String stock : holdings.keySet()) {
            System.out.println(stock + " -> " + holdings.get(stock) + " shares");
        }
    }

    public void showTransactions() {
        System.out.println("\n===== TRANSACTIONS =====");

        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }
}