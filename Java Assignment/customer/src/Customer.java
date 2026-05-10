import java.util.ArrayList;

public class Customer extends User {
    private ArrayList<BillingInformation> billingInformations;
    private ShoppingCart shoppingCart;

    public Customer(int age, String emailAddress, Address homeAddress,
                    String name, String password, String phone) {
        super(age, emailAddress, homeAddress, name, password, phone);
    }

}
