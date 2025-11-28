import java.time.LocalDate;

public class CreditcardAccount
{
    private double creditLimit;
    private Creditcard creditcard;
    private double accountBalance;

    public CreditcardAccount(double creditLimit)
    {
        this.creditLimit = creditLimit;
        this.creditcard = new Creditcard("1234 5678 1234 5678", LocalDate.now().plusYears(3));
        this.accountBalance = 0;
    }

    public void deposit(double amount, LocalDate depositedDate){

    }

    public Creditcard getCreditCard() {
        return creditcard.copy();
    }
}
