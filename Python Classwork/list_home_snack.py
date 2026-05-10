import random

list_of_numbers = [1, 2,  3,4 , 5, 6, 7, 8, 9]

def list_of_random_numbers():
    result = []
    for _ in range(10):
        result += [random.randint(1,50)]
    return result


def length_of_list(list_of_numbers):
    count = 0
    for _ in list_of_numbers:
        count += 1
    return count


def sum_of_even_positions_of_a_list(list_of_numbers):
    sum_of_even_positions = sum(list_of_numbers[1::2])
    return sum_of_even_positions


def sum_of_odd_positions_of_a_list(list_of_numbers):
    sum_of_odd_positions = sum(list_of_numbers[::2])
    return sum_of_odd_positions


def multiply_every_third_position_of_a_list(list_of_numbers):
    result = 1
    for numbers in list_of_numbers[2::3]:
        result *= numbers
    return f"The product of all numbers in every third position = {result}"


def average_of_all_elements_in_a_list(list_of_numbers):
    sum_of_elements = 0
    average = 0
    for elements in new_list:
        sum_of_elements += elements
    if len(list_of_numbers) > 0:
        average = sum_of_elements / len(list_of_numbers)
        return average
    return 0

def largest_element_in_a_list(list_of_numbers):
    largest_number = 0
    for numbers in list_of_numbers:
        if numbers > largest_number:
            largest_number = numbers
    return largest_number

def smallest_element_in_a_list(list_of_numbers):
    if len(list_of_numbers) == 0:
        return 0
    smallest_number = new_list[0]
    for numbers in list_of_numbers:
        if numbers < smallest_number:
            smallest_number = numbers
    return smallest_number

def number_of_strings_in_list_of_strings_with_thw_same_first_and_last_character(list_of_strings):
    result = []
    number_of_strings = 0
    for string in list_of_strings:
        number_of_strings += 1
        if len(string) >= 2 and string[0] == string[-1]:
            result += [string]
    return f"The  number of strings in the list = {number_of_strings}\n {result}"


def sequencial_list_of_numbers():
    list_of_numbers = []
    for numbers in range(1, 16):
        list_of_numbers += [numbers]
    return list_of_numbers


def sum_of_all_third_positions_of_a_list(list_of_numbers):
    sum_of_elements = sum(list_of_numbers[2::3])
    return sum_of_elements


def sum_of_first_middle_last_elements_of_a_list(list_of_numbers):
    sum_of_elements = 0
    if len(list_of_numbers) > 3:
        if len(list_of_numbers) % 2 == 0:
            middle_number_index_left = len(list_of_numbers) // 2
            middle_number_index_right = middle_index_left - 1
            middle_number = (list_of_numbers[middle_index_left] + list_of_numbers[middle_index_right]) / 2
            sum_of_elements = list_of_numbers[0] + middle_number + list_of_numbers[-1]
        else:
            middle_number_index = len(list_of_numbers) // 2
            sum_of_elements = list_of_numbers[0] + list_of_numbers[middle_number_index] + list_of_numbers[-1]
        return sum_of_elements
    else:
        return sum(list_of_numbers)


