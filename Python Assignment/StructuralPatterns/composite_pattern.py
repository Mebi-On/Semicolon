class File:
    def show(self):
        return "File"

class Folder:
    def __init__(self):
        self.items = []

    def add(self, item):
        self.items.append(item)

    def show(self):
        return [item.show() for item in self.items]


folder = Folder()
folder.add(File())
folder.add(File())

print(folder.show())