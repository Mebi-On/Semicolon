public class BillingInformation {
    private String receiversPhoneNumber;
    private String reciversName;
    private Address deliveryAddress;
    private CreditCardInformation creditCardInformation;

    public BillingInformation(String reciversName, String receiversPhoneNumber, Address deliveryAddress, CreditCardInformation creditCardInformatio){
        this.receiversPhoneNumber = receiversPhoneNumber;
        this.reciversName = reciversName;
        this.deliveryAddress = deliveryAddress;
        this.creditCardInformation = creditCardInformation;
    }
}
