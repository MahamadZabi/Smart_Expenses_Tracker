package Expense_tracker;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) throws Exception {

        ExpenseDAO dao = new ExpenseDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Expense");
            System.out.println("2. View All");
            System.out.println("3. Category Report");
            System.out.println("4. Monthly Report");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Category: ");
                    String cat = sc.nextLine();
                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();
                    dao.addExpense(title, cat, amt, date);
                    break;

                case 2:
                    dao.getAllExpenses().forEach(System.out::println);
                    break;

                case 3:
                    dao.categoryReport();
                    break;

                case 4:
                    dao.monthlyReport();
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}
