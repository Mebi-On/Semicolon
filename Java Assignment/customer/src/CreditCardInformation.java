import java.time.YearMonth;

public class CreditCardInformation {
    private String cvv;
    private YearMonth exiryDate;
    private String number;
    private String nameOnCard;
    private CardType type;

    public CreditCardInformation(String cvv, YearMonth exiryDate, String number, String nameOnCard, CardType type){
        this.cvv = cvv;
        this.exiryDate = exiryDate;
        this.number = number;
        this.nameOnCard = nameOnCard;
        this.type = type;
    }

}
