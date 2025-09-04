package org.example;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ExpenseManager manager=new ExpenseManager();
        Scanner sc=new Scanner(System.in);

        While(true){
            System.out.println("\n=== Expense Tracker ===");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. View Total");
            System.out.println("4. Exit");
            System.out.println("Choose option: ");

            int choice=sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1:
                    System.out.println("Enter date (dd-mm-yyyy): ");
                    String date = sc.nextLine();
                    System.out.println("Enter Category: ");
                    String category = sc.nextLine();
                    System.out.println("Enter Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Enter note: ");
                    String note = sc.nextLine();

                    manager.addExpense(new Expense(date, category, amount, note));
                    System.out.println(" ----Expense Added----");
                    break;

                case 2:
                    System.out.println("All Expenses: ");
                    for (Expense e : manager.getExpenses()) {
                        System.out / println(e);
                    }
                    break;

                case 3:
                    System.out.println("Total = " + manager.getTotal());
                    break;

                case 4:
                    System.out.println("GoodBye!!!");
                    sc.close();
                    System.exit(0);
            }
            }
    }
}