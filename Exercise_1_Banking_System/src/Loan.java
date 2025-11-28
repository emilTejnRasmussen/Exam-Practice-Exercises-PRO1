import java.time.LocalDate;

public class Loan extends Account
{
    private double initialAmount;

    @Override
    public void deposit(double amount, LocalDate depositedDate)
    {
        if (amount < 0){
            System.out.println("You cannot make withdrawals from a loan");
            return;
        }

        super.deposit(amount, depositedDate);
    }
}
