import java.time.LocalDate;

public class CreditCard
{
    private String number;
    private LocalDate validTo;

    public CreditCard(String number, LocalDate validTo)
    {
        this.number = number;
        this.validTo = validTo;
    }

    public CreditCard copy(){
        return new CreditCard(number, validTo);
    }
}
