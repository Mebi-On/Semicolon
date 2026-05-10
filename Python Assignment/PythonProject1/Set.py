
class Set:
    def __init__(self):
        self.items = []

    def add(self, item):
        self.items.append(item)

    def pop(self):
        if self.is_empty(): return "Queue is empty"
        return self.items.pop()

    def remove(self, item):
        if self.is_empty(): return "Queue is empty"
        return self.items.pop(item)

    def clear(self):
        return len(self.items) == 0

    def copy(self):
        return len(self.items)

    def discard(self):
        return self.items

    # def is_disjoint(self):
    #     return len(self.items) == 0

    def is_empty(self):
        return len(self.items) == 0

    def display(self):
        return self.items