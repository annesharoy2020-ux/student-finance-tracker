import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static List<Transaction> transactions = new ArrayList<>();
    static Map<String, Budget> budgets = new HashMap<>();
    static double totalIncome = 0;
    static User currentUser = null;
    static Map<String, User> userDatabase = new HashMap<>(); // store users by email

    public static void main(String[] args) {
        System.out.println("========== STUDENT FINANCE TRACKER ==========");
        System.out.println("Welcome! Please login or register to continue.");

        while (currentUser == null) {
            System.out.println("\n1. Login");
            System.out.println("2. Register");
            System.out.println("3. Reset Password");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> loginUser();
                case 2 -> registerUser();
                case 3 -> resetPassword();
                case 4 -> {
                    System.out.println("Exiting application. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }

        System.out.println("\nWelcome, " + currentUser.getName() + "! Let's manage your finances.");
        startFinanceMenu();
    }

    // ------------------- LOGIN SYSTEM -------------------
    private static void loginUser() {
        System.out.print("Enter email: ");
        String email = sc.nextLine().trim().toLowerCase();

        if (!userDatabase.containsKey(email)) {
            System.out.println("No account found with that email. Please register first.");
            return;
        }

        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        User u = userDatabase.get(email);
        if (u.login(email, pass)) {
            currentUser = u;
            System.out.println("Login successful!");
        } else {
            System.out.println("Incorrect password!");
        }
    }

    private static void registerUser() {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        String email;
        while (true) {
            System.out.print("Enter your email: ");
            email = sc.nextLine().trim().toLowerCase();

            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                System.out.println("Invalid email format! Please use something like user@gmail.com");
                continue;
            }

            if (userDatabase.containsKey(email)) {
                System.out.println("Account already exists with this email. Try logging in.");
                return;
            }
            break;
        }

        String password;
        while (true) {
            System.out.print("Create password (min 6 chars, 1 number): ");
            password = sc.nextLine();
            if (password.length() >= 6 && password.matches(".*\\d.*")) break;
            System.out.println("Weak password! Must be 6+ chars and include a number.");
        }

        User newUser = new User(name, email, password);
        userDatabase.put(email, newUser);
        System.out.println("Registration successful! Please login now.");
    }

    private static void resetPassword() {
        System.out.print("Enter your registered email: ");
        String email = sc.nextLine().trim().toLowerCase();

        if (!userDatabase.containsKey(email)) {
            System.out.println("No user found with this email.");
            return;
        }

        System.out.print("Enter new password (min 6 chars, 1 number): ");
        String newPass = sc.nextLine();

        if (newPass.length() < 6 || !newPass.matches(".*\\d.*")) {
            System.out.println("Password too weak! Must have 6+ chars and 1 number.");
            return;
        }

        userDatabase.get(email).setPassword(newPass);
        System.out.println("Password reset successfully!");
    }

    // ------------------- MAIN MENU -------------------
    private static void startFinanceMenu() {
        int choice;
        do {
            System.out.println("\n========== STUDENT FINANCE TRACKER ==========");
            System.out.println("1. Add Transaction (Income / Expense)");
            System.out.println("2. View Transactions");
            System.out.println("3. Manage Budgets (Set/View per Category)");
            System.out.println("4. View Monthly Report");
            System.out.println("5. Logout");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addTransaction();
                case 2 -> viewTransactions();
                case 3 -> manageBudgets();
                case 4 -> Report.generateReport(transactions, budgets, totalIncome);
                case 5 -> {
                    System.out.println("Logging out...");
                    currentUser = null;
                    main(null);
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);
    }

    // ------------------- ADD TRANSACTION -------------------
    private static void addTransaction() {
        System.out.println("\n--- Add Transaction ---");
        System.out.print("Enter transaction type (income/expense): ");
        String type = sc.nextLine().trim().toLowerCase();

        if (type.equals("income")) {
            System.out.print("Enter income amount (Rs.): ");
            double amount = sc.nextDouble();
            sc.nextLine();

            totalIncome += amount;
            transactions.add(new Transaction("Income", "Salary/Other", amount));
            System.out.println("Income of Rs." + amount + " added successfully!");
            return;
        }

        if (type.equals("expense")) {
            System.out.println("Select Category Type:");
            System.out.println("1. Predefined");
            System.out.println("2. Custom");
            System.out.print("Enter choice: ");
            int categoryChoice = sc.nextInt();
            sc.nextLine();

            String category;
            if (categoryChoice == 1) {
                System.out.println("Predefined Categories:");
                System.out.println("1. Food");
                System.out.println("2. Rent");
                System.out.println("3. Travel");
                System.out.println("4. Miscellaneous");
                System.out.print("Select category (1-4): ");
                int predefinedChoice = sc.nextInt();
                sc.nextLine();

                switch (predefinedChoice) {
                    case 1 -> category = "Food";
                    case 2 -> category = "Rent";
                    case 3 -> category = "Travel";
                    case 4 -> category = "Miscellaneous";
                    default -> category = "Others";
                }
            } else {
                System.out.print("Enter custom category name: ");
                category = sc.nextLine();
            }

            System.out.print("Enter expense amount (Rs.): ");
            double amount = sc.nextDouble();
            sc.nextLine();

            Transaction t = new Transaction("Expense", category, amount);
            transactions.add(t);

            if (budgets.containsKey(category)) {
                Budget b = budgets.get(category);
                b.addExpense(amount);
                System.out.println("Updated " + category + " budget: Spent Rs." + b.getSpentAmount() + " / Rs." + b.getLimitAmount());
            } else {
                System.out.println("No budget set for this category yet. You can set one under Manage Budgets.");
            }

            System.out.println("Expense added successfully!");
        } else {
            System.out.println("Invalid transaction type! Please type 'income' or 'expense'.");
        }
    }

    // ------------------- VIEW TRANSACTIONS -------------------
    private static void viewTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found!");
            return;
        }

        System.out.println("\n--- All Transactions ---");
        for (Transaction t : transactions) {
            t.display();
        }
    }

    // ------------------- MANAGE BUDGETS -------------------
    private static void manageBudgets() {
        System.out.println("\n--- Manage Budgets ---");

        Set<String> categories = new HashSet<>();
        for (Transaction t : transactions) {
            if (t.getType().equalsIgnoreCase("expense"))
                categories.add(t.getCategory());
        }

        if (categories.isEmpty()) {
            System.out.println("No expense categories found. Add some expense transactions first!");
            return;
        }

        System.out.println("Available Categories:");
        int index = 1;
        List<String> catList = new ArrayList<>(categories);
        for (String c : catList) {
            System.out.println(index++ + ". " + c);
        }

        System.out.print("Select a category number to set/update budget: ");
        int catChoice = sc.nextInt();
        sc.nextLine();

        if (catChoice < 1 || catChoice > catList.size()) {
            System.out.println("Invalid choice!");
            return;
        }

        String selectedCategory = catList.get(catChoice - 1);
        System.out.print("Enter your intended budget for " + selectedCategory + " (Rs.): ");
        double limit = sc.nextDouble();
        sc.nextLine();

        Budget b = budgets.getOrDefault(selectedCategory, new Budget(selectedCategory, limit));
        b.setLimitAmount(limit);
        b.updateSpent(calculateSpent(selectedCategory));

        budgets.put(selectedCategory, b);

        System.out.println("\nBudget for \"" + selectedCategory + "\" set to Rs." + limit);
        System.out.println("Spent: Rs." + b.getSpentAmount());
        System.out.println("Remaining: Rs." + b.getRemaining());
    }

    // ------------------- CALCULATE SPENT -------------------
    private static double calculateSpent(String category) {
        double total = 0;
        for (Transaction t : transactions) {
            if (t.getCategory().equalsIgnoreCase(category) && t.getType().equalsIgnoreCase("expense"))
                total += t.getAmount();
        }
        return total;
    }
}
