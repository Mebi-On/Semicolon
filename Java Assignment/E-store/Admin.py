import User

class Admin(User):
    def __init__(self, age, email_address, home_address, name, password, phone):
        super().__init__(age, email_address, home_address, name, password, phone)


