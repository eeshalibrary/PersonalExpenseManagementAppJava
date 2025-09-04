import java.util.ArrayList;
import java.util.List;

public class ExpenseManager{
    private List<Expense> Expenses=new ArrayList<>();

    public void addExpense(Expense expense){
        expense.add(expense);
    }
    public List<Expense> getExpenses(){
        return expenses;
    }

    public double getTotal(){
        double total=0;
        for(Expense e: expenses){
            total+=e.getAmount();
        }
        return total;
    }
}