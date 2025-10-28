public class Budget {
    private String category;
    private double limitAmount;
    private double spentAmount;

    public Budget(String category, double limitAmount) {
        this.category = category;
        this.limitAmount = limitAmount;
        this.spentAmount = 0;
    }

    public String getCategory() {
        return category;
    }

    public double getLimitAmount() {
        return limitAmount;
    }

    public double getSpentAmount() {
        return spentAmount;
    }

    public void setLimitAmount(double limitAmount) {
        this.limitAmount = limitAmount;
    }

    public void addExpense(double amount) {
        spentAmount += amount;
    }

    public void updateSpent(double amount) {
        this.spentAmount = amount;
    }

    public double getRemaining() {
        return limitAmount - spentAmount;
    }
}
