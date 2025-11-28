import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Account
{
    private String accountNumber;
    private List<Deposit> deposits;

    public void deposit(double amount, LocalDate depositedDate)
    {
        if (calculateBalance() + amount < 0)
        {
            System.out.println("Balance to small to make this withdrawal");
            return;
        }
        deposits.add(new Deposit(amount, depositedDate));
    }

    public List<Deposit> getDeposits()
    {
        return new ArrayList<>(deposits);
    }

    public double calculateBalance(){
        return deposits.stream()
                .mapToDouble(Deposit::getAmount)
                .sum();
    }

    public int numberOfDeposits() {
        return deposits.size();
    }
}
