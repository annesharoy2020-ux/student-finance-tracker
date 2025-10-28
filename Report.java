import java.util.*;

public class Report {
    public static void generateReport(List<Transaction> transactions, Map<String, Budget> budgets, double totalIncome) {
        double totalExpense = 0;
        for (Transaction t : transactions) {
            if (t.getType().equalsIgnoreCase("expense"))
                totalExpense += t.getAmount();
        }

        double totalBudget = budgets.values().stream().mapToDouble(Budget::getLimitAmount).sum();
        double totalSaved = totalIncome - totalExpense;

        System.out.println("\n========= MONTHLY FINANCIAL REPORT =========");
        System.out.println("Total Income     : Rs." + totalIncome);
        System.out.println("Total Expense    : Rs." + totalExpense);
        System.out.println("Total Budget Set : Rs." + totalBudget);
        System.out.println("Net Savings      : Rs." + totalSaved);
        System.out.println("============================================");

        System.out.println("\n--- Category Breakdown ---");

        for (Budget b : budgets.values()) {
            double spent = b.getSpentAmount();
            double limit = b.getLimitAmount();
            double percentSpent = (limit > 0) ? (spent / limit) * 100 : 0;

            System.out.println(b.getCategory() + ":");
            System.out.println("  Budget : Rs." + limit);
            System.out.println("  Spent  : Rs." + spent);

            if (spent > limit) {
                double overspent = spent - limit;
                System.out.println("  Status : Overspent by Rs." + overspent + " (" + String.format("%.1f", percentSpent) + "%)\n");
            } else {
                double remaining = limit - spent;
                System.out.println("  Status : Within budget (" + String.format("%.1f", percentSpent) + "% spent, Rs." + remaining + " remaining)\n");
            }
        }

        System.out.println("--------------------------------------------");

        if (totalSaved > 0) {
            System.out.println("Even though you may have overspent in some areas,");
            System.out.println("   your overall income still covers your expenses.");
            System.out.println("   Net Savings this month: Rs." + totalSaved);
        } else {
            System.out.println("You overspent this month by Rs." + Math.abs(totalSaved));
            System.out.println("   Consider adjusting your budgets or reducing expenses.");
        }

        System.out.println("============================================");
    }
}
