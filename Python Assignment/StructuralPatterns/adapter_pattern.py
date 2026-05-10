class OldPrinter:
    def print_old(self):
        return "Printing from old printer"

class PrinterAdapter:
    def __init__(self, old_printer):
        self.old_printer = old_printer

    def print(self):
        return self.old_printer.print_old()


printer = OldPrinter()
adapter = PrinterAdapter(printer)

print(adapter.print())