import java.time.LocalDate;

public class Creditcard
{
    private String number;
    private LocalDate validTo;

    public Creditcard(String number, LocalDate validTo)
    {
        this.number = number;
        this.validTo = validTo;
    }

    public Creditcard copy(){
        return new Creditcard(number, validTo);
    }
}
