class RealBank:
    def withdraw(self):
        return "Money withdrawn"

class ATMCard:
    def __init__(self):
        self.bank = RealBank()

    def withdraw(self):
        return self.bank.withdraw()


card = ATMCard()
print(card.withdraw())