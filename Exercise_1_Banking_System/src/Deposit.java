import java.time.LocalDate;

public class Deposit
{
    private double amount;
    private LocalDate depositedDate;

    public Deposit(double amount, LocalDate depositedDate)
    {
        this.amount = amount;
        this.depositedDate = depositedDate;
    }

    public double getAmount()
    {
        return amount;
    }

    public LocalDate getDepositedDate()
    {
        return depositedDate;
    }
}
