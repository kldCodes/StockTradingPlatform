public class Transaction {
    private String type;
    private String stockSymbol;
    private int quantity;

    public Transaction(String type, String stockSymbol, int quantity) {
        this.type = type;
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return type + " -> " + stockSymbol + " | Quantity: " + quantity;
    }
}