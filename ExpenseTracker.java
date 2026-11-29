import java.util.*;
import java.util.Scanner;

//Custom Exception
class InvalidAmountException extends Exception {
    InvalidAmountException(String msg) {
        super(msg);
    }
}

// Expense class
class Expense {
    String title, category;
    double amount;

    Expense(String title, String category, double amount) throws InvalidAmountException {

        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than 0");
        }

        this.title = title;
        this.category = category;
        this.amount = amount;
    }
}

// Main class
public class ExpenseTracker {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Expense> list = new ArrayList<>();

    // Add Expense method
    static void addExpense() throws InvalidAmountException {

        System.out.println("Title: ");
        String t = sc.nextLine();

        System.out.println("Category: ");
        String c = sc.nextLine();

        System.out.println("Amount: ");
        double a = Double.parseDouble(sc.nextLine());

        list.add(new Expense(t, c, a));

        System.out.println("Added!");
    }

    // View Expense Method
    static void viewAll() {

        if (list.isEmpty()) {
            System.out.println("Empty");
            return;
        }

        for (Expense e : list) {
            System.out.println(e.title + " | " + e.category + " | Rs." + e.amount);
        }
    }

    // Main method
    public static void main(String[] args) {
        while (true) {

            System.out.println("\n.Add  2.View  3. Total  4.Exit");

            try {
                System.out.println("Choice: ");

                int ch = Integer.parseInt(sc.nextLine().trim());

                if (ch == 1) {
                    addExpense();
                } else if (ch == 2) {
                    viewAll();
                } else if (ch == 3) {
                    double total = 0;

                    for (Expense e : list) {
                        total = total + e.amount;
                    }

                    System.out.println("Total: Rs" + total);
                }

                else if (ch == 4) {
                    System.out.println("Bye!");
                    break;
                }

                else {
                    throw new IllegalArgumentException("Choose 1-4 only");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Enter a valid number , not text!");
            } catch (InvalidAmountException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("--done--");
            }
        }
    }
}