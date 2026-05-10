from functools import reduce

list_of_int = ["1", "2", "3"]
print(list(map(int, list_of_int)))

def number_plus_ten(number):
    return number + 10

list_of_numbers = [0, 5, 10, 15]
print(list(map(number_plus_ten, list_of_numbers)))


def convert_celsius_to_fahreneit (number):
    return round((number * 1.8) + 32, 2)

list_of_temps = [0, 20, 37, 100]
print(list(map(convert_celsius_to_fahreneit, list_of_temps)))

def is_not_none(number):
    if number != None:
        return True
    return False

list_of_values = [1, None, 3, None, 5]
print(list(filter(is_not_none, list_of_values)))

def number_is_divisible_by_three(number):
    if number % 3 == 0:
        return True
    return False

list_of_numbers = [1, 3, 4, 6, 9, 12]
print(list(filter(number_is_divisible_by_three, list_of_numbers)))

def is_positive_integer (number):
    if number >= 0:
        return True
    return False


list_of_numbers = [-2, -1, 0, 1, 2]
print(list(filter(is_positive_integer, list_of_numbers)))


def product_accumulator (accumulator, element):
    return accumulator * element

list_of_numbers = [2, 3, 4]
result = reduce(product_accumulator, list_of_numbers)
print(result)

def find_max_value_of_list (number, max_value):
    if number > max_value :
        max_value = number
    return max_value


list_of_numbers = [3, 7, 2, 9, 1, 20]
max_value = 0
result = reduce(find_max_value_of_list, list_of_numbers, max_value)
print(result)



def concatenate_list_of_string_to_string (accumulator, element):
    return accumulator + element

list_of_words = ["Hello", " ", "World"]
print(reduce(concatenate_list_of_string_to_string, list_of_words))






