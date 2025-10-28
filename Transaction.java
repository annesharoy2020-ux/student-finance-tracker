public class Transaction {
    private static int counter = 1;
    private int transactionID;
    private String type;      // Income or Expense
    private String category;
    private double amount;

    public Transaction(String type, String category, double amount) {
        this.transactionID = counter++;
        this.type = type;
        this.category = category;
        this.amount = amount;
    }

    public void display() {
        System.out.println(transactionID + ". " + type + " | " + category + " | Rs." + amount);
    }

    public String getType() {
        return type;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }
}
