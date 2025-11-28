import java.time.LocalDate;

public class CreditcardAccount extends Account
{
    private double creditLimit;
    private Creditcard creditcard;

    public CreditcardAccount(double creditLimit)
    {
        this.creditLimit = creditLimit;
        this.creditcard = new Creditcard("1234 5678 1234 5678", LocalDate.now().plusYears(3));
    }

    @Override
    public void deposit(double amount, LocalDate depositedDate)
    {
        super.deposit(amount, depositedDate);
    }

    @Override
    public double calculateBalance()
    {
        return super.calculateBalance() + creditLimit;
    }

    public Creditcard getCreditCard() {
        return creditcard.copy();
    }
}
