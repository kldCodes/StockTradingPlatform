import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Stock> market = new ArrayList<>();

        market.add(new Stock("TCS", "Tata Consultancy Services", 3500));
        market.add(new Stock("INFY", "Infosys", 1600));
        market.add(new Stock("RELIANCE", "Reliance Industries", 2800));

        Portfolio portfolio = new Portfolio(100000);

        while (true) {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transactions");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n===== MARKET DATA =====");
                    for (int i = 0; i < market.size(); i++) {
                        System.out.println((i + 1) + ". " + market.get(i));
                    }
                    break;

                case 2:
                    for (int i = 0; i < market.size(); i++) {
                        System.out.println((i + 1) + ". " + market.get(i));
                    }

                    System.out.print("Choose stock number: ");
                    int buyChoice = sc.nextInt();

                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();

                    portfolio.buyStock(market.get(buyChoice - 1), buyQty);
                    break;

                case 3:
                    for (int i = 0; i < market.size(); i++) {
                        System.out.println((i + 1) + ". " + market.get(i));
                    }

                    System.out.print("Choose stock number: ");
                    int sellChoice = sc.nextInt();

                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();

                    portfolio.sellStock(market.get(sellChoice - 1), sellQty);
                    break;

                case 4:
                    portfolio.showPortfolio();
                    break;

                case 5:
                    portfolio.showTransactions();
                    break;

                case 6:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}