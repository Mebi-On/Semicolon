class Product:
    def __init__(self, product_id, name, price, description, category):
        self.id = product_id
        self.name = name
        self.price = price  # should be Decimal
        self.description = description
        self.category = category