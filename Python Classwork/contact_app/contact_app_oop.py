
class Contact:
    def __init__(self, first_name, last_name, number):
        self.first_name = first_name
        self.last_name = last_name
        self.number = number

contact_book = []


new_contact = Contact("John", "Doe", "08012345678")
contact_book.append(new_contact)

new_contact = Contact("Mary", "Jane", "08123456789")
contact_book.append(new_contact)

new_contact = Contact("John", "Smith", "09087654321")
contact_book.append(new_contact)

new_contact = Contact("Jane", "Doe", "07011112222")
contact_book.append(new_contact)
print(len(contact_book))

def number_verifyer(contact_number):
    for contact in contact_book:
        if contact.number == contact_number:
            return False
    return True

#first_name = input("Enter contact first name: ")
#last_name = input("Enter contact last name: ")
#number = input("Enter contact phone number: ")

def add_new_contact(first_name, last_name, number):
    
    if number_verifyer(number) == True:
        new_contact = Contact (first_name, last_name, number)
        contact_book.append(new_contact)
        return True
    else:
        return False

#add_new_contact()

def show_all_contacts_in_contacts_book():
    for contact in contact_book:
        return f"{contact.first_name} {contact.last_name} {contact.number}"
    

def find_contact_by_first_name(searched_name):
    for contact in contact_book:
        if contact.first_name == searched_name:
            print (f"{contact.first_name} {contact.last_name} {contact.number}")

find_contact_by_first_name("John")

def find_contact_by_last_name(searched_name):
    for contact in contact_book:
        if contact.last_name == searched_name:
            return f"{contact.first_name} {contact.last_name} {contact.number}"

#find_contact_by_last_name("Doe")
#show_all_contacts_in_contacts_book()

def find_contact_by_phone_number(contact_number):
    for contact in contact_book:
        if contact.number == contact_number:
            return f"{contact.first_name} {contact.last_name} {contact.number}"
            
        return False
            
def remove_contact(contact_number):
    for contact in contact_book:
        if contact.number == contact_number:
            contact_book.remove(contact)
    return contact_book
#remove_contact("123")            
#show_all_contacts_in_contacts_book()

def edit_contact(contact_number, edit_option):
    for contact in contact_book:
        if contact.number == contact_number:
            if edit_option == 1:
                contact.first_name = input("Enter new first name: ")
            elif edit_option == 2:
                contact.number = input("Enter new phone number: ")
            else:
                contact.last_name = input("Enter new first name: ")
    return contact_book


#edit_contact("08123456789", 1)



#show_all_contacts_in_contacts_book()



    
