import User

class Customer(User):
    def __init__(self, age, email_address, home_address, name, password, phone):
        super().__init__(age, email_address, home_address, name, password, phone)
        self.billing_information = []
        self.shopping_cart = None #Change to see what happens

