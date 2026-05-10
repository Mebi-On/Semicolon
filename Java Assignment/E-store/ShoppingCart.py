class ShoppingCart:
    def __init__(self, items=None):
        self.items = items if items is not None else []