number_list = [1, 2, 3, 4, 5]

def sum_of_numbers_in_a_list(number_list):
    sum = 0
    for numbers in number_list:
        sum += numbers
    return sum

print(sum_of_numbers_in_a_list(number_list))

string_list = ["apple", "orange", "cow", "black"]
def list_of_length_of_word_in_list(string_list):
    result = []
    for words in string_list:
        result += [len(words)]
    return result
print(list_of_length_of_word_in_list(string_list))

number_list = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
def print_numbers_at_odd_index(number_list):
    for index in range(len(number_list)):
        if index % 2 != 0:
            print(number_list[index])
print("Numbers at the odd index's are: ")
print_numbers_at_odd_index(number_list)
